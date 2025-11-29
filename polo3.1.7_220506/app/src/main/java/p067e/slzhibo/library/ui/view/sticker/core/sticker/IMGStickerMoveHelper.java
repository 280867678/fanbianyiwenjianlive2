package p067e.slzhibo.library.ui.view.sticker.core.sticker;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import p067e.blankj.utilcode.util.ScreenUtils;

/* renamed from: e.t.a.h.f.i.b.h.d */
/* loaded from: classes2.dex */
public class IMGStickerMoveHelper {

    /* renamed from: d */
    public static final Matrix f19052d = new Matrix();

    /* renamed from: a */
    public View f19053a;

    /* renamed from: b */
    public float f19054b;

    /* renamed from: c */
    public float f19055c;

    public IMGStickerMoveHelper(View view) {
        this.f19053a = view;
    }

    /* renamed from: a */
    public boolean m2861a(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f19054b = motionEvent.getX();
            this.f19055c = motionEvent.getY();
            f19052d.reset();
            f19052d.setRotate(view.getRotation());
            return true;
        } else if (actionMasked != 2) {
            return false;
        } else {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            float[] fArr = {motionEvent.getX() - this.f19054b, motionEvent.getY() - this.f19055c};
            f19052d.mapPoints(fArr);
            if (view.getLeft() + this.f19053a.getTranslationX() + fArr[0] >= 0.0f && view.getLeft() + this.f19053a.getTranslationX() + fArr[0] + (view.getRight() - view.getLeft()) <= viewGroup.getWidth()) {
                view.setTranslationX(this.f19053a.getTranslationX() + fArr[0]);
            } else if (view.getLeft() + this.f19053a.getTranslationX() + fArr[0] < 0.0f) {
                if (fArr[0] >= 0.0f) {
                    view.setTranslationX(this.f19053a.getTranslationX() + fArr[0]);
                }
            } else if (view.getLeft() + this.f19053a.getTranslationX() + fArr[0] + (view.getRight() - view.getLeft()) > viewGroup.getWidth() && fArr[0] <= 0.0f) {
                view.setTranslationX(this.f19053a.getTranslationX() + fArr[0]);
            }
            if (view.getTop() + this.f19053a.getTranslationY() + fArr[1] >= (ScreenUtils.m10231b() / 10) + 0 && ((view.getTop() + (this.f19053a.getTranslationY() + fArr[1])) + view.getBottom()) - view.getTop() <= viewGroup.getHeight() - (ScreenUtils.m10231b() / 10)) {
                view.setTranslationY(this.f19053a.getTranslationY() + fArr[1]);
            } else if (view.getTop() + this.f19053a.getTranslationY() + fArr[1] < 0.0f) {
                if (fArr[1] >= (ScreenUtils.m10231b() / 10) + 0) {
                    view.setTranslationY(this.f19053a.getTranslationY() + fArr[1]);
                }
            } else if (((view.getTop() + (this.f19053a.getTranslationY() + fArr[1])) + view.getBottom()) - view.getTop() > viewGroup.getHeight() - (ScreenUtils.m10231b() / 10) && fArr[1] <= 0.0f) {
                view.setTranslationY(this.f19053a.getTranslationY() + fArr[1]);
            }
            return true;
        }
    }
}
