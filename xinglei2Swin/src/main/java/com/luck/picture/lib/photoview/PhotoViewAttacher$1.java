package com.luck.picture.lib.photoview;

import android.view.ViewParent;
import com.luck.picture.lib.photoview.PhotoViewAttacher.FlingRunnable;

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
            ViewParent parent = PhotoViewAttacher.access$400(this.this$0).getParent();
            if (!PhotoViewAttacher.access$500(this.this$0) || PhotoViewAttacher.access$000(this.this$0).isScaling() || PhotoViewAttacher.access$600(this.this$0)) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((PhotoViewAttacher.access$700(this.this$0) == 2 || ((PhotoViewAttacher.access$700(this.this$0) == 0 && f >= 1.0f) || ((PhotoViewAttacher.access$700(this.this$0) == 1 && f <= -1.0f) || ((PhotoViewAttacher.access$800(this.this$0) == null && f2 >= 1.0f) || (PhotoViewAttacher.access$800(this.this$0) == Float.MIN_VALUE && f2 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(0.0f);
            }
        }
    }

    public void onFling(float f, float f2, float f3, float f4) {
        f = this.this$0;
        PhotoViewAttacher.access$902(f, new FlingRunnable(f, PhotoViewAttacher.access$400(f).getContext()));
        f = PhotoViewAttacher.access$900(this.this$0);
        f2 = this.this$0;
        f2 = PhotoViewAttacher.access$1000(f2, PhotoViewAttacher.access$400(f2));
        PhotoViewAttacher photoViewAttacher = this.this$0;
        f.fling(f2, PhotoViewAttacher.access$1100(photoViewAttacher, PhotoViewAttacher.access$400(photoViewAttacher)), (int) f3, (int) f4);
        PhotoViewAttacher.access$400(this.this$0).post(PhotoViewAttacher.access$900(this.this$0));
    }

    public void onScale(float f, float f2, float f3) {
        if (this.this$0.getScale() < PhotoViewAttacher.access$1200(this.this$0) || f < 1.0f) {
            if (PhotoViewAttacher.access$1300(this.this$0) != null) {
                PhotoViewAttacher.access$1300(this.this$0).onScaleChange(f, f2, f3);
            }
            PhotoViewAttacher.access$200(this.this$0).postScale(f, f, f2, f3);
            PhotoViewAttacher.access$300(this.this$0);
        }
    }
}
