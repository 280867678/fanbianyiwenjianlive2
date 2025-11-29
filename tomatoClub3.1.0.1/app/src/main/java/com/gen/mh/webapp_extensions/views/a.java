package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.gen.mh.webapp_extensions.utils.j;
import com.gen.mh.webapps.utils.Request;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public class a extends RelativeLayout implements j.a {
    public Class a;
    public ImageView b;
    Bitmap c;
    Request d;
    j e;
    int f;
    b g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0040a implements Request.RequestListener {

        /* renamed from: com.gen.mh.webapp_extensions.views.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0041a implements Runnable {
            final /* synthetic */ byte[] a;

            RunnableC0041a(byte[] bArr) {
                this.a = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a != null) {
                    Bitmap bitmap = a.this.c;
                    if (bitmap != null) {
                        bitmap.recycle();
                        a.this.c = null;
                    }
                    a aVar = a.this;
                    byte[] bArr = this.a;
                    aVar.c = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    a aVar2 = a.this;
                    aVar2.b.setImageBitmap(aVar2.c);
                    b bVar = a.this.g;
                    if (bVar != null) {
                        bVar.a(this.a);
                    }
                }
            }
        }

        C0040a() {
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onComplete(int i, byte[] bArr) {
            a.this.b.post(new RunnableC0041a(bArr));
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onFail(int i, String str) {
            a.this.d = null;
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public void onProgress(long j, long j2) {
        }

        @Override // com.gen.mh.webapps.utils.Request.RequestListener
        public boolean onReceiveResponse(Request.Response response) {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(byte[] bArr);
    }

    public a(Context context) {
        super(context);
        this.a = ImageView.class;
        this.f = 0;
        a(context);
    }

    public a(Context context, int i) {
        super(context);
        this.a = ImageView.class;
        this.f = 0;
        this.f = i;
        a(context);
    }

    @Override // com.gen.mh.webapp_extensions.utils.j.a
    public void a() {
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            bitmap.recycle();
            this.c = null;
        }
        Request request = this.d;
        if (request != null) {
            request.cancel();
            this.d = null;
        }
    }

    void a(Context context) {
        ImageView a;
        this.e = j.b();
        this.e.a(this);
        try {
            if (this.f == 0) {
                this.a = ImageView.class;
                a = (ImageView) this.a.getConstructor(Context.class).newInstance(context);
            } else {
                this.a = RoundCornerImageView.class;
                a = ((RoundCornerImageView) this.a.getConstructor(Context.class).newInstance(context)).a(this.f);
            }
            this.b = a;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.b == null) {
            this.b = new ImageView(context);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.b.setLayoutParams(layoutParams);
        addView(this.b);
    }

    public void a(String str, Map<String, String> map) {
        Request request = this.d;
        if (request != null) {
            request.cancel();
            this.d = null;
        }
        Request request2 = new Request();
        try {
            request2.setUrl(new URL(str));
            if (map != null) {
                for (String str2 : map.keySet()) {
                    request2.setRequestHeaders(str2, map.get(str2));
                }
            }
            request2.setRequestListener(new C0040a());
            this.d = request2;
            request2.start();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    protected void finalize() throws Throwable {
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        super.finalize();
    }

    public void setBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = this.c;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.c = null;
        }
        this.c = bitmap;
        this.b.setImageBitmap(bitmap);
    }

    public void setFile(File file) {
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            bitmap.recycle();
            this.c = null;
        }
        Request request = this.d;
        if (request != null) {
            request.cancel();
            this.d = null;
        }
        if (file != null) {
            this.c = BitmapFactory.decodeFile(file.getAbsolutePath());
            this.b.setImageBitmap(this.c);
        }
    }

    public void setOnFileDownloadListener(b bVar) {
        this.g = bVar;
    }

    public void setUrl(String str) {
        a(str, null);
    }
}
