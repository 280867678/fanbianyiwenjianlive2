package com.lxj.xpopup.photoview;

import android.view.ViewParent;
import com.lxj.xpopup.photoview.PhotoViewAttacher.FlingRunnable;

class PhotoViewAttacher$1 implements OnGestureListener {
    final /* synthetic */ PhotoViewAttacher this$0;

    PhotoViewAttacher$1(PhotoViewAttacher photoViewAttacher) {
        this.this$0 = photoViewAttacher;
    }

    public void onDrag(float f, float f2) {
        if (!PhotoViewAttacher.access$000(this.this$0).isScaling()) {
            if (PhotoViewAttacher.access$100(this.this$0) != null) {
                PhotoViewAttacher.access$100(this.this$0).onDrag(f, f2);
            }
            PhotoViewAttacher.access$200(this.this$0).postTranslate(f, f2);
            PhotoViewAttacher.access$300(this.this$0);
            PhotoViewAttacher photoViewAttacher = this.this$0;
            boolean z = PhotoViewAttacher.access$400(photoViewAttacher) == 0 && this.this$0.getScale() != 1.0f;
            photoViewAttacher.isTopEnd = z;
            photoViewAttacher = this.this$0;
            z = PhotoViewAttacher.access$400(photoViewAttacher) == 1 && this.this$0.getScale() != 1.0f;
            photoViewAttacher.isBottomEnd = z;
            photoViewAttacher = this.this$0;
            z = PhotoViewAttacher.access$500(photoViewAttacher) == 0 && this.this$0.getScale() != 1.0f;
            photoViewAttacher.isLeftEnd = z;
            photoViewAttacher = this.this$0;
            z = PhotoViewAttacher.access$500(photoViewAttacher) == 1 && this.this$0.getScale() != 1.0f;
            photoViewAttacher.isRightEnd = z;
            ViewParent parent = PhotoViewAttacher.access$600(this.this$0).getParent();
            if (parent != null) {
                if (!PhotoViewAttacher.access$700(this.this$0) || PhotoViewAttacher.access$000(this.this$0).isScaling() || PhotoViewAttacher.access$800(this.this$0)) {
                    if (PhotoViewAttacher.access$500(this.this$0) != 2.8E-45f || PhotoViewAttacher.access$900(this.this$0) == null || this.this$0.isHorizontal == null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    } else {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                } else if ((PhotoViewAttacher.access$500(this.this$0) != 2 || PhotoViewAttacher.access$900(this.this$0)) && (!(PhotoViewAttacher.access$500(this.this$0) == 0 && f >= 0.0f && this.this$0.isHorizontal) && (PhotoViewAttacher.access$500(this.this$0) != 1 || f > -0.0f || this.this$0.isHorizontal == null))) {
                    if (PhotoViewAttacher.access$400(this.this$0) != 2.8E-45f || this.this$0.isVertical == null) {
                        f = this.this$0;
                        if (!f.isTopEnd || f2 <= 0.0f || f.isVertical == null) {
                            f = this.this$0;
                            if (!f.isBottomEnd || f2 >= 0.0f || f.isVertical == null) {
                                if (PhotoViewAttacher.access$900(this.this$0) != null && ((PhotoViewAttacher.access$400(this.this$0) == null && f2 > 0.0f && this.this$0.isVertical != null) || (PhotoViewAttacher.access$400(this.this$0) == Float.MIN_VALUE && f2 < 0.0f && this.this$0.isVertical != null))) {
                                    parent.requestDisallowInterceptTouchEvent(false);
                                }
                            }
                        }
                    }
                    parent.requestDisallowInterceptTouchEvent(false);
                } else {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        }
    }

    public void onFling(float f, float f2, float f3, float f4) {
        f = this.this$0;
        PhotoViewAttacher.access$1002(f, new FlingRunnable(f, PhotoViewAttacher.access$600(f).getContext()));
        f = PhotoViewAttacher.access$1000(this.this$0);
        f2 = this.this$0;
        f2 = PhotoViewAttacher.access$1100(f2, PhotoViewAttacher.access$600(f2));
        PhotoViewAttacher photoViewAttacher = this.this$0;
        f.fling(f2, PhotoViewAttacher.access$1200(photoViewAttacher, PhotoViewAttacher.access$600(photoViewAttacher)), (int) f3, (int) f4);
        PhotoViewAttacher.access$600(this.this$0).post(PhotoViewAttacher.access$1000(this.this$0));
    }

    public void onScale(float f, float f2, float f3) {
        if (this.this$0.getScale() < PhotoViewAttacher.access$1300(this.this$0) || f < 1.0f) {
            if (PhotoViewAttacher.access$1400(this.this$0) != null) {
                PhotoViewAttacher.access$1400(this.this$0).onScaleChange(f, f2, f3);
            }
            PhotoViewAttacher.access$200(this.this$0).postScale(f, f, f2, f3);
            PhotoViewAttacher.access$300(this.this$0);
        }
    }
}
