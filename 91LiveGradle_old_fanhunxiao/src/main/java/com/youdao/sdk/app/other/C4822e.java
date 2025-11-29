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
import com.bumptech.glide.load.Key;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.youdao.sdk.app.EncryptHelper;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.app.other.C4830p;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.youdao.sdk.app.other.e */
public class C4822e {

    /* renamed from: a */
    private C4821d f2909a;

    /* renamed from: b */
    private C4818a f2910b;

    /* renamed from: c */
    private RunnableC4824b f2911c = null;

    /* renamed from: e */
    private C4830p.C4831a f2912e;

    /* renamed from: f */
    private Context f2913f;

    public C4822e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        if (context != null) {
            this.f2913f = context.getApplicationContext();
            this.f2910b = new C4818a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.f2909a = new C4821d(sQLiteDatabase);
            }
            this.f2912e = new C4830p.C4831a(context.getApplicationContext());
            this.f2911c = new RunnableC4824b();
            new Thread(this.f2911c).start();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: c */
    private synchronized void m3162c() {
        if (this.f2909a != null) {
            if (this.f2909a.mo53202a() != 0) {
                long b = this.f2909a.mo53205b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a = this.f2909a.mo53204a(b);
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
                        if (m3161b(stringBuffer.toString())) {
                            this.f2909a.mo53206b(b);
                        }
                    }
                } catch (Exception unused) {
                } finally {
                    a.close();
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m3161b(String str) {
        boolean z = false;
        if (str == null || str.length() <= 0 || this.f2913f == null) {
            return false;
        }
        HttpClient defaultHttpClient = new DefaultHttpClient();
        try {
            HttpPost httpPost = new HttpPost(YouDaoApplication.isForeignVersion() ? "http://openapi-sg.youdao.com/log" : "http://openapi.youdao.com/log");
            httpPost.addHeader("Accept-Encoding", "gzip");
            ArrayList arrayList = new ArrayList();
            Map<String, String> b = this.f2910b.mo53198b();
            TranslateSdk translateSdk = new TranslateSdk();
            int nextInt = new Random().nextInt(1000);
            String sign = translateSdk.sign(this.f2913f, YouDaoApplication.mAppKey, "", String.valueOf(nextInt));
            b.put("q", "");
            b.put("salt", String.valueOf(nextInt));
            b.put("signType", "v1");
            b.put("sign", sign);
            b.put("batchLog", str);
            b.put("method", "batchLog");
            b.put("appKey", YouDaoApplication.mAppKey);
            String[] generateEncryptV1 = EncryptHelper.generateEncryptV1(mo53208a(b));
            arrayList.add(new BasicNameValuePair("s", generateEncryptV1[0]));
            arrayList.add(new BasicNameValuePair("et", generateEncryptV1[1]));
            UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, Key.STRING_CHARSET_NAME);
            httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
            httpPost.setEntity(urlEncodedFormEntity);
            this.f2912e.mo53238a(defaultHttpClient);
            if (defaultHttpClient.execute(httpPost).getStatusLine().getStatusCode() / 100 == 2) {
                z = true;
            }
            urlEncodedFormEntity.consumeContent();
        } catch (Exception e) {
            e.printStackTrace();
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
    /* renamed from: a */
    public String mo53208a(Map<String, String> map) {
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

    /* renamed from: a */
    public boolean mo53210a(String str) {
        RunnableC4824b bVar;
        Handler handler;
        C4821d dVar = this.f2909a;
        if ((dVar != null ? dVar.mo53202a() : 0) >= 512 || (bVar = this.f2911c) == null || (handler = bVar.f2915a) == null) {
            return false;
        }
        return this.f2911c.f2915a.sendMessage(handler.obtainMessage(3, str));
    }

    /* renamed from: a */
    public void mo53209a() {
        this.f2909a.mo53207c();
    }

    /* renamed from: b */
    public void mo53211b() {
        Handler handler;
        RunnableC4824b bVar = this.f2911c;
        if (bVar != null && (handler = bVar.f2915a) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$b */
    class RunnableC4824b implements Runnable {

        /* renamed from: a */
        Handler f2915a;

        private RunnableC4824b() {
            this.f2915a = null;
        }

        public void run() {
            Looper.prepare();
            this.f2915a = new HandlerC4823a();
            Looper.loop();
        }
    }

    /* renamed from: com.youdao.sdk.app.other.e$a */
    class HandlerC4823a extends Handler {
        HandlerC4823a() {
        }

        public void handleMessage(Message message) {
            int a;
            int i = message.what;
            if (i == 1) {
                if (C4822e.this.f2909a != null && C4822e.this.f2909a.mo53202a() >= 16) {
                    C4822e.this.m3162c();
                }
            } else if (i == 2) {
                C4822e.this.m3162c();
            } else if (i == 3) {
                String str = (String) message.obj;
                if (C4822e.this.f2909a != null && (a = C4822e.this.f2909a.mo53202a()) < 512 && C4822e.this.f2909a.mo53203a(str) > 0) {
                    if (a >= 16) {
                        C4822e.this.m3162c();
                    } else if (a == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, 15000);
                    }
                }
            }
        }
    }
}
