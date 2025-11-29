package com.lahm.library;

/* renamed from: com.lahm.library.h */
/* loaded from: classes.dex */
public class NDKUtil {

    /* renamed from: a */
    private static volatile boolean f24631a;

    /* renamed from: b */
    private static volatile boolean f24632b;

    /* renamed from: c */
    private static LibLoader f24633c = new LibLoader() { // from class: com.lahm.library.h.1
        @Override // com.lahm.library.LibLoader
        /* renamed from: a */
        public void mo12160a(String str) throws UnsatisfiedLinkError, SecurityException {
            System.loadLibrary(str);
        }
    };

    /* renamed from: a */
    public static void m12163a(LibLoader gVar) {
        synchronized (NDKUtil.class) {
            if (!f24631a) {
                if (gVar == null) {
                    gVar = f24633c;
                }
                gVar.mo12160a("antitrace");
                f24631a = true;
            }
        }
    }

    /* renamed from: a */
    public static void m12162a(String str) {
        if (str != null && !"".equals(str)) {
            synchronized (NDKUtil.class) {
                f24633c.mo12160a(str);
            }
        }
    }

    public NDKUtil() {
        this(f24633c);
    }

    public NDKUtil(LibLoader gVar) {
        m12161b(gVar);
    }

    /* renamed from: b */
    private void m12161b(LibLoader gVar) {
        m12163a(gVar);
        m12164a();
    }

    /* renamed from: a */
    private void m12164a() {
        synchronized (NDKUtil.class) {
            if (!f24632b) {
                f24632b = true;
            }
        }
    }
}
