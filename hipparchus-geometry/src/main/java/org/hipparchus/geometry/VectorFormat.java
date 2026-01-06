package org.hipparchus.geometry;

import org.hipparchus.exception.MathIllegalStateException;
import org.hipparchus.util.CompositeFormat;

import java.text.FieldPosition;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Locale;

/**
 * 以分量列表格式 "{x; y; ...}" 格式化向量。
 * <p>前缀 "{"、后缀 "}" 和分隔符 "; " 可替换为任意用户自定义字符串。向量分量的数字格式支持配置。</p>
 * <p>解析时会忽略空白字符，即便该空白字符出现在前缀、后缀或分隔符的定义中。因此，即便格式化时使用的默认分隔符包含空格，
 * 输入字符串 "{1;1;1}" 和 " { 1 ; 1 ; 1 } " 都能无错误解析，且返回相同的向量。但在第二种情况下，
 * 解析后的解析位置会停在右大括号之后（即尾随空格之前）。</p>
 * <p><b>注意：</b>使用 "," 作为分隔符可能会与当前区域设置下默认 {@link NumberFormat} 的分组分隔符冲突。
 * 因此，这种情况下建议使用禁用分组功能的 {@link NumberFormat} 实例。</p>
 *
 * @param <S> 空间的类型。
 * @param <V> 实现 Vector 接口的向量类型。
 */
public abstract class VectorFormat<S extends Space, V extends Vector<S, V>> {

    /**
     * 默认前缀："{"。
     */
    public static final String DEFAULT_PREFIX = "{";

    /**
     * 默认后缀："}"。
     */
    public static final String DEFAULT_SUFFIX = "}";

    /**
     * 默认分隔符："; "。
     */
    public static final String DEFAULT_SEPARATOR = "; ";

    /**
     * 前缀。
     */
    private final String prefix;

    /**
     * 后缀。
     */
    private final String suffix;

    /**
     * 分隔符。
     */
    private final String separator;

    /**
     * 去除空白后的前缀。
     */
    private final String trimmedPrefix;

    /**
     * 去除空白后的后缀。
     */
    private final String trimmedSuffix;

    /**
     * 去除空白后的分隔符。
     */
    private final String trimmedSeparator;

    /**
     * 用于分量格式化的数字格式器。
     */
    private final NumberFormat format;

    /**
     * 使用默认配置创建实例。
     * <p>该实例使用默认的前缀（"{"）、后缀（"}"）、分隔符（"; "），以及默认的分量数字格式器。</p>
     */
    protected VectorFormat() {
        this(DEFAULT_PREFIX, DEFAULT_SUFFIX, DEFAULT_SEPARATOR,
                CompositeFormat.getDefaultNumberFormat());
    }

    /**
     * 使用自定义的分量数字格式器创建实例。
     *
     * @param format 用于分量格式化的自定义数字格式器。
     */
    protected VectorFormat(final NumberFormat format) {
        this(DEFAULT_PREFIX, DEFAULT_SUFFIX, DEFAULT_SEPARATOR, format);
    }

    /**
     * 使用自定义的前缀、后缀和分隔符创建实例。
     *
     * @param prefix    替换默认 "{" 的自定义前缀
     * @param suffix    替换默认 "}" 的自定义后缀
     * @param separator 替换默认 "; " 的自定义分隔符
     */
    protected VectorFormat(final String prefix, final String suffix,
                           final String separator) {
        this(prefix, suffix, separator, CompositeFormat.getDefaultNumberFormat());
    }

    /**
     * 使用自定义的前缀、后缀、分隔符和分量数字格式器创建实例。
     *
     * @param prefix    替换默认 "{" 的自定义前缀
     * @param suffix    替换默认 "}" 的自定义后缀
     * @param separator 替换默认 "; " 的自定义分隔符
     * @param format    用于分量格式化的自定义数字格式器。
     */
    protected VectorFormat(final String prefix, final String suffix,
                           final String separator, final NumberFormat format) {
        this.prefix = prefix;
        this.suffix = suffix;
        this.separator = separator;
        trimmedPrefix = prefix.trim();
        trimmedSuffix = suffix.trim();
        trimmedSeparator = separator.trim();
        this.format = format;
    }

    /**
     * 获取支持点/向量格式化的区域设置集合。
     * <p>该集合与 {@link NumberFormat} 支持的区域设置集合一致。</p>
     *
     * @return 支持点/向量格式化的区域设置数组。
     */
    public static Locale[] getAvailableLocales() {
        return NumberFormat.getAvailableLocales();
    }

    /**
     * 获取格式化器的前缀。
     *
     * @return 格式化器前缀。
     */
    public String getPrefix() {
        return prefix;
    }

