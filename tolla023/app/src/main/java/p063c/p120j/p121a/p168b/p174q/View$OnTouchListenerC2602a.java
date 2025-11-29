package p063c.p120j.p121a.p168b.p174q;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: c.j.a.b.q.a */
/* loaded from: classes.dex */
public class View$OnTouchListenerC2602a implements View.OnTouchListener {

    /* renamed from: a */
    private final Dialog f11815a;

    /* renamed from: b */
    private final int f11816b;

    /* renamed from: c */
    private final int f11817c;

    /* renamed from: d */
    private final int f11818d;

    public View$OnTouchListenerC2602a(Dialog dialog, Rect rect) {
        this.f11815a = dialog;
        this.f11816b = rect.left;
        this.f11817c = rect.top;
        this.f11818d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = this.f11816b + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        int top = this.f11817c + findViewById.getTop();
        if (new RectF(left, top, width, findViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i = this.f11818d;
            obtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f11815a.onTouchEvent(obtain);
    }
}
