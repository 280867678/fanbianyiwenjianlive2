package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.sdk.app.p079a.C2734c;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17095q;
import com.xiaomi.push.service.C17132ak;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.ch */
/* loaded from: classes5.dex */
public class C16852ch {

    /* renamed from: c */
    private static volatile C16852ch f52889c;

    /* renamed from: a */
    private final ConcurrentLinkedQueue<C16854b> f52890a = new ConcurrentLinkedQueue<>();

    /* renamed from: b */
    private Context f52891b;

    /* renamed from: com.xiaomi.push.ch$a */
    /* loaded from: classes5.dex */
    class C16853a extends C16854b {
        C16853a() {
            super();
        }

        @Override // com.xiaomi.push.C16852ch.C16854b, com.xiaomi.push.C17095q.AbstractC17097b
        /* renamed from: b */
        public void mo19434b() {
            C16852ch.this.m21124b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.ch$b */
    /* loaded from: classes5.dex */
    public class C16854b extends C17095q.AbstractC17097b {

        /* renamed from: b */
        long f52893b = System.currentTimeMillis();

        /* JADX INFO: Access modifiers changed from: package-private */
        public C16854b() {
        }

        @Override // com.xiaomi.push.C17095q.AbstractC17097b
        /* renamed from: b */
        public void mo19434b() {
        }

        /* renamed from: d */
        public boolean mo21118d() {
            return true;
        }

        /* renamed from: e */
        final boolean m21119e() {
            return System.currentTimeMillis() - this.f52893b > 172800000;
        }
    }

    /* renamed from: com.xiaomi.push.ch$c */
    /* loaded from: classes5.dex */
    class C16855c extends C16854b {

        /* renamed from: a */
        String f52895a;

        /* renamed from: d */
        String f52896d;

        /* renamed from: e */
        File f52897e;

        /* renamed from: f */
        int f52898f;

        /* renamed from: g */
        boolean f52899g;

        /* renamed from: h */
        boolean f52900h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C16855c(String str, String str2, File file, boolean z) {
            super();
            this.f52895a = str;
            this.f52896d = str2;
            this.f52897e = file;
            this.f52900h = z;
        }

        /* renamed from: f */
        private boolean m21117f() {
            int i;
            int i2 = 0;
            SharedPreferences sharedPreferences = C16852ch.this.f52891b.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long currentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                currentTimeMillis = jSONObject.getLong(AopConstants.TIME_KEY);
                i = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - currentTimeMillis >= 86400000) {
                currentTimeMillis = System.currentTimeMillis();
            } else if (i > 10) {
                return false;
            } else {
                i2 = i;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(AopConstants.TIME_KEY, currentTimeMillis);
                jSONObject2.put("times", i2 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                AbstractC16662c.m22015c("JSONException on put " + e.getMessage());
            }
            return true;
        }

        @Override // com.xiaomi.push.C16852ch.C16854b, com.xiaomi.push.C17095q.AbstractC17097b
        /* renamed from: b */
        public void mo19434b() {
            try {
                if (m21117f()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("uid", C17132ak.m19441e());
                    hashMap.put("token", this.f52896d);
                    hashMap.put(C2734c.f5474a, C16790am.m21389l(C16852ch.this.f52891b));
                    C16790am.m21403a(this.f52895a, hashMap, this.f52897e, "file");
                }
                this.f52899g = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.C17095q.AbstractC17097b
        /* renamed from: c */
        public void mo19433c() {
            if (!this.f52899g) {
                this.f52898f++;
                if (this.f52898f < 3) {
                    C16852ch.this.f52890a.add(this);
                }
            }
            if (this.f52899g || this.f52898f >= 3) {
                this.f52897e.delete();
            }
            C16852ch.this.m21129a((1 << this.f52898f) * 1000);
        }

        @Override // com.xiaomi.push.C16852ch.C16854b
        /* renamed from: d */
        public boolean mo21118d() {
            return C16790am.m21395f(C16852ch.this.f52891b) || (this.f52900h && C16790am.m21398c(C16852ch.this.f52891b));
        }
    }

    private C16852ch(Context context) {
        this.f52891b = context;
        this.f52890a.add(new C16853a());
        m21123b(0L);
    }

    /* renamed from: a */
    public static C16852ch m21128a(Context context) {
        if (f52889c == null) {
            synchronized (C16852ch.class) {
                if (f52889c == null) {
                    f52889c = new C16852ch(context);
                }
            }
        }
        f52889c.f52891b = context;
        return f52889c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21129a(long j) {
        C16854b peek = this.f52890a.peek();
        if (peek != null && peek.mo21118d()) {
            m21123b(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m21124b() {
        if (!C16808b.m21323b() && !C16808b.m21324a()) {
            try {
                File file = new File(this.f52891b.getExternalFilesDir(null) + "/.logcache");
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        file2.delete();
                    }
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    /* renamed from: b */
    private void m21123b(long j) {
        if (!this.f52890a.isEmpty()) {
            C16971fu.m20482a(new C16857cj(this), j);
        }
    }

    /* renamed from: c */
    private void m21121c() {
        while (!this.f52890a.isEmpty()) {
            C16854b peek = this.f52890a.peek();
            if (peek != null) {
                if (peek.m21119e() || this.f52890a.size() > 6) {
                    AbstractC16662c.m22015c("remove Expired task");
                    this.f52890a.remove(peek);
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m21130a() {
        m21121c();
        m21129a(0L);
    }

    /* renamed from: a */
    public void m21125a(String str, String str2, Date date, Date date2, int i, boolean z) {
        this.f52890a.add(new C16856ci(this, i, date, date2, str, str2, z));
        m21123b(0L);
    }
}
