package androidx.core.content;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;

@Deprecated
/* renamed from: androidx.core.content.e */
/* loaded from: classes.dex */
public final class SharedPreferencesCompat {

    /* compiled from: SharedPreferencesCompat.java */
    @Deprecated
    /* renamed from: androidx.core.content.e$a */
    /* loaded from: classes.dex */
    public static final class C0394a {

        /* renamed from: a */
        private static C0394a f3304a;

        /* renamed from: b */
        private final C0395a f3305b = new C0395a();

        /* compiled from: SharedPreferencesCompat.java */
        /* renamed from: androidx.core.content.e$a$a */
        /* loaded from: classes.dex */
        private static class C0395a {
            C0395a() {
            }

            /* renamed from: a */
            public void m35914a(@NonNull SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private C0394a() {
        }

        @Deprecated
        /* renamed from: a */
        public static C0394a m35916a() {
            if (f3304a == null) {
                f3304a = new C0394a();
            }
            return f3304a;
        }

        @Deprecated
        /* renamed from: a */
        public void m35915a(@NonNull SharedPreferences.Editor editor) {
            this.f3305b.m35914a(editor);
        }
    }

    private SharedPreferencesCompat() {
    }
}
