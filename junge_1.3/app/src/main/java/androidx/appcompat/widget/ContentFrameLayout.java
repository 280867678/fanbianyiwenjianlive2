package androidx.appcompat.widget;

import a.b.c.m;
import a.b.c.p;
import a.b.h.i.g;
import a.b.i.c0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public TypedValue f1623b;

    /* renamed from: c  reason: collision with root package name */
    public TypedValue f1624c;

    /* renamed from: d  reason: collision with root package name */
    public TypedValue f1625d;

    /* renamed from: e  reason: collision with root package name */
    public TypedValue f1626e;

    /* renamed from: f  reason: collision with root package name */
    public TypedValue f1627f;

    /* renamed from: g  reason: collision with root package name */
    public TypedValue f1628g;
    public final Rect h = new Rect();
    public a i;

    /* loaded from: classes.dex */
    public interface a {
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1627f == null) {
            this.f1627f = new TypedValue();
        }
        return this.f1627f;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1628g == null) {
            this.f1628g = new TypedValue();
        }
        return this.f1628g;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1625d == null) {
            this.f1625d = new TypedValue();
        }
        return this.f1625d;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1626e == null) {
            this.f1626e = new TypedValue();
        }
        return this.f1626e;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1623b == null) {
            this.f1623b = new TypedValue();
        }
        return this.f1623b;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1624c == null) {
            this.f1624c = new TypedValue();
        }
        return this.f1624c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.i;
        if (aVar != null) {
            ((p) aVar).getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.i;
        if (aVar != null) {
            m mVar = ((p) aVar).f73a;
            c0 c0Var = mVar.l;
            if (c0Var != null) {
                c0Var.l();
            }
            if (mVar.q != null) {
                mVar.f46f.getDecorView().removeCallbacks(mVar.r);
                if (mVar.q.isShowing()) {
                    try {
                        mVar.q.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                mVar.q = null;
            }
            mVar.J();
            g gVar = mVar.P(0).h;
            if (gVar != null) {
                gVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.i = aVar;
    }
}
