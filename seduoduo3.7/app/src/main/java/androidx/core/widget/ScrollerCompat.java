package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

@Deprecated
/* loaded from: classes.dex */
public final class ScrollerCompat {

    /* renamed from: a */
    public OverScroller f3838a;

    public ScrollerCompat(Context context, Interpolator interpolator) {
        this.f3838a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }

    @Deprecated
    /* renamed from: a */
    public static ScrollerCompat m39201a(Context context, Interpolator interpolator) {
        return new ScrollerCompat(context, interpolator);
    }

    @Deprecated
    /* renamed from: b */
    public boolean m39200b() {
        return this.f3838a.computeScrollOffset();
    }

    @Deprecated
    /* renamed from: c */
    public int m39199c() {
        return this.f3838a.getCurrX();
    }

    @Deprecated
    /* renamed from: d */
    public int m39198d() {
        return this.f3838a.getCurrY();
    }

    @Deprecated
    /* renamed from: e */
    public int m39197e() {
        return this.f3838a.getFinalX();
    }

    @Deprecated
    /* renamed from: f */
    public int m39196f() {
        return this.f3838a.getFinalY();
    }

    @Deprecated
    /* renamed from: g */
    public boolean m39195g() {
        return this.f3838a.isFinished();
    }

    @Deprecated
    /* renamed from: a */
    public void m39202a(int i, int i2, int i3, int i4, int i5) {
        this.f3838a.startScroll(i, i2, i3, i4, i5);
    }

    @Deprecated
    /* renamed from: a */
    public void m39203a() {
        this.f3838a.abortAnimation();
    }
}
