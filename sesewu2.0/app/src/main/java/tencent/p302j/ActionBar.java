package tencent.p302j;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import tencent.p271i.C2348b;
import tencent.p426n.ActionMode;

/* renamed from: tencent.j.a */
/* loaded from: classes.dex */
public abstract class ActionBar {

    /* compiled from: ActionBar.java */
    /* renamed from: tencent.j.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2497b {
        /* renamed from: a */
        void m8065a(boolean z);
    }

    /* compiled from: ActionBar.java */
    @Deprecated
    /* renamed from: tencent.j.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2498c {
        /* renamed from: a */
        public abstract CharSequence m8064a();

        /* renamed from: b */
        public abstract View m8063b();

        /* renamed from: c */
        public abstract Drawable m8062c();

        /* renamed from: d */
        public abstract CharSequence m8061d();

        /* renamed from: e */
        public abstract void m8060e();
    }

    /* renamed from: a */
    public boolean mo7982a() {
        return false;
    }

    /* renamed from: b */
    public abstract boolean mo7974b();

    /* renamed from: c */
    public abstract void mo7973c(boolean z);

    /* renamed from: d */
    public abstract int mo7972d();

    /* renamed from: e */
    public abstract Context mo7971e();

    /* renamed from: f */
    public abstract void mo7970f();

    /* renamed from: g */
    public boolean mo7981g() {
        return false;
    }

    /* renamed from: h */
    public abstract void mo7969h(Configuration configuration);

    /* renamed from: i */
    public void mo7980i() {
    }

    /* renamed from: j */
    public abstract boolean mo7968j(int i, KeyEvent keyEvent);

    /* renamed from: k */
    public boolean mo7979k(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: l */
    public boolean mo7978l() {
        return false;
    }

    /* renamed from: m */
    public abstract void mo7967m(boolean z);

    /* renamed from: n */
    public abstract void mo7966n(boolean z);

    /* renamed from: o */
    public abstract void mo7965o(boolean z);

    /* renamed from: p */
    public abstract void mo7964p(CharSequence charSequence);

    /* renamed from: q */
    public abstract void mo7963q();

    /* renamed from: r */
    public ActionMode mo7962r(ActionMode.AbstractC3324a aVar) {
        return null;
    }

    /* compiled from: ActionBar.java */
    /* renamed from: tencent.j.a$a */
    /* loaded from: classes.dex */
    public static class C2496a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f11002a;

        public C2496a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f11002a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2348b.f10441b);
            this.f11002a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C2496a(int i, int i2) {
            super(i, i2);
            this.f11002a = 0;
            this.f11002a = 8388627;
        }

        public C2496a(C2496a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f11002a = 0;
            this.f11002a = aVar.f11002a;
        }

        public C2496a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f11002a = 0;
        }
    }
}
