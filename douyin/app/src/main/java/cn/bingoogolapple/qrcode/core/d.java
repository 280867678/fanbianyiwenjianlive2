package cn.bingoogolapple.qrcode.core;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProcessDataTask.java */
/* loaded from: classes.dex */
public class d extends AsyncTask<Void, Void, e> {
    private static long g;

    /* renamed from: a  reason: collision with root package name */
    private Camera f2908a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f2909b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2910c;

    /* renamed from: d  reason: collision with root package name */
    private String f2911d;
    private Bitmap e;
    private WeakReference<QRCodeView> f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f2908a = camera;
        this.f2909b = bArr;
        this.f = new WeakReference<>(qRCodeView);
        this.f2910c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d b() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.f.clear();
        this.e = null;
        this.f2909b = null;
    }

    private e a(QRCodeView qRCodeView) {
        int i;
        int i2;
        Exception e;
        byte[] bArr = this.f2909b;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f2908a.getParameters().getPreviewSize();
            i = previewSize.width;
            try {
                i2 = previewSize.height;
                try {
                    if (this.f2910c) {
                        bArr = new byte[this.f2909b.length];
                        for (int i3 = 0; i3 < i2; i3++) {
                            for (int i4 = 0; i4 < i; i4++) {
                                bArr[(((i4 * i2) + i2) - i3) - 1] = this.f2909b[(i3 * i) + i4];
                            }
                        }
                    } else {
                        i = i2;
                        i2 = i;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                i2 = 0;
            }
        } catch (Exception e4) {
            e = e4;
            i2 = 0;
            i = 0;
        }
        try {
            return qRCodeView.a(bArr, i2, i, false);
        } catch (Exception e5) {
            e = e5;
            i = i2;
            i2 = i;
            e.printStackTrace();
            if (!(i == 0 || i2 == 0)) {
                try {
                    a.a("识别失败重试");
                    return qRCodeView.a(bArr, i, i2, true);
                } catch (Exception e6) {
                    e6.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, QRCodeView qRCodeView) {
        this.f2911d = str;
        this.f = new WeakReference<>(qRCodeView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Bitmap bitmap, QRCodeView qRCodeView) {
        this.e = bitmap;
        this.f = new WeakReference<>(qRCodeView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public e doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f2911d;
        if (str != null) {
            return qRCodeView.b(a.c(str));
        }
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            e b2 = qRCodeView.b(bitmap);
            this.e = null;
            return b2;
        }
        if (a.a()) {
            a.a("两次任务执行的时间间隔：" + (System.currentTimeMillis() - g));
            g = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        e a2 = a(qRCodeView);
        if (a.a()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (a2 == null || TextUtils.isEmpty(a2.f2912a)) {
                a.b("识别失败时间为：" + currentTimeMillis2);
            } else {
                a.a("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(e eVar) {
        QRCodeView qRCodeView = this.f.get();
        if (qRCodeView != null) {
            if (this.f2911d == null && this.e == null) {
                qRCodeView.b(eVar);
                return;
            }
            this.e = null;
            qRCodeView.a(eVar);
        }
    }
}
