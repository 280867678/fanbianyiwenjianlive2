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
import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.sys.C1031a;
import com.youdao.sdk.app.EncryptHelper;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.app.other.C8931p;
import com.youdao.sdk.common.YoudaoParams;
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
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;

/* renamed from: com.youdao.sdk.app.other.e */
/* loaded from: classes14.dex */
public class C8917e {

    /* renamed from: a */
    private C8916d f4175a;

    /* renamed from: b */
    private C8913a f4176b;

    /* renamed from: c */
    private RunnableC8919b f4177c;

    /* renamed from: d */
    private volatile ConcurrentLinkedQueue<String> f4178d = null;

    /* renamed from: e */
    private C8931p.C8932a f4179e;

    /* renamed from: f */
    private Context f4180f;

    public C8917e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        this.f4177c = null;
        if (context != null) {
            this.f4180f = context.getApplicationContext();
            this.f4176b = new C8913a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.f4175a = new C8916d(sQLiteDatabase);
            }
            this.f4179e = new C8931p.C8932a(context.getApplicationContext());
            this.f4177c = new RunnableC8919b();
            new Thread(this.f4177c).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void m340c() {
        if (this.f4175a != null) {
            if (this.f4175a.m354a() != 0) {
                long b = this.f4175a.m350b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a = this.f4175a.m353a(b);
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
                        if (m341b(stringBuffer.toString())) {
                            this.f4175a.m349b(b);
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
    private boolean m341b(String str) {
        boolean z = false;
        if (str == null || str.length() <= 0 || this.f4180f == null) {
            return false;
        }
        HttpClient defaultHttpClient = new DefaultHttpClient();
        try {
            try {
                HttpPost httpPost = new HttpPost(YouDaoApplication.isForeignVersion() ? YoudaoParams.STATS_URL_FOREIGN : YoudaoParams.STATS_URL);
                httpPost.addHeader(HttpHeaders.ACCEPT_ENCODING, HttpHeaderValues.GZIP);
                ArrayList arrayList = new ArrayList();
                Map<String, String> b = this.f4176b.m357b();
                TranslateSdk translateSdk = new TranslateSdk();
                int nextInt = new Random().nextInt(1000);
                String sign = translateSdk.sign(this.f4180f, YouDaoApplication.mAppKey, "", String.valueOf(nextInt));
                b.put("q", "");
                b.put("salt", String.valueOf(nextInt));
                b.put("signType", "v1");
                b.put("sign", sign);
                b.put("batchLog", str);
                b.put(AbstractC1022e.f549q, "batchLog");
                b.put("appKey", YouDaoApplication.mAppKey);
                String[] generateEncryptV1 = EncryptHelper.generateEncryptV1(m344a(b));
                arrayList.add(new BasicNameValuePair("s", generateEncryptV1[0]));
                arrayList.add(new BasicNameValuePair("et", generateEncryptV1[1]));
                UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
                httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                httpPost.setEntity(urlEncodedFormEntity);
                this.f4179e.m310a(defaultHttpClient);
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
    String m344a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append(C1031a.f565b);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public boolean m345a(String str) {
        RunnableC8919b bVar;
        Handler handler;
        C8916d dVar = this.f4175a;
        if ((dVar != null ? dVar.m354a() : 0) >= 512 || (bVar = this.f4177c) == null || (handler = bVar.f4182a) == null) {
            return false;
        }
        return this.f4177c.f4182a.sendMessage(handler.obtainMessage(3, str));
    }

    /* renamed from: a */
    public void m347a() {
        this.f4175a.m348c();
    }

    /* renamed from: b */
    public void m343b() {
        Handler handler;
        RunnableC8919b bVar = this.f4177c;
        if (bVar != null && (handler = bVar.f4182a) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$b */
    /* loaded from: classes14.dex */
    class RunnableC8919b implements Runnable {

        /* renamed from: a */
        Handler f4182a;

        private RunnableC8919b() {
            this.f4182a = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f4182a = new HandlerC8918a();
            Looper.loop();
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$a */
    /* loaded from: classes14.dex */
    class HandlerC8918a extends Handler {
        HandlerC8918a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int a;
            int i = message.what;
            if (i == 1) {
                if (C8917e.this.f4175a != null && C8917e.this.f4175a.m354a() >= 16) {
                    C8917e.this.m340c();
                }
            } else if (i == 2) {
                C8917e.this.m340c();
            } else if (i == 3) {
                String str = (String) message.obj;
                if (C8917e.this.f4175a != null && (a = C8917e.this.f4175a.m354a()) < 512 && C8917e.this.f4175a.m352a(str) > 0) {
                    if (a >= 16) {
                        C8917e.this.m340c();
                    } else if (a == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, 15000L);
                    }
                }
            }
        }
    }
}
