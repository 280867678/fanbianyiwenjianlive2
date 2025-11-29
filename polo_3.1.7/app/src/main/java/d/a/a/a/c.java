package d.a.a.a;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import java.lang.ref.WeakReference;

/* compiled from: ProcessDataTask.java */
/* loaded from: classes.dex */
public class c extends AsyncTask<Void, Void, d> {

    /* renamed from: g  reason: collision with root package name */
    public static long f7498g;

    /* renamed from: a  reason: collision with root package name */
    public Camera f7499a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f7500b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7501c;

    /* renamed from: d  reason: collision with root package name */
    public String f7502d;

    /* renamed from: e  reason: collision with root package name */
    public Bitmap f7503e;

    /* renamed from: f  reason: collision with root package name */
    public WeakReference<QRCodeView> f7504f;

    public c(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f7499a = camera;
        this.f7500b = bArr;
        this.f7504f = new WeakReference<>(qRCodeView);
        this.f7501c = z;
    }

    public c a() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        this.f7504f.clear();
        this.f7503e = null;
        this.f7500b = null;
    }

    public final d a(QRCodeView qRCodeView) {
        int i2;
        int i3;
        Exception e2;
        byte[] bArr = this.f7500b;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f7499a.getParameters().getPreviewSize();
            i2 = previewSize.width;
            try {
                i3 = previewSize.height;
                try {
                    if (this.f7501c) {
                        bArr = new byte[this.f7500b.length];
                        for (int i4 = 0; i4 < i3; i4++) {
                            for (int i5 = 0; i5 < i2; i5++) {
                                bArr[(((i5 * i3) + i3) - i4) - 1] = this.f7500b[(i4 * i2) + i5];
                            }
                        }
                    } else {
                        i2 = i3;
                        i3 = i2;
                    }
                } catch (Exception e3) {
                    e2 = e3;
                }
            } catch (Exception e4) {
                e2 = e4;
                i3 = 0;
            }
        } catch (Exception e5) {
            e2 = e5;
            i3 = 0;
            i2 = 0;
        }
        try {
            return qRCodeView.a(bArr, i3, i2, false);
        } catch (Exception e6) {
            e2 = e6;
            i2 = i3;
            i3 = i2;
            e2.printStackTrace();
            if (!(i2 == 0 || i3 == 0)) {
                try {
                    a.a("识别失败重试");
                    return qRCodeView.a(bArr, i2, i3, true);
                } catch (Exception e7) {
                    e7.printStackTrace();
                    return null;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public d doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f7504f.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f7502d;
        if (str != null) {
            return qRCodeView.a(a.c(str));
        }
        Bitmap bitmap = this.f7503e;
        if (bitmap != null) {
            d a2 = qRCodeView.a(bitmap);
            this.f7503e = null;
            return a2;
        }
        if (a.a()) {
            a.a("两次任务执行的时间间隔：" + (System.currentTimeMillis() - f7498g));
            f7498g = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        d a3 = a(qRCodeView);
        if (a.a()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (a3 == null || TextUtils.isEmpty(a3.f7505a)) {
                a.b("识别失败时间为：" + currentTimeMillis2);
            } else {
                a.a("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return a3;
    }

    /* renamed from: a */
    public void onPostExecute(d dVar) {
        QRCodeView qRCodeView = this.f7504f.get();
        if (qRCodeView != null) {
            if (this.f7502d == null && this.f7503e == null) {
                qRCodeView.b(dVar);
                return;
            }
            this.f7503e = null;
            qRCodeView.a(dVar);
        }
    }
}
