package com.vivo.push.p424g;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.vivo.push.p420c.C4592y;
import com.vivo.push.p423f.InsideNotificationItem;
import java.util.List;

/* renamed from: com.vivo.push.g.p */
/* loaded from: classes2.dex */
public final class ImageDownTask extends AsyncTask<String, Void, List<Bitmap>> {

    /* renamed from: a */
    private Context f19254a;

    /* renamed from: b */
    private InsideNotificationItem f19255b;

    /* renamed from: c */
    private long f19256c;

    /* renamed from: d */
    private boolean f19257d;

    /* renamed from: e */
    private int f19258e = 0;

    /* renamed from: f */
    private C4592y.AbstractC4593a f19259f;

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(List<Bitmap> list) {
        List<Bitmap> list2 = list;
        super.onPostExecute(list2);
        C4598s.m5123c("ImageDownTask", "onPostExecute");
        if (this.f19255b != null) {
            SharePreferenceManager.m5224b().m5179a("com.vivo.push.notify_key", this.f19256c);
            NotifyAdapterUtil.m5198a(this.f19254a, list2, this.f19255b, this.f19256c, this.f19258e, this.f19259f);
        }
    }

    public ImageDownTask(Context context, InsideNotificationItem aVar, long j, boolean z, C4592y.AbstractC4593a aVar2) {
        this.f19254a = context;
        this.f19255b = aVar;
        this.f19256c = j;
        this.f19257d = z;
        this.f19259f = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
        if (r4 == null) goto L_0x00a3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0094, code lost:
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
        if (r4 == null) goto L_0x00a3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
        r5 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<android.graphics.Bitmap> doInBackground(java.lang.String... r10) {
        /*
            r9 = this;
            android.content.Context r0 = r9.f19254a
            com.vivo.push.d.a r0 = com.vivo.push.p421d.ClientConfigManagerImpl.m5316a(r0)
            int r0 = r0.m5314c()
            r9.f19258e = r0
            boolean r0 = r9.f19257d
            r1 = 0
            if (r0 != 0) goto L_0x0019
            java.lang.String r10 = "ImageDownTask"
            java.lang.String r0 = "bitmap is not display by forbid net"
            com.vivo.push.p424g.C4598s.m5122d(r10, r0)
            return r1
        L_0x0019:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2 = 0
            r3 = 0
        L_0x0020:
            r4 = 2
            if (r3 >= r4) goto L_0x00b9
            r4 = r10[r3]
            java.lang.String r5 = "ImageDownTask"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "imgUrl="
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r7 = " i="
            r6.append(r7)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            com.vivo.push.p424g.C4598s.m5122d(r5, r6)
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L_0x00b0
            java.net.URL r5 = new java.net.URL     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            r5.<init>(r4)     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            java.net.URLConnection r4 = r5.openConnection()     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            r5 = 30000(0x7530, float:4.2039E-41)
            r4.setConnectTimeout(r5)     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            r5 = 1
            r4.setDoInput(r5)     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            r4.setUseCaches(r2)     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            r4.connect()     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            int r5 = r4.getResponseCode()     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            java.lang.String r6 = "ImageDownTask"
            java.lang.String r7 = "code="
            java.lang.String r8 = java.lang.String.valueOf(r5)     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            java.lang.String r7 = r7.concat(r8)     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            com.vivo.push.p424g.C4598s.m5123c(r6, r7)     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 != r6) goto L_0x0080
            java.io.InputStream r4 = r4.getInputStream()     // Catch: all -> 0x0088, IOException -> 0x008a, MalformedURLException -> 0x0098
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r4)     // Catch: IOException -> 0x008b, MalformedURLException -> 0x0099, all -> 0x00a8
            goto L_0x0082
        L_0x0080:
            r4 = r1
            r5 = r4
        L_0x0082:
            if (r4 == 0) goto L_0x00a4
            r4.close()     // Catch: Exception -> 0x00a4
            goto L_0x00a4
        L_0x0088:
            r10 = move-exception
            goto L_0x00aa
        L_0x008a:
            r4 = r1
        L_0x008b:
            java.lang.String r5 = "ImageDownTask"
            java.lang.String r6 = "IOException"
            com.vivo.push.p424g.C4598s.m5133a(r5, r6)     // Catch: all -> 0x00a8
            if (r4 == 0) goto L_0x00a3
        L_0x0094:
            r4.close()     // Catch: Exception -> 0x00a3
            goto L_0x00a3
        L_0x0098:
            r4 = r1
        L_0x0099:
            java.lang.String r5 = "ImageDownTask"
            java.lang.String r6 = "MalformedURLException"
            com.vivo.push.p424g.C4598s.m5133a(r5, r6)     // Catch: all -> 0x00a8
            if (r4 == 0) goto L_0x00a3
            goto L_0x0094
        L_0x00a3:
            r5 = r1
        L_0x00a4:
            r0.add(r5)
            goto L_0x00b5
        L_0x00a8:
            r10 = move-exception
            r1 = r4
        L_0x00aa:
            if (r1 == 0) goto L_0x00af
            r1.close()     // Catch: Exception -> 0x00af
        L_0x00af:
            throw r10
        L_0x00b0:
            if (r3 != 0) goto L_0x00b5
            r0.add(r1)
        L_0x00b5:
            int r3 = r3 + 1
            goto L_0x0020
        L_0x00b9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.p424g.ImageDownTask.doInBackground(java.lang.String[]):java.util.List");
    }
}
