package p477jc.photopicker.util;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p477jc.photoview.PhotoViewAttacher;

/* renamed from: jc.photopicker.util.BGABrowserPhotoViewAttacher */
/* loaded from: classes.dex */
public class BGABrowserPhotoViewAttacher extends PhotoViewAttacher {
    private boolean isSetTopCrop = false;

    public BGABrowserPhotoViewAttacher(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p477jc.photoview.PhotoViewAttacher
    public void updateBaseMatrix(Drawable drawable) {
        if (this.isSetTopCrop) {
            setTopCrop(drawable);
        } else {
            super.updateBaseMatrix(drawable);
        }
    }

    public void setIsSetTopCrop(boolean z) {
        this.isSetTopCrop = z;
    }

    public void setUpdateBaseMatrix() {
        ImageView imageView = getImageView();
        if (imageView != null) {
            updateBaseMatrix(imageView.getDrawable());
        }
    }

    private void setTopCrop(Drawable drawable) {
        ImageView imageView = getImageView();
        if (imageView != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Matrix matrix = new Matrix();
            float max = Math.max(getImageViewWidth(imageView) / intrinsicWidth, getImageViewHeight(imageView) / intrinsicHeight);
            matrix.postScale(max, max);
            matrix.postTranslate(0.0f, 0.0f);
            updateBaseMatrix(matrix);
        }
    }
}
