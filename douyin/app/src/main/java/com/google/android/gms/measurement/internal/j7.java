package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@WorkerThread
/* loaded from: classes.dex */
public final class j7 implements Runnable {
    private final URL o0;
    private final f7 q0;
    private final String r0;
    private final /* synthetic */ h7 t0;
    private final byte[] p0 = null;
    private final Map<String, String> s0 = null;

    public j7(h7 h7Var, String str, URL url, byte[] bArr, Map<String, String> map, f7 f7Var) {
        this.t0 = h7Var;
        a0.b(str);
        a0.a(url);
        a0.a(f7Var);
        this.o0 = url;
        this.q0 = f7Var;
        this.r0 = str;
    }

    private final void b(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.t0.a().a(new Runnable(this, i, exc, bArr, map) { // from class: com.google.android.gms.measurement.internal.i7
            private final j7 o0;
            private final int p0;
            private final Exception q0;
            private final byte[] r0;
            private final Map s0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.o0 = this;
                this.p0 = i;
                this.q0 = exc;
                this.r0 = bArr;
                this.s0 = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.o0.a(this.p0, this.q0, this.r0, this.s0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(int i, Exception exc, byte[] bArr, Map map) {
        this.q0.a(this.r0, i, exc, bArr, map);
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
            com.google.android.gms.measurement.internal.h7 r0 = r7.t0
            r0.e()
            r0 = 0
            r1 = 0
            com.google.android.gms.measurement.internal.h7 r2 = r7.t0     // Catch: all -> 0x006a, IOException -> 0x0077
            java.net.URL r3 = r7.o0     // Catch: all -> 0x006a, IOException -> 0x0077
            java.net.HttpURLConnection r2 = r2.a(r3)     // Catch: all -> 0x006a, IOException -> 0x0077
            java.util.Map<java.lang.String, java.lang.String> r3 = r7.s0     // Catch: all -> 0x0064, IOException -> 0x0067
            if (r3 == 0) goto L_0x0039
            java.util.Map<java.lang.String, java.lang.String> r3 = r7.s0     // Catch: all -> 0x0064, IOException -> 0x0067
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
            com.google.android.gms.measurement.internal.h7 r4 = r7.t0     // Catch: all -> 0x0050, IOException -> 0x0056
            byte[] r4 = com.google.android.gms.measurement.internal.h7.a(r4, r2)     // Catch: all -> 0x0050, IOException -> 0x0056
            if (r2 == 0) goto L_0x004c
            r2.disconnect()
        L_0x004c:
            r7.b(r1, r0, r4, r3)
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
            r7.b(r4, r0, r0, r1)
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
            r7.b(r4, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.j7.run():void");
    }
}
