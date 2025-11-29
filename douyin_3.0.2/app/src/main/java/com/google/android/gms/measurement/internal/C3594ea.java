package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.WorkerThread;
import com.blankj.utilcode.constant.TimeConstants;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ea */
/* loaded from: classes.dex */
public final class C3594ea extends AbstractC3736jh {

    /* renamed from: b */
    private final SSLSocketFactory f20806b;

    public C3594ea(C3740jl jlVar) {
        super(jlVar);
        this.f20806b = Build.VERSION.SDK_INT < 19 ? new C3751jv() : null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3736jh
    /* renamed from: a */
    protected final boolean mo15861a() {
        return false;
    }

    /* renamed from: b */
    public final boolean m16422b() {
        NetworkInfo networkInfo;
        m16022w();
        try {
            networkInfo = ((ConnectivityManager) mo15686H_().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            networkInfo = null;
        }
        return networkInfo != null && networkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public static byte[] m16424a(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            return byteArrayOutputStream.toByteArray();
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final HttpURLConnection m16423a(URL url) throws IOException {
        URLConnection openConnection = url.openConnection();
        if (openConnection instanceof HttpURLConnection) {
            SSLSocketFactory sSLSocketFactory = this.f20806b;
            if (sSLSocketFactory != null && (openConnection instanceof HttpsURLConnection)) {
                ((HttpsURLConnection) openConnection).setSSLSocketFactory(sSLSocketFactory);
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(TimeConstants.f10729c);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            return httpURLConnection;
        }
        throw new IOException("Failed to obtain HTTP connection");
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C3745jp mo15926z_() {
        return super.mo15926z_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3753jx mo15929d() {
        return super.mo15929d();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: y_ */
    public final /* bridge */ /* synthetic */ C3566d mo15927y_() {
        return super.mo15927y_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: x_ */
    public final /* bridge */ /* synthetic */ C3615ev mo15928x_() {
        return super.mo15928x_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
