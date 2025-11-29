package com.alibaba.fastjson.serializer;

/* renamed from: com.alibaba.fastjson.serializer.w */
/* loaded from: classes.dex */
public class SerialContext {

    /* renamed from: a */
    public final SerialContext f9343a;

    /* renamed from: b */
    public final Object f9344b;

    /* renamed from: c */
    public final Object f9345c;

    /* renamed from: d */
    public final int f9346d;

    public SerialContext(SerialContext wVar, Object obj, Object obj2, int i) {
        this.f9343a = wVar;
        this.f9344b = obj;
        this.f9345c = obj2;
        this.f9346d = i;
    }

    public String toString() {
        if (this.f9343a == null) {
            return "$";
        }
        if (this.f9345c instanceof Integer) {
            return this.f9343a.toString() + "[" + this.f9345c + "]";
        }
        return this.f9343a.toString() + "." + this.f9345c;
    }
}
