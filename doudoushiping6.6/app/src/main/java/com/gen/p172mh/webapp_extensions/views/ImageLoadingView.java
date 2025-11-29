package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.listener.AppResponse;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.ImageLoadingView */
/* loaded from: classes4.dex */
public class ImageLoadingView extends View {

    /* renamed from: b */
    Rect f15992b;

    /* renamed from: c */
    Bitmap f15993c;

    /* renamed from: d */
    Thread f15994d;

    /* renamed from: f */
    int f15996f;

    /* renamed from: g */
    int f15997g;

    /* renamed from: i */
    Integer[] f15999i;

    /* renamed from: a */
    List<Rect> f15991a = new ArrayList();

    /* renamed from: j */
    private boolean f16000j = false;

    /* renamed from: h */
    boolean f15998h = false;

    /* renamed from: e */
    Paint f15995e = new Paint();

    public ImageLoadingView(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f15993c;
        if (bitmap == null) {
            return;
        }
        if (this.f15998h) {
            canvas.drawBitmap(bitmap, (getWidth() / 2) - (this.f15993c.getWidth() / 2), 0.0f, this.f15995e);
            return;
        }
        Rect rect = this.f15992b;
        if (rect != null) {
            canvas.drawBitmap(bitmap, rect, new Rect((getWidth() / 2) - (this.f15996f / 2), 0, (getWidth() / 2) + (this.f15996f / 2), this.f15997g), this.f15995e);
        }
    }

    public void setDefault(boolean z) {
        if (!this.f16000j) {
            this.f15998h = z;
            m52039a();
        }
    }

    /* renamed from: a */
    public void m52036a(File file, AppResponse.LoadingImgBean loadingImgBean) {
        boolean z = this.f16000j;
        if (!z) {
            if (!z || this.f15993c != null) {
                this.f16000j = true;
                this.f15993c = BitmapFactory.decodeFile(file.getAbsolutePath());
                Bitmap bitmap = this.f15993c;
                if (bitmap != null) {
                    int width = bitmap.getWidth();
                    this.f15993c.getHeight();
                    this.f15996f = loadingImgBean.cropWidth;
                    this.f15997g = loadingImgBean.cropHeight;
                    this.f15991a = new ArrayList();
                    int i = width / loadingImgBean.cropWidth;
                    for (int i2 = 0; i2 < loadingImgBean.spriteCount; i2++) {
                        int i3 = i2 / i;
                        int i4 = i2 % i;
                        Rect rect = new Rect();
                        rect.left = loadingImgBean.cropWidth * i4;
                        rect.top = loadingImgBean.cropHeight * i3;
                        rect.right = (i4 + 1) * loadingImgBean.cropWidth;
                        rect.bottom = (i3 + 1) * loadingImgBean.cropHeight;
                        this.f15991a.add(rect);
                    }
                    m52038a(loadingImgBean.spriteFps);
                }
            }
        }
    }

    /* renamed from: a */
    public void m52038a(final int i) {
        this.f15994d = new Thread() { // from class: com.gen.mh.webapp_extensions.views.ImageLoadingView.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                int i2 = 0;
                while (!ImageLoadingView.this.f15998h && ImageLoadingView.this.f16000j && i2 < ImageLoadingView.this.f15991a.size()) {
                    ImageLoadingView imageLoadingView = ImageLoadingView.this;
                    imageLoadingView.f15992b = imageLoadingView.f15991a.get(i2);
                    i2++;
                    if (i2 == ImageLoadingView.this.f15991a.size()) {
                        i2 = 0;
                    }
                    ImageLoadingView.this.postInvalidate();
                    try {
                        sleep(1000 / i);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        this.f15994d.start();
    }

    /* renamed from: a */
    public void m52039a() {
        this.f15999i = new Integer[]{Integer.valueOf(C5201R.mipmap.loading_1), Integer.valueOf(C5201R.mipmap.loading_2), Integer.valueOf(C5201R.mipmap.loading_3)};
        this.f16000j = true;
        this.f15994d = new Thread() { // from class: com.gen.mh.webapp_extensions.views.ImageLoadingView.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                int i = 0;
                while (ImageLoadingView.this.f15998h && ImageLoadingView.this.f16000j && i < 3) {
                    ImageLoadingView imageLoadingView = ImageLoadingView.this;
                    imageLoadingView.f15993c = BitmapFactory.decodeResource(imageLoadingView.getResources(), ImageLoadingView.this.f15999i[i].intValue());
                    i++;
                    if (i == 3) {
                        i = 0;
                    }
                    ImageLoadingView.this.postInvalidate();
                    try {
                        sleep(200L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        this.f15994d.start();
    }

    /* renamed from: b */
    public void m52035b() {
        this.f16000j = false;
    }

    /* renamed from: c */
    public void m52034c() {
        Bitmap bitmap = this.f15993c;
        if (bitmap != null) {
            this.f16000j = false;
            bitmap.recycle();
        }
    }
}
