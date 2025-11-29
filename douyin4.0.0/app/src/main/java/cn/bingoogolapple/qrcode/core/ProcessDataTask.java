package cn.bingoogolapple.qrcode.core;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* renamed from: cn.bingoogolapple.qrcode.core.d */
/* loaded from: classes.dex */
class ProcessDataTask extends AsyncTask<Void, Void, ScanResult> {

    /* renamed from: g */
    private static long f10596g;

    /* renamed from: a */
    private Camera f10597a;

    /* renamed from: b */
    private byte[] f10598b;

    /* renamed from: c */
    private boolean f10599c;

    /* renamed from: d */
    private String f10600d;

    /* renamed from: e */
    private Bitmap f10601e;

    /* renamed from: f */
    private WeakReference<QRCodeView> f10602f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProcessDataTask(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f10597a = camera;
        this.f10598b = bArr;
        this.f10602f = new WeakReference<>(qRCodeView);
        this.f10599c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProcessDataTask(String str, QRCodeView qRCodeView) {
        this.f10600d = str;
        this.f10602f = new WeakReference<>(qRCodeView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProcessDataTask(Bitmap bitmap, QRCodeView qRCodeView) {
        this.f10601e = bitmap;
        this.f10602f = new WeakReference<>(qRCodeView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ProcessDataTask m33497a() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m33493b() {
        if (getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.f10602f.clear();
        this.f10601e = null;
        this.f10598b = null;
    }

    /* renamed from: a */
    private ScanResult m33496a(QRCodeView qRCodeView) {
        int i;
        int i2;
        Exception e;
        byte[] bArr = this.f10598b;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f10597a.getParameters().getPreviewSize();
            i = previewSize.width;
            try {
                i2 = previewSize.height;
                try {
                    if (this.f10599c) {
                        bArr = new byte[this.f10598b.length];
                        for (int i3 = 0; i3 < i2; i3++) {
                            for (int i4 = 0; i4 < i; i4++) {
                                bArr[(((i4 * i2) + i2) - i3) - 1] = this.f10598b[(i3 * i) + i4];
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
            return qRCodeView.mo7465a(bArr, i2, i, false);
        } catch (Exception e5) {
            e = e5;
            i = i2;
            i2 = i;
            e.printStackTrace();
            if (i == 0 || i2 == 0) {
                return null;
            }
            try {
                BGAQRCodeUtil.m33519a("识别失败重试");
                return qRCodeView.mo7465a(bArr, i, i2, true);
            } catch (Exception e6) {
                e6.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public ScanResult doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f10602f.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f10600d;
        if (str != null) {
            return qRCodeView.mo7464b(BGAQRCodeUtil.m33510c(str));
        }
        Bitmap bitmap = this.f10601e;
        if (bitmap != null) {
            ScanResult b = qRCodeView.mo7464b(bitmap);
            this.f10601e = null;
            return b;
        }
        if (BGAQRCodeUtil.m33526a()) {
            BGAQRCodeUtil.m33519a("两次任务执行的时间间隔：" + (System.currentTimeMillis() - f10596g));
            f10596g = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        ScanResult a = m33496a(qRCodeView);
        if (BGAQRCodeUtil.m33526a()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (a == null || TextUtils.isEmpty(a.f10603a)) {
                BGAQRCodeUtil.m33512b("识别失败时间为：" + currentTimeMillis2);
            } else {
                BGAQRCodeUtil.m33519a("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(ScanResult eVar) {
        QRCodeView qRCodeView = this.f10602f.get();
        if (qRCodeView != null) {
            if (this.f10600d == null && this.f10601e == null) {
                qRCodeView.m33572a(eVar);
                return;
            }
            this.f10601e = null;
            qRCodeView.m33565b(eVar);
        }
    }
}
