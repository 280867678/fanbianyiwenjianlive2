package androidx.core.view.p034a;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.view.a.g */
/* loaded from: classes.dex */
public interface AccessibilityViewCommand {
    boolean perform(@NonNull View view, @Nullable AbstractC0604a aVar);

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0604a {

        /* renamed from: a */
        Bundle f5344a;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public void m38653a(Bundle bundle) {
            this.f5344a = bundle;
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$b */
    /* loaded from: classes.dex */
    public static final class C0605b extends AbstractC0604a {
        /* renamed from: a */
        public int m38652a() {
            return this.f5344a.getInt(AccessibilityNodeInfoCompat.f5282x);
        }

        /* renamed from: b */
        public boolean m38651b() {
            return this.f5344a.getBoolean(AccessibilityNodeInfoCompat.f5284z);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$c */
    /* loaded from: classes.dex */
    public static final class C0606c extends AbstractC0604a {
        /* renamed from: a */
        public String m38650a() {
            return this.f5344a.getString(AccessibilityNodeInfoCompat.f5283y);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$g */
    /* loaded from: classes.dex */
    public static final class C0610g extends AbstractC0604a {
        /* renamed from: a */
        public int m38644a() {
            return this.f5344a.getInt(AccessibilityNodeInfoCompat.f5230A);
        }

        /* renamed from: b */
        public int m38643b() {
            return this.f5344a.getInt(AccessibilityNodeInfoCompat.f5231B);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$h */
    /* loaded from: classes.dex */
    public static final class C0611h extends AbstractC0604a {
        /* renamed from: a */
        public CharSequence m38642a() {
            return this.f5344a.getCharSequence(AccessibilityNodeInfoCompat.f5232C);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$e */
    /* loaded from: classes.dex */
    public static final class C0608e extends AbstractC0604a {
        /* renamed from: a */
        public int m38647a() {
            return this.f5344a.getInt(AccessibilityNodeInfoCompat.f5233D);
        }

        /* renamed from: b */
        public int m38646b() {
            return this.f5344a.getInt(AccessibilityNodeInfoCompat.f5234E);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$f */
    /* loaded from: classes.dex */
    public static final class C0609f extends AbstractC0604a {
        /* renamed from: a */
        public float m38645a() {
            return this.f5344a.getFloat(AccessibilityNodeInfoCompat.f5235F);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.a.g$d */
    /* loaded from: classes.dex */
    public static final class C0607d extends AbstractC0604a {
        /* renamed from: a */
        public int m38649a() {
            return this.f5344a.getInt(AccessibilityNodeInfoCompat.f5236G);
        }

        /* renamed from: b */
        public int m38648b() {
            return this.f5344a.getInt(AccessibilityNodeInfoCompat.f5237H);
        }
    }
}
