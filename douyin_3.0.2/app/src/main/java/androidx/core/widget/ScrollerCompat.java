package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

@Deprecated
/* renamed from: androidx.core.widget.k */
/* loaded from: classes.dex */
public final class ScrollerCompat {

    /* renamed from: a */
    OverScroller f4318a;

    @Deprecated
    /* renamed from: a */
    public static ScrollerCompat m34451a(Context context) {
        return m34450a(context, null);
    }

    @Deprecated
    /* renamed from: a */
    public static ScrollerCompat m34450a(Context context, Interpolator interpolator) {
        return new ScrollerCompat(context, interpolator);
    }

    ScrollerCompat(Context context, Interpolator interpolator) {
        this.f4318a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34458a() {
        return this.f4318a.isFinished();
    }

    @Deprecated
    /* renamed from: b */
    public int m34449b() {
        return this.f4318a.getCurrX();
    }

    @Deprecated
    /* renamed from: c */
    public int m34447c() {
        return this.f4318a.getCurrY();
    }

    @Deprecated
    /* renamed from: d */
    public int m34446d() {
        return this.f4318a.getFinalX();
    }

    @Deprecated
    /* renamed from: e */
    public int m34445e() {
        return this.f4318a.getFinalY();
    }

    @Deprecated
    /* renamed from: f */
    public float m34444f() {
        return this.f4318a.getCurrVelocity();
    }

    @Deprecated
    /* renamed from: g */
    public boolean m34443g() {
        return this.f4318a.computeScrollOffset();
    }

    @Deprecated
    /* renamed from: a */
    public void m34456a(int i, int i2, int i3, int i4) {
        this.f4318a.startScroll(i, i2, i3, i4);
    }

    @Deprecated
    /* renamed from: a */
    public void m34455a(int i, int i2, int i3, int i4, int i5) {
        this.f4318a.startScroll(i, i2, i3, i4, i5);
    }

    @Deprecated
    /* renamed from: a */
    public void m34453a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f4318a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Deprecated
    /* renamed from: a */
    public void m34452a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f4318a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34454a(int i, int i2, int i3, int i4, int i5, int i6) {
        return this.f4318a.springBack(i, i2, i3, i4, i5, i6);
    }

    @Deprecated
    /* renamed from: h */
    public void m34442h() {
        this.f4318a.abortAnimation();
    }

    @Deprecated
    /* renamed from: a */
    public void m34457a(int i, int i2, int i3) {
        this.f4318a.notifyHorizontalEdgeReached(i, i2, i3);
    }

    @Deprecated
    /* renamed from: b */
    public void m34448b(int i, int i2, int i3) {
        this.f4318a.notifyVerticalEdgeReached(i, i2, i3);
    }

    @Deprecated
    /* renamed from: i */
    public boolean m34441i() {
        return this.f4318a.isOverScrolled();
    }
}
