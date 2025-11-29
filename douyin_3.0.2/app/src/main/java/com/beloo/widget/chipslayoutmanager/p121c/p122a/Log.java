package com.beloo.widget.chipslayoutmanager.p121c.p122a;

import java.util.HashSet;
import java.util.Set;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a.d */
/* loaded from: classes.dex */
public class Log {

    /* renamed from: a */
    private static C1577a f10357a = new C1577a();

    /* renamed from: b */
    private static LogWrapper f10358b = new SilentLog();

    /* renamed from: a */
    public static int m28191a(String str, String str2) {
        return f10358b.mo28177a(str, str2);
    }

    /* renamed from: b */
    public static int m28189b(String str, String str2) {
        return f10358b.mo28176b(str, str2);
    }

    /* renamed from: c */
    public static int m28187c(String str, String str2) {
        return f10358b.mo28175c(str, str2);
    }

    /* renamed from: d */
    public static int m28185d(String str, String str2) {
        return f10358b.mo28174d(str, str2);
    }

    /* renamed from: e */
    public static int m28183e(String str, String str2) {
        return f10358b.mo28173e(str, str2);
    }

    /* renamed from: a */
    public static int m28190a(String str, String str2, int i) {
        if (f10357a.m28182a(i)) {
            return m28191a(str, str2);
        }
        return 0;
    }

    /* renamed from: b */
    public static int m28188b(String str, String str2, int i) {
        if (f10357a.m28182a(i)) {
            return m28189b(str, str2);
        }
        return 0;
    }

    /* renamed from: c */
    public static int m28186c(String str, String str2, int i) {
        if (f10357a.m28182a(i)) {
            return m28187c(str, str2);
        }
        return 0;
    }

    /* renamed from: d */
    public static int m28184d(String str, String str2, int i) {
        if (f10357a.m28182a(i)) {
            return m28185d(str, str2);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m28192a(C1577a aVar) {
        f10357a = aVar;
    }

    /* compiled from: Log.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.c.a.d$a */
    /* loaded from: classes.dex */
    public static class C1577a {

        /* renamed from: a */
        private Set<Integer> f10359a = new HashSet();

        /* renamed from: a */
        boolean m28182a(int i) {
            return this.f10359a.contains(Integer.valueOf(i));
        }

        /* renamed from: b */
        public C1577a m28181b(int i) {
            this.f10359a.add(Integer.valueOf(i));
            return this;
        }

        /* renamed from: c */
        public C1577a m28180c(int i) {
            this.f10359a.remove(Integer.valueOf(i));
            return this;
        }
    }
}
