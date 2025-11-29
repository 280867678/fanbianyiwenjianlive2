package cd;

import android.graphics.Point;
import android.support.p019v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: cd.̗̙̙̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22995 {
    private final View mView;

    /* renamed from: ̖̖̗̗̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69710;

    /* renamed from: ̖̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    private final AbstractC23000 f69712;

    /* renamed from: ̙̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    private int f69714;

    /* renamed from: ̙̙̗̙̙̖  reason: not valid java name and contains not printable characters */
    private int f69715;

    /* renamed from: ̖̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    private final View.OnLongClickListener f69713 = new View$OnLongClickListenerC22994(this);

    /* renamed from: ̖̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    private final View.OnTouchListener f69711 = new View$OnTouchListenerC23001(this);

    public C22995(View view, AbstractC23000 r3) {
        this.mView = view;
        this.f69712 = r3;
    }

    /* renamed from: ̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    public void m73449() {
        this.mView.setOnLongClickListener(this.f69713);
        this.mView.setOnTouchListener(this.f69711);
    }

    public void detach() {
        this.mView.setOnLongClickListener(null);
        this.mView.setOnTouchListener(null);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        switch (motionEvent.getAction()) {
            case 0:
                this.f69714 = x;
                this.f69715 = y;
                break;
            case 1:
            case 3:
                this.f69710 = false;
                break;
            case 2:
                if (MotionEventCompat.isFromSource(motionEvent, 8194) && (motionEvent.getButtonState() & 1) != 0 && !this.f69710 && !(this.f69714 == x && this.f69715 == y)) {
                    this.f69714 = x;
                    this.f69715 = y;
                    this.f69710 = this.f69712.m68713(view, this);
                    return this.f69710;
                }
                break;
        }
        return false;
    }

    public boolean onLongClick(View view) {
        return this.f69712.m68713(view, this);
    }

    /* renamed from: ̗ */
    public void m68717(Point point) {
        point.set(this.f69714, this.f69715);
    }
}
