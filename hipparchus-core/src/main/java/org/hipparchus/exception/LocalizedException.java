/* Copyright 2002-2016 CS Systèmes d'Information
 * Licensed to CS Systèmes d'Information (CS) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * CS licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *   https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.hipparchus.exception;

import java.util.Locale;

/**
 * 此接口指定本地化异常类实现的方法.
 * <p>
 * 此接口已从 Orekit 中同名接口复制.
 * </p>
 */
public interface LocalizedException {

    /**
     * 获取指定区域设置中的消息.
     *
     * @param locale 应翻译消息的区域设置
     * @return 本地化消息
     */
    String getMessage(Locale locale);

    /**
     * 获取错误消息的可本地化说明符.
     *
     * @return 错误消息的可本地化说明符
     */
    Localizable getSpecifier();

    /**
     * 获取错误消息的变量部分.
     *
     * @return 错误消息变量部分的副本
     */
    Object[] getParts();

}