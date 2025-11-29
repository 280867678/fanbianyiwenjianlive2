package com;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import arm.if;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۖۢۖۢۖۢۢۖۢۢۖۖۖۢۢۢۖۢۢۖۢۢۖۖۢۢۖۢۢۖ */
/* renamed from: com.ig */
/* loaded from: classes6.dex */
public final class C7687ig {

    /* renamed from: d */
    public static Integer f25613d;

    /* renamed from: a */
    public final View f25614a;

    /* renamed from: b */
    public final List<if> f25615b = new ArrayList();

    /* renamed from: c */
    public ViewTreeObserver$OnPreDrawListenerC7686if f25616c;

    public C7687ig(View view) {
        this.f25614a = view;
    }

    /* renamed from: a */
    public final int m44082a(int i, int i2, int i3) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        if (this.f25614a.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        Log.isLoggable("ViewTarget", 4);
        Context context = this.f25614a.getContext();
        if (f25613d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            C11458rl.m33503a(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f25613d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f25613d.intValue();
    }

    /* renamed from: a */
    public void m44084a() {
        ViewTreeObserver viewTreeObserver = this.f25614a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f25616c);
        }
        this.f25616c = null;
        this.f25615b.clear();
    }

    /* renamed from: a */
    public final boolean m44083a(int i, int i2) {
        if (i > 0 || i == Integer.MIN_VALUE) {
            if (i2 > 0 || i2 == Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final int m44081b() {
        int paddingBottom = this.f25614a.getPaddingBottom() + this.f25614a.getPaddingTop();
        ViewGroup.LayoutParams layoutParams = this.f25614a.getLayoutParams();
        return m44082a(this.f25614a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
    }

    /* renamed from: c */
    public final int m44080c() {
        int paddingRight = this.f25614a.getPaddingRight() + this.f25614a.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = this.f25614a.getLayoutParams();
        return m44082a(this.f25614a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
    }
}
