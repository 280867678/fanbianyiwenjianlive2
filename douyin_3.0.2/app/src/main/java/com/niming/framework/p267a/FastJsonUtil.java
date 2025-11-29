package com.niming.framework.p267a;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.niming.framework.a.e */
/* loaded from: classes2.dex */
public class FastJsonUtil {
    FastJsonUtil() {
    }

    /* renamed from: a */
    public static final <T> T m9788a(String str, Class<T> cls) {
        return (T) m9787a(str.getBytes(), cls, new Feature[0]);
    }

    /* renamed from: a */
    public static final <T> T m9787a(byte[] bArr, Type type, Feature... featureArr) {
        try {
            return (T) JSON.parseObject(new String(bArr, "UTF-8"), type, featureArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static final <T> List<T> m9786b(String str, Class<T> cls) {
        List<T> parseArray = JSON.parseArray(str, cls);
        return parseArray == null ? new ArrayList() : parseArray;
    }

    /* renamed from: a */
    public static String m9789a(Object obj) {
        return JSON.toJSONString(obj);
    }
}
