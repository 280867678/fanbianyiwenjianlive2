package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@WorkerThread
/* renamed from: com.google.android.gms.measurement.internal.hj */
/* loaded from: classes.dex */
public final class RunnableC4047hj implements Runnable {

    /* renamed from: a */
    private final URL f23160a;

    /* renamed from: c */
    private final AbstractC4043hf f23162c;

    /* renamed from: d */
    private final String f23163d;

    /* renamed from: f */
    private final /* synthetic */ C4045hh f23165f;

    /* renamed from: b */
    private final byte[] f23161b = null;

    /* renamed from: e */
    private final Map<String, String> f23164e = null;

    public RunnableC4047hj(C4045hh hhVar, String str, URL url, byte[] bArr, Map<String, String> map, AbstractC4043hf hfVar) {
        this.f23165f = hhVar;
        C3156aa.m21633a(str);
        C3156aa.m21635a(url);
        C3156aa.m21635a(hfVar);
        this.f23160a = url;
        this.f23162c = hfVar;
        this.f23163d = str;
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
            com.google.android.gms.measurement.internal.hh r0 = r7.f23165f
            r0.mo18252i()
            r0 = 0
            r1 = 0
            com.google.android.gms.measurement.internal.hh r2 = r7.f23165f     // Catch: all -> 0x006a, IOException -> 0x0077
            java.net.URL r3 = r7.f23160a     // Catch: all -> 0x006a, IOException -> 0x0077
            java.net.HttpURLConnection r2 = r2.m18724a(r3)     // Catch: all -> 0x006a, IOException -> 0x0077
            java.util.Map<java.lang.String, java.lang.String> r3 = r7.f23164e     // Catch: all -> 0x0064, IOException -> 0x0067
            if (r3 == 0) goto L_0x0039
            java.util.Map<java.lang.String, java.lang.String> r3 = r7.f23164e     // Catch: all -> 0x0064, IOException -> 0x0067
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
            com.google.android.gms.measurement.internal.hh r4 = r7.f23165f     // Catch: all -> 0x0050, IOException -> 0x0056
            byte[] r4 = com.google.android.gms.measurement.internal.C4045hh.m18726a(r4, r2)     // Catch: all -> 0x0050, IOException -> 0x0056
            if (r2 == 0) goto L_0x004c
            r2.disconnect()
        L_0x004c:
            r7.m18721b(r1, r0, r4, r3)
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
            r7.m18721b(r4, r0, r0, r1)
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
            r7.m18721b(r4, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.RunnableC4047hj.run():void");
    }

    /* renamed from: b */
    private final void m18721b(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.f23165f.mo18275D_().m18946a(new Runnable(this, i, exc, bArr, map) { // from class: com.google.android.gms.measurement.internal.hi

            /* renamed from: a */
            private final RunnableC4047hj f23155a;

            /* renamed from: b */
            private final int f23156b;

            /* renamed from: c */
            private final Exception f23157c;

            /* renamed from: d */
            private final byte[] f23158d;

            /* renamed from: e */
            private final Map f23159e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23155a = this;
                this.f23156b = i;
                this.f23157c = exc;
                this.f23158d = bArr;
                this.f23159e = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f23155a.m18722a(this.f23156b, this.f23157c, this.f23158d, this.f23159e);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m18722a(int i, Exception exc, byte[] bArr, Map map) {
        this.f23162c.mo18727a(this.f23163d, i, exc, bArr, map);
    }
}
