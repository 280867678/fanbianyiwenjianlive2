package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@WorkerThread
/* renamed from: com.google.android.gms.measurement.internal.hj */
/* loaded from: classes.dex */
public final class RunnableC3684hj implements Runnable {

    /* renamed from: a */
    private final URL f21134a;

    /* renamed from: c */
    private final AbstractC3680hf f21136c;

    /* renamed from: d */
    private final String f21137d;

    /* renamed from: f */
    private final /* synthetic */ C3682hh f21139f;

    /* renamed from: b */
    private final byte[] f21135b = null;

    /* renamed from: e */
    private final Map<String, String> f21138e = null;

    public RunnableC3684hj(C3682hh hhVar, String str, URL url, byte[] bArr, Map<String, String> map, AbstractC3680hf hfVar) {
        this.f21139f = hhVar;
        C2793aa.m19048a(str);
        C2793aa.m19050a(url);
        C2793aa.m19050a(hfVar);
        this.f21134a = url;
        this.f21136c = hfVar;
        this.f21137d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r7 = this;
            com.google.android.gms.measurement.internal.hh r0 = r7.f21139f
            r0.mo15666i()
            r0 = 0
            r1 = 0
            com.google.android.gms.measurement.internal.hh r2 = r7.f21139f     // Catch: all -> 0x006a, IOException -> 0x0077
            java.net.URL r3 = r7.f21134a     // Catch: all -> 0x006a, IOException -> 0x0077
            java.net.HttpURLConnection r2 = r2.m16139a(r3)     // Catch: all -> 0x006a, IOException -> 0x0077
            java.util.Map<java.lang.String, java.lang.String> r3 = r7.f21138e     // Catch: all -> 0x0064, IOException -> 0x0067
            if (r3 == 0) goto L_0x0039
            java.util.Map<java.lang.String, java.lang.String> r3 = r7.f21138e     // Catch: all -> 0x0064, IOException -> 0x0067
            java.util.Set r3 = r3.entrySet()     // Catch: all -> 0x0064, IOException -> 0x0067
            java.util.Iterator r3 = r3.iterator()     // Catch: all -> 0x0064, IOException -> 0x0067
        L_0x001d:
            boolean r4 = r3.hasNext()     // Catch: all -> 0x0064, IOException -> 0x0067
            if (r4 == 0) goto L_0x0039
            java.lang.Object r4 = r3.next()     // Catch: all -> 0x0064, IOException -> 0x0067
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: all -> 0x0064, IOException -> 0x0067
            java.lang.Object r5 = r4.getKey()     // Catch: all -> 0x0064, IOException -> 0x0067
            java.lang.String r5 = (java.lang.String) r5     // Catch: all -> 0x0064, IOException -> 0x0067
            java.lang.Object r4 = r4.getValue()     // Catch: all -> 0x0064, IOException -> 0x0067
            java.lang.String r4 = (java.lang.String) r4     // Catch: all -> 0x0064, IOException -> 0x0067
            r2.addRequestProperty(r5, r4)     // Catch: all -> 0x0064, IOException -> 0x0067
            goto L_0x001d
        L_0x0039:
            int r1 = r2.getResponseCode()     // Catch: all -> 0x0064, IOException -> 0x0067
            java.util.Map r3 = r2.getHeaderFields()     // Catch: all -> 0x005c, IOException -> 0x0060
            com.google.android.gms.measurement.internal.hh r4 = r7.f21139f     // Catch: all -> 0x0050, IOException -> 0x0056
            byte[] r4 = com.google.android.gms.measurement.internal.C3682hh.m16141a(r4, r2)     // Catch: all -> 0x0050, IOException -> 0x0056
            if (r2 == 0) goto L_0x004c
            r2.disconnect()
        L_0x004c:
            r7.m16136b(r1, r0, r4, r3)
            return
        L_0x0050:
            r4 = move-exception
            r6 = r4
            r4 = r1
            r1 = r3
            r3 = r6
            goto L_0x006e
        L_0x0056:
            r4 = move-exception
            r6 = r4
            r4 = r1
            r1 = r3
            r3 = r6
            goto L_0x007b
        L_0x005c:
            r3 = move-exception
            r4 = r1
            r1 = r0
            goto L_0x006e
        L_0x0060:
            r3 = move-exception
            r4 = r1
            r1 = r0
            goto L_0x007b
        L_0x0064:
            r3 = move-exception
            r1 = r0
            goto L_0x006d
        L_0x0067:
            r3 = move-exception
            r1 = r0
            goto L_0x007a
        L_0x006a:
            r3 = move-exception
            r1 = r0
            r2 = r1
        L_0x006d:
            r4 = 0
        L_0x006e:
            if (r2 == 0) goto L_0x0073
            r2.disconnect()
        L_0x0073:
            r7.m16136b(r4, r0, r0, r1)
            throw r3
        L_0x0077:
            r3 = move-exception
            r1 = r0
            r2 = r1
        L_0x007a:
            r4 = 0
        L_0x007b:
            if (r2 == 0) goto L_0x0080
            r2.disconnect()
        L_0x0080:
            r7.m16136b(r4, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.RunnableC3684hj.run():void");
    }

    /* renamed from: b */
    private final void m16136b(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.f21139f.mo15689E_().m16361a(new Runnable(this, i, exc, bArr, map) { // from class: com.google.android.gms.measurement.internal.hi

            /* renamed from: a */
            private final RunnableC3684hj f21129a;

            /* renamed from: b */
            private final int f21130b;

            /* renamed from: c */
            private final Exception f21131c;

            /* renamed from: d */
            private final byte[] f21132d;

            /* renamed from: e */
            private final Map f21133e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21129a = this;
                this.f21130b = i;
                this.f21131c = exc;
                this.f21132d = bArr;
                this.f21133e = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f21129a.m16137a(this.f21130b, this.f21131c, this.f21132d, this.f21133e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m16137a(int i, Exception exc, byte[] bArr, Map map) {
        this.f21136c.mo16142a(this.f21137d, i, exc, bArr, map);
    }
}
