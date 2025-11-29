package p067e.p475x.p476a.p477a.p478j;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.p004v7.widget.TooltipCompatHandler;
import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import p067e.p103c.p104a.p113k.EncryptManager;
import p067e.p475x.p476a.p477a.C6103b;
import p067e.p475x.p476a.p477a.C6112i;
import p067e.p475x.p476a.p477a.p478j.C6123i;

/* renamed from: e.x.a.a.j.e */
/* loaded from: classes2.dex */
public class C6117e {

    /* renamed from: a */
    public C6116d f20498a;

    /* renamed from: b */
    public C6113a f20499b;

    /* renamed from: c */
    public RunnableC6119b f20500c;

    /* renamed from: d */
    public C6123i.C6124a f20501d;

    /* renamed from: e */
    public Context f20502e;

    /* renamed from: e.x.a.a.j.e$a */
    /* loaded from: classes2.dex */
    public class HandlerC6118a extends Handler {
        public HandlerC6118a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int a;
            int i = message.what;
            if (i == 1) {
                if (C6117e.this.f20498a != null && C6117e.this.f20498a.m791a() >= 16) {
                    C6117e.this.m777c();
                }
            } else if (i == 2) {
                C6117e.this.m777c();
            } else if (i == 3) {
                String str = (String) message.obj;
                if (C6117e.this.f20498a != null && (a = C6117e.this.f20498a.m791a()) < 512 && C6117e.this.f20498a.m789a(str) > 0) {
                    if (a >= 16) {
                        C6117e.this.m777c();
                    } else if (a == 0) {
                        removeMessages(2);
                        sendEmptyMessageDelayed(2, TooltipCompatHandler.HOVER_HIDE_TIMEOUT_MS);
                    }
                }
            }
        }
    }

    /* renamed from: e.x.a.a.j.e$b */
    /* loaded from: classes2.dex */
    public class RunnableC6119b implements Runnable {

        /* renamed from: b */
        public Handler f20504b;

        public RunnableC6119b() {
            this.f20504b = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f20504b = new HandlerC6118a();
            Looper.loop();
        }
    }

    public C6117e(Context context, String str) {
        SQLiteDatabase sQLiteDatabase;
        this.f20500c = null;
        if (context != null) {
            this.f20502e = context.getApplicationContext();
            this.f20499b = new C6113a(context);
            try {
                sQLiteDatabase = context.getApplicationContext().openOrCreateDatabase(str, 0, null);
            } catch (SQLiteException unused) {
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                this.f20498a = new C6116d(sQLiteDatabase);
            }
            this.f20501d = new C6123i.C6124a(context.getApplicationContext());
            this.f20500c = new RunnableC6119b();
            new Thread(this.f20500c).start();
        }
    }

    /* renamed from: c */
    public final synchronized void m777c() {
        if (this.f20498a != null) {
            if (this.f20498a.m791a() != 0) {
                long b = this.f20498a.m787b();
                StringBuffer stringBuffer = new StringBuffer();
                Cursor a = this.f20498a.m790a(b);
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
                        if (m778b(stringBuffer.toString())) {
                            this.f20498a.m786b(b);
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

    /* renamed from: a */
    public String m781a(Map<String, String> map) {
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

    /* renamed from: b */
    public final boolean m778b(String str) {
        boolean z = false;
        if (str == null || str.length() <= 0 || this.f20502e == null) {
            return false;
        }
        HttpClient defaultHttpClient = new DefaultHttpClient();
        try {
            try {
                HttpPost httpPost = new HttpPost(C6112i.m796c() ? "http://openapi-sg.youdao.com/log" : "http://openapi.youdao.com/log");
                httpPost.addHeader(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip");
                ArrayList arrayList = new ArrayList();
                Map<String, String> b = this.f20499b.m794b();
                TranslateSdk translateSdk = new TranslateSdk();
                int nextInt = new Random().nextInt(1000);
                String sign = translateSdk.sign(this.f20502e, C6112i.f20482b, "", String.valueOf(nextInt));
                b.put(EncryptManager.f13051a, "");
                b.put("salt", String.valueOf(nextInt));
                b.put("signType", "v1");
                b.put("sign", sign);
                b.put("batchLog", str);
                b.put("method", "batchLog");
                b.put("appKey", C6112i.f20482b);
                String[] c = C6103b.m828c(m781a(b));
                arrayList.add(new BasicNameValuePair("s", c[0]));
                arrayList.add(new BasicNameValuePair("et", c[1]));
                UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
                httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                httpPost.setEntity(urlEncodedFormEntity);
                this.f20501d.m765a(defaultHttpClient);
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
    public boolean m782a(String str) {
        RunnableC6119b bVar;
        Handler handler;
        C6116d dVar = this.f20498a;
        if ((dVar != null ? dVar.m791a() : 0) >= 512 || (bVar = this.f20500c) == null || (handler = bVar.f20504b) == null) {
            return false;
        }
        return this.f20500c.f20504b.sendMessage(handler.obtainMessage(3, str));
    }

    /* renamed from: a */
    public void m784a() {
        this.f20498a.m785c();
    }

    /* renamed from: b */
    public void m780b() {
        Handler handler;
        RunnableC6119b bVar = this.f20500c;
        if (bVar != null && (handler = bVar.f20504b) != null) {
            handler.sendEmptyMessage(1);
        }
    }
}
