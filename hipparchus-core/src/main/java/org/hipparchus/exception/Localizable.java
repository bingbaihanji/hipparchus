package org.hipparchus.exception;

import java.io.Serializable;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * 可本地化字符串的接口。
 *
 */
public interface Localizable extends Serializable {
    /**
     * 获取源（非本地化）字符串。
     *
     * @return 源字符串。
     */
    String getSourceString();

    /**
     * 获取本地化字符串。
     *
     * @param locale 要获取字符串的区域设置。
     * @return 本地化字符串；如果没有可用的本地化版本则返回源字符串。
     */
    String getLocalizedString(Locale locale);

    /**
     * 获取本地化字符串。
     *
     * @param baseName 资源包的基名
     * @param key      bundle 中条目的键
     * @param locale   要获取字符串的区域设置。
     * @return 本地化字符串；如果没有可用的本地化版本则返回源字符串。
     */
    default String getLocalizedString(final String baseName, final String key, final Locale locale) {

        try {
            final ResourceBundle bundle = ResourceBundle.getBundle(baseName, locale, new UTF8Control());
            if (bundle.getLocale().getLanguage().equals(locale.getLanguage())) {
                final String translated = bundle.getString(key);
                if (!(translated.isEmpty() || translated.toLowerCase(locale).contains("missing translation"))) {
                    // 资源的值是翻译后的格式
                    return translated;
                }
            }
        } catch (MissingResourceException mre) { // NOPMD
            // 此处不做处理
        }

        // 要么该区域设置不被支持，要么资源未翻译，或者未知：不进行翻译，回退使用源格式
        return getSourceString();

    }

}
