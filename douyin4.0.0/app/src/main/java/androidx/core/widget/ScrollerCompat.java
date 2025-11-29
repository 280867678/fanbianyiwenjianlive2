package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

@Deprecated
/* renamed from: androidx.core.widget.k */
/* loaded from: classes.dex */
public final class ScrollerCompat {

    /* renamed from: a */
    OverScroller f5723a;

    @Deprecated
    /* renamed from: a */
    public static ScrollerCompat m38155a(Context context) {
        return m38154a(context, null);
    }

    @Deprecated
    /* renamed from: a */
    public static ScrollerCompat m38154a(Context context, Interpolator interpolator) {
        return new ScrollerCompat(context, interpolator);
    }

    ScrollerCompat(Context context, Interpolator interpolator) {
        this.f5723a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38162a() {
        return this.f5723a.isFinished();
    }

    @Deprecated
    /* renamed from: b */
    public int m38153b() {
        return this.f5723a.getCurrX();
    }

    @Deprecated
    /* renamed from: c */
    public int m38151c() {
        return this.f5723a.getCurrY();
    }

    @Deprecated
    /* renamed from: d */
    public int m38150d() {
        return this.f5723a.getFinalX();
    }

    @Deprecated
    /* renamed from: e */
    public int m38149e() {
        return this.f5723a.getFinalY();
    }

    @Deprecated
    /* renamed from: f */
    public float m38148f() {
        return this.f5723a.getCurrVelocity();
    }

    @Deprecated
    /* renamed from: g */
    public boolean m38147g() {
        return this.f5723a.computeScrollOffset();
    }

    @Deprecated
    /* renamed from: a */
    public void m38160a(int i, int i2, int i3, int i4) {
        this.f5723a.startScroll(i, i2, i3, i4);
    }

    @Deprecated
    /* renamed from: a */
    public void m38159a(int i, int i2, int i3, int i4, int i5) {
        this.f5723a.startScroll(i, i2, i3, i4, i5);
    }

    @Deprecated
    /* renamed from: a */
    public void m38157a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f5723a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Deprecated
    /* renamed from: a */
    public void m38156a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f5723a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38158a(int i, int i2, int i3, int i4, int i5, int i6) {
        return this.f5723a.springBack(i, i2, i3, i4, i5, i6);
    }

    @Deprecated
    /* renamed from: h */
    public void m38146h() {
        this.f5723a.abortAnimation();
    }

    @Deprecated
    /* renamed from: a */
    public void m38161a(int i, int i2, int i3) {
        this.f5723a.notifyHorizontalEdgeReached(i, i2, i3);
    }

    @Deprecated
    /* renamed from: b */
    public void m38152b(int i, int i2, int i3) {
        this.f5723a.notifyVerticalEdgeReached(i, i2, i3);
    }

    @Deprecated
    /* renamed from: i */
    public boolean m38145i() {
        return this.f5723a.isOverScrolled();
    }
}
