package e.x.a.a.j;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v7.widget.TooltipCompatHandler;
import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import e.c.a.k.q;
import e.x.a.a.j.i;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public d f14235a;

    /* renamed from: b  reason: collision with root package name */
    public e.x.a.a.j.a f14236b;

    /* renamed from: c  reason: collision with root package name */
    public b f14237c;

    /* renamed from: d  reason: collision with root package name */
    public i.a f14238d;

    /* renamed from: e  reason: collision with root package name */
    public Context f14239e;

    /* loaded from: classes2.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int a2;
            int i2 = message.what;
            if (i2 == 1) {
                if (e.this.f14235a != null && e.this.f14235a.a() >= 16) {
                    e.this.c();
                }
            } else if (i2 == 2) {
                e.this.c();
            } else if (i2 == 3) {
                String str = (String) message.obj;
                if (e.this.f14235a != null && (a2 = e.this.f14235a.a()) < 512 && e.this.f14235a.a(str) > 0) {
                    if (a2 >= 16) {
                        e.this.c();
                    } else if (a2 == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, TooltipCompatHandler.HOVER_HIDE_TIMEOUT_MS);
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public Handler f14241b;

        public b() {
            this.f14241b = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f14241b = new a();
            Looper.loop();
        }
    }

    public e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        this.f14237c = null;
        if (context != null) {
            this.f14239e = context.getApplicationContext();
            this.f14236b = new e.x.a.a.j.a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.f14235a = new d(sQLiteDatabase);
            }
            this.f14238d = new i.a(context.getApplicationContext());
            this.f14237c = new b();
            new Thread(this.f14237c).start();
        }
    }

    public final synchronized void c() {
        if (this.f14235a != null) {
            if (this.f14235a.a() != 0) {
                long b2 = this.f14235a.b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a2 = this.f14235a.a(b2);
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
                            this.f14235a.b(b2);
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

    public final boolean b(String str) {
        boolean z = false;
        if (str == null || str.length() <= 0 || this.f14239e == null) {
            return false;
        }
        HttpClient defaultHttpClient = new DefaultHttpClient();
        try {
            try {
                HttpPost httpPost = new HttpPost(e.x.a.a.i.c() ? "http://openapi-sg.youdao.com/log" : "http://openapi.youdao.com/log");
                httpPost.addHeader(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip");
                ArrayList arrayList = new ArrayList();
                Map<String, String> b2 = this.f14236b.b();
                TranslateSdk translateSdk = new TranslateSdk();
                int nextInt = new Random().nextInt(1000);
                String sign = translateSdk.sign(this.f14239e, e.x.a.a.i.f14219b, "", String.valueOf(nextInt));
                b2.put(q.f8590a, "");
                b2.put("salt", String.valueOf(nextInt));
                b2.put("signType", "v1");
                b2.put("sign", sign);
                b2.put("batchLog", str);
                b2.put("method", "batchLog");
                b2.put("appKey", e.x.a.a.i.f14219b);
                String[] c2 = e.x.a.a.b.c(a(b2));
                arrayList.add(new BasicNameValuePair("s", c2[0]));
                arrayList.add(new BasicNameValuePair("et", c2[1]));
                UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
                httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                httpPost.setEntity(urlEncodedFormEntity);
                this.f14238d.a(defaultHttpClient);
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            defaultHttpClient.getConnectionManager().shutdown();
        } catch (Exception unused2) {
            return z;
        }
    }

    public boolean a(String str) {
        b bVar;
        Handler handler;
        d dVar = this.f14235a;
        if ((dVar != null ? dVar.a() : 0) >= 512 || (bVar = this.f14237c) == null || (handler = bVar.f14241b) == null) {
            return false;
        }
        return this.f14237c.f14241b.sendMessage(handler.obtainMessage(3, str));
    }

    public void a() {
        this.f14235a.c();
    }

    public void b() {
        Handler handler;
        b bVar = this.f14237c;
        if (bVar != null && (handler = bVar.f14241b) != null) {
            handler.sendEmptyMessage(1);
        }
    }
}
