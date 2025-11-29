package com.tencent.beacon.c;

import android.content.Context;
import android.util.Base64;
import com.tencent.beacon.a.c.c;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.Date;

/* compiled from: StrategyHolder.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static volatile g f6101a;

    /* renamed from: b  reason: collision with root package name */
    public c f6102b;

    /* renamed from: c  reason: collision with root package name */
    public final String f6103c = "sid";

    /* renamed from: d  reason: collision with root package name */
    public String f6104d = "";

    /* renamed from: e  reason: collision with root package name */
    public boolean f6105e = true;

    /* renamed from: f  reason: collision with root package name */
    public int f6106f = 8081;

    /* renamed from: h  reason: collision with root package name */
    public String f6108h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f6109i = "";

    /* renamed from: g  reason: collision with root package name */
    public final Context f6107g = c.d().c();

    /* compiled from: StrategyHolder.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.this.f6107g != null) {
                g gVar = g.this;
                gVar.a(gVar.f6107g);
            }
        }
    }

    /* compiled from: StrategyHolder.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f6111b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f6112c;

        public b(g gVar, String str, String str2) {
            this.f6111b = str;
            this.f6112c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Date d2 = com.tencent.beacon.a.e.b.d(this.f6111b);
            long time = d2 != null ? d2.getTime() / 1000 : 0L;
            if (time == 0) {
                time = (new Date().getTime() / 1000) + TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
            }
            com.tencent.beacon.a.d.a.a().edit().putString("sid_value", this.f6112c).putLong("sid_mt", time);
        }
    }

    public g() {
        com.tencent.beacon.a.b.a.a().a(new a());
    }

    public static g b() {
        if (f6101a == null) {
            synchronized (g.class) {
                if (f6101a == null) {
                    f6101a = new g();
                }
            }
        }
        return f6101a;
    }

    public synchronized String c() {
        return this.f6104d;
    }

    public synchronized String d() {
        return this.f6108h;
    }

    public synchronized void a(String str, String str2) {
        com.tencent.beacon.a.e.c.a("[net] -> update local sid|time[%s|%s].", str, str2);
        this.f6104d = str;
        com.tencent.beacon.a.b.a.a().a(new b(this, str2, str));
    }

    public void a(c cVar) {
        this.f6102b = cVar;
    }

    public synchronized void a(Context context) {
        com.tencent.beacon.a.d.a a2 = com.tencent.beacon.a.d.a.a();
        String string = a2.getString("sid_value", "");
        if (a2.getLong("sid_mt", 0L) > new Date().getTime() / 1000) {
            b(string);
        }
        a(context, com.tencent.beacon.a.e.b.a());
    }

    public synchronized void b(String str) {
        this.f6104d = str;
    }

    public synchronized void a(Context context, String str) {
        this.f6109i = str;
        byte[] a2 = com.tencent.beacon.base.net.c.c.a(context, str);
        if (a2 != null) {
            this.f6108h = Base64.encodeToString(a2, 2);
        }
    }

    public synchronized String a() {
        return this.f6109i;
    }

    public String a(String str) {
        c cVar = this.f6102b;
        if (cVar != null) {
            return cVar.a(str);
        }
        return null;
    }
}
