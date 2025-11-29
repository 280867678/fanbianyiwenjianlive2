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
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.youdao.sdk.app.EncryptHelper;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.app.other.p;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private d f2015a;

    /* renamed from: b  reason: collision with root package name */
    private com.youdao.sdk.app.other.a f2016b;
    private b c;
    private p.a e;
    private Context f;

    public e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        this.c = null;
        if (context != null) {
            this.f = context.getApplicationContext();
            this.f2016b = new com.youdao.sdk.app.other.a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.f2015a = new d(sQLiteDatabase);
            }
            this.e = new p.a(context.getApplicationContext());
            this.c = new b();
            new Thread(this.c).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        if (this.f2015a != null) {
            if (this.f2015a.a() != 0) {
                long b2 = this.f2015a.b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a2 = this.f2015a.a(b2);
                try {
                    stringBuffer.append('[');
                    if (a2.moveToFirst()) {
                        stringBuffer.append(a2.getString(0));
                        while (a2.moveToNext()) {
                            stringBuffer.append(',');
                            stringBuffer.append(a2.getString(0));
                        }
                        stringBuffer.append(']');
                        a2.close();
                        if (b(stringBuffer.toString())) {
                            this.f2015a.b(b2);
                        }
                        return;
                    }
                    a2.close();
                } catch (Exception unused) {
                    a2.close();
                }
            }
        }
    }

    private boolean b(String str) {
        boolean z = false;
        if (str == null || str.length() <= 0 || this.f == null) {
            return false;
        }
        HttpClient defaultHttpClient = new DefaultHttpClient();
        try {
            try {
                HttpPost httpPost = new HttpPost(YouDaoApplication.isForeignVersion() ? "http://openapi-sg.youdao.com/log" : "http://openapi.youdao.com/log");
                httpPost.addHeader("Accept-Encoding", "gzip");
                ArrayList arrayList = new ArrayList();
                Map<String, String> b2 = this.f2016b.b();
                TranslateSdk translateSdk = new TranslateSdk();
                int nextInt = new Random().nextInt(1000);
                String sign = translateSdk.sign(this.f, YouDaoApplication.mAppKey, "", String.valueOf(nextInt));
                b2.put("q", "");
                b2.put("salt", String.valueOf(nextInt));
                b2.put("signType", "v1");
                b2.put("sign", sign);
                b2.put("batchLog", str);
                b2.put("method", "batchLog");
                b2.put("appKey", YouDaoApplication.mAppKey);
                String[] generateEncryptV1 = EncryptHelper.generateEncryptV1(a(b2));
                arrayList.add(new BasicNameValuePair("s", generateEncryptV1[0]));
                arrayList.add(new BasicNameValuePair("et", generateEncryptV1[1]));
                UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
                httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                httpPost.setEntity(urlEncodedFormEntity);
                this.e.a(defaultHttpClient);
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

    String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append(SimpleComparison.EQUAL_TO_OPERATION);
                sb.append(Uri.encode(value));
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public boolean a(String str) {
        b bVar;
        Handler handler;
        d dVar = this.f2015a;
        if ((dVar != null ? dVar.a() : 0) >= 512 || (bVar = this.c) == null || (handler = bVar.f2018a) == null) {
            return false;
        }
        return this.c.f2018a.sendMessage(handler.obtainMessage(3, str));
    }

    public void a() {
        this.f2015a.c();
    }

    public void b() {
        Handler handler;
        b bVar = this.c;
        if (bVar != null && (handler = bVar.f2018a) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        Handler f2018a;

        private b() {
            this.f2018a = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f2018a = new a();
            Looper.loop();
        }
    }

    /* loaded from: classes4.dex */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int a2;
            int i = message.what;
            if (i == 1) {
                if (e.this.f2015a != null && e.this.f2015a.a() >= 16) {
                    e.this.c();
                }
            } else if (i == 2) {
                e.this.c();
            } else if (i == 3) {
                String str = (String) message.obj;
                if (e.this.f2015a != null && (a2 = e.this.f2015a.a()) < 512 && e.this.f2015a.a(str) > 0) {
                    if (a2 >= 16) {
                        e.this.c();
                    } else if (a2 == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, 15000L);
                    }
                }
            }
        }
    }
}
