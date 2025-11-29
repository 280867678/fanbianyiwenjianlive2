package d.l.c;

import android.content.Context;
import android.content.SharedPreferences;
import com.duoduo.util.t;
import com.xiaomi.push.service.c0;
import d.l.c.m;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h2 {

    /* renamed from: c  reason: collision with root package name */
    private static volatile h2 f10273c;

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentLinkedQueue<b> f10274a = new ConcurrentLinkedQueue<>();

    /* renamed from: b  reason: collision with root package name */
    private Context f10275b;

    /* loaded from: classes.dex */
    class a extends b {
        a() {
            super();
        }

        @Override // d.l.c.h2.b, d.l.c.m.b
        /* renamed from: b */
        public void mo5714b() {
            h2.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends m.b {

        /* renamed from: a  reason: collision with root package name */
        long f10277a = System.currentTimeMillis();

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        @Override // d.l.c.m.b
        public boolean a() {
            return true;
        }

        @Override // d.l.c.m.b
        /* renamed from: b */
        public void mo5714b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // d.l.c.m.b
        /* renamed from: b  reason: collision with other method in class */
        public final boolean mo5714b() {
            return System.currentTimeMillis() - this.f10277a > 172800000;
        }
    }

    /* loaded from: classes.dex */
    class c extends b {

        /* renamed from: c  reason: collision with root package name */
        String f10279c;

        /* renamed from: d  reason: collision with root package name */
        String f10280d;

        /* renamed from: e  reason: collision with root package name */
        File f10281e;

        /* renamed from: f  reason: collision with root package name */
        int f10282f;

        /* renamed from: g  reason: collision with root package name */
        boolean f10283g;

        /* renamed from: h  reason: collision with root package name */
        boolean f10284h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(String str, String str2, File file, boolean z) {
            super();
            this.f10279c = str;
            this.f10280d = str2;
            this.f10281e = file;
            this.f10284h = z;
        }

        private boolean c() {
            int i2;
            int i3 = 0;
            SharedPreferences sharedPreferences = h2.this.f10275b.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long currentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                currentTimeMillis = jSONObject.getLong("time");
                i2 = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i2 = 0;
            }
            if (System.currentTimeMillis() - currentTimeMillis >= t.T_MS_DAY) {
                currentTimeMillis = System.currentTimeMillis();
            } else if (i2 > 10) {
                return false;
            } else {
                i3 = i2;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", currentTimeMillis);
                jSONObject2.put("times", i3 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e2) {
                d.l.a.a.a.c.c("JSONException on put " + e2.getMessage());
            }
            return true;
        }

        @Override // d.l.c.h2.b, d.l.c.m.b
        public boolean a() {
            return t.d(h2.this.f10275b) || (this.f10284h && t.b(h2.this.f10275b));
        }

        @Override // d.l.c.h2.b, d.l.c.m.b
        /* renamed from: b */
        public void mo5714b() {
            try {
                if (c()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("uid", c0.a());
                    hashMap.put("token", this.f10280d);
                    hashMap.put("net", t.m5930a(h2.this.f10275b));
                    t.a(this.f10279c, hashMap, this.f10281e, e.a.a.d.c.b.SCHEME_FILE_TAG);
                }
                this.f10283g = true;
            } catch (IOException unused) {
            }
        }

        @Override // d.l.c.m.b
        /* renamed from: c  reason: collision with other method in class */
        public void mo5715c() {
            if (!this.f10283g) {
                this.f10282f++;
                if (this.f10282f < 3) {
                    h2.this.f10274a.add(this);
                }
            }
            if (this.f10283g || this.f10282f >= 3) {
                this.f10281e.delete();
            }
            h2.this.a((1 << this.f10282f) * 1000);
        }
    }

    private h2(Context context) {
        this.f10275b = context;
        this.f10274a.add(new a());
        b(0L);
    }

    public static h2 a(Context context) {
        if (f10273c == null) {
            synchronized (h2.class) {
                if (f10273c == null) {
                    f10273c = new h2(context);
                }
            }
        }
        f10273c.f10275b = context;
        return f10273c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2) {
        b peek = this.f10274a.peek();
        if (peek != null && peek.a()) {
            b(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (!d.l.c.b.b() && !d.l.c.b.m5618a()) {
            try {
                File file = new File(this.f10275b.getExternalFilesDir(null) + "/.logcache");
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        file2.delete();
                    }
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    private void b(long j2) {
        if (!this.f10274a.isEmpty()) {
            w5.a(new j2(this), j2);
        }
    }

    private void c() {
        while (!this.f10274a.isEmpty()) {
            b peek = this.f10274a.peek();
            if (peek != null) {
                if (peek.mo5714b() || this.f10274a.size() > 6) {
                    d.l.a.a.a.c.c("remove Expired task");
                    this.f10274a.remove(peek);
                } else {
                    return;
                }
            }
        }
    }

    public void a() {
        c();
        a(0L);
    }

    public void a(String str, String str2, Date date, Date date2, int i2, boolean z) {
        this.f10274a.add(new i2(this, i2, date, date2, str, str2, z));
        b(0L);
    }
}
