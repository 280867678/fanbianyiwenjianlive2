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
import com.youdao.sdk.app.EncryptHelper;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.app.other.p;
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

public class e {
    private d a;
    private a b;
    private b c = null;
    private volatile ConcurrentLinkedQueue<String> d = null;
    private p.a e;
    private Context f;

    public e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        if (context != null) {
            this.f = context.getApplicationContext();
            this.b = new a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.a = new d(sQLiteDatabase);
            }
            this.e = new p.a(context.getApplicationContext());
            this.c = new b();
            new Thread(this.c).start();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private synchronized void c() {
        if (this.a != null) {
            if (this.a.a() != 0) {
                long b2 = this.a.b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a2 = this.a.a(b2);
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
                            this.a.b(b2);
                        }
                    }
                } catch (Exception unused) {
                } finally {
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
            HttpPost httpPost = new HttpPost(YouDaoApplication.isForeignVersion() ? YoudaoParams.STATS_URL_FOREIGN : YoudaoParams.STATS_URL);
            httpPost.addHeader("Accept-Encoding", "gzip");
            ArrayList arrayList = new ArrayList();
            Map<String, String> b2 = this.b.b();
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
        } catch (Exception e2) {
            e2.printStackTrace();
        } catch (Throwable th) {
            try {
                defaultHttpClient.getConnectionManager().shutdown();
            } catch (Exception unused) {
            }
            throw th;
        }
        try {
            defaultHttpClient.getConnectionManager().shutdown();
        } catch (Exception unused2) {
        }
        return z;
    }

    /* access modifiers changed from: package-private */
    public String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public boolean a(String str) {
        b bVar;
        d dVar = this.a;
        if ((dVar != null ? dVar.a() : 0) >= 512 || (bVar = this.c) == null || bVar.a == null) {
            return false;
        }
        return this.c.a.sendMessage(this.c.a.obtainMessage(3, str));
    }

    public void a() {
        this.a.c();
    }

    public void b() {
        b bVar = this.c;
        if (bVar != null && bVar.a != null) {
            this.c.a.sendEmptyMessage(1);
        }
    }

    /* access modifiers changed from: package-private */
    public class b implements Runnable {
        Handler a;

        private b() {
            this.a = null;
        }

        public void run() {
            Looper.prepare();
            this.a = new a();
            Looper.loop();
        }
    }

    class a extends Handler {
        a() {
        }

        public void handleMessage(Message message) {
            int a2;
            if (message.what == 1) {
                if (e.this.a != null && e.this.a.a() >= 16) {
                    e.this.c();
                }
            } else if (message.what == 2) {
                e.this.c();
            } else if (message.what == 3) {
                String str = (String) message.obj;
                if (e.this.a != null && (a2 = e.this.a.a()) < 512 && e.this.a.a(str) > 0) {
                    if (a2 >= 16) {
                        e.this.c();
                    } else if (a2 == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, 15000);
                    }
                }
            }
        }
    }
}
