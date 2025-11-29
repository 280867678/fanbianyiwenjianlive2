package com.alibaba.fastjson.parser;

import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.parser.k */
/* loaded from: classes.dex */
public class ParseContext {

    /* renamed from: a */
    public Object f9267a;

    /* renamed from: b */
    public final ParseContext f9268b;

    /* renamed from: c */
    public final Object f9269c;

    /* renamed from: d */
    public Type f9270d;

    /* renamed from: e */
    private transient String f9271e;

    public ParseContext(ParseContext kVar, Object obj, Object obj2) {
        this.f9268b = kVar;
        this.f9267a = obj;
        this.f9269c = obj2;
    }

    public String toString() {
        if (this.f9271e == null) {
            if (this.f9268b == null) {
                this.f9271e = "$";
            } else if (this.f9269c instanceof Integer) {
                this.f9271e = this.f9268b.toString() + "[" + this.f9269c + "]";
            } else {
                this.f9271e = this.f9268b.toString() + "." + this.f9269c;
            }
        }
        return this.f9271e;
    }
}
