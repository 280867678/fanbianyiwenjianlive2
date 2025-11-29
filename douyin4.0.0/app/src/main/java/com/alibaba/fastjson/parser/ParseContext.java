package com.alibaba.fastjson.parser;

import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.parser.k */
/* loaded from: classes.dex */
public class ParseContext {

    /* renamed from: a */
    public Object f10797a;

    /* renamed from: b */
    public final ParseContext f10798b;

    /* renamed from: c */
    public final Object f10799c;

    /* renamed from: d */
    public Type f10800d;

    /* renamed from: e */
    private transient String f10801e;

    public ParseContext(ParseContext kVar, Object obj, Object obj2) {
        this.f10798b = kVar;
        this.f10797a = obj;
        this.f10799c = obj2;
    }

    public String toString() {
        if (this.f10801e == null) {
            if (this.f10798b == null) {
                this.f10801e = "$";
            } else if (this.f10799c instanceof Integer) {
                this.f10801e = this.f10798b.toString() + "[" + this.f10799c + "]";
            } else {
                this.f10801e = this.f10798b.toString() + "." + this.f10799c;
            }
        }
        return this.f10801e;
    }
}
