package p063c.p254o.p255a.p257c;

import android.content.Context;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.o.a.c.a */
/* loaded from: classes.dex */
public final class C3161a {

    /* renamed from: a */
    private static final C3164c f13206a;

    /* renamed from: c.o.a.c.a$b */
    /* loaded from: classes.dex */
    private static class C3163b extends C3164c {
        private C3163b() {
            super();
        }

        @Override // p063c.p254o.p255a.p257c.C3161a.C3164c
        /* renamed from: a */
        public int mo10645a(Context context, String str, String str2) {
            return C3165b.m14901a(context, str, str2);
        }

        @Override // p063c.p254o.p255a.p257c.C3161a.C3164c
        /* renamed from: b */
        public String mo10646b(String str) {
            return C3165b.m14902b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.o.a.c.a$c */
    /* loaded from: classes.dex */
    public static class C3164c {
        private C3164c() {
        }

        /* renamed from: a */
        public int mo10645a(Context context, String str, String str2) {
            return 1;
        }

        /* renamed from: b */
        public String mo10646b(String str) {
            return null;
        }
    }

    static {
        f13206a = Build.VERSION.SDK_INT >= 23 ? new C3163b() : new C3164c();
    }

    /* renamed from: a */
    public static int m14895a(Context context, String str, String str2) {
        return f13206a.mo10645a(context, str, str2);
    }

    /* renamed from: b */
    public static String m14896b(String str) {
        return f13206a.mo10646b(str);
    }
}
