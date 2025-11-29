package com.flurry.sdk;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class cg {

    /* renamed from: e  reason: collision with root package name */
    public String f1788e;

    /* renamed from: c  reason: collision with root package name */
    public static final Map<String, cg> f1786c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public static final Map<String, cg> f1787d = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public static final cg f1784a = new cg("APP");

    /* renamed from: b  reason: collision with root package name */
    public static final cg f1785b = new cg("KILLSWITCH");

    public cg(String str) {
        this.f1788e = str;
        f1786c.put(str, this);
    }

    public static cg a(String str) {
        if (f1786c.containsKey(str)) {
            return f1786c.get(str);
        }
        cg cgVar = new cg(str);
        f1787d.put(str, cgVar);
        return cgVar;
    }

    public static Collection<cg> b() {
        return f1786c.values();
    }

    public final String toString() {
        return this.f1788e;
    }

    public static Map<String, cg> a() {
        return f1787d;
    }
}
