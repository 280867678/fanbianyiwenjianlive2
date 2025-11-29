package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.C0490c;
import p006b.p007a.C0854j;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.f */
/* loaded from: classes.dex */
public class C0227f {

    /* renamed from: a */
    private final CompoundButton f1137a;

    /* renamed from: b */
    private ColorStateList f1138b = null;

    /* renamed from: c */
    private PorterDuff.Mode f1139c = null;

    /* renamed from: d */
    private boolean f1140d = false;

    /* renamed from: e */
    private boolean f1141e = false;

    /* renamed from: f */
    private boolean f1142f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0227f(CompoundButton compoundButton) {
        this.f1137a = compoundButton;
    }

    /* renamed from: a */
    void mo1682a() {
        Drawable m2675a = C0490c.m2675a(this.f1137a);
        if (m2675a != null) {
            if (!this.f1140d && !this.f1141e) {
                return;
            }
            Drawable mutate = C0474a.m2578r(m2675a).mutate();
            if (this.f1140d) {
                C0474a.m2575o(mutate, this.f1138b);
            }
            if (this.f1141e) {
                C0474a.m2576p(mutate, this.f1139c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f1137a.getDrawableState());
            }
            this.f1137a.setButtonDrawable(mutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo1683b(int i) {
        Drawable m2675a;
        return (Build.VERSION.SDK_INT >= 17 || (m2675a = C0490c.m2675a(this.f1137a)) == null) ? i : i + m2675a.getIntrinsicWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList mo1684c() {
        return this.f1138b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode mo1685d() {
        return this.f1139c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d A[Catch: all -> 0x0084, TRY_ENTER, TryCatch #1 {all -> 0x0084, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003d, B:13:0x0045, B:15:0x004b, B:16:0x0058, B:18:0x0060, B:19:0x0069, B:21:0x0071), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060 A[Catch: all -> 0x0084, TryCatch #1 {all -> 0x0084, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003d, B:13:0x0045, B:15:0x004b, B:16:0x0058, B:18:0x0060, B:19:0x0069, B:21:0x0071), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #1 {all -> 0x0084, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003d, B:13:0x0045, B:15:0x004b, B:16:0x0058, B:18:0x0060, B:19:0x0069, B:21:0x0071), top: B:2:0x001d }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1686e(AttributeSet attributeSet, int i) {
        boolean z;
        int i2;
        int i3;
        int mo1713n;
        int mo1713n2;
        Context context = this.f1137a.getContext();
        int[] iArr = C0854j.f4503T0;
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, iArr, i, 0);
        CompoundButton compoundButton = this.f1137a;
        C1132w.m6315l0(compoundButton, compoundButton.getContext(), iArr, attributeSet, m1193v.mo1717r(), i, 0);
        try {
            int i4 = C0854j.f4513V0;
            if (m1193v.mo1718s(i4) && (mo1713n2 = m1193v.mo1713n(i4, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1137a;
                    compoundButton2.setButtonDrawable(C0855a.m4860d(compoundButton2.getContext(), mo1713n2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                }
                if (!z) {
                    int i5 = C0854j.f4508U0;
                    if (m1193v.mo1718s(i5) && (mo1713n = m1193v.mo1713n(i5, 0)) != 0) {
                        CompoundButton compoundButton3 = this.f1137a;
                        compoundButton3.setButtonDrawable(C0855a.m4860d(compoundButton3.getContext(), mo1713n));
                    }
                }
                i2 = C0854j.f4518W0;
                if (m1193v.mo1718s(i2)) {
                    C0490c.m2677c(this.f1137a, m1193v.mo1702c(i2));
                }
                i3 = C0854j.f4523X0;
                if (m1193v.mo1718s(i3)) {
                    C0490c.m2678d(this.f1137a, C0257r.m1404e(m1193v.mo1710k(i3, -1), null));
                }
            }
            z = false;
            if (!z) {
            }
            i2 = C0854j.f4518W0;
            if (m1193v.mo1718s(i2)) {
            }
            i3 = C0854j.f4523X0;
            if (m1193v.mo1718s(i3)) {
            }
        } finally {
            m1193v.mo1719w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo1687f() {
        if (this.f1142f) {
            this.f1142f = false;
            return;
        }
        this.f1142f = true;
        mo1682a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo1688g(ColorStateList colorStateList) {
        this.f1138b = colorStateList;
        this.f1140d = true;
        mo1682a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo1689h(PorterDuff.Mode mode) {
        this.f1139c = mode;
        this.f1141e = true;
        mo1682a();
    }
}
