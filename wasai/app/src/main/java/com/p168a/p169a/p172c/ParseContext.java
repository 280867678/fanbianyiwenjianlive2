package com.p168a.p169a.p172c;

import java.lang.reflect.Type;

/* renamed from: com.a.a.c.h */
/* loaded from: classes.dex */
public class ParseContext {

    /* renamed from: a */
    public Object f7580a;

    /* renamed from: b */
    public final ParseContext f7581b;

    /* renamed from: c */
    public final Object f7582c;

    /* renamed from: d */
    public Type f7583d;

    /* renamed from: e */
    private transient String f7584e;

    public ParseContext(ParseContext hVar, Object obj, Object obj2) {
        this.f7581b = hVar;
        this.f7580a = obj;
        this.f7582c = obj2;
    }

    public String toString() {
        if (this.f7584e == null) {
            if (this.f7581b == null) {
                this.f7584e = "$";
            } else if (this.f7582c instanceof Integer) {
                this.f7584e = this.f7581b.toString() + "[" + this.f7582c + "]";
            } else {
                this.f7584e = this.f7581b.toString() + "." + this.f7582c;
            }
        }
        return this.f7584e;
    }
}
