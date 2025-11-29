package com.danikula.videocache.p150c;

import com.danikula.videocache.C4479q;

/* renamed from: com.danikula.videocache.c.g */
/* loaded from: classes2.dex */
public class C4434g implements AbstractC4427c {

    /* renamed from: a */
    private static final int f12950a = 4;

    @Override // com.danikula.videocache.p150c.AbstractC4427c
    /* renamed from: a */
    public String mo55806a() {
        return "";
    }

    @Override // com.danikula.videocache.p150c.AbstractC4427c
    /* renamed from: a */
    public String mo55805a(String str) {
        String e = m55800e(str);
        String d = m55801d(str);
        return e + "/" + d;
    }

    @Override // com.danikula.videocache.p150c.AbstractC4427c
    /* renamed from: a */
    public String mo55804a(String str, String str2) {
        String e = m55800e(str);
        String d = m55801d(str2);
        return e + "/" + d;
    }

    /* renamed from: f */
    private String m55799f(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    /* renamed from: b */
    public String m55803b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf);
    }

    /* renamed from: c */
    public static String m55802c(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    /* renamed from: d */
    public String m55801d(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, str.length());
    }

    /* renamed from: e */
    public String m55800e(String str) {
        return C4479q.m55589d(str);
    }
}
