package com.lxj.xpopup.widget;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper.Callback;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;

class PopupDrawerLayout$1 extends Callback {
    final /* synthetic */ PopupDrawerLayout this$0;

    public int getViewHorizontalDragRange(@NonNull View view) {
        return 1;
    }

    PopupDrawerLayout$1(PopupDrawerLayout popupDrawerLayout) {
        this.this$0 = popupDrawerLayout;
    }

    public boolean tryCaptureView(@NonNull View view, int i) {
        return this.this$0.dragHelper.continueSettling(true) ^ 1;
    }

    public int clampViewPositionHorizontal(@NonNull View view, int i, int i2) {
        i2 = this.this$0;
        if (view == i2.placeHolder) {
            return i;
        }
        return PopupDrawerLayout.access$000(i2, i);
    }

    public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
        super.onViewPositionChanged(view, i, i2, i3, i4);
        i2 = this.this$0.placeHolder;
        if (view == i2) {
            i2.layout(0, 0, i2.getMeasuredWidth(), this.this$0.placeHolder.getMeasuredHeight());
            view = this.this$0;
            view = PopupDrawerLayout.access$000(view, view.mChild.getLeft() + i3);
            i = this.this$0.mChild;
            i.layout(view, i.getTop(), this.this$0.mChild.getMeasuredWidth() + view, this.this$0.mChild.getBottom());
            calcFraction(view);
            return;
        }
        calcFraction(i);
    }

    private void calcFraction(int i) {
        LayoutStatus layoutStatus;
        LayoutStatus layoutStatus2;
        FrameLayout frameLayout = this.this$0;
        PopupPosition popupPosition = frameLayout.position;
        if (popupPosition == PopupPosition.Left) {
            frameLayout.fraction = (((float) (frameLayout.mChild.getMeasuredWidth() + i)) * 1.0f) / ((float) this.this$0.mChild.getMeasuredWidth());
            if (i == (-this.this$0.mChild.getMeasuredWidth()) && PopupDrawerLayout.access$100(this.this$0) != 0) {
                i = this.this$0;
                layoutStatus = i.status;
                layoutStatus2 = LayoutStatus.Close;
                if (layoutStatus != layoutStatus2) {
                    i.status = layoutStatus2;
                    PopupDrawerLayout.access$100(i).onClose();
                }
            }
        } else if (popupPosition == PopupPosition.Right) {
            frameLayout.fraction = (((float) (frameLayout.getMeasuredWidth() - i)) * 1.0f) / ((float) this.this$0.mChild.getMeasuredWidth());
            if (i == this.this$0.getMeasuredWidth() && PopupDrawerLayout.access$100(this.this$0) != 0) {
                i = this.this$0;
                layoutStatus = i.status;
                layoutStatus2 = LayoutStatus.Close;
                if (layoutStatus != layoutStatus2) {
                    i.status = layoutStatus2;
                    PopupDrawerLayout.access$100(i).onClose();
                }
            }
        }
        i = this.this$0;
        if (i.enableShadow) {
            i.setBackgroundColor(i.bgAnimator.calculateBgColor(i.fraction));
        }
        if (PopupDrawerLayout.access$100(this.this$0) != 0) {
            PopupDrawerLayout.access$100(this.this$0).onDismissing(this.this$0.fraction);
            i = this.this$0;
            if (i.fraction == 1.0f) {
                layoutStatus = i.status;
                layoutStatus2 = LayoutStatus.Open;
                if (layoutStatus != layoutStatus2) {
                    i.status = layoutStatus2;
                    PopupDrawerLayout.access$100(i).onOpen();
                }
            }
        }
    }

    public void onViewReleased(@NonNull View view, float f, float f2) {
        super.onViewReleased(view, f, f2);
        f2 = this.this$0;
        if (view == f2.placeHolder && f == 0.0f) {
            f2.close();
            return;
        }
        f2 = this.this$0;
        if (view != f2.mChild || !f2.isToLeft || f2.canChildScrollLeft || f >= -500.0f) {
            f2 = this.this$0;
            if (f2.position == PopupPosition.Left) {
                if (f < -1000.0f) {
                    f = f2.mChild.getMeasuredWidth();
                } else {
                    f = this.this$0.mChild.getLeft() < (-f2.mChild.getMeasuredWidth()) / 2 ? this.this$0.mChild.getMeasuredWidth() : 0.0f;
                }
                f = -f;
            } else if (f > 1000.0f) {
                f = f2.getMeasuredWidth();
            } else {
                f = view.getLeft() < f2.getMeasuredWidth() - (this.this$0.mChild.getMeasuredWidth() / 2) ? this.this$0.getMeasuredWidth() - this.this$0.mChild.getMeasuredWidth() : this.this$0.getMeasuredWidth();
            }
            f2 = this.this$0;
            f2.dragHelper.smoothSlideViewTo(f2.mChild, f, view.getTop());
            ViewCompat.postInvalidateOnAnimation(this.this$0);
            return;
        }
        f2.close();
    }
}
