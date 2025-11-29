package com.alibaba.fastjson.parser;

import java.lang.reflect.Type;

/* compiled from: ParseContext.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public Object f2966a;

    /* renamed from: b  reason: collision with root package name */
    public final k f2967b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2968c;

    /* renamed from: d  reason: collision with root package name */
    public Type f2969d;
    private transient String e;

    public k(k kVar, Object obj, Object obj2) {
        this.f2967b = kVar;
        this.f2966a = obj;
        this.f2968c = obj2;
    }

    public String toString() {
        if (this.e == null) {
            if (this.f2967b == null) {
                this.e = "$";
            } else if (this.f2968c instanceof Integer) {
                this.e = this.f2967b.toString() + "[" + this.f2968c + "]";
            } else {
                this.e = this.f2967b.toString() + "." + this.f2968c;
            }
        }
        return this.e;
    }
}
