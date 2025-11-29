package com.huawei.updatesdk.p353a.p363b.p365b;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3500d;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import com.huawei.updatesdk.p353a.p363b.p367c.C3512b;
import com.huawei.updatesdk.service.p373c.C3535c;
import com.huawei.updatesdk.service.p374d.C3546g;
import com.huawei.updatesdk.service.p375e.p376a.C3550b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* renamed from: com.huawei.updatesdk.a.b.b.b */
/* loaded from: classes.dex */
public class AsyncTaskC3507b extends AsyncTask<Void, Void, Void> {

    /* renamed from: a */
    private HttpURLConnection f16454a;

    /* renamed from: c */
    private C3505a f16456c;

    /* renamed from: b */
    private boolean f16455b = false;

    /* renamed from: d */
    private Handler f16457d = new HandlerC3509a();

    /* renamed from: com.huawei.updatesdk.a.b.b.b$a */
    /* loaded from: classes.dex */
    private static class HandlerC3509a extends Handler {
        private HandlerC3509a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.obj instanceof C3505a) {
                C3505a aVar = (C3505a) message.obj;
                Intent intent = new Intent();
                C3512b a = C3512b.m7666a(intent);
                switch (message.what) {
                    case 2:
                        intent.putExtra("download_apk_size", aVar.m7685b());
                        intent.putExtra("download_apk_already", aVar.m7688a());
                        C3535c.m7531a().m7528b(a);
                        return;
                    case 3:
                    case 5:
                        break;
                    case 4:
                        C3546g.m7498a(AsyncTaskC3507b.m7672d() + "/appmarket.apk", "com.huawei.appmarket");
                        break;
                    default:
                        return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("download_status_param", message.what);
                intent.putExtras(bundle);
                C3535c.m7531a().m7530a(a);
            }
        }
    }

    public AsyncTaskC3507b(C3505a aVar) {
        this.f16456c = aVar;
    }

    /* renamed from: a */
    private void m7679a(int i, long j, int i2) {
        C3505a aVar = new C3505a();
        aVar.m7687a(i);
        aVar.m7686a(j);
        Handler handler = this.f16457d;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(i2, aVar));
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0040 -> B:36:0x0092). Please submit an issue!!! */
    /* renamed from: a */
    private void m7677a(C3505a aVar, String str) {
        FileNotFoundException e;
        Exception e2;
        FileOutputStream fileOutputStream;
        if (aVar != null && !TextUtils.isEmpty(aVar.m7684c())) {
            String str2 = str + "/appmarket.apk";
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(new File(str2));
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                } catch (Exception e4) {
                    e2 = e4;
                }
            } catch (IOException unused) {
                C3484a.m7777d("DownloadMarketTask", "Close FileOutputStream failed!");
            }
            try {
                if (!m7678a(aVar, fileOutputStream, str2)) {
                    AbstractC3500d.m7707a(new File(m7672d()));
                }
                fileOutputStream.close();
            } catch (FileNotFoundException e5) {
                e = e5;
                fileOutputStream2 = fileOutputStream;
                C3484a.m7777d("DownloadMarketTask", "DOWNLOAD market package FileNotFoundException error:" + e.toString());
                if (fileOutputStream2 == null) {
                    return;
                }
                fileOutputStream2.close();
            } catch (Exception e6) {
                e2 = e6;
                fileOutputStream2 = fileOutputStream;
                C3484a.m7777d("DownloadMarketTask", "DOWNLOAD market package Exception error:" + e2.toString());
                if (fileOutputStream2 == null) {
                    return;
                }
                fileOutputStream2.close();
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused2) {
                        C3484a.m7777d("DownloadMarketTask", "Close FileOutputStream failed!");
                    }
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m7676a(InputStream inputStream, OutputStream outputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                C3484a.m7777d("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e.toString());
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                C3484a.m7777d("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e2.toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r20.f16455b != false) goto L_0x001e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
        if (r20.f16455b != false) goto L_0x001e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        m7679a(0, -1, 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
        m7679a(0, -1, 5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.huawei.updatesdk.a.b.b.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m7678a(com.huawei.updatesdk.p353a.p363b.p365b.C3505a r21, java.io.OutputStream r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.p353a.p363b.p365b.AsyncTaskC3507b.m7678a(com.huawei.updatesdk.a.b.b.a, java.io.OutputStream, java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m7672d() {
        String c = C3504a.m7692a().m7689c();
        if (TextUtils.isEmpty(c)) {
            return "";
        }
        String str = c + "/updatesdk";
        File file = new File(str);
        return (file.exists() || file.mkdirs()) ? str : "";
    }

    /* renamed from: e */
    private void m7671e() {
        HttpURLConnection httpURLConnection = this.f16454a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Void doInBackground(Void... voidArr) {
        C3550b.m7479a(this);
        m7677a(this.f16456c, m7672d());
        return null;
    }

    /* renamed from: a */
    public void m7680a() {
        HttpURLConnection httpURLConnection = this.f16454a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.f16455b = true;
        }
        AbstractC3500d.m7707a(new File(m7672d()));
    }

    /* renamed from: b */
    public void m7674b() {
        this.f16457d = null;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        m7680a();
    }
}
