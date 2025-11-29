package p063c.p258p.p259a.p261c;

import android.content.Context;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.p.a.c.a */
/* loaded from: classes.dex */
public final class C3208a {

    /* renamed from: a */
    private static final C3211c f13267a;

    /* renamed from: c.p.a.c.a$b */
    /* loaded from: classes.dex */
    private static class C3210b extends C3211c {
        private C3210b() {
            super();
        }

        @Override // p063c.p258p.p259a.p261c.C3208a.C3211c
        /* renamed from: a */
        public int mo15868a(Context context, String str, String str2) {
            return C3212b.m15866a(context, str, str2);
        }

        @Override // p063c.p258p.p259a.p261c.C3208a.C3211c
        /* renamed from: b */
        public String mo15867b(String str) {
            return C3212b.m15865b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.p.a.c.a$c */
    /* loaded from: classes.dex */
    public static class C3211c {
        private C3211c() {
        }

        /* renamed from: a */
        public int mo15868a(Context context, String str, String str2) {
            return 1;
        }

        /* renamed from: b */
        public String mo15867b(String str) {
            return null;
        }
    }

    static {
        f13267a = Build.VERSION.SDK_INT >= 23 ? new C3210b() : new C3211c();
    }

    /* renamed from: a */
    public static int m15870a(Context context, String str, String str2) {
        return f13267a.mo15868a(context, str, str2);
    }

    /* renamed from: b */
    public static String m15869b(String str) {
        return f13267a.mo15867b(str);
    }
}
