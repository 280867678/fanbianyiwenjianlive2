package p272cn.bingoogolapple.qrcode.core;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cn.bingoogolapple.qrcode.core.d */
/* loaded from: classes.dex */
public class AsyncTaskC3235d extends AsyncTask<Void, Void, C3239h> {

    /* renamed from: a */
    private static long f13379a;

    /* renamed from: b */
    private Camera f13380b;

    /* renamed from: c */
    private byte[] f13381c;

    /* renamed from: d */
    private boolean f13382d;

    /* renamed from: e */
    private String f13383e;

    /* renamed from: f */
    private Bitmap f13384f;

    /* renamed from: g */
    private WeakReference<QRCodeView> f13385g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3235d(Camera camera, byte[] bArr, QRCodeView qRCodeView, boolean z) {
        this.f13380b = camera;
        this.f13381c = bArr;
        this.f13385g = new WeakReference<>(qRCodeView);
        this.f13382d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3235d(String str, QRCodeView qRCodeView) {
        this.f13383e = str;
        this.f13385g = new WeakReference<>(qRCodeView);
    }

    /* renamed from: e */
    private C3239h m15143e(QRCodeView qRCodeView) {
        Exception e;
        int i;
        int i2;
        byte[] bArr = this.f13381c;
        if (bArr == null) {
            return null;
        }
        try {
            Camera.Size previewSize = this.f13380b.getParameters().getPreviewSize();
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
            if (this.f13382d) {
                bArr = new byte[this.f13381c.length];
                for (int i3 = 0; i3 < i; i3++) {
                    for (int i4 = 0; i4 < i2; i4++) {
                        bArr[(((i4 * i) + i) - i3) - 1] = this.f13381c[(i3 * i2) + i4];
                    }
                }
                i2 = i;
                i = i2;
            }
            return qRCodeView.mo10759p(bArr, i2, i, false);
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            if (i2 != 0 && i != 0) {
                try {
                    C3232a.m15124e("识别失败重试");
                    return qRCodeView.mo10759p(bArr, i2, i, true);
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
    public void mo10851a() {
        if (getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public C3239h doInBackground(Void... voidArr) {
        QRCodeView qRCodeView = this.f13385g.get();
        if (qRCodeView == null) {
            return null;
        }
        String str = this.f13383e;
        if (str != null) {
            return qRCodeView.mo10756o(C3232a.m15128i(str));
        }
        Bitmap bitmap = this.f13384f;
        if (bitmap != null) {
            C3239h mo10756o = qRCodeView.mo10756o(bitmap);
            this.f13384f = null;
            return mo10756o;
        }
        if (C3232a.m15131l()) {
            C3232a.m15124e("两次任务执行的时间间隔：" + (System.currentTimeMillis() - f13379a));
            f13379a = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis();
        C3239h m15143e = m15143e(qRCodeView);
        if (C3232a.m15131l()) {
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (m15143e == null || TextUtils.isEmpty(m15143e.f13424a)) {
                C3232a.m15127h("识别失败时间为：" + currentTimeMillis2);
            } else {
                C3232a.m15124e("识别成功时间为：" + currentTimeMillis2);
            }
        }
        return m15143e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(C3239h c3239h) {
        QRCodeView qRCodeView = this.f13385g.get();
        if (qRCodeView == null) {
            return;
        }
        if (this.f13383e == null && this.f13384f == null) {
            qRCodeView.mo10754m(c3239h);
            return;
        }
        this.f13384f = null;
        qRCodeView.mo10753l(c3239h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public AsyncTaskC3235d mo10854d() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return this;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.f13385g.clear();
        this.f13384f = null;
        this.f13381c = null;
    }
}
