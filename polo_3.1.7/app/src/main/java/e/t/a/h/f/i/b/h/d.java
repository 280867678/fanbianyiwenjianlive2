package e.t.a.h.f.i.b.h;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import e.b.a.b.n;

/* compiled from: IMGStickerMoveHelper.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: d  reason: collision with root package name */
    public static final Matrix f13129d = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    public View f13130a;

    /* renamed from: b  reason: collision with root package name */
    public float f13131b;

    /* renamed from: c  reason: collision with root package name */
    public float f13132c;

    public d(View view) {
        this.f13130a = view;
    }

    public boolean a(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f13131b = motionEvent.getX();
            this.f13132c = motionEvent.getY();
            f13129d.reset();
            f13129d.setRotate(view.getRotation());
            return true;
        } else if (actionMasked != 2) {
            return false;
        } else {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            float[] fArr = {motionEvent.getX() - this.f13131b, motionEvent.getY() - this.f13132c};
            f13129d.mapPoints(fArr);
            if (view.getLeft() + this.f13130a.getTranslationX() + fArr[0] >= 0.0f && view.getLeft() + this.f13130a.getTranslationX() + fArr[0] + (view.getRight() - view.getLeft()) <= viewGroup.getWidth()) {
                view.setTranslationX(this.f13130a.getTranslationX() + fArr[0]);
            } else if (view.getLeft() + this.f13130a.getTranslationX() + fArr[0] < 0.0f) {
                if (fArr[0] >= 0.0f) {
                    view.setTranslationX(this.f13130a.getTranslationX() + fArr[0]);
                }
            } else if (view.getLeft() + this.f13130a.getTranslationX() + fArr[0] + (view.getRight() - view.getLeft()) > viewGroup.getWidth() && fArr[0] <= 0.0f) {
                view.setTranslationX(this.f13130a.getTranslationX() + fArr[0]);
            }
            if (view.getTop() + this.f13130a.getTranslationY() + fArr[1] >= (n.b() / 10) + 0 && ((view.getTop() + (this.f13130a.getTranslationY() + fArr[1])) + view.getBottom()) - view.getTop() <= viewGroup.getHeight() - (n.b() / 10)) {
                view.setTranslationY(this.f13130a.getTranslationY() + fArr[1]);
            } else if (view.getTop() + this.f13130a.getTranslationY() + fArr[1] < 0.0f) {
                if (fArr[1] >= (n.b() / 10) + 0) {
                    view.setTranslationY(this.f13130a.getTranslationY() + fArr[1]);
                }
            } else if (((view.getTop() + (this.f13130a.getTranslationY() + fArr[1])) + view.getBottom()) - view.getTop() > viewGroup.getHeight() - (n.b() / 10) && fArr[1] <= 0.0f) {
                view.setTranslationY(this.f13130a.getTranslationY() + fArr[1]);
            }
            return true;
        }
    }
}
