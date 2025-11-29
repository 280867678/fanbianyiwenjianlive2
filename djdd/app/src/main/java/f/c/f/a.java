package f.c.f;

import a.b.a.g0;
import android.content.Context;
import f.b.c.e;
import f.c.c.m;
import f.c.d.c;
import f.c.d.d;
import f.c.h.b;
import f.d.c;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MtopConfig.java */
/* loaded from: classes.dex */
public class a {
    public static f.b.b.a logAdapterImpl;
    public m N;
    @g0

    /* renamed from: a  reason: collision with root package name */
    public final String f11554a;

    /* renamed from: b  reason: collision with root package name */
    public f.c.g.a f11555b;

    /* renamed from: e  reason: collision with root package name */
    public Context f11558e;

    /* renamed from: h  reason: collision with root package name */
    public String f11561h;

    /* renamed from: i  reason: collision with root package name */
    public String f11562i;

    /* renamed from: j  reason: collision with root package name */
    public String f11563j;

    /* renamed from: k  reason: collision with root package name */
    public int f11564k;
    public volatile f.e.a l;
    public String m;
    public String n;
    public String o;
    public String p;
    public int q;
    public String r;
    public String s;
    public String t;
    public volatile long u;
    public c.a.a.a w;
    public f.c.i.a x;
    public f.c.b.a y;
    public b z;

    /* renamed from: c  reason: collision with root package name */
    public d f11556c = d.ONLINE;

    /* renamed from: d  reason: collision with root package name */
    public c f11557d = c.GW_INNER;

    /* renamed from: f  reason: collision with root package name */
    public int f11559f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f11560g = 0;
    public final byte[] v = new byte[0];
    public AtomicBoolean A = new AtomicBoolean(true);
    public volatile boolean B = false;
    public volatile boolean C = true;
    public volatile boolean D = false;
    public final Set<Integer> E = new CopyOnWriteArraySet();
    private Map<String, String> F = new ConcurrentHashMap();
    public final Map<String, String> G = new ConcurrentHashMap();
    public final Map<String, String> H = new ConcurrentHashMap();
    public final Map<String, String> I = new ConcurrentHashMap();
    private AtomicBoolean J = new AtomicBoolean(false);
    public c.a K = null;
    public f.a.b.b L = null;
    public final C0324a M = new C0324a();

    public a(String str) {
        this.f11554a = str;
    }

    public void a(@g0 String str, @g0 String str2) {
        if (f.b.c.d.c(str) && f.b.c.d.c(str2)) {
            a().put(str, str2);
            if (e.a(e.a.DebugEnable)) {
                e.a("mtopsdk.MtopConfig", "[registerMtopSdkProperty]register MtopSdk Property succeed,key=" + str + ",value=" + str2);
            }
        }
    }

    public Map<String, String> a() {
        if (this.J.compareAndSet(false, true)) {
            try {
                InputStream open = this.f11558e.getAssets().open("mtopsdk.property");
                Properties properties = new Properties();
                properties.load(open);
                if (!properties.isEmpty()) {
                    for (Map.Entry entry : properties.entrySet()) {
                        try {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if (key == null || value == null) {
                                e.b("mtopsdk.MtopConfig", "invalid mtopsdk property,key=" + key + ",value=" + value);
                            } else {
                                this.F.put(key.toString(), value.toString());
                            }
                        } catch (Exception e2) {
                            e.a("mtopsdk.MtopConfig", "load mtopsdk.property in android assets directory error.", e2);
                        }
                    }
                }
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.MtopConfig", " load mtopsdk.property file in android assets directory succeed");
                }
            } catch (Exception unused) {
                e.b("mtopsdk.MtopConfig", "load mtopsdk.property in android assets directory failed!");
            }
        }
        return this.F;
    }

    /* compiled from: MtopConfig.java */
    /* renamed from: f.c.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0324a {
        public static final int FOR_DAILY = 2;
        public static final int FOR_DAILY_2ND = 3;
        public static final int FOR_ONLINE = 0;
        public static final int FOR_PREPARED = 1;

        /* renamed from: a  reason: collision with root package name */
        private String[] f11565a = new String[4];

        C0324a() {
            String[] strArr = this.f11565a;
            strArr[0] = "acs.m.taobao.com";
            strArr[1] = "acs.wapa.taobao.com";
            strArr[2] = "acs.waptest.taobao.com";
            strArr[3] = "api.waptest2nd.taobao.com";
        }

        public String a(d dVar) {
            int i2 = f.f11574a[dVar.ordinal()];
            if (i2 == 1) {
                return this.f11565a[0];
            }
            if (i2 == 2) {
                return this.f11565a[1];
            }
            if (i2 == 3) {
                return this.f11565a[2];
            }
            if (i2 != 4) {
                return this.f11565a[0];
            }
            return this.f11565a[3];
        }

        public void a(d dVar, String str) {
            int i2 = f.f11574a[dVar.ordinal()];
            if (i2 == 1) {
                this.f11565a[0] = str;
            } else if (i2 == 2) {
                this.f11565a[1] = str;
            } else if (i2 == 3) {
                this.f11565a[2] = str;
            } else if (i2 == 4) {
                this.f11565a[3] = str;
            }
        }
    }
}
