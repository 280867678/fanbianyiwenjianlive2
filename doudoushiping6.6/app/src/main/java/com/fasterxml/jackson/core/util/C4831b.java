package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.p168io.C4817d;
import java.lang.ref.SoftReference;

/* renamed from: com.fasterxml.jackson.core.util.b */
/* loaded from: classes3.dex */
public class C4831b {

    /* renamed from: a */
    public static final String f14456a = "com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers";

    /* renamed from: b */
    protected static final ThreadLocal<SoftReference<C4830a>> f14457b;

    /* renamed from: c */
    protected static final ThreadLocal<SoftReference<C4817d>> f14458c;

    /* renamed from: d */
    private static final C4838i f14459d;

    static {
        f14459d = "true".equals(System.getProperty(f14456a)) ? C4838i.m53893a() : null;
        f14457b = new ThreadLocal<>();
        f14458c = new ThreadLocal<>();
    }

    /* renamed from: a */
    public static C4830a m54024a() {
        SoftReference<C4830a> softReference;
        SoftReference<C4830a> softReference2 = f14457b.get();
        C4830a aVar = softReference2 == null ? null : softReference2.get();
        if (aVar == null) {
            aVar = new C4830a();
            C4838i iVar = f14459d;
            if (iVar != null) {
                softReference = iVar.m53892a(aVar);
            } else {
                softReference = new SoftReference<>(aVar);
            }
            f14457b.set(softReference);
        }
        return aVar;
    }

    /* renamed from: b */
    public static int m54021b() {
        C4838i iVar = f14459d;
        if (iVar != null) {
            return iVar.m53891b();
        }
        return -1;
    }

    /* renamed from: c */
    public static C4817d m54019c() {
        SoftReference<C4817d> softReference = f14458c.get();
        C4817d dVar = softReference == null ? null : softReference.get();
        if (dVar != null) {
            return dVar;
        }
        C4817d dVar2 = new C4817d();
        f14458c.set(new SoftReference<>(dVar2));
        return dVar2;
    }

    /* renamed from: a */
    public static byte[] m54022a(String str) {
        return m54019c().m54084c(str);
    }

    /* renamed from: b */
    public static char[] m54020b(String str) {
        return m54019c().m54087a(str);
    }

    /* renamed from: a */
    public static void m54023a(CharSequence charSequence, StringBuilder sb) {
        m54019c().m54088a(charSequence, sb);
    }

    /* renamed from: c */
    public static byte[] m54018c(String str) {
        return m54019c().m54085b(str);
    }
}
