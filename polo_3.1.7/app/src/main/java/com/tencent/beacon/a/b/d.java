package com.tencent.beacon.a.b;

import android.os.Build;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.base.net.HttpMethod;
import com.tencent.beacon.base.net.a.f;
import com.tencent.beacon.base.net.e;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: AttaReport.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static volatile d f5905a;

    /* renamed from: b  reason: collision with root package name */
    public static final Map<String, String> f5906b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public boolean f5907c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5908d = false;

    /* compiled from: AttaReport.java */
    /* loaded from: classes2.dex */
    public class a implements com.tencent.beacon.base.net.a.b<com.tencent.beacon.base.net.a> {
        public a(d dVar) {
        }

        @Override // com.tencent.beacon.base.net.a.b
        public void a(e eVar) {
        }

        public void a(com.tencent.beacon.base.net.a aVar) {
            c.a("AttaReport", "net ret: " + aVar.toString(), new Object[0]);
        }
    }

    /* compiled from: AttaReport.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f5909b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5910c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Throwable f5911d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ com.tencent.beacon.base.net.a.b f5912e;

        public b(String str, String str2, Throwable th, com.tencent.beacon.base.net.a.b bVar) {
            this.f5909b = str;
            this.f5910c = str2;
            this.f5911d = th;
            this.f5912e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(d.f5906b);
                linkedHashMap.put("error_code", this.f5909b);
                linkedHashMap.put("error_msg", this.f5910c);
                linkedHashMap.put("error_stack_full", com.tencent.beacon.a.e.b.a(this.f5911d));
                linkedHashMap.put("_dc", String.valueOf(Math.random()));
                com.tencent.beacon.base.net.d.c().a(f.b().b("https://h.trace.qq.com/kv").a("atta").a(linkedHashMap).a(HttpMethod.POST).a()).a(this.f5912e);
                c.d("[atta] upload a new error, errorCode: %s, message: %s, stack: %s", this.f5909b, this.f5910c, com.tencent.beacon.a.e.b.a(this.f5911d));
            }
        }
    }

    public static synchronized d b() {
        d dVar;
        synchronized (d.class) {
            if (f5905a == null) {
                synchronized (d.class) {
                    if (f5905a == null) {
                        f5905a = new d();
                    }
                }
            }
            dVar = f5905a;
        }
        return dVar;
    }

    private synchronized void d() {
        if (!this.f5907c) {
            f5906b.put("attaid", "00400014144");
            f5906b.put("token", "6478159937");
            f5906b.put("error_code", "");
            f5906b.put("platform", "Android");
            f5906b.put("uin", com.tencent.beacon.a.c.e.k().d());
            Map<String, String> map = f5906b;
            map.put("model", Build.BOARD + ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL);
            f5906b.put("os", com.tencent.beacon.a.c.e.k().t());
            f5906b.put("error_msg", "");
            f5906b.put("error_stack_full", "");
            f5906b.put("app_version", com.tencent.beacon.a.c.b.a());
            f5906b.put("sdk_version", com.tencent.beacon.a.c.c.d().i());
            f5906b.put("product_id", com.tencent.beacon.a.c.c.d().f());
            f5906b.put("_dc", "");
            this.f5907c = true;
        }
    }

    public boolean c() {
        if (this.f5908d) {
            return true;
        }
        if (c.a()) {
            return false;
        }
        String d2 = com.tencent.beacon.a.c.e.k().d();
        return !TextUtils.isEmpty(d2) && ((double) Math.abs(d2.hashCode() % 10000)) < 100.0d;
    }

    public void a(boolean z) {
        this.f5908d = z;
    }

    public synchronized void a(String str, String str2) {
        a(str, str2, null);
    }

    public synchronized void a(String str, String str2, Throwable th) {
        a(str, str2, th, new a(this));
    }

    public synchronized void a(String str, String str2, Throwable th, com.tencent.beacon.base.net.a.b<com.tencent.beacon.base.net.a> bVar) {
        if (c()) {
            if (!this.f5907c) {
                d();
            }
            if (TextUtils.isEmpty(str)) {
                c.b("[atta] errorCode isn't valid value!", new Object[0]);
            } else {
                com.tencent.beacon.a.b.a.a().a(new b(str, str2, th, bVar));
            }
        }
    }
}
