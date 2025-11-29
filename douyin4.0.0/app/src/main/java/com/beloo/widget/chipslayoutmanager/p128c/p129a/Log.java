package com.beloo.widget.chipslayoutmanager.p128c.p129a;

import java.util.HashSet;
import java.util.Set;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a.d */
/* loaded from: classes.dex */
public class Log {

    /* renamed from: a */
    private static C1789a f11887a = new C1789a();

    /* renamed from: b */
    private static LogWrapper f11888b = new SilentLog();

    /* renamed from: a */
    public static int m32040a(String str, String str2) {
        return f11888b.mo32026a(str, str2);
    }

    /* renamed from: b */
    public static int m32038b(String str, String str2) {
        return f11888b.mo32025b(str, str2);
    }

    /* renamed from: c */
    public static int m32036c(String str, String str2) {
        return f11888b.mo32024c(str, str2);
    }

    /* renamed from: d */
    public static int m32034d(String str, String str2) {
        return f11888b.mo32023d(str, str2);
    }

    /* renamed from: e */
    public static int m32032e(String str, String str2) {
        return f11888b.mo32022e(str, str2);
    }

    /* renamed from: a */
    public static int m32039a(String str, String str2, int i) {
        if (f11887a.m32031a(i)) {
            return m32040a(str, str2);
        }
        return 0;
    }

    /* renamed from: b */
    public static int m32037b(String str, String str2, int i) {
        if (f11887a.m32031a(i)) {
            return m32038b(str, str2);
        }
        return 0;
    }

    /* renamed from: c */
    public static int m32035c(String str, String str2, int i) {
        if (f11887a.m32031a(i)) {
            return m32036c(str, str2);
        }
        return 0;
    }

    /* renamed from: d */
    public static int m32033d(String str, String str2, int i) {
        if (f11887a.m32031a(i)) {
            return m32034d(str, str2);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m32041a(C1789a aVar) {
        f11887a = aVar;
    }

    /* compiled from: Log.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.c.a.d$a */
    /* loaded from: classes.dex */
    public static class C1789a {

        /* renamed from: a */
        private Set<Integer> f11889a = new HashSet();

        /* renamed from: a */
        boolean m32031a(int i) {
            return this.f11889a.contains(Integer.valueOf(i));
        }

        /* renamed from: b */
        public C1789a m32030b(int i) {
            this.f11889a.add(Integer.valueOf(i));
            return this;
        }

        /* renamed from: c */
        public C1789a m32029c(int i) {
            this.f11889a.remove(Integer.valueOf(i));
            return this;
        }
    }
}
