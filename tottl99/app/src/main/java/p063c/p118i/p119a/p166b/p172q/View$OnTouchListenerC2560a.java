package p063c.p118i.p119a.p166b.p172q;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: c.i.a.b.q.a */
/* loaded from: classes.dex */
public class View$OnTouchListenerC2560a implements View.OnTouchListener {

    /* renamed from: a */
    private final Dialog f11781a;

    /* renamed from: b */
    private final int f11782b;

    /* renamed from: c */
    private final int f11783c;

    /* renamed from: d */
    private final int f11784d;

    public View$OnTouchListenerC2560a(Dialog dialog, Rect rect) {
        this.f11781a = dialog;
        this.f11782b = rect.left;
        this.f11783c = rect.top;
        this.f11784d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = this.f11782b + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        int top = this.f11783c + findViewById.getTop();
        if (new RectF(left, top, width, findViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i = this.f11784d;
            obtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f11781a.onTouchEvent(obtain);
    }
}
