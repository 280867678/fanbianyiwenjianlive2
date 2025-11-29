package com.github.piasy.biv.utils;

import android.graphics.PointF;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener;

public class DisplayOptimizeListener implements OnImageEventListener {
    private static final int LONG_IMAGE_SIZE_RATIO = 2;
    private final SubsamplingScaleImageView mImageView;
    private int mInitScaleType;

    public void onImageLoadError(Exception exception) {
    }

    public void onImageLoaded() {
    }

    public void onPreviewLoadError(Exception exception) {
    }

    public void onPreviewReleased() {
    }

    public void onTileLoadError(Exception exception) {
    }

    public DisplayOptimizeListener(SubsamplingScaleImageView subsamplingScaleImageView) {
        this.mImageView = subsamplingScaleImageView;
    }

    public void onReady() {
        Object obj;
        float f;
        float f2;
        double d;
        float f3;
        float f4;
        float max;
        int sWidth = this.mImageView.getSWidth();
        int sHeight = this.mImageView.getSHeight();
        int width = this.mImageView.getWidth();
        int height = this.mImageView.getHeight();
        if (!(sWidth == 0 || sHeight == 0 || width == 0)) {
            if (height != 0) {
                obj = null;
                f = 0.5f;
                if (obj == null) {
                    if (sWidth > sHeight) {
                        f = (float) width;
                        f2 = (float) sWidth;
                    } else {
                        f = (float) height;
                        f2 = (float) sHeight;
                    }
                    f /= f2;
                }
                if (obj == null && ((float) sHeight) / ((float) sWidth) > 2.0f) {
                    this.mImageView.animateScaleAndCenter(f, new PointF((float) (sWidth / 2), 0.0f)).withEasing(1).start();
                }
                d = (double) f;
                Double.isNaN(d);
                if (Math.abs(d - 0.1d) < 0.20000000298023224d) {
                    f += 0.2f;
                }
                if (this.mInitScaleType == 7) {
                    f3 = ((float) width) / ((float) sWidth);
                    f4 = ((float) height) / ((float) sHeight);
                    max = Math.max(f3, f4);
                    if (max <= 1.0f) {
                        this.mImageView.setMinScale(1.0f);
                        this.mImageView.setMaxScale(Math.max(this.mImageView.getMaxScale(), 1.2f * max));
                    } else {
                        this.mImageView.setMinScale(Math.min(f3, f4));
                    }
                    this.mImageView.setScaleAndCenter(max, new PointF((float) (sWidth / 2), (float) (sHeight / 2)));
                }
                this.mImageView.setDoubleTapZoomScale(f);
            }
        }
        obj = 1;
        f = 0.5f;
        if (obj == null) {
            if (sWidth > sHeight) {
                f = (float) height;
                f2 = (float) sHeight;
            } else {
                f = (float) width;
                f2 = (float) sWidth;
            }
            f /= f2;
        }
        this.mImageView.animateScaleAndCenter(f, new PointF((float) (sWidth / 2), 0.0f)).withEasing(1).start();
        d = (double) f;
        Double.isNaN(d);
        if (Math.abs(d - 0.1d) < 0.20000000298023224d) {
            f += 0.2f;
        }
        if (this.mInitScaleType == 7) {
            f3 = ((float) width) / ((float) sWidth);
            f4 = ((float) height) / ((float) sHeight);
            max = Math.max(f3, f4);
            if (max <= 1.0f) {
                this.mImageView.setMinScale(Math.min(f3, f4));
            } else {
                this.mImageView.setMinScale(1.0f);
                this.mImageView.setMaxScale(Math.max(this.mImageView.getMaxScale(), 1.2f * max));
            }
            this.mImageView.setScaleAndCenter(max, new PointF((float) (sWidth / 2), (float) (sHeight / 2)));
        }
        this.mImageView.setDoubleTapZoomScale(f);
    }

    public void setInitScaleType(int i) {
        this.mInitScaleType = i;
    }
}
