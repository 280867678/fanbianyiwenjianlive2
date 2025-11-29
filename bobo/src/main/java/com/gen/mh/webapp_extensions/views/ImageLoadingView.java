package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.listener.AppResponse;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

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
        if (bitmap2 == null) {
            return;
        }
        if (this.isDefault) {
            canvas.drawBitmap(bitmap2, (float) ((getWidth() / 2) - (this.bitmap.getWidth() / 2)), 0.0f, this.paint);
            return;
        }
        Rect rect = this.targetRect;
        if (rect != null) {
            canvas.drawBitmap(bitmap2, rect, new Rect((getWidth() / 2) - (this.targetWidth / 2), 0, (getWidth() / 2) + (this.targetWidth / 2), this.targetHeight), this.paint);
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
                Bitmap bitmap2 = this.bitmap;
                if (bitmap2 != null) {
                    int width = bitmap2.getWidth();
                    this.bitmap.getHeight();
                    this.targetWidth = loadingImgBean.cropWidth;
                    this.targetHeight = loadingImgBean.cropHeight;
                    this.targets = new ArrayList();
                    int i = width / loadingImgBean.cropWidth;
                    for (int i2 = 0; i2 < loadingImgBean.spriteCount; i2++) {
                        int i3 = i2 / i;
                        int i4 = i2 % i;
                        Rect rect = new Rect();
                        rect.left = loadingImgBean.cropWidth * i4;
                        rect.top = loadingImgBean.cropHeight * i3;
                        rect.right = (i4 + 1) * loadingImgBean.cropWidth;
                        rect.bottom = (i3 + 1) * loadingImgBean.cropHeight;
                        this.targets.add(rect);
                    }
                    startThread(loadingImgBean.spriteFps);
                }
            }
        }
    }

    public void startThread(final int i) {
        this.loadingThread = new Thread() {
            /* class com.gen.mh.webapp_extensions.views.ImageLoadingView.AnonymousClass1 */

            public void run() {
                super.run();
                int i = 0;
                while (!ImageLoadingView.this.isDefault && ImageLoadingView.this.startLoading && i < ImageLoadingView.this.targets.size()) {
                    ImageLoadingView imageLoadingView = ImageLoadingView.this;
                    imageLoadingView.targetRect = imageLoadingView.targets.get(i);
                    i++;
                    if (i == ImageLoadingView.this.targets.size()) {
                        i = 0;
                    }
                    ImageLoadingView.this.postInvalidate();
                    try {
                        sleep((long) (1000 / i));
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        this.loadingThread.start();
    }

    public void startDefaultThread() {
        this.defaultResources = new Integer[]{Integer.valueOf(R.mipmap.loading_1), Integer.valueOf(R.mipmap.loading_2), Integer.valueOf(R.mipmap.loading_3)};
        this.startLoading = true;
        this.loadingThread = new Thread() {
            /* class com.gen.mh.webapp_extensions.views.ImageLoadingView.AnonymousClass2 */

            public void run() {
                super.run();
                int i = 0;
                while (ImageLoadingView.this.isDefault && ImageLoadingView.this.startLoading && i < 3) {
                    ImageLoadingView imageLoadingView = ImageLoadingView.this;
                    imageLoadingView.bitmap = BitmapFactory.decodeResource(imageLoadingView.getResources(), ImageLoadingView.this.defaultResources[i].intValue());
                    i++;
                    if (i == 3) {
                        i = 0;
                    }
                    ImageLoadingView.this.postInvalidate();
                    try {
                        sleep(200);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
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
