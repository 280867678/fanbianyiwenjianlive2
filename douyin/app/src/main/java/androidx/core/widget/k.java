package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* compiled from: ScrollerCompat.java */
@Deprecated
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    OverScroller f1230a;

    k(Context context, Interpolator interpolator) {
        this.f1230a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    @Deprecated
    public static k a(Context context) {
        return a(context, null);
    }

    @Deprecated
    public boolean b() {
        return this.f1230a.computeScrollOffset();
    }

    @Deprecated
    public float c() {
        return this.f1230a.getCurrVelocity();
    }

    @Deprecated
    public int d() {
        return this.f1230a.getCurrX();
    }

    @Deprecated
    public int e() {
        return this.f1230a.getCurrY();
    }

    @Deprecated
    public int f() {
        return this.f1230a.getFinalX();
    }

    @Deprecated
    public int g() {
        return this.f1230a.getFinalY();
    }

    @Deprecated
    public boolean h() {
        return this.f1230a.isFinished();
    }

    @Deprecated
    public boolean i() {
        return this.f1230a.isOverScrolled();
    }

    @Deprecated
    public static k a(Context context, Interpolator interpolator) {
        return new k(context, interpolator);
    }

    @Deprecated
    public void b(int i, int i2, int i3) {
        this.f1230a.notifyVerticalEdgeReached(i, i2, i3);
    }

    @Deprecated
    public void a(int i, int i2, int i3, int i4) {
        this.f1230a.startScroll(i, i2, i3, i4);
    }

    @Deprecated
    public void a(int i, int i2, int i3, int i4, int i5) {
        this.f1230a.startScroll(i, i2, i3, i4, i5);
    }

    @Deprecated
    public void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f1230a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Deprecated
    public void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f1230a.fling(i, i2, i3, i4, i5, i6, i7, i8, i9, i10);
    }

    @Deprecated
    public boolean a(int i, int i2, int i3, int i4, int i5, int i6) {
        return this.f1230a.springBack(i, i2, i3, i4, i5, i6);
    }

    @Deprecated
    public void a() {
        this.f1230a.abortAnimation();
    }

    @Deprecated
    public void a(int i, int i2, int i3) {
        this.f1230a.notifyHorizontalEdgeReached(i, i2, i3);
    }
}
