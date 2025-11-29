package tencent.p218g8;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: tencent.g8.a */
/* loaded from: classes.dex */
public class InsetDialogOnTouchListener implements View.OnTouchListener {

    /* renamed from: a */
    public final Dialog f9864a;

    /* renamed from: b */
    public final int f9865b;

    /* renamed from: c */
    public final int f9866c;

    /* renamed from: d */
    public final int f9867d;

    public InsetDialogOnTouchListener(Dialog dialog, Rect rect) {
        this.f9864a = dialog;
        this.f9865b = rect.left;
        this.f9866c = rect.top;
        this.f9867d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = findViewById.getLeft() + this.f9865b;
        int width = findViewById.getWidth() + left;
        int top = findViewById.getTop() + this.f9866c;
        if (new RectF(left, top, width, findViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i = this.f9867d;
            obtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f9864a.onTouchEvent(obtain);
    }
}
