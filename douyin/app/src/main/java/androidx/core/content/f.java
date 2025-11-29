package androidx.core.content;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;

/* compiled from: SharedPreferencesCompat.java */
@Deprecated
/* loaded from: classes.dex */
public final class f {
    private f() {
    }

    /* compiled from: SharedPreferencesCompat.java */
    @Deprecated
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: b  reason: collision with root package name */
        private static a f836b;

        /* renamed from: a  reason: collision with root package name */
        private final C0019a f837a = new C0019a();

        /* compiled from: SharedPreferencesCompat.java */
        /* renamed from: androidx.core.content.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0019a {
            C0019a() {
            }

            public void a(@NonNull SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private a() {
        }

        @Deprecated
        public static a a() {
            if (f836b == null) {
                f836b = new a();
            }
            return f836b;
        }

        @Deprecated
        public void a(@NonNull SharedPreferences.Editor editor) {
            this.f837a.a(editor);
        }
    }
}
