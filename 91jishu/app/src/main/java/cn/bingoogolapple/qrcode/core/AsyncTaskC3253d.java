package cn.bingoogolapple.qrcode.core;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cn.bingoogolapple.qrcode.core.d */
/* loaded from: classes.dex */
public class AsyncTaskC3253d extends AsyncTask<Void, Void, C3257h> {

    /* renamed from: a */
    private static long f13385a;

    /* renamed from: b */
    private Camera f13386b;

    /* renamed from: c */
    private byte[] f13387c;

    /* renamed from: d */
    private boolean f13388d;

    /* renamed from: e */
    private String f13389e;

    /* renamed from: f */
    private Bitmap f13390f;

    /* renamed from: g */
    private WeakReference<QRCodeView> f13391g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3253d(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f13386b = camera;
        this.f13387c = bArr;
        this.f13391g = new WeakReference<>(qRCodeView);
        this.f13388d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3253d(String str, QRCodeView qRCodeView) {
        this.f13389e = str;
        this.f13391g = new WeakReference<>(qRCodeView);
    }

    /* renamed from: e */
    private C3257h m14647e(QRCodeView qRCodeView) {
        Exception e;
        int i;
        int i2;
        byte[] bArr = this.f13387c;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f13386b.getParameters().getPreviewSize();
            i2 = previewSize.width;
            try {
                i = previewSize.height;
            } catch (Exception e2) {
                e = e2;
                i = 0;
            }
        } catch (Exception e3) {
            e = e3;
            i = 0;
            i2 = 0;
        }
        try {
            if (this.f13388d) {
                bArr = new byte[this.f13387c.length];
                for (int i3 = 0; i3 < i; i3++) {
                    for (int i4 = 0; i4 < i2; i4++) {
                        bArr[(((i4 * i) + i) - i3) - 1] = this.f13387c[(i3 * i2) + i4];
                    }
                }
                i2 = i;
                i = i2;
            }
            return qRCodeView.mo14644p(bArr, i2, i, false);
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            if (i2 != 0 && i != 0) {
                try {
                    C3250a.m14670e("识别失败重试");
                    return qRCodeView.mo14644p(bArr, i2, i, true);
                } catch (Exception e5) {
                    e5.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14651a() {
        if (getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public C3257h doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f13391g.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f13389e;
        if (str != null) {
            return qRCodeView.mo14645o(C3250a.m14666i(str));
        }
        Bitmap bitmap = this.f13390f;
        if (bitmap != null) {
            C3257h mo14645o = qRCodeView.mo14645o(bitmap);
            this.f13390f = null;
            return mo14645o;
        }
        if (C3250a.m14663l()) {
            C3250a.m14670e("两次任务执行的时间间隔：" + (System.currentTimeMillis() - f13385a));
            f13385a = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        C3257h m14647e = m14647e(qRCodeView);
        if (C3250a.m14663l()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (m14647e == null || TextUtils.isEmpty(m14647e.f13430a)) {
                C3250a.m14667h("识别失败时间为：" + currentTimeMillis2);
            } else {
                C3250a.m14670e("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return m14647e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(C3257h c3257h) {
        QRCodeView qRCodeView = this.f13391g.get();
        if (qRCodeView == null) {
            return;
        }
        if (this.f13389e == null && this.f13390f == null) {
            qRCodeView.m14702m(c3257h);
            return;
        }
        this.f13390f = null;
        qRCodeView.m14703l(c3257h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public AsyncTaskC3253d m14648d() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.f13391g.clear();
        this.f13390f = null;
        this.f13387c = null;
    }
}
