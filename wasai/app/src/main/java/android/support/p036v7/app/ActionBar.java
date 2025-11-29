package android.support.p036v7.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.ActionMode;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v7.app.a */
/* loaded from: classes.dex */
public abstract class ActionBar {

    /* compiled from: ActionBar.java */
    /* renamed from: android.support.v7.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0538b {
        /* renamed from: a */
        void m23358a(boolean z);
    }

    /* compiled from: ActionBar.java */
    @Deprecated
    /* renamed from: android.support.v7.app.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0539c {
        /* renamed from: a */
        public abstract Drawable m23357a();

        /* renamed from: b */
        public abstract CharSequence m23356b();

        /* renamed from: c */
        public abstract View m23355c();

        /* renamed from: d */
        public abstract void m23354d();

        /* renamed from: e */
        public abstract CharSequence m23353e();
    }

    /* renamed from: a */
    public abstract int mo23222a();

    /* renamed from: a */
    public ActionMode mo23216a(ActionMode.AbstractC0592a aVar) {
        return null;
    }

    /* renamed from: a */
    public void mo23220a(int i) {
    }

    /* renamed from: a */
    public void mo23217a(Configuration configuration) {
    }

    /* renamed from: a */
    public void mo23214a(CharSequence charSequence) {
    }

    /* renamed from: a */
    public abstract void mo23213a(boolean z);

    /* renamed from: a */
    public boolean mo23218a(int i, KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: a */
    public boolean mo23238a(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: b */
    public Context mo23211b() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo23209b(boolean z);

    /* renamed from: c */
    public void mo23208c(boolean z) {
    }

    /* renamed from: c */
    public boolean mo23237c() {
        return false;
    }

    /* renamed from: d */
    public boolean mo23236d() {
        return false;
    }

    /* renamed from: e */
    public void mo23206e(boolean z) {
    }

    /* renamed from: e */
    public boolean mo23235e() {
        return false;
    }

    /* renamed from: f */
    public void mo23204f(boolean z) {
    }

    /* renamed from: f */
    public boolean mo23205f() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo23234g() {
    }

    /* renamed from: g */
    public void mo23203g(boolean z) {
    }

    /* renamed from: d */
    public void mo23207d(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    /* renamed from: a */
    public void mo23221a(float f) {
        if (f != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    /* compiled from: ActionBar.java */
    /* renamed from: android.support.v7.app.a$a */
    /* loaded from: classes.dex */
    public static class C0537a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f2769a;

        public C0537a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2769a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0512a.C0522j.ActionBarLayout);
            this.f2769a = obtainStyledAttributes.getInt(C0512a.C0522j.ActionBarLayout_android_layout_gravity, 0);
            obtainStyledAttributes.recycle();
        }

        public C0537a(int i, int i2) {
            super(i, i2);
            this.f2769a = 0;
            this.f2769a = 8388627;
        }

        public C0537a(C0537a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f2769a = 0;
            this.f2769a = aVar.f2769a;
        }

        public C0537a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2769a = 0;
        }
    }
}
