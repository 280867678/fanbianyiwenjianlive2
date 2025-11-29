package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.charset.Charset;
import org.springframework.core.ResolvableType;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.GenericHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

/* loaded from: classes.dex */
public class FastJsonHttpMessageConverter extends AbstractHttpMessageConverter<Object> implements GenericHttpMessageConverter<Object> {
    public static final MediaType APPLICATION_JAVASCRIPT = new MediaType("application", "javascript");
    @Deprecated
    public String dateFormat;
    @Deprecated
    public SerializerFeature[] features = new SerializerFeature[0];
    @Deprecated
    public SerializeFilter[] filters = new SerializeFilter[0];
    public FastJsonConfig fastJsonConfig = new FastJsonConfig();

    /* loaded from: classes.dex */
    public static class Spring4TypeResolvableHelper {
        public static boolean hasClazzResolvableType;

        static {
            try {
                Class.forName("org.springframework.core.ResolvableType");
                hasClazzResolvableType = true;
            } catch (ClassNotFoundException unused) {
                hasClazzResolvableType = false;
            }
        }

        public static Type getType(Type type, Class<?> cls) {
            if (cls == null) {
                return type;
            }
            ResolvableType forType = ResolvableType.forType(type);
            if (type instanceof TypeVariable) {
                ResolvableType resolveVariable = resolveVariable((TypeVariable) type, ResolvableType.forClass(cls));
                return resolveVariable != ResolvableType.NONE ? resolveVariable.resolve() : type;
            } else if (!(type instanceof ParameterizedType) || !forType.hasUnresolvableGenerics()) {
                return type;
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class[] clsArr = new Class[parameterizedType.getActualTypeArguments().length];
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
                    Type type2 = actualTypeArguments[i2];
                    if (type2 instanceof TypeVariable) {
                        ResolvableType resolveVariable2 = resolveVariable((TypeVariable) type2, ResolvableType.forClass(cls));
                        if (resolveVariable2 != ResolvableType.NONE) {
                            clsArr[i2] = resolveVariable2.resolve();
                        } else {
                            clsArr[i2] = ResolvableType.forType(type2).resolve();
                        }
                    } else {
                        clsArr[i2] = ResolvableType.forType(type2).resolve();
                    }
                }
                return ResolvableType.forClassWithGenerics(forType.getRawClass(), clsArr).getType();
            }
        }

        public static boolean isSupport() {
            return hasClazzResolvableType;
        }

