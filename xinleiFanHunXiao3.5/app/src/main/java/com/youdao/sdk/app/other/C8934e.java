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
import com.youdao.sdk.app.other.C8948p;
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
/* loaded from: classes10.dex */
public class C8934e {

    /* renamed from: a */
    private C8933d f4178a;

    /* renamed from: b */
    private C8930a f4179b;

    /* renamed from: c */
    private RunnableC8936b f4180c;

    /* renamed from: d */
    private volatile ConcurrentLinkedQueue<String> f4181d = null;

    /* renamed from: e */
    private C8948p.C8949a f4182e;

    /* renamed from: f */
    private Context f4183f;

    public C8934e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        this.f4180c = null;
        if (context != null) {
            this.f4183f = context.getApplicationContext();
            this.f4179b = new C8930a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.f4178a = new C8933d(sQLiteDatabase);
            }
            this.f4182e = new C8948p.C8949a(context.getApplicationContext());
            this.f4180c = new RunnableC8936b();
            new Thread(this.f4180c).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void m213c() {
        if (this.f4178a != null) {
            if (this.f4178a.m227a() != 0) {
                long b = this.f4178a.m223b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a = this.f4178a.m226a(b);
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
                        if (m214b(stringBuffer.toString())) {
                            this.f4178a.m222b(b);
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
    private boolean m214b(String str) {
        boolean z = false;
        if (str == null || str.length() <= 0 || this.f4183f == null) {
            return false;
        }
        HttpClient defaultHttpClient = new DefaultHttpClient();
        try {
            try {
                HttpPost httpPost = new HttpPost(YouDaoApplication.isForeignVersion() ? YoudaoParams.STATS_URL_FOREIGN : YoudaoParams.STATS_URL);
                httpPost.addHeader(HttpHeaders.ACCEPT_ENCODING, HttpHeaderValues.GZIP);
                ArrayList arrayList = new ArrayList();
                Map<String, String> b = this.f4179b.m230b();
                TranslateSdk translateSdk = new TranslateSdk();
                int nextInt = new Random().nextInt(1000);
                String sign = translateSdk.sign(this.f4183f, YouDaoApplication.mAppKey, "", String.valueOf(nextInt));
                b.put("q", "");
                b.put("salt", String.valueOf(nextInt));
                b.put("signType", "v1");
                b.put("sign", sign);
                b.put("batchLog", str);
                b.put(AbstractC1022e.f549q, "batchLog");
                b.put("appKey", YouDaoApplication.mAppKey);
                String[] generateEncryptV1 = EncryptHelper.generateEncryptV1(m217a(b));
                arrayList.add(new BasicNameValuePair("s", generateEncryptV1[0]));
                arrayList.add(new BasicNameValuePair("et", generateEncryptV1[1]));
                UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
                httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                httpPost.setEntity(urlEncodedFormEntity);
                this.f4182e.m183a(defaultHttpClient);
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
    String m217a(Map<String, String> map) {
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
    public boolean m218a(String str) {
        RunnableC8936b bVar;
        Handler handler;
        C8933d dVar = this.f4178a;
        if ((dVar != null ? dVar.m227a() : 0) >= 512 || (bVar = this.f4180c) == null || (handler = bVar.f4185a) == null) {
            return false;
        }
        return this.f4180c.f4185a.sendMessage(handler.obtainMessage(3, str));
    }

    /* renamed from: a */
    public void m220a() {
        this.f4178a.m221c();
    }

    /* renamed from: b */
    public void m216b() {
        Handler handler;
        RunnableC8936b bVar = this.f4180c;
        if (bVar != null && (handler = bVar.f4185a) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$b */
    /* loaded from: classes10.dex */
    class RunnableC8936b implements Runnable {

        /* renamed from: a */
        Handler f4185a;

        private RunnableC8936b() {
            this.f4185a = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f4185a = new HandlerC8935a();
            Looper.loop();
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$a */
    /* loaded from: classes10.dex */
    class HandlerC8935a extends Handler {
        HandlerC8935a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int a;
            int i = message.what;
            if (i == 1) {
                if (C8934e.this.f4178a != null && C8934e.this.f4178a.m227a() >= 16) {
                    C8934e.this.m213c();
                }
            } else if (i == 2) {
                C8934e.this.m213c();
            } else if (i == 3) {
                String str = (String) message.obj;
                if (C8934e.this.f4178a != null && (a = C8934e.this.f4178a.m227a()) < 512 && C8934e.this.f4178a.m225a(str) > 0) {
                    if (a >= 16) {
                        C8934e.this.m213c();
                    } else if (a == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, 15000L);
                    }
                }
            }
        }
    }
}
