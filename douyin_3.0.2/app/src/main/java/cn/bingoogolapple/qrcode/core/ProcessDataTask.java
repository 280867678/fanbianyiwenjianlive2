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
    private static long f9072g;

    /* renamed from: a */
    private Camera f9073a;

    /* renamed from: b */
    private byte[] f9074b;

    /* renamed from: c */
    private boolean f9075c;

    /* renamed from: d */
    private String f9076d;

    /* renamed from: e */
    private Bitmap f9077e;

    /* renamed from: f */
    private WeakReference<QRCodeView> f9078f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProcessDataTask(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f9073a = camera;
        this.f9074b = bArr;
        this.f9078f = new WeakReference<>(qRCodeView);
        this.f9075c = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProcessDataTask(String str, QRCodeView qRCodeView) {
        this.f9076d = str;
        this.f9078f = new WeakReference<>(qRCodeView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProcessDataTask(Bitmap bitmap, QRCodeView qRCodeView) {
        this.f9077e = bitmap;
        this.f9078f = new WeakReference<>(qRCodeView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ProcessDataTask m29640a() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m29636b() {
        if (getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.f9078f.clear();
        this.f9077e = null;
        this.f9074b = null;
    }

    /* renamed from: a */
    private ScanResult m29639a(QRCodeView qRCodeView) {
        int i;
        int i2;
        Exception e;
        byte[] bArr = this.f9074b;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f9073a.getParameters().getPreviewSize();
            i = previewSize.width;
            try {
                i2 = previewSize.height;
                try {
                    if (this.f9075c) {
                        bArr = new byte[this.f9074b.length];
                        for (int i3 = 0; i3 < i2; i3++) {
                            for (int i4 = 0; i4 < i; i4++) {
                                bArr[(((i4 * i2) + i2) - i3) - 1] = this.f9074b[(i3 * i) + i4];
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
            return qRCodeView.mo7126a(bArr, i2, i, false);
        } catch (Exception e5) {
            e = e5;
            i = i2;
            i2 = i;
            e.printStackTrace();
            if (i == 0 || i2 == 0) {
                return null;
            }
            try {
                BGAQRCodeUtil.m29662a("识别失败重试");
                return qRCodeView.mo7126a(bArr, i, i2, true);
            } catch (Exception e6) {
                e6.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public ScanResult doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f9078f.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f9076d;
        if (str != null) {
            return qRCodeView.mo7125b(BGAQRCodeUtil.m29653c(str));
        }
        Bitmap bitmap = this.f9077e;
        if (bitmap != null) {
            ScanResult b = qRCodeView.mo7125b(bitmap);
            this.f9077e = null;
            return b;
        }
        if (BGAQRCodeUtil.m29669a()) {
            BGAQRCodeUtil.m29662a("两次任务执行的时间间隔：" + (System.currentTimeMillis() - f9072g));
            f9072g = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        ScanResult a = m29639a(qRCodeView);
        if (BGAQRCodeUtil.m29669a()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (a == null || TextUtils.isEmpty(a.f9079a)) {
                BGAQRCodeUtil.m29655b("识别失败时间为：" + currentTimeMillis2);
            } else {
                BGAQRCodeUtil.m29662a("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(ScanResult eVar) {
        QRCodeView qRCodeView = this.f9078f.get();
        if (qRCodeView != null) {
            if (this.f9076d == null && this.f9077e == null) {
                qRCodeView.m29715a(eVar);
                return;
            }
            this.f9077e = null;
            qRCodeView.m29708b(eVar);
        }
    }
}
