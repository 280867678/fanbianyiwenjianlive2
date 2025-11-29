package androidx.core.view.p031a;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.view.a.g */
/* loaded from: classes.dex */
public interface AccessibilityViewCommand {
    /* renamed from: a */
    boolean m34898a(@NonNull View view, @Nullable AbstractC0480a aVar);

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0480a {

        /* renamed from: b */
        private static final Bundle f3961b = new Bundle();

        /* renamed from: a */
        Bundle f3962a;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void m34897a(Bundle bundle) {
            this.f3962a = bundle;
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$b */
    /* loaded from: classes.dex */
    public static final class C0481b extends AbstractC0480a {
        /* renamed from: a */
        public int m34896a() {
            return this.f3962a.getInt(AccessibilityNodeInfoCompat.f3903x);
        }

        /* renamed from: b */
        public boolean m34895b() {
            return this.f3962a.getBoolean(AccessibilityNodeInfoCompat.f3905z);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$c */
    /* loaded from: classes.dex */
    public static final class C0482c extends AbstractC0480a {
        /* renamed from: a */
        public String m34894a() {
            return this.f3962a.getString(AccessibilityNodeInfoCompat.f3904y);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$g */
    /* loaded from: classes.dex */
    public static final class C0486g extends AbstractC0480a {
        /* renamed from: a */
        public int m34888a() {
            return this.f3962a.getInt(AccessibilityNodeInfoCompat.f3851A);
        }

        /* renamed from: b */
        public int m34887b() {
            return this.f3962a.getInt(AccessibilityNodeInfoCompat.f3852B);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$h */
    /* loaded from: classes.dex */
    public static final class C0487h extends AbstractC0480a {
        /* renamed from: a */
        public CharSequence m34886a() {
            return this.f3962a.getCharSequence(AccessibilityNodeInfoCompat.f3853C);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$e */
    /* loaded from: classes.dex */
    public static final class C0484e extends AbstractC0480a {
        /* renamed from: a */
        public int m34891a() {
            return this.f3962a.getInt(AccessibilityNodeInfoCompat.f3854D);
        }

        /* renamed from: b */
        public int m34890b() {
            return this.f3962a.getInt(AccessibilityNodeInfoCompat.f3855E);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$f */
    /* loaded from: classes.dex */
    public static final class C0485f extends AbstractC0480a {
        /* renamed from: a */
        public float m34889a() {
            return this.f3962a.getFloat(AccessibilityNodeInfoCompat.f3856F);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$d */
    /* loaded from: classes.dex */
    public static final class C0483d extends AbstractC0480a {
        /* renamed from: a */
        public int m34893a() {
            return this.f3962a.getInt(AccessibilityNodeInfoCompat.f3857G);
        }

        /* renamed from: b */
        public int m34892b() {
            return this.f3962a.getInt(AccessibilityNodeInfoCompat.f3858H);
        }
    }
}
