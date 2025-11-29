package me.listenzz.navigation;

import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

public class DialogFrameLayout extends FrameLayout {
    public static final String TAG = "Navigation";
    GestureDetector gestureDetector = null;
    OnTouchOutsideListener onTouchOutsideListener;

    interface OnTouchOutsideListener {
        void onTouchOutside();
    }

    public void setOnTouchOutsideListener(OnTouchOutsideListener onTouchOutsideListener2) {
        this.onTouchOutsideListener = onTouchOutsideListener2;
    }

    public DialogFrameLayout(@NonNull Context context) {
        super(context);
        commonInit(context);
    }

    private void commonInit(@NonNull Context context) {
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
            /* class me.listenzz.navigation.DialogFrameLayout.AnonymousClass1 */

            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            public boolean onSingleTapUp(MotionEvent motionEvent) {
                DialogFrameLayout.this.getHitRect(new Rect());
                for (int childCount = DialogFrameLayout.this.getChildCount() - 1; childCount > -1; childCount--) {
                    View childAt = DialogFrameLayout.this.getChildAt(childCount);
                    Rect rect = new Rect();
                    childAt.getHitRect(rect);
                    if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        return false;
                    }
                }
                if (DialogFrameLayout.this.onTouchOutsideListener != null) {
                    DialogFrameLayout.this.onTouchOutsideListener.onTouchOutside();
                }
                return true;
            }
        });
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.gestureDetector.onTouchEvent(motionEvent);
    }
}
