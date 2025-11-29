package com.gen.p031mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import com.gen.p031mh.webapp_extensions.C1989R;
import com.gen.p031mh.webapps.listener.AppResponse;
import com.gen.p031mh.webapps.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.ImageLoadingView */
/* loaded from: classes7.dex */
public class ImageLoadingView extends View {
    Bitmap bitmap;
    Integer[] defaultResources;
    int fps;
    Handler handler;
    int targetHeight;
    Rect targetRect;
    int targetWidth;
    List<Rect> targets = new ArrayList();
    private boolean startLoading = false;
    boolean isDefault = false;
    int index = 0;
    Thread loadingThread = new Thread("loadImageView") { // from class: com.gen.mh.webapp_extensions.views.ImageLoadingView.1
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (ImageLoadingView.this.startLoading) {
                ImageLoadingView imageLoadingView = ImageLoadingView.this;
                if (imageLoadingView.isDefault) {
                    imageLoadingView.doDefaultAnim();
                } else {
                    imageLoadingView.doTargetAnim();
                }
            }
            ImageLoadingView imageLoadingView2 = ImageLoadingView.this;
            imageLoadingView2.handler.postDelayed(imageLoadingView2.loadingThread, 1000 / imageLoadingView2.fps);
        }
    };
    Paint paint = new Paint();

    public ImageLoadingView(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.bitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (this.isDefault) {
                canvas.drawBitmap(this.bitmap, (getWidth() / 2) - (this.bitmap.getWidth() / 2), 0.0f, this.paint);
                return;
            }
            Rect rect = this.targetRect;
            if (rect != null) {
                canvas.drawBitmap(this.bitmap, rect, new Rect((getWidth() / 2) - (this.targetWidth / 2), 0, (getWidth() / 2) + (this.targetWidth / 2), this.targetHeight), this.paint);
            }
        }
    }

    public void setDefault(boolean z) {
        if (!this.startLoading) {
            startThread(5, z);
        }
    }

    public void startLoading(File file, AppResponse.LoadingImgBean loadingImgBean) {
        boolean z = this.startLoading;
        if (!z) {
            if (!z || this.bitmap != null) {
                this.bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                if (this.bitmap != null) {
                    calculateSale(loadingImgBean);
                    int width = this.bitmap.getWidth();
                    int height = this.bitmap.getHeight();
                    this.targetWidth = loadingImgBean.cropWidth;
                    this.targetHeight = loadingImgBean.cropHeight;
                    this.targets = new ArrayList();
                    int i = width / loadingImgBean.cropWidth;
                    int i2 = height / loadingImgBean.cropHeight;
                    for (int i3 = 0; i3 < loadingImgBean.spriteCount; i3++) {
                        int i4 = i3 / i;
                        int i5 = i3 % i;
                        Rect rect = new Rect();
                        int i6 = loadingImgBean.cropWidth;
                        rect.left = i5 * i6;
                        int i7 = loadingImgBean.cropHeight;
                        rect.top = i4 * i7;
                        rect.right = (i5 + 1) * i6;
                        rect.bottom = (i4 + 1) * i7;
                        this.targets.add(rect);
                    }
                    Logger.m1536e(loadingImgBean.toString());
                    startThread(loadingImgBean.spriteFps, false);
                }
            }
        }
    }

    private void calculateSale(AppResponse.LoadingImgBean loadingImgBean) {
        Logger.m1536e(loadingImgBean.toString());
        int i = loadingImgBean.cropWidth;
        float f = i / loadingImgBean.cropHeight;
        if (getHeight() * f <= getWidth()) {
            loadingImgBean.cropHeight = getHeight();
            loadingImgBean.cropWidth = (int) (f * getHeight());
        } else {
            loadingImgBean.cropWidth = getWidth();
            loadingImgBean.cropHeight = (int) (getHeight() / f);
        }
        int width = this.bitmap.getWidth();
        int height = this.bitmap.getHeight();
        float f2 = loadingImgBean.cropWidth / i;
        Matrix matrix = new Matrix();
        matrix.postScale(f2, f2);
        this.bitmap = Bitmap.createBitmap(this.bitmap, 0, 0, width, height, matrix, true);
    }

    public void startThread(int i, boolean z) {
        this.fps = i;
        this.isDefault = z;
        this.startLoading = true;
        this.handler = new Handler();
        this.index = 0;
        if (z) {
            this.defaultResources = new Integer[]{Integer.valueOf(C1989R.mipmap.loading_1), Integer.valueOf(C1989R.mipmap.loading_2), Integer.valueOf(C1989R.mipmap.loading_3)};
        }
        this.handler.post(this.loadingThread);
    }

    public void doTargetAnim() {
        if (!this.isDefault && this.startLoading && this.index < this.targets.size()) {
            this.targetRect = this.targets.get(this.index);
            this.index++;
            if (this.index == this.targets.size()) {
                this.index = 0;
            }
            postInvalidate();
        }
    }

    public void doDefaultAnim() {
        if (this.isDefault && this.startLoading && this.index < this.defaultResources.length) {
            this.bitmap = BitmapFactory.decodeResource(getResources(), this.defaultResources[this.index].intValue());
            this.index++;
            if (this.index == this.defaultResources.length) {
                this.index = 0;
            }
            postInvalidate();
        }
    }

    public void onStop() {
        this.startLoading = false;
    }

    public void onRelease() {
        this.startLoading = false;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.loadingThread);
        }
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }
}
