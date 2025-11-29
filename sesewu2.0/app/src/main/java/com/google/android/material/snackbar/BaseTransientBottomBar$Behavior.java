package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.Objects;
import tencent.p621t8.BaseTransientBottomBar;
import tencent.p621t8.SnackbarManager;

/* loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: h */
    public final BaseTransientBottomBar f2365h = new BaseTransientBottomBar(this);

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    /* renamed from: B */
    public boolean mo11732B(View view) {
        Objects.requireNonNull(this.f2365h);
        return view instanceof BaseTransientBottomBar$SnackbarBaseLayout;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: j */
    public boolean mo1837j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        Objects.requireNonNull(this.f2365h);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (SnackbarManager.f20574c == null) {
                    SnackbarManager.f20574c = new SnackbarManager();
                }
                synchronized (SnackbarManager.f20574c.f20575a) {
                }
            }
        } else if (coordinatorLayout.m12345u(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (SnackbarManager.f20574c == null) {
                SnackbarManager.f20574c = new SnackbarManager();
            }
            synchronized (SnackbarManager.f20574c.f20575a) {
            }
        }
        return super.mo1837j(coordinatorLayout, view, motionEvent);
    }
}
