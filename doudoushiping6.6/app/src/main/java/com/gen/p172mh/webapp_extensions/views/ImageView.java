package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapp_extensions.utils.C5460h;
import com.gen.p172mh.webapps.utils.Request;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.ImageView */
/* loaded from: classes4.dex */
public class ImageView extends RelativeLayout implements C5460h.AbstractC5461a {

    /* renamed from: a */
    public Class f16004a;

    /* renamed from: b */
    public android.widget.ImageView f16005b;

    /* renamed from: c */
    Bitmap f16006c;

    /* renamed from: d */
    Request f16007d;

    /* renamed from: e */
    C5460h f16008e;

    /* renamed from: f */
    int f16009f;

    /* renamed from: g */
    AbstractC5499a f16010g;

    /* renamed from: com.gen.mh.webapp_extensions.views.ImageView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5499a {
        /* renamed from: a */
        void mo52031a(byte[] bArr);
    }

    public void setOnFileDownloadListener(AbstractC5499a aVar) {
        this.f16010g = aVar;
    }

    public ImageView(Context context) {
        super(context);
        this.f16004a = android.widget.ImageView.class;
        this.f16009f = 0;
        m52032a(context);
    }

    public ImageView(Context context, int i) {
        super(context);
        this.f16004a = android.widget.ImageView.class;
        this.f16009f = 0;
        this.f16009f = i;
        m52032a(context);
    }

    protected void finalize() throws Throwable {
        Bitmap bitmap = this.f16006c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        super.finalize();
    }

    /* renamed from: a */
    void m52032a(Context context) {
        this.f16008e = C5460h.m52082a();
        this.f16008e.addRelease(this);
        try {
            if (this.f16009f == 0) {
                this.f16004a = android.widget.ImageView.class;
                this.f16005b = (android.widget.ImageView) this.f16004a.getConstructor(Context.class).newInstance(context);
            } else {
                this.f16004a = RoundCornerImageView.class;
                this.f16005b = ((RoundCornerImageView) this.f16004a.getConstructor(Context.class).newInstance(context)).m52015a(this.f16009f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.f16005b == null) {
            this.f16005b = new android.widget.ImageView(context);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.f16005b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f16005b.setLayoutParams(layoutParams);
        addView(this.f16005b);
    }

    public void setUrl(String str) {
        setUrl(str, null);
    }

    public void setUrl(String str, Map<String, String> map) {
        Request request = this.f16007d;
        if (request != null) {
            request.cancel();
            this.f16007d = null;
        }
        Request request2 = new Request();
        try {
            request2.setUrl(new URL(str));
            if (map != null) {
                for (String str2 : map.keySet()) {
                    request2.setRequestHeaders(str2, map.get(str2));
                }
            }
            request2.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapp_extensions.views.ImageView.1
                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onProgress(long j, long j2) {
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public boolean onReceiveResponse(Request.Response response) {
                    return true;
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onFail(int i, String str3) {
                    ImageView.this.f16007d = null;
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onComplete(int i, final byte[] bArr) {
                    ImageView.this.f16005b.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.ImageView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bArr != null) {
                                if (ImageView.this.f16006c != null) {
                                    ImageView.this.f16006c.recycle();
                                    ImageView.this.f16006c = null;
                                }
                                ImageView imageView = ImageView.this;
                                byte[] bArr2 = bArr;
                                imageView.f16006c = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                                ImageView.this.f16005b.setImageBitmap(ImageView.this.f16006c);
                                if (ImageView.this.f16010g != null) {
                                    ImageView.this.f16010g.mo52031a(bArr);
                                }
                            }
                        }
                    });
                }
            });
            this.f16007d = request2;
            request2.start();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    public void setFile(File file) {
        Bitmap bitmap = this.f16006c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f16006c = null;
        }
        Request request = this.f16007d;
        if (request != null) {
            request.cancel();
            this.f16007d = null;
        }
        if (file != null) {
            this.f16006c = BitmapFactory.decodeFile(file.getAbsolutePath());
            this.f16005b.setImageBitmap(this.f16006c);
        }
    }

    public void setBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = this.f16006c;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f16006c = null;
        }
        this.f16006c = bitmap;
        this.f16005b.setImageBitmap(bitmap);
    }

    @Override // com.gen.p172mh.webapp_extensions.utils.C5460h.AbstractC5461a
    /* renamed from: a */
    public void mo52033a() {
        Bitmap bitmap = this.f16006c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f16006c = null;
        }
        Request request = this.f16007d;
        if (request != null) {
            request.cancel();
            this.f16007d = null;
        }
    }
}
