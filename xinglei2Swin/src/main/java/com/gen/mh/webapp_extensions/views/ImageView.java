package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView.ScaleType;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapp_extensions.utils.ResourcePool;
import com.gen.mh.webapp_extensions.utils.ResourcePool.OnReleaseListener;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import java.io.File;
import java.net.URL;
import java.util.Map;

public class ImageView extends RelativeLayout implements OnReleaseListener {
    Bitmap bitmap;
    Request currentRequest;
    public android.widget.ImageView imageView;
    public Class imageViewClass = android.widget.ImageView.class;
    ImageView$OnFileDownloadListener onFileDownloadListener;
    ResourcePool pool;
    int radius = 0;

    public void setOnFileDownloadListener(ImageView$OnFileDownloadListener imageView$OnFileDownloadListener) {
        this.onFileDownloadListener = imageView$OnFileDownloadListener;
    }

    public ImageView(Context context) {
        super(context);
        init(context);
    }

    public ImageView(Context context, int i) {
        super(context);
        this.radius = i;
        init(context);
    }

    protected void finalize() throws Throwable {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        super.finalize();
    }

    void init(Context context) {
        this.pool = ResourcePool.current();
        this.pool.addRelease(this);
        try {
            if (this.radius == 0) {
                this.imageViewClass = android.widget.ImageView.class;
                this.imageView = (android.widget.ImageView) this.imageViewClass.getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context});
            } else {
                this.imageViewClass = RoundCornerImageView.class;
                this.imageView = ((RoundCornerImageView) this.imageViewClass.getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context})).setRadiusPx(this.radius);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.imageView == null) {
            this.imageView = new android.widget.ImageView(context);
        }
        context = new LayoutParams(-1, -1);
        this.imageView.setScaleType(ScaleType.CENTER_CROP);
        this.imageView.setLayoutParams(context);
        addView(this.imageView);
    }

    public void setUrl(String str) {
        setUrl(str, null);
    }

    public void setUrl(String str, Map<String, String> map) {
        Request request = this.currentRequest;
        if (request != null) {
            request.cancel();
            this.currentRequest = null;
        }
        request = new Request();
        try {
            request.setUrl(new URL(str));
            if (map != null) {
                for (String str2 : map.keySet()) {
                    request.setRequestHeaders(str2, (String) map.get(str2));
                }
            }
            request.setRequestListener(new RequestListener() {
                public void onProgress(long j, long j2) {
                }

                public boolean onReceiveResponse(Response response) {
                    return true;
                }

                public void onFail(int i, String str) {
                    ImageView.this.currentRequest = null;
                }

                public void onComplete(int i, byte[] bArr) {
                    ImageView.this.imageView.post(new ImageView$1$1(this, bArr));
                }
            });
            this.currentRequest = request;
            request.start();
        } catch (String str3) {
            str3.printStackTrace();
        }
    }

    public void setFile(File file) {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.bitmap = null;
        }
        Request request = this.currentRequest;
        if (request != null) {
            request.cancel();
            this.currentRequest = null;
        }
        if (file != null) {
            this.bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
            this.imageView.setImageBitmap(this.bitmap);
        }
    }

    public void setBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = this.bitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.bitmap = null;
        }
        this.bitmap = bitmap;
        this.imageView.setImageBitmap(bitmap);
    }

    public void onRelease() {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.bitmap = null;
        }
        Request request = this.currentRequest;
        if (request != null) {
            request.cancel();
            this.currentRequest = null;
        }
    }
}
