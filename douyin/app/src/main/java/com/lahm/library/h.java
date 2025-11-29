package com.lahm.library;

/* compiled from: NDKUtil.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f7753a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f7754b;

    /* renamed from: c  reason: collision with root package name */
    private static g f7755c = new a();

    /* compiled from: NDKUtil.java */
    /* loaded from: classes2.dex */
    static class a implements g {
        a() {
        }

        @Override // com.lahm.library.g
        public void a(String str) throws UnsatisfiedLinkError, SecurityException {
            System.loadLibrary(str);
        }
    }

    public h() {
        this(f7755c);
    }

    public static void a(String str) {
        if (str != null && !"".equals(str)) {
            synchronized (h.class) {
                f7755c.a(str);
            }
        }
    }

    public static void b(g gVar) {
        synchronized (h.class) {
            if (!f7753a) {
                if (gVar == null) {
                    gVar = f7755c;
                }
                gVar.a("antitrace");
                f7753a = true;
            }
        }
    }

    public h(g gVar) {
        a(gVar);
    }

    private void a(g gVar) {
        b(gVar);
        a();
    }

    private void a() {
        synchronized (h.class) {
            if (!f7754b) {
                f7754b = true;
            }
        }
    }
}
