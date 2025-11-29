package cd;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: cd.̖̙̗̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22614 extends TouchDelegate {

    /* renamed from: ̖̙̖̖̖̖̙  reason: not valid java name and contains not printable characters */
    private final View f68485;

    /* renamed from: ̖̙̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    private final int f68487;

    /* renamed from: ̙̙̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private boolean f68489;

    /* renamed from: ̖̙̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    private final Rect f68486 = new Rect();

    /* renamed from: ̙̖̖̙̙̖̙  reason: not valid java name and contains not printable characters */
    private final Rect f68488 = new Rect();

    /* renamed from: ̖̖̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    private final Rect f68484 = new Rect();

    public C22614(Rect rect, Rect rect2, View view) {
        super(rect, view);
        this.f68487 = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        m69295(rect, rect2);
        this.f68485 = view;
    }

    /* renamed from: ̗ */
    public void m69295(Rect rect, Rect rect2) {
        this.f68486.set(rect);
        this.f68488.set(rect);
        Rect rect3 = this.f68488;
        int i = this.f68487;
        rect3.inset(-i, -i);
        this.f68484.set(rect2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        boolean z2 = true;
        switch (motionEvent.getAction()) {
            case 0:
                if (this.f68486.contains(x, y)) {
                    this.f68489 = true;
                    z = true;
                    break;
                }
                z = false;
                break;
            case 1:
            case 2:
                z = this.f68489;
                if (z && !this.f68488.contains(x, y)) {
                    z2 = false;
                    break;
                }
                break;
            case 3:
                z = this.f68489;
                this.f68489 = false;
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            return false;
        }
        if (!z2 || this.f68484.contains(x, y)) {
            motionEvent.setLocation(x - this.f68484.left, y - this.f68484.top);
        } else {
            motionEvent.setLocation(this.f68485.getWidth() / 2, this.f68485.getHeight() / 2);
        }
        return this.f68485.dispatchTouchEvent(motionEvent);
    }
}
