package com.hjq.xtoast;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.hjq.xtoast.XToast;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes7.dex */
public final class ViewTouchWrapper implements View.OnTouchListener {
    private final XToast.OnTouchListener mListener;
    private final XToast<?> mToast;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewTouchWrapper(XToast<?> xToast, XToast.OnTouchListener onTouchListener) {
        this.mToast = xToast;
        this.mListener = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.mListener.onTouch(this.mToast, view, motionEvent);
    }
}
