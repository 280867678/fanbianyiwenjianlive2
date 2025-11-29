package com.lahm.library;

/* renamed from: com.lahm.library.h */
/* loaded from: classes2.dex */
public class NDKUtil {

    /* renamed from: a */
    private static volatile boolean f26815a;

    /* renamed from: b */
    private static volatile boolean f26816b;

    /* renamed from: c */
    private static LibLoader f26817c = new LibLoader() { // from class: com.lahm.library.h.1
        @Override // com.lahm.library.LibLoader
        /* renamed from: a */
        public void mo14536a(String str) throws UnsatisfiedLinkError, SecurityException {
            System.loadLibrary(str);
        }
    };

    /* renamed from: a */
    public static void m14539a(LibLoader gVar) {
        synchronized (NDKUtil.class) {
            if (!f26815a) {
                if (gVar == null) {
                    gVar = f26817c;
                }
                gVar.mo14536a("antitrace");
                f26815a = true;
            }
        }
    }

    /* renamed from: a */
    public static void m14538a(String str) {
        if (str != null && !"".equals(str)) {
            synchronized (NDKUtil.class) {
                f26817c.mo14536a(str);
            }
        }
    }

    public NDKUtil() {
        this(f26817c);
    }

    public NDKUtil(LibLoader gVar) {
        m14537b(gVar);
    }

    /* renamed from: b */
    private void m14537b(LibLoader gVar) {
        m14539a(gVar);
        m14540a();
    }

    /* renamed from: a */
    private void m14540a() {
        synchronized (NDKUtil.class) {
            if (!f26816b) {
                f26816b = true;
            }
        }
    }
}
