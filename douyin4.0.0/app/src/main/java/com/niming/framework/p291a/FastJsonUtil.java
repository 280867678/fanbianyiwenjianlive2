package com.niming.framework.p291a;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.framework.a.e */
/* loaded from: classes2.dex */
class FastJsonUtil {
    FastJsonUtil() {
    }

    /* renamed from: a */
    public static final <T> T m12178a(String str, Class<T> cls) {
        return (T) m12177a(str.getBytes(), cls, new Feature[0]);
    }

    /* renamed from: a */
    public static final <T> T m12177a(byte[] bArr, Type type, Feature... featureArr) {
        try {
            return (T) JSON.parseObject(new String(bArr, "UTF-8"), type, featureArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static final <T> List<T> m12176b(String str, Class<T> cls) {
        List<T> parseArray = JSON.parseArray(str, cls);
        return parseArray == null ? new ArrayList() : parseArray;
    }

    /* renamed from: a */
    public static String m12179a(Object obj) {
        return JSON.toJSONString(obj);
    }
}
