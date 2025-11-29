package com.wasai.apk.p439k.p440a;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p054c.Call;
import p054c.Callback;
import p054c.MediaType;
import p054c.OkHttpClient;
import p054c.Request;
import p054c.RequestBody;
import p054c.Response;

/* renamed from: com.wasai.apk.k.a.i */
/* loaded from: classes2.dex */
public class UGCReport {

    /* renamed from: a */
    private static final String f23190a = "i";

    /* renamed from: b */
    private static UGCReport f23191b;

    /* renamed from: c */
    private Context f23192c;

    /* renamed from: f */
    private TimerTask f23195f;

    /* renamed from: g */
    private Timer f23196g;

    /* renamed from: e */
    private List<C6074a> f23194e = new ArrayList();

    /* renamed from: d */
    private OkHttpClient f23193d = new OkHttpClient().m20929y().m20916a(10, TimeUnit.SECONDS).m20910b(10, TimeUnit.SECONDS).m20908c(10, TimeUnit.SECONDS).m20917a();

    /* compiled from: UGCReport.java */
    /* renamed from: com.wasai.apk.k.a.i$a */
    /* loaded from: classes2.dex */
    public static class C6074a {

        /* renamed from: a */
        public int f23200a;

        /* renamed from: b */
        public int f23201b;

        /* renamed from: c */
        public String f23202c;

        /* renamed from: d */
        public long f23203d;

        /* renamed from: e */
        public long f23204e;

        /* renamed from: f */
        public long f23205f;

        /* renamed from: g */
        public String f23206g;

        /* renamed from: h */
        public String f23207h;

        /* renamed from: i */
        public String f23208i;

        /* renamed from: j */
        public int f23209j;

        /* renamed from: k */
        public String f23210k;

        /* renamed from: l */
        public String f23211l;

        /* renamed from: m */
        public String f23212m;

        /* renamed from: n */
        public String f23213n;

        /* renamed from: o */
        public int f23214o;

        /* renamed from: p */
        public boolean f23215p;

        public C6074a() {
            this.f23200a = 0;
            this.f23201b = 0;
            this.f23202c = "";
            this.f23203d = 0L;
            this.f23204e = 0L;
            this.f23205f = 0L;
            this.f23206g = "";
            this.f23207h = "";
            this.f23208i = "";
            this.f23209j = 0;
            this.f23210k = "";
            this.f23211l = "";
            this.f23212m = "";
            this.f23213n = "";
            this.f23214o = 0;
            this.f23215p = false;
        }

        public C6074a(C6074a aVar) {
            this.f23200a = 0;
            this.f23201b = 0;
            this.f23202c = "";
            this.f23203d = 0L;
            this.f23204e = 0L;
            this.f23205f = 0L;
            this.f23206g = "";
            this.f23207h = "";
            this.f23208i = "";
            this.f23209j = 0;
            this.f23210k = "";
            this.f23211l = "";
            this.f23212m = "";
            this.f23213n = "";
            this.f23214o = 0;
            this.f23215p = false;
            this.f23200a = aVar.f23200a;
            this.f23201b = aVar.f23201b;
            this.f23202c = aVar.f23202c;
            this.f23203d = aVar.f23203d;
            this.f23204e = aVar.f23204e;
            this.f23205f = aVar.f23205f;
            this.f23206g = aVar.f23206g;
            this.f23207h = aVar.f23207h;
            this.f23209j = aVar.f23209j;
            this.f23210k = aVar.f23210k;
            this.f23211l = aVar.f23211l;
            this.f23212m = aVar.f23212m;
            this.f23213n = aVar.f23213n;
            this.f23214o = 0;
            this.f23215p = false;
        }
    }

    /* renamed from: a */
    public static UGCReport m3698a(Context context) {
        if (f23191b == null) {
            synchronized (UGCReport.class) {
                if (f23191b == null) {
                    f23191b = new UGCReport(context);
                }
            }
        }
        return f23191b;
    }

    private UGCReport(Context context) {
        this.f23195f = null;
        this.f23192c = context;
        this.f23195f = new TimerTask() { // from class: com.wasai.apk.k.a.i.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                UGCReport.this.m3699a();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m3699a() {
        if (TVCUtils.m3707f(this.f23192c)) {
            synchronized (this.f23194e) {
                Iterator<C6074a> it2 = this.f23194e.iterator();
                while (it2.hasNext()) {
                    C6074a next = it2.next();
                    if (next.f23214o >= 4) {
                        it2.remove();
                    } else if (!next.f23215p) {
                        m3695b(next);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m3697a(C6074a aVar) {
        if (this.f23196g == null) {
            this.f23196g = new Timer(true);
            this.f23196g.schedule(this.f23195f, 0L, 10000L);
        }
        C6074a aVar2 = new C6074a(aVar);
        synchronized (this.f23194e) {
            if (this.f23194e.size() > 100) {
                this.f23194e.remove(0);
            }
            this.f23194e.add(aVar2);
        }
        m3699a();
    }

    /* renamed from: b */
    public void m3695b(final C6074a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", "1.0.8.2");
            jSONObject.put("reqType", aVar.f23200a);
            jSONObject.put("errCode", aVar.f23201b);
            jSONObject.put("errMsg", aVar.f23202c);
            jSONObject.put("reqTimeCost", aVar.f23204e);
            jSONObject.put("reqServerIp", aVar.f23210k);
            jSONObject.put("platform", 2000);
            jSONObject.put("device", Build.MANUFACTURER + Build.MODEL);
            jSONObject.put("osType", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("netType", TVCUtils.m3706g(this.f23192c));
            jSONObject.put("reqTime", aVar.f23203d);
            jSONObject.put("reportId", aVar.f23211l);
            jSONObject.put("uuid", TVCUtils.m3708e(this.f23192c));
            jSONObject.put("reqKey", aVar.f23212m);
            jSONObject.put("appId", aVar.f23209j);
            jSONObject.put("fileSize", aVar.f23205f);
            jSONObject.put("fileType", aVar.f23206g);
            jSONObject.put("fileName", aVar.f23207h);
            jSONObject.put("vodSessionKey", aVar.f23213n);
            jSONObject.put("fileId", aVar.f23208i);
            aVar.f23214o++;
            aVar.f23215p = true;
            String jSONObject2 = jSONObject.toString();
            Log.i(f23190a, "reportUGCEvent->request url:https://vodreport.qcloud.com/ugcupload body:" + jSONObject2);
            this.f23193d.m20954a(new Request.C0872a().m21181a("https://vodreport.qcloud.com/ugcupload").m21186a(RequestBody.create(MediaType.m20969a(HttpConstants.ContentType.JSON), jSONObject2)).m21178b()).mo20905a(new Callback() { // from class: com.wasai.apk.k.a.i.2
                @Override // p054c.Callback
                /* renamed from: a */
                public void mo385a(Call eVar, IOException iOException) {
                    aVar.f23215p = false;
                }

                @Override // p054c.Callback
                /* renamed from: a */
                public void mo386a(Call eVar, Response acVar) throws IOException {
                    if (acVar == null || !acVar.m21171c()) {
                        aVar.f23215p = false;
                        return;
                    }
                    synchronized (UGCReport.this.f23194e) {
                        UGCReport.this.f23194e.remove(aVar);
                    }
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
