package com.alibaba.fastjson.serializer;

/* compiled from: SerialContext.java */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public final w f3015a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3016b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3017c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3018d;

    public w(w wVar, Object obj, Object obj2, int i) {
        this.f3015a = wVar;
        this.f3016b = obj;
        this.f3017c = obj2;
        this.f3018d = i;
    }

    public String toString() {
        if (this.f3015a == null) {
            return "$";
        }
        if (this.f3017c instanceof Integer) {
            return this.f3015a.toString() + "[" + this.f3017c + "]";
        }
        return this.f3015a.toString() + "." + this.f3017c;
    }
}
