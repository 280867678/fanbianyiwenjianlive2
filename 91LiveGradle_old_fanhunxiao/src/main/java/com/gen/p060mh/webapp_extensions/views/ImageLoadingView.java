package com.gen.p060mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.gen.p060mh.webapp_extensions.R$mipmap;
import com.gen.p060mh.webapps.listener.AppResponse;
import com.gen.p060mh.webapps.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.ImageLoadingView */
public class ImageLoadingView extends View {
    Bitmap bitmap;
    Integer[] defaultResources;
    boolean isDefault = false;
    Thread loadingThread;
    Paint paint = new Paint();
    private boolean startLoading = false;
    int targetHeight;
    Rect targetRect;
    int targetWidth;
    List<Rect> targets = new ArrayList();

    public ImageLoadingView(Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap2 = this.bitmap;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            if (this.isDefault) {
                canvas.drawBitmap(this.bitmap, (float) ((getWidth() / 2) - (this.bitmap.getWidth() / 2)), 0.0f, this.paint);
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
            this.isDefault = z;
            startDefaultThread();
        }
    }

    public void startLoading(File file, AppResponse.LoadingImgBean loadingImgBean) {
        boolean z = this.startLoading;
        if (!z) {
            if (!z || this.bitmap != null) {
                this.startLoading = true;
                this.bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                calculateSale(loadingImgBean);
                Bitmap bitmap2 = this.bitmap;
                if (bitmap2 != null) {
                    int width = bitmap2.getWidth();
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
                    startThread(loadingImgBean.spriteFps);
                }
            }
        }
    }

    private void calculateSale(AppResponse.LoadingImgBean loadingImgBean) {
        Logger.m1709e(loadingImgBean.toString());
        int i = loadingImgBean.cropWidth;
        float f = ((float) i) / ((float) loadingImgBean.cropHeight);
        if (((float) getHeight()) * f <= ((float) getWidth())) {
            loadingImgBean.cropHeight = getHeight();
            loadingImgBean.cropWidth = (int) (f * ((float) getHeight()));
        } else {
            loadingImgBean.cropWidth = getWidth();
            loadingImgBean.cropHeight = (int) (((float) getHeight()) / f);
        }
        int width = this.bitmap.getWidth();
        int height = this.bitmap.getHeight();
        float f2 = ((float) loadingImgBean.cropWidth) / ((float) i);
        Matrix matrix = new Matrix();
        matrix.postScale(f2, f2);
        this.bitmap = Bitmap.createBitmap(this.bitmap, 0, 0, width, height, matrix, true);
    }

    public void startThread(final int i) {
        this.loadingThread = new Thread() {
            /* class com.gen.p060mh.webapp_extensions.views.ImageLoadingView.C16521 */

            public void run() {
                super.run();
                int i = 0;
                while (true) {
                    ImageLoadingView imageLoadingView = ImageLoadingView.this;
                    if (!imageLoadingView.isDefault && imageLoadingView.startLoading && i < ImageLoadingView.this.targets.size()) {
                        ImageLoadingView imageLoadingView2 = ImageLoadingView.this;
                        imageLoadingView2.targetRect = imageLoadingView2.targets.get(i);
                        i++;
                        if (i == ImageLoadingView.this.targets.size()) {
                            i = 0;
                        }
                        ImageLoadingView.this.postInvalidate();
                        try {
                            Thread.sleep((long) (1000 / i));
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        return;
                    }
                }
            }
        };
        this.loadingThread.start();
    }

    public void startDefaultThread() {
        this.defaultResources = new Integer[]{Integer.valueOf(R$mipmap.loading_1), Integer.valueOf(R$mipmap.loading_2), Integer.valueOf(R$mipmap.loading_3)};
        this.startLoading = true;
        this.loadingThread = new Thread() {
            /* class com.gen.p060mh.webapp_extensions.views.ImageLoadingView.C16532 */

            public void run() {
                super.run();
                int i = 0;
                while (true) {
                    ImageLoadingView imageLoadingView = ImageLoadingView.this;
                    if (imageLoadingView.isDefault && imageLoadingView.startLoading && i < 3) {
                        ImageLoadingView imageLoadingView2 = ImageLoadingView.this;
                        imageLoadingView2.bitmap = BitmapFactory.decodeResource(imageLoadingView2.getResources(), ImageLoadingView.this.defaultResources[i].intValue());
                        i++;
                        if (i == 3) {
                            i = 0;
                        }
                        ImageLoadingView.this.postInvalidate();
                        try {
                            Thread.sleep(200);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        return;
                    }
                }
            }
        };
        this.loadingThread.start();
    }

    public void onStop() {
        this.startLoading = false;
    }

    public void onRelease() {
        Bitmap bitmap2 = this.bitmap;
        if (bitmap2 != null) {
            this.startLoading = false;
            bitmap2.recycle();
        }
    }
}
