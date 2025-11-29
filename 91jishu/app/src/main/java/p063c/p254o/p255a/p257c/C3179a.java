package p063c.p254o.p255a.p257c;

import android.content.Context;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.o.a.c.a */
/* loaded from: classes.dex */
public final class C3179a {

    /* renamed from: a */
    private static final C3182c f13212a;

    /* renamed from: c.o.a.c.a$b */
    /* loaded from: classes.dex */
    private static class C3181b extends C3182c {
        private C3181b() {
            super();
        }

        @Override // p063c.p254o.p255a.p257c.C3179a.C3182c
        /* renamed from: a */
        public int mo14881a(Context context, String str, String str2) {
            return C3183b.m14879a(context, str, str2);
        }

        @Override // p063c.p254o.p255a.p257c.C3179a.C3182c
        /* renamed from: b */
        public String mo14880b(String str) {
            return C3183b.m14878b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.o.a.c.a$c */
    /* loaded from: classes.dex */
    public static class C3182c {
        private C3182c() {
        }

        /* renamed from: a */
        public int mo14881a(Context context, String str, String str2) {
            return 1;
        }

        /* renamed from: b */
        public String mo14880b(String str) {
            return null;
        }
    }

    static {
        f13212a = Build.VERSION.SDK_INT >= 23 ? new C3181b() : new C3182c();
    }

    /* renamed from: a */
    public static int m14883a(Context context, String str, String str2) {
        return f13212a.mo14881a(context, str, str2);
    }

    /* renamed from: b */
    public static String m14882b(String str) {
        return f13212a.mo14880b(str);
    }
}
