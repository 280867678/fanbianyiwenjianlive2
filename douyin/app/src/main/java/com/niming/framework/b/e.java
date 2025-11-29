package com.niming.framework.b;

import com.alibaba.fastjson.a;
import com.alibaba.fastjson.parser.Feature;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FastJsonUtil.java */
/* loaded from: classes2.dex */
public class e {
    e() {
    }

    public static final <T> T a(byte[] bArr, Type type, Feature... featureArr) {
        try {
            return (T) a.parseObject(new String(bArr, "UTF-8"), type, featureArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final <T> T b(String str, Class<T> cls) {
        return (T) a(str.getBytes(), cls, new Feature[0]);
    }

    public static final <T> List<T> a(String str, Class<T> cls) {
        List<T> parseArray = a.parseArray(str, cls);
        return parseArray == null ? new ArrayList() : parseArray;
    }

    public static String a(Object obj) {
        return a.toJSONString(obj);
    }
}