        public static ResolvableType resolveVariable(TypeVariable<?> typeVariable, ResolvableType resolvableType) {
            if (resolvableType.hasGenerics()) {
                ResolvableType forType = ResolvableType.forType(typeVariable, resolvableType);
                if (forType.resolve() != null) {
                    return forType;
                }
            }
            ResolvableType superType = resolvableType.getSuperType();
            if (superType != ResolvableType.NONE) {
                ResolvableType resolveVariable = resolveVariable(typeVariable, superType);
                if (resolveVariable.resolve() != null) {
                    return resolveVariable;
                }
            }
            for (ResolvableType resolvableType2 : resolvableType.getInterfaces()) {
                ResolvableType resolveVariable2 = resolveVariable(typeVariable, resolvableType2);
                if (resolveVariable2.resolve() != null) {
                    return resolveVariable2;
                }
            }
            return ResolvableType.NONE;
        }
    }

    public FastJsonHttpMessageConverter() {
        super(MediaType.ALL);
    }

    private Object readType(Type type, HttpInputMessage httpInputMessage) {
        try {
            return JSON.parseObject(httpInputMessage.getBody(), this.fastJsonConfig.getCharset(), type, this.fastJsonConfig.getParserConfig(), this.fastJsonConfig.getParseProcess(), JSON.DEFAULT_PARSER_FEATURE, this.fastJsonConfig.getFeatures());
        } catch (JSONException e2) {
            throw new HttpMessageNotReadableException("JSON parse error: " + e2.getMessage(), e2);
        } catch (IOException e3) {
            throw new HttpMessageNotReadableException("I/O error while reading input message", e3);
        }
    }

    private Object strangeCodeForJackson(Object obj) {
        return (obj == null || !"com.fasterxml.jackson.databind.node.ObjectNode".equals(obj.getClass().getName())) ? obj : obj.toString();
    }

    @Deprecated
    public void addSerializeFilter(SerializeFilter serializeFilter) {
        if (serializeFilter != null) {
            int length = this.fastJsonConfig.getSerializeFilters().length;
            SerializeFilter[] serializeFilterArr = new SerializeFilter[length + 1];
            System.arraycopy(this.fastJsonConfig.getSerializeFilters(), 0, serializeFilterArr, 0, length);
            serializeFilterArr[serializeFilterArr.length - 1] = serializeFilter;
            this.fastJsonConfig.setSerializeFilters(serializeFilterArr);
        }
    }

    public boolean canRead(Type type, Class<?> cls, MediaType mediaType) {
        return FastJsonHttpMessageConverter.super.canRead(cls, mediaType);
    }

    public boolean canWrite(Type type, Class<?> cls, MediaType mediaType) {
        return FastJsonHttpMessageConverter.super.canWrite(cls, mediaType);
    }

    @Deprecated
    public Charset getCharset() {
        return this.fastJsonConfig.getCharset();
    }

    @Deprecated
    public String getDateFormat() {
        return this.fastJsonConfig.getDateFormat();
    }

    public FastJsonConfig getFastJsonConfig() {
        return this.fastJsonConfig;
    }

    @Deprecated
    public SerializerFeature[] getFeatures() {
        return this.fastJsonConfig.getSerializerFeatures();
    }

    @Deprecated
    public SerializeFilter[] getFilters() {
        return this.fastJsonConfig.getSerializeFilters();
    }

    public Type getType(Type type, Class<?> cls) {
        return Spring4TypeResolvableHelper.isSupport() ? Spring4TypeResolvableHelper.getType(type, cls) : type;
    }

    public Object read(Type type, Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return readType(getType(type, cls), httpInputMessage);
    }

    public Object readInternal(Class<?> cls, HttpInputMessage httpInputMessage) throws IOException, HttpMessageNotReadableException {
        return readType(getType(cls, null), httpInputMessage);
    }

    @Deprecated
    public void setCharset(Charset charset) {
        this.fastJsonConfig.setCharset(charset);
    }

    @Deprecated
    public void setDateFormat(String str) {
        this.fastJsonConfig.setDateFormat(str);
    }

    public void setFastJsonConfig(FastJsonConfig fastJsonConfig) {
        this.fastJsonConfig = fastJsonConfig;
    }

    @Deprecated
    public void setFeatures(SerializerFeature... serializerFeatureArr) {
        this.fastJsonConfig.setSerializerFeatures(serializerFeatureArr);
    }

    @Deprecated
    public void setFilters(SerializeFilter... serializeFilterArr) {
        this.fastJsonConfig.setSerializeFilters(serializeFilterArr);
    }

    public boolean supports(Class<?> cls) {
        return true;
    }

    public void write(Object obj, Type type, MediaType mediaType, HttpOutputMessage httpOutputMessage) throws IOException, HttpMessageNotWritableException {
        FastJsonHttpMessageConverter.super.write(obj, mediaType, httpOutputMessage);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
        if ((r12 instanceof com.alibaba.fastjson.JSONPObject) != false) goto L_0x004b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void writeInternal(java.lang.Object r12, org.springframework.http.HttpOutputMessage r13) throws java.io.IOException, org.springframework.http.converter.HttpMessageNotWritableException {
        /*
            r11 = this;
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream
            r8.<init>()
            org.springframework.http.HttpHeaders r9 = r13.getHeaders()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r11.fastJsonConfig     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.serializer.SerializeFilter[] r0 = r0.getSerializeFilters()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r1.<init>(r0)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r0 = 0
            java.lang.Object r12 = r11.strangeCodeForJackson(r12)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            boolean r2 = r12 instanceof com.alibaba.fastjson.support.spring.FastJsonContainer     // Catch: all -> 0x009e, JSONException -> 0x00a0
            if (r2 == 0) goto L_0x0032
            com.alibaba.fastjson.support.spring.FastJsonContainer r12 = (com.alibaba.fastjson.support.spring.FastJsonContainer) r12     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.support.spring.PropertyPreFilters r2 = r12.getFilters()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.util.List r2 = r2.getFilters()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r1.addAll(r2)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.lang.Object r12 = r12.getValue()     // Catch: all -> 0x009e, JSONException -> 0x00a0
        L_0x0032:
            r2 = r12
            boolean r12 = r2 instanceof com.alibaba.fastjson.support.spring.MappingFastJsonValue     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r3 = 1
            if (r12 == 0) goto L_0x0047
            r12 = r2
            com.alibaba.fastjson.support.spring.MappingFastJsonValue r12 = (com.alibaba.fastjson.support.spring.MappingFastJsonValue) r12     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.lang.String r12 = r12.getJsonpFunction()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            boolean r12 = org.springframework.util.StringUtils.isEmpty(r12)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            if (r12 != 0) goto L_0x004d
            goto L_0x004b
        L_0x0047:
            boolean r12 = r2 instanceof com.alibaba.fastjson.JSONPObject     // Catch: all -> 0x009e, JSONException -> 0x00a0
            if (r12 == 0) goto L_0x004d
        L_0x004b:
            r12 = 1
            goto L_0x004e
        L_0x004d:
            r12 = 0
        L_0x004e:
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r11.fastJsonConfig     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.nio.charset.Charset r3 = r0.getCharset()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r11.fastJsonConfig     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.serializer.SerializeConfig r4 = r0.getSerializeConfig()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            int r0 = r1.size()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.serializer.SerializeFilter[] r0 = new com.alibaba.fastjson.serializer.SerializeFilter[r0]     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.lang.Object[] r0 = r1.toArray(r0)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r5 = r0
            com.alibaba.fastjson.serializer.SerializeFilter[] r5 = (com.alibaba.fastjson.serializer.SerializeFilter[]) r5     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r11.fastJsonConfig     // Catch: all -> 0x009e, JSONException -> 0x00a0
            java.lang.String r6 = r0.getDateFormat()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            int r7 = com.alibaba.fastjson.JSON.DEFAULT_GENERATE_FEATURE     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r11.fastJsonConfig     // Catch: all -> 0x009e, JSONException -> 0x00a0
            com.alibaba.fastjson.serializer.SerializerFeature[] r10 = r0.getSerializerFeatures()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r0 = r8
            r1 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r10
            int r0 = com.alibaba.fastjson.JSON.writeJSONStringWithFastJsonConfig(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            if (r12 == 0) goto L_0x0087
            org.springframework.http.MediaType r12 = com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter.APPLICATION_JAVASCRIPT     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r9.setContentType(r12)     // Catch: all -> 0x009e, JSONException -> 0x00a0
        L_0x0087:
            com.alibaba.fastjson.support.config.FastJsonConfig r12 = r11.fastJsonConfig     // Catch: all -> 0x009e, JSONException -> 0x00a0
            boolean r12 = r12.isWriteContentLength()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            if (r12 == 0) goto L_0x0093
            long r0 = (long) r0     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r9.setContentLength(r0)     // Catch: all -> 0x009e, JSONException -> 0x00a0
        L_0x0093:
            java.io.OutputStream r12 = r13.getBody()     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r8.writeTo(r12)     // Catch: all -> 0x009e, JSONException -> 0x00a0
            r8.close()
            return
        L_0x009e:
            r12 = move-exception
            goto L_0x00bc
        L_0x00a0:
            r12 = move-exception
            org.springframework.http.converter.HttpMessageNotWritableException r13 = new org.springframework.http.converter.HttpMessageNotWritableException     // Catch: all -> 0x009e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x009e
            r0.<init>()     // Catch: all -> 0x009e
            java.lang.String r1 = "Could not write JSON: "
            r0.append(r1)     // Catch: all -> 0x009e
            java.lang.String r1 = r12.getMessage()     // Catch: all -> 0x009e
            r0.append(r1)     // Catch: all -> 0x009e
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x009e
            r13.<init>(r0, r12)     // Catch: all -> 0x009e
            throw r13     // Catch: all -> 0x009e
        L_0x00bc:
            r8.close()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter.writeInternal(java.lang.Object, org.springframework.http.HttpOutputMessage):void");
    }
}
