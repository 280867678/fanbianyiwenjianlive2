package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.p416ut.device.AidConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6307al;
import com.xiaomi.push.service.C6693bi;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.db */
/* loaded from: classes2.dex */
public class C6399db {

    /* renamed from: a */
    private static volatile C6399db f24228a;

    /* renamed from: a */
    private Context f24229a;

    /* renamed from: a */
    private final ConcurrentLinkedQueue<C6401b> f24230a = new ConcurrentLinkedQueue<>();

    /* renamed from: com.xiaomi.push.db$a */
    /* loaded from: classes2.dex */
    class C6400a extends C6401b {
        C6400a() {
            super();
        }

        @Override // com.xiaomi.push.C6399db.C6401b, com.xiaomi.push.C6307al.AbstractC6309b
        /* renamed from: b */
        public void mo26296b() {
            C6399db.this.m2287b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.db$b */
    /* loaded from: classes2.dex */
    public class C6401b extends C6307al.AbstractC6309b {

        /* renamed from: a */
        long f24232a = System.currentTimeMillis();

        /* JADX INFO: Access modifiers changed from: package-private */
        public C6401b() {
        }

        @Override // com.xiaomi.push.C6307al.AbstractC6309b
        /* renamed from: a */
        public boolean mo2284a() {
            return true;
        }

        @Override // com.xiaomi.push.C6307al.AbstractC6309b
        /* renamed from: b */
        public void mo26296b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.xiaomi.push.C6307al.AbstractC6309b
        /* renamed from: b  reason: collision with other method in class */
        public final boolean mo26296b() {
            return System.currentTimeMillis() - this.f24232a > 172800000;
        }
    }

    /* renamed from: com.xiaomi.push.db$c */
    /* loaded from: classes2.dex */
    class C6402c extends C6401b {

        /* renamed from: a */
        int f24234a;

        /* renamed from: a */
        File f24236a;

        /* renamed from: a */
        String f24237a;

        /* renamed from: a */
        boolean f24238a;

        /* renamed from: b */
        String f24239b;

        /* renamed from: b */
        boolean f24240b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C6402c(String str, String str2, File file, boolean z) {
            super();
            this.f24237a = str;
            this.f24239b = str2;
            this.f24236a = file;
            this.f24240b = z;
        }

        /* renamed from: c */
        private boolean m2283c() {
            int i;
            SharedPreferences sharedPreferences = C6399db.this.f24229a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long currentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                currentTimeMillis = jSONObject.getLong("time");
                i = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - currentTimeMillis >= JConstants.DAY) {
                currentTimeMillis = System.currentTimeMillis();
                i = 0;
            } else if (i > 10) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", currentTimeMillis);
                jSONObject2.put("times", i + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                AbstractC6188c.m3165c("JSONException on put " + e.getMessage());
            }
            return true;
        }

        @Override // com.xiaomi.push.C6399db.C6401b, com.xiaomi.push.C6307al.AbstractC6309b
        /* renamed from: a */
        public boolean mo2284a() {
            return C6337bg.m2560e(C6399db.this.f24229a) || (this.f24240b && C6337bg.m2563b(C6399db.this.f24229a));
        }

        @Override // com.xiaomi.push.C6399db.C6401b, com.xiaomi.push.C6307al.AbstractC6309b
        /* renamed from: b */
        public void mo26296b() {
            try {
                if (m2283c()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("uid", C6693bi.m595a());
                    hashMap.put(JThirdPlatFormInterface.KEY_TOKEN, this.f24239b);
                    hashMap.put("net", C6337bg.m2576a(C6399db.this.f24229a));
                    C6337bg.m2565a(this.f24237a, hashMap, this.f24236a, "file");
                }
                this.f24238a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.C6307al.AbstractC6309b
        /* renamed from: c */
        public void mo579c() {
            if (!this.f24238a) {
                this.f24234a++;
                if (this.f24234a < 3) {
                    C6399db.this.f24230a.add(this);
                }
            }
            if (this.f24238a || this.f24234a >= 3) {
                this.f24236a.delete();
            }
            C6399db.this.m2294a((1 << this.f24234a) * AidConstants.EVENT_REQUEST_STARTED);
        }
    }

    private C6399db(Context context) {
        this.f24229a = context;
        this.f24230a.add(new C6400a());
        m2286b(0L);
    }

    /* renamed from: a */
    public static C6399db m2293a(Context context) {
        if (f24228a == null) {
            synchronized (C6399db.class) {
                if (f24228a == null) {
                    f24228a = new C6399db(context);
                }
            }
        }
        f24228a.f24229a = context;
        return f24228a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2294a(long j) {
        C6401b peek = this.f24230a.peek();
        if (peek != null && peek.mo2284a()) {
            m2286b(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2287b() {
        if (!C6294aa.m2703b() && !C6294aa.m2704a()) {
            try {
                File file = new File(this.f24229a.getExternalFilesDir(null) + "/.logcache");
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
    private void m2286b(long j) {
        if (!this.f24230a.isEmpty()) {
            C6521go.m1722a(new C6404dd(this), j);
        }
    }

    /* renamed from: c */
    private void m2285c() {
        while (!this.f24230a.isEmpty()) {
            C6401b peek = this.f24230a.peek();
            if (peek != null) {
                if (peek.mo26296b() || this.f24230a.size() > 6) {
                    AbstractC6188c.m3165c("remove Expired task");
                    this.f24230a.remove(peek);
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m2295a() {
        m2285c();
        m2294a(0L);
    }

    /* renamed from: a */
    public void m2288a(String str, String str2, Date date, Date date2, int i, boolean z) {
        this.f24230a.add(new C6403dc(this, i, date, date2, str, str2, z));
        m2286b(0L);
    }
}
