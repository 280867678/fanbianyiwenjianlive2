package com.huxq17.floatball.libarary.floatball;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import c.d.a.a.c;
import c.d.a.a.d;

/* loaded from: classes2.dex */
public class StatusBarView extends View {
    private Context o0;
    private c p0;
    private WindowManager.LayoutParams q0;
    private boolean r0;
    private View.OnLayoutChangeListener s0 = new a();

    /* loaded from: classes2.dex */
    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            StatusBarView.this.p0.i();
        }
    }

    public StatusBarView(Context context, c cVar) {
        super(context);
        this.o0 = context;
        this.p0 = cVar;
        this.q0 = d.b(context);
    }

    public void b(WindowManager windowManager) {
        if (this.r0) {
            this.r0 = false;
            removeOnLayoutChangeListener(this.s0);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
        }
    }

    public int getStatusBarHeight() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr);
        getLocationOnScreen(iArr2);
        return iArr2[1] - iArr[1];
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void a(WindowManager windowManager) {
        if (!this.r0) {
            addOnLayoutChangeListener(this.s0);
            windowManager.addView(this, this.q0);
            this.r0 = true;
        }
    }
}
