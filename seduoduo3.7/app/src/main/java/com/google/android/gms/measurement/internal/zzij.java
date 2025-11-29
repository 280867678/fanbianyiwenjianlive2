package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@WorkerThread
/* loaded from: classes.dex */
public final class zzij implements Runnable {

    /* renamed from: a */
    public final URL f21728a;

    /* renamed from: c */
    public final zzig f21730c;

    /* renamed from: d */
    public final String f21731d;

    /* renamed from: f */
    public final /* synthetic */ zzih f21733f;

    /* renamed from: b */
    public final byte[] f21729b = null;

    /* renamed from: e */
    public final Map<String, String> f21732e = null;

    public zzij(zzih zzihVar, String str, URL url, byte[] bArr, Map<String, String> map, zzig zzigVar) {
        this.f21733f = zzihVar;
        Preconditions.m24851b(str);
        Preconditions.m24858a(url);
        Preconditions.m24858a(zzigVar);
        this.f21728a = url;
        this.f21730c = zzigVar;
        this.f21731d = str;
    }

    /* renamed from: a */
    public final /* synthetic */ void m22267a(int i, Exception exc, byte[] bArr, Map map) {
        this.f21730c.mo22272a(this.f21731d, i, exc, bArr, map);
    }

    /* renamed from: b */
    public final void m22266b(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.f21733f.mo22087g().m22446a(new Runnable(this, i, exc, bArr, map) { // from class: com.google.android.gms.measurement.internal.zzii

            /* renamed from: a */
            public final zzij f21723a;

            /* renamed from: b */
            public final int f21724b;

            /* renamed from: c */
            public final Exception f21725c;

            /* renamed from: d */
            public final byte[] f21726d;

            /* renamed from: e */
            public final Map f21727e;

            {
                this.f21723a = this;
                this.f21724b = i;
                this.f21725c = exc;
                this.f21726d = bArr;
                this.f21727e = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f21723a.m22267a(this.f21724b, this.f21725c, this.f21726d, this.f21727e);
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() {
        IOException e;
        Map<String, List<String>> map;
        HttpURLConnection httpURLConnection;
        Throwable th;
        byte[] a;
        this.f21733f.mo22343b();
        int i = 0;
        try {
            httpURLConnection = this.f21733f.m22269a(this.f21728a);
            try {
                i = httpURLConnection.getResponseCode();
                map = httpURLConnection.getHeaderFields();
                try {
                    zzih zzihVar = this.f21733f;
                    a = zzih.m22270a(httpURLConnection);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    m22266b(i, null, a, map);
                } catch (IOException e2) {
                    e = e2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    m22266b(i, e, null, map);
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    m22266b(i, null, null, map);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                map = null;
            } catch (Throwable th3) {
                th = th3;
                map = null;
            }
        } catch (IOException e4) {
            e = e4;
            httpURLConnection = null;
            map = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
            map = null;
        }
    }
}
