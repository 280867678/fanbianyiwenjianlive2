package cn.bingoogolapple.qrcode.core;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cn.bingoogolapple.qrcode.core.d */
/* loaded from: classes.dex */
public class AsyncTaskC3314d extends AsyncTask<Void, Void, C3318h> {

    /* renamed from: a */
    private static long f13527a;

    /* renamed from: b */
    private Camera f13528b;

    /* renamed from: c */
    private byte[] f13529c;

    /* renamed from: d */
    private boolean f13530d;

    /* renamed from: e */
    private String f13531e;

    /* renamed from: f */
    private Bitmap f13532f;

    /* renamed from: g */
    private WeakReference<QRCodeView> f13533g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3314d(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f13528b = camera;
        this.f13529c = bArr;
        this.f13533g = new WeakReference<>(qRCodeView);
        this.f13530d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3314d(String str, QRCodeView qRCodeView) {
        this.f13531e = str;
        this.f13533g = new WeakReference<>(qRCodeView);
    }

    /* renamed from: e */
    private C3318h m15584e(QRCodeView qRCodeView) {
        Exception e;
        int i;
        int i2;
        byte[] bArr = this.f13529c;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f13528b.getParameters().getPreviewSize();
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
            if (this.f13530d) {
                bArr = new byte[this.f13529c.length];
                for (int i3 = 0; i3 < i; i3++) {
                    for (int i4 = 0; i4 < i2; i4++) {
                        bArr[(((i4 * i) + i) - i3) - 1] = this.f13529c[(i3 * i2) + i4];
                    }
                }
                i2 = i;
                i = i2;
            }
            return qRCodeView.mo15581p(bArr, i2, i, false);
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            if (i2 != 0 && i != 0) {
                try {
                    C3311a.m15607e("识别失败重试");
                    return qRCodeView.mo15581p(bArr, i2, i, true);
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
    public void m15588a() {
        if (getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public C3318h doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f13533g.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f13531e;
        if (str != null) {
            return qRCodeView.mo15582o(C3311a.m15603i(str));
        }
        Bitmap bitmap = this.f13532f;
        if (bitmap != null) {
            C3318h mo15582o = qRCodeView.mo15582o(bitmap);
            this.f13532f = null;
            return mo15582o;
        }
        if (C3311a.m15600l()) {
            C3311a.m15607e("两次任务执行的时间间隔：" + (System.currentTimeMillis() - f13527a));
            f13527a = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        C3318h m15584e = m15584e(qRCodeView);
        if (C3311a.m15600l()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (m15584e == null || TextUtils.isEmpty(m15584e.f13572a)) {
                C3311a.m15604h("识别失败时间为：" + currentTimeMillis2);
            } else {
                C3311a.m15607e("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return m15584e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(C3318h c3318h) {
        QRCodeView qRCodeView = this.f13533g.get();
        if (qRCodeView == null) {
            return;
        }
        if (this.f13531e == null && this.f13532f == null) {
            qRCodeView.m15639m(c3318h);
            return;
        }
        this.f13532f = null;
        qRCodeView.m15640l(c3318h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public AsyncTaskC3314d m15585d() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.f13533g.clear();
        this.f13532f = null;
        this.f13529c = null;
    }
}
