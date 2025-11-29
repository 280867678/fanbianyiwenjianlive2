package com.alibaba.fastjson.serializer;

/* renamed from: com.alibaba.fastjson.serializer.w */
/* loaded from: classes.dex */
public class SerialContext {

    /* renamed from: a */
    public final SerialContext f10873a;

    /* renamed from: b */
    public final Object f10874b;

    /* renamed from: c */
    public final Object f10875c;

    /* renamed from: d */
    public final int f10876d;

    public SerialContext(SerialContext wVar, Object obj, Object obj2, int i) {
        this.f10873a = wVar;
        this.f10874b = obj;
        this.f10875c = obj2;
        this.f10876d = i;
    }

    public String toString() {
        if (this.f10873a == null) {
            return "$";
        }
        if (this.f10875c instanceof Integer) {
            return this.f10873a.toString() + "[" + this.f10875c + "]";
        }
        return this.f10873a.toString() + "." + this.f10875c;
    }
}