    /**
     * 获取格式化器的后缀。
     *
     * @return 格式化器后缀。
     */
    public String getSuffix() {
        return suffix;
    }

    /**
     * 获取分量之间的格式化分隔符。
     *
     * @return 分量格式化分隔符。
     */
    public String getSeparator() {
        return separator;
    }

    /**
     * 获取分量数字格式器。
     *
     * @return 分量数字格式器。
     */
    public NumberFormat getFormat() {
        return format;
    }

    /**
     * 格式化 {@link Vector} 对象生成字符串。
     *
     * @param vector 要格式化的向量对象。
     * @return 格式化后的字符串。
     */
    public String format(Vector<S, V> vector) {
        return format(vector, new StringBuffer(), new FieldPosition(0)).toString();
    }

    /**
     * 格式化 {@link Vector} 对象并将结果追加到指定字符串缓冲区。
     *
     * @param vector     要格式化的向量对象。
     * @param toAppendTo 用于追加格式化文本的字符串缓冲区
     * @param pos        输入时：若需要，指定对齐字段；输出时：返回对齐字段的偏移量
     * @return 传入的字符串缓冲区 toAppendTo（已追加格式化结果）。
     */
    public abstract StringBuffer format(Vector<S, V> vector,
                                        StringBuffer toAppendTo, FieldPosition pos);

    /**
     * 格式化 {@link Vector} 的坐标并将结果追加到指定字符串缓冲区。
     *
     * @param toAppendTo  用于追加格式化文本的字符串缓冲区
     * @param pos         输入时：若需要，指定对齐字段；输出时：返回对齐字段的偏移量
     * @param coordinates 要格式化的向量坐标数组。
     * @return 传入的字符串缓冲区 toAppendTo（已追加格式化结果）。
     */
    protected StringBuffer format(StringBuffer toAppendTo, FieldPosition pos,
                                  double... coordinates) {

        pos.setBeginIndex(0);
        pos.setEndIndex(0);

        // 格式化前缀
        toAppendTo.append(prefix);

        // 格式化分量
        for (int i = 0; i < coordinates.length; ++i) {
            if (i > 0) {
                toAppendTo.append(separator);
            }
            CompositeFormat.formatDouble(coordinates[i], format, toAppendTo, pos);
        }

        // 格式化后缀
        toAppendTo.append(suffix);

        return toAppendTo;

    }

    /**
     * 解析字符串生成 {@link Vector} 对象。
     *
     * @param source 要解析的字符串
     * @return 解析后的 {@link Vector} 对象。
     * @throws MathIllegalStateException 若指定字符串的起始部分无法解析时抛出此异常。
     */
    public abstract Vector<S, V> parse(String source) throws MathIllegalStateException;

    /**
     * 解析字符串生成 {@link Vector} 对象（带解析位置控制）。
     *
     * @param source 要解析的字符串
     * @param pos    输入/输出型解析参数（输入：起始解析位置；输出：解析结束位置/错误位置）。
     * @return 解析后的 {@link Vector} 对象。
     */
    public abstract Vector<S, V> parse(String source, ParsePosition pos);

    /**
     * 解析字符串生成坐标数组。
     *
     * @param dimension 空间维度
     * @param source    要解析的字符串
     * @param pos       输入/输出型解析参数（输入：起始解析位置；输出：解析结束位置/错误位置）。
     * @return 解析后的坐标数组。
     */
    protected double[] parseCoordinates(int dimension, String source, ParsePosition pos) {

        int initialIndex = pos.getIndex();
        double[] coordinates = new double[dimension];

        // 解析前缀（忽略空白）
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if (!CompositeFormat.parseFixedstring(source, trimmedPrefix, pos)) {
            return null; // NOPMD
        }

        for (int i = 0; i < dimension; ++i) {

            // 跳过空白字符
            CompositeFormat.parseAndIgnoreWhitespace(source, pos);

            // 解析分隔符（非第一个分量时）
            if (i > 0 && !CompositeFormat.parseFixedstring(source, trimmedSeparator, pos)) {
                return null; // NOPMD
            }

            // 跳过空白字符
            CompositeFormat.parseAndIgnoreWhitespace(source, pos);

            // 解析坐标值
            Number c = CompositeFormat.parseNumber(source, format, pos);
            if (c == null) {
                // 无效坐标值：重置解析位置到初始值（错误位置已自动设置）
                pos.setIndex(initialIndex);
                return null; // NOPMD
            }

            // 存储坐标值
            coordinates[i] = c.doubleValue();

        }

        // 解析后缀（忽略空白）
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if (!CompositeFormat.parseFixedstring(source, trimmedSuffix, pos)) {
            return null; // NOPMD
        }

        return coordinates;

    }

}