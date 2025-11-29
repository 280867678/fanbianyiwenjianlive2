package androidx.core.content;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;

@Deprecated
/* renamed from: androidx.core.content.f */
/* loaded from: classes.dex */
public final class SharedPreferencesCompat {

    /* compiled from: SharedPreferencesCompat.java */
    @Deprecated
    /* renamed from: androidx.core.content.f$a */
    /* loaded from: classes.dex */
    public static final class C0510a {

        /* renamed from: a */
        private static C0510a f4661a;

        /* renamed from: b */
        private final C0511a f4662b = new C0511a();

        /* compiled from: SharedPreferencesCompat.java */
        /* renamed from: androidx.core.content.f$a$a */
        /* loaded from: classes.dex */
        private static class C0511a {
            C0511a() {
            }

            /* renamed from: a */
            public void m39710a(@NonNull SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private C0510a() {
        }

        @Deprecated
        /* renamed from: a */
        public static C0510a m39712a() {
            if (f4661a == null) {
                f4661a = new C0510a();
            }
            return f4661a;
        }

        @Deprecated
        /* renamed from: a */
        public void m39711a(@NonNull SharedPreferences.Editor editor) {
            this.f4662b.m39710a(editor);
        }
    }

    private SharedPreferencesCompat() {
    }
}
