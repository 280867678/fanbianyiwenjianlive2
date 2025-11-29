package p062d.p063a.p064a.p065a;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import java.lang.ref.WeakReference;

/* renamed from: d.a.a.a.c */
/* loaded from: classes.dex */
public class ProcessDataTask extends AsyncTask<Void, Void, ScanResult> {

    /* renamed from: g */
    public static long f11707g;

    /* renamed from: a */
    public Camera f11708a;

    /* renamed from: b */
    public byte[] f11709b;

    /* renamed from: c */
    public boolean f11710c;

    /* renamed from: d */
    public String f11711d;

    /* renamed from: e */
    public Bitmap f11712e;

    /* renamed from: f */
    public WeakReference<QRCodeView> f11713f;

    public ProcessDataTask(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f11708a = camera;
        this.f11709b = bArr;
        this.f11713f = new WeakReference<>(qRCodeView);
        this.f11710c = z;
    }

    /* renamed from: a */
    public ProcessDataTask m11030a() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        this.f11713f.clear();
        this.f11712e = null;
        this.f11709b = null;
    }

    /* renamed from: a */
    public final ScanResult m11029a(QRCodeView qRCodeView) {
        int i;
        int i2;
        Exception e;
        byte[] bArr = this.f11709b;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f11708a.getParameters().getPreviewSize();
            i = previewSize.width;
            try {
                i2 = previewSize.height;
                try {
                    if (this.f11710c) {
                        bArr = new byte[this.f11709b.length];
                        for (int i3 = 0; i3 < i2; i3++) {
                            for (int i4 = 0; i4 < i; i4++) {
                                bArr[(((i4 * i2) + i2) - i3) - 1] = this.f11709b[(i3 * i) + i4];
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
            return qRCodeView.mo21454a(bArr, i2, i, false);
        } catch (Exception e5) {
            e = e5;
            i = i2;
            i2 = i;
            e.printStackTrace();
            if (!(i == 0 || i2 == 0)) {
                try {
                    BGAQRCodeUtil.m11046a("识别失败重试");
                    return qRCodeView.mo21454a(bArr, i, i2, true);
                } catch (Exception e6) {
                    e6.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public ScanResult doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f11713f.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f11711d;
        if (str != null) {
            return qRCodeView.mo21456a(BGAQRCodeUtil.m11038c(str));
        }
        Bitmap bitmap = this.f11712e;
        if (bitmap != null) {
            ScanResult a = qRCodeView.mo21456a(bitmap);
            this.f11712e = null;
            return a;
        }
        if (BGAQRCodeUtil.m11053a()) {
            BGAQRCodeUtil.m11046a("两次任务执行的时间间隔：" + (System.currentTimeMillis() - f11707g));
            f11707g = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        ScanResult a2 = m11029a(qRCodeView);
        if (BGAQRCodeUtil.m11053a()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (a2 == null || TextUtils.isEmpty(a2.f11714a)) {
                BGAQRCodeUtil.m11040b("识别失败时间为：" + currentTimeMillis2);
            } else {
                BGAQRCodeUtil.m11046a("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return a2;
    }

    /* renamed from: a */
    public void onPostExecute(ScanResult dVar) {
        QRCodeView qRCodeView = this.f11713f.get();
        if (qRCodeView != null) {
            if (this.f11711d == null && this.f11712e == null) {
                qRCodeView.m21476b(dVar);
                return;
            }
            this.f11712e = null;
            qRCodeView.m21481a(dVar);
        }
    }
}
