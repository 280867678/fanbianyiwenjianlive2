package androidx.core.view.o0;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: AccessibilityViewCommand.java */
/* loaded from: classes.dex */
public interface g {

    /* compiled from: AccessibilityViewCommand.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        Bundle f1176a;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(Bundle bundle) {
            this.f1176a = bundle;
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* loaded from: classes.dex */
    public static final class b extends a {
        public boolean a() {
            return this.f1176a.getBoolean(androidx.core.view.o0.d.P);
        }

        public int b() {
            return this.f1176a.getInt(androidx.core.view.o0.d.N);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* loaded from: classes.dex */
    public static final class c extends a {
        public String a() {
            return this.f1176a.getString(androidx.core.view.o0.d.O);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* loaded from: classes.dex */
    public static final class d extends a {
        public int a() {
            return this.f1176a.getInt(androidx.core.view.o0.d.W);
        }

        public int b() {
            return this.f1176a.getInt(androidx.core.view.o0.d.X);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* loaded from: classes.dex */
    public static final class e extends a {
        public int a() {
            return this.f1176a.getInt(androidx.core.view.o0.d.U);
        }

        public int b() {
            return this.f1176a.getInt(androidx.core.view.o0.d.T);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* loaded from: classes.dex */
    public static final class f extends a {
        public float a() {
            return this.f1176a.getFloat(androidx.core.view.o0.d.V);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* renamed from: androidx.core.view.o0.g$g  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0033g extends a {
        public int a() {
            return this.f1176a.getInt(androidx.core.view.o0.d.R);
        }

        public int b() {
            return this.f1176a.getInt(androidx.core.view.o0.d.Q);
        }
    }

    /* compiled from: AccessibilityViewCommand.java */
    /* loaded from: classes.dex */
    public static final class h extends a {
        public CharSequence a() {
            return this.f1176a.getCharSequence(androidx.core.view.o0.d.S);
        }
    }

    boolean perform(@NonNull View view, @Nullable a aVar);
}
