package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.C0501c;
import p006b.p007a.C0880j;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.C1158w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.f */
/* loaded from: classes.dex */
public class C0238f {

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
    public C0238f(CompoundButton compoundButton) {
        this.f1137a = compoundButton;
    }

    /* renamed from: a */
    void m26780a() {
        Drawable m25490a = C0501c.m25490a(this.f1137a);
        if (m25490a != null) {
            if (!this.f1140d && !this.f1141e) {
                return;
            }
            Drawable mutate = C0485a.m25572r(m25490a).mutate();
            if (this.f1140d) {
                C0485a.m25575o(mutate, this.f1138b);
            }
            if (this.f1141e) {
                C0485a.m25574p(mutate, this.f1139c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f1137a.getDrawableState());
            }
            this.f1137a.setButtonDrawable(mutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m26779b(int i) {
        Drawable m25490a;
        return (Build.VERSION.SDK_INT >= 17 || (m25490a = C0501c.m25490a(this.f1137a)) == null) ? i : i + m25490a.getIntrinsicWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m26778c() {
        return this.f1138b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m26777d() {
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
    public void m26776e(AttributeSet attributeSet, int i) {
        boolean z;
        int i2;
        int i3;
        int m26743n;
        int m26743n2;
        Context context = this.f1137a.getContext();
        int[] iArr = C0880j.f4494T0;
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, iArr, i, 0);
        CompoundButton compoundButton = this.f1137a;
        C1158w.m22578l0(compoundButton, compoundButton.getContext(), iArr, attributeSet, m26735v.m26739r(), i, 0);
        try {
            int i4 = C0880j.f4504V0;
            if (m26735v.m26738s(i4) && (m26743n2 = m26735v.m26743n(i4, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1137a;
                    compoundButton2.setButtonDrawable(C0881a.m23785d(compoundButton2.getContext(), m26743n2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                }
                if (!z) {
                    int i5 = C0880j.f4499U0;
                    if (m26735v.m26738s(i5) && (m26743n = m26735v.m26743n(i5, 0)) != 0) {
                        CompoundButton compoundButton3 = this.f1137a;
                        compoundButton3.setButtonDrawable(C0881a.m23785d(compoundButton3.getContext(), m26743n));
                    }
                }
                i2 = C0880j.f4509W0;
                if (m26735v.m26738s(i2)) {
                    C0501c.m25488c(this.f1137a, m26735v.m26754c(i2));
                }
                i3 = C0880j.f4514X0;
                if (m26735v.m26738s(i3)) {
                    C0501c.m25487d(this.f1137a, C0268r.m26576e(m26735v.m26746k(i3, -1), null));
                }
            }
            z = false;
            if (!z) {
            }
            i2 = C0880j.f4509W0;
            if (m26735v.m26738s(i2)) {
            }
            i3 = C0880j.f4514X0;
            if (m26735v.m26738s(i3)) {
            }
        } finally {
            m26735v.m26734w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m26775f() {
        if (this.f1142f) {
            this.f1142f = false;
            return;
        }
        this.f1142f = true;
        m26780a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m26774g(ColorStateList colorStateList) {
        this.f1138b = colorStateList;
        this.f1140d = true;
        m26780a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m26773h(PorterDuff.Mode mode) {
        this.f1139c = mode;
        this.f1141e = true;
        m26780a();
    }
}
