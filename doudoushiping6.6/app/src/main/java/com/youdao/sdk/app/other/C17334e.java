package com.youdao.sdk.app.other;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.umeng.commonsdk.proguard.C16041ao;
import com.youdao.sdk.app.C17320b;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.app.other.C17348p;
import com.youdao.sdk.p449a.C17318i;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.youdao.sdk.app.other.e */
/* loaded from: classes5.dex */
public class C17334e {

    /* renamed from: a */
    private C17333d f55110a;

    /* renamed from: b */
    private C17330a f55111b;

    /* renamed from: c */
    private RunnableC17336b f55112c;

    /* renamed from: d */
    private volatile ConcurrentLinkedQueue<String> f55113d = null;

    /* renamed from: e */
    private C17348p.C17349a f55114e;

    /* renamed from: f */
    private Context f55115f;

    public C17334e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        this.f55112c = null;
        if (context != null) {
            this.f55115f = context.getApplicationContext();
            this.f55111b = new C17330a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.f55110a = new C17333d(sQLiteDatabase);
            }
            this.f55114e = new C17348p.C17349a(context.getApplicationContext());
            this.f55112c = new RunnableC17336b();
            new Thread(this.f55112c).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void m18703c() {
        if (this.f55110a != null) {
            if (this.f55110a.m18717a() != 0) {
                long b = this.f55110a.m18713b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a = this.f55110a.m18716a(b);
                try {
                    stringBuffer.append('[');
                    if (a.moveToFirst()) {
                        stringBuffer.append(a.getString(0));
                        while (a.moveToNext()) {
                            stringBuffer.append(',');
                            stringBuffer.append(a.getString(0));
                        }
                        stringBuffer.append(']');
                        a.close();
                        if (m18704b(stringBuffer.toString())) {
                            this.f55110a.m18712b(b);
                        }
                        return;
                    }
                    a.close();
                } catch (Exception unused) {
                    a.close();
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m18704b(String str) {
        boolean z = false;
        if (str == null || str.length() <= 0 || this.f55115f == null) {
            return false;
        }
        HttpClient defaultHttpClient = new DefaultHttpClient();
        try {
            try {
                HttpPost httpPost = new HttpPost(C17329i.m18727a() ? C17318i.f55060i : C17318i.f55059h);
                httpPost.addHeader("Accept-Encoding", "gzip");
                ArrayList arrayList = new ArrayList();
                Map<String, String> b = this.f55111b.m18720b();
                TranslateSdk translateSdk = new TranslateSdk();
                int nextInt = new Random().nextInt(1000);
                String sign = translateSdk.sign(this.f55115f, C17329i.f55093a, "", String.valueOf(nextInt));
                b.put("q", "");
                b.put("salt", String.valueOf(nextInt));
                b.put("signType", "v1");
                b.put("sign", sign);
                b.put("batchLog", str);
                b.put("method", "batchLog");
                b.put("appKey", C17329i.f55093a);
                String[] a = C17320b.m18768a(m18707a(b));
                arrayList.add(new BasicNameValuePair(C16041ao.f49863ap, a[0]));
                arrayList.add(new BasicNameValuePair("et", a[1]));
                UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
                httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                httpPost.setEntity(urlEncodedFormEntity);
                this.f55114e.m18661a(defaultHttpClient);
                if (defaultHttpClient.execute(httpPost).getStatusLine().getStatusCode() / 100 == 2) {
                    z = true;
                }
                urlEncodedFormEntity.consumeContent();
            } catch (Throwable th) {
                try {
                    defaultHttpClient.getConnectionManager().shutdown();
                } catch (Exception unused) {
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            defaultHttpClient.getConnectionManager().shutdown();
        } catch (Exception unused2) {
            return z;
        }
    }

    /* renamed from: a */
    String m18707a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append(C2773a.f5664b);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public boolean m18708a(String str) {
        RunnableC17336b bVar;
        C17333d dVar = this.f55110a;
        if ((dVar != null ? dVar.m18717a() : 0) >= 512 || (bVar = this.f55112c) == null || bVar.f55117a == null) {
            return false;
        }
        return this.f55112c.f55117a.sendMessage(this.f55112c.f55117a.obtainMessage(3, str));
    }

    /* renamed from: a */
    public void m18710a() {
        this.f55110a.m18711c();
    }

    /* renamed from: b */
    public void m18706b() {
        RunnableC17336b bVar = this.f55112c;
        if (bVar != null && bVar.f55117a != null) {
            this.f55112c.f55117a.sendEmptyMessage(1);
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$b */
    /* loaded from: classes5.dex */
    class RunnableC17336b implements Runnable {

        /* renamed from: a */
        Handler f55117a;

        private RunnableC17336b() {
            this.f55117a = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f55117a = new HandlerC17335a();
            Looper.loop();
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$a */
    /* loaded from: classes5.dex */
    class HandlerC17335a extends Handler {
        HandlerC17335a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int a;
            if (message.what == 1) {
                if (C17334e.this.f55110a != null && C17334e.this.f55110a.m18717a() >= 16) {
                    C17334e.this.m18703c();
                }
            } else if (message.what == 2) {
                C17334e.this.m18703c();
            } else if (message.what == 3) {
                String str = (String) message.obj;
                if (C17334e.this.f55110a != null && (a = C17334e.this.f55110a.m18717a()) < 512 && C17334e.this.f55110a.m18715a(str) > 0) {
                    if (a >= 16) {
                        C17334e.this.m18703c();
                    } else if (a == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, 15000L);
                    }
                }
            }
        }
    }
}
