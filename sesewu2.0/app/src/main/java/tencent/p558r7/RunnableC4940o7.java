package tencent.p558r7;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.o7 */
/* loaded from: classes.dex */
public final class RunnableC4940o7 implements Runnable {

    /* renamed from: a */
    public final URL f19263a;

    /* renamed from: b */
    public final String f19264b;

    /* renamed from: c */
    public final /* synthetic */ C4952p7 f19265c;

    /* renamed from: d */
    public final C4842g5 f19266d;

    public RunnableC4940o7(C4952p7 p7Var, String str, URL url, C4842g5 g5Var) {
        this.f19265c = p7Var;
        C5817h0.m2436n(str);
        Objects.requireNonNull(url, "null reference");
        this.f19263a = url;
        this.f19266d = g5Var;
        this.f19264b = str;
    }

    /* renamed from: a */
    public final void m4040a(final int i, final Exception exc, final byte[] bArr, final Map map) {
        this.f19265c.f18755a.mo4177a().m4262r(new Runnable() { // from class: tencent.r7.n7
            @Override // java.lang.Runnable
            public final void run() {
                List<ResolveInfo> queryIntentActivities;
                RunnableC4940o7 o7Var = RunnableC4940o7.this;
                int i2 = i;
                Exception exc2 = exc;
                byte[] bArr2 = bArr;
                C4866i5 i5Var = o7Var.f19266d.f18858a;
                if (!(i2 == 200 || i2 == 204)) {
                    if (i2 == 304) {
                        i2 = 304;
                    }
                    i5Var.mo4174d().f19581i.m3907c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), exc2);
                }
                if (exc2 == null) {
                    i5Var.m4158t().f19226r.m4180a(true);
                    if (bArr2 == null || bArr2.length == 0) {
                        i5Var.mo4174d().f19585m.m3909a("Deferred Deep Link response empty.");
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(new String(bArr2));
                        String optString = jSONObject.optString("deeplink", "");
                        String optString2 = jSONObject.optString("gclid", "");
                        double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                        if (TextUtils.isEmpty(optString)) {
                            i5Var.mo4174d().f19585m.m3909a("Deferred Deep Link is empty.");
                        } else {
                            C4943oa A = i5Var.m4178A();
                            C4866i5 i5Var2 = A.f18755a;
                            if (!TextUtils.isEmpty(optString) && (queryIntentActivities = A.f18755a.f18949a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) != null && !queryIntentActivities.isEmpty()) {
                                Bundle bundle = new Bundle();
                                bundle.putString("gclid", optString2);
                                bundle.putString("_cis", "ddp");
                                i5Var.f18964p.m4101p("auto", "_cmp", bundle);
                                C4943oa A2 = i5Var.m4178A();
                                if (!TextUtils.isEmpty(optString)) {
                                    try {
                                        SharedPreferences.Editor edit = A2.f18755a.f18949a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                        edit.putString("deeplink", optString);
                                        edit.putLong("timestamp", Double.doubleToRawLongBits(optDouble));
                                        if (edit.commit()) {
                                            A2.f18755a.f18949a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                        }
                                    } catch (RuntimeException e) {
                                        A2.f18755a.mo4174d().f19578f.m3908b("Failed to persist Deferred Deep Link. exception", e);
                                    }
                                }
                            }
                            i5Var.mo4174d().f19581i.m3907c("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                        }
                        return;
                    } catch (JSONException e2) {
                        i5Var.mo4174d().f19578f.m3908b("Failed to parse the Deferred Deep Link response. exception", e2);
                        return;
                    }
                }
                i5Var.mo4174d().f19581i.m3907c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), exc2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Type inference failed for: r10v0, types: [tencent.r7.o7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r10 = this;
            tencent.r7.p7 r0 = r10.f19265c
            r0.mo4267g()
            r0 = 0
            r1 = 0
            tencent.r7.p7 r2 = r10.f19265c     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            java.net.URL r3 = r10.f19263a     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            java.net.URLConnection r3 = r3.openConnection()     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            boolean r4 = r3 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            if (r4 == 0) goto L7a
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            r3.setDefaultUseCaches(r0)     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            tencent.r7.i5 r4 = r2.f18755a     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            tencent.r7.g r4 = r4.f18955g     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            r4 = 60000(0xea60, float:8.4078E-41)
            r3.setConnectTimeout(r4)     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            tencent.r7.i5 r2 = r2.f18755a     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            tencent.r7.g r2 = r2.f18955g     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            r2 = 61000(0xee48, float:8.5479E-41)
            r3.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            r3.setInstanceFollowRedirects(r0)     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            r2 = 1
            r3.setDoInput(r2)     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            int r2 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L74 java.io.IOException -> L77
            java.util.Map r4 = r3.getHeaderFields()     // Catch: java.lang.Throwable -> L6e java.io.IOException -> L71
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L62
            r5.<init>()     // Catch: java.lang.Throwable -> L62
            java.io.InputStream r6 = r3.getInputStream()     // Catch: java.lang.Throwable -> L62
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L60
        L48:
            int r8 = r6.read(r7)     // Catch: java.lang.Throwable -> L60
            if (r8 <= 0) goto L52
            r5.write(r7, r0, r8)     // Catch: java.lang.Throwable -> L60
            goto L48
        L52:
            byte[] r0 = r5.toByteArray()     // Catch: java.lang.Throwable -> L60
            r6.close()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            r3.disconnect()
            r10.m4040a(r2, r1, r0, r4)
            return
        L60:
            r0 = move-exception
            goto L64
        L62:
            r0 = move-exception
            r6 = r1
        L64:
            if (r6 == 0) goto L69
            r6.close()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
        L69:
            throw r0     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
        L6a:
            r0 = move-exception
            goto L88
        L6c:
            r0 = move-exception
            goto L97
        L6e:
            r0 = move-exception
            r4 = r1
            goto L88
        L71:
            r0 = move-exception
            r4 = r1
            goto L97
        L74:
            r2 = move-exception
            r4 = r1
            goto L85
        L77:
            r2 = move-exception
            r4 = r1
            goto L94
        L7a:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            java.lang.String r3 = "Failed to obtain HTTP connection"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
            throw r2     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L91
        L82:
            r2 = move-exception
            r3 = r1
            r4 = r3
        L85:
            r9 = r2
            r2 = r0
            r0 = r9
        L88:
            if (r3 == 0) goto L8d
            r3.disconnect()
        L8d:
            r10.m4040a(r2, r1, r1, r4)
            throw r0
        L91:
            r2 = move-exception
            r3 = r1
            r4 = r3
        L94:
            r9 = r2
            r2 = r0
            r0 = r9
        L97:
            if (r3 == 0) goto L9c
            r3.disconnect()
        L9c:
            r10.m4040a(r2, r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.RunnableC4940o7.run():void");
    }
}
