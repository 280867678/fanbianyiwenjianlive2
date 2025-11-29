package com.beloo.widget.chipslayoutmanager.q.d;

import java.util.HashSet;
import java.util.Set;

/* compiled from: Log.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static a f3336a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static f f3337b = new h();

    /* compiled from: Log.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private Set<Integer> f3338a = new HashSet();

        boolean a(int i) {
            return this.f3338a.contains(Integer.valueOf(i));
        }

        public a b(int i) {
            this.f3338a.add(Integer.valueOf(i));
            return this;
        }

        public a c(int i) {
            this.f3338a.remove(Integer.valueOf(i));
            return this;
        }
    }

    public static int a(String str, String str2) {
        return f3337b.d(str, str2);
    }

    public static int b(String str, String str2) {
        return f3337b.b(str, str2);
    }

    public static int c(String str, String str2) {
        return f3337b.e(str, str2);
    }

    public static int d(String str, String str2) {
        return f3337b.c(str, str2);
    }

    public static int e(String str, String str2) {
        return f3337b.a(str, str2);
    }

    public static int a(String str, String str2, int i) {
        if (f3336a.a(i)) {
            return a(str, str2);
        }
        return 0;
    }

    public static int b(String str, String str2, int i) {
        if (f3336a.a(i)) {
            return c(str, str2);
        }
        return 0;
    }

    public static int c(String str, String str2, int i) {
        if (f3336a.a(i)) {
            return d(str, str2);
        }
        return 0;
    }

    public static int d(String str, String str2, int i) {
        if (f3336a.a(i)) {
            return e(str, str2);
        }
        return 0;
    }

    public static void a(a aVar) {
        f3336a = aVar;
    }
}
