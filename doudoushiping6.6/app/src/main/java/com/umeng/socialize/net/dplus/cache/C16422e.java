package com.umeng.socialize.net.dplus.cache;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.dplus.p431a.C16399a;
import com.umeng.socialize.net.dplus.p431a.C16400b;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16504c;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.dplus.cache.e */
/* loaded from: classes5.dex */
public class C16422e {

    /* renamed from: a */
    private HandlerThread f51419a;

    /* renamed from: b */
    private Handler f51420b;

    /* renamed from: c */
    private final int f51421c;

    /* renamed from: d */
    private ArrayList<Integer> f51422d;

    /* renamed from: e */
    private ArrayList<Integer> f51423e;

    /* renamed from: f */
    private ArrayList<Integer> f51424f;

    /* renamed from: g */
    private ArrayList<Integer> f51425g;

    /* renamed from: h */
    private ArrayList<Integer> f51426h;

    /* renamed from: com.umeng.socialize.net.dplus.cache.e$a */
    /* loaded from: classes5.dex */
    private static class C16427a {

        /* renamed from: a */
        private static final C16422e f51439a = new C16422e();

        private C16427a() {
        }
    }

    /* renamed from: a */
    public static final C16422e m22854a() {
        return C16427a.f51439a;
    }

    private C16422e() {
        this.f51421c = 1048576;
        this.f51422d = new ArrayList<>();
        this.f51423e = new ArrayList<>();
        this.f51424f = new ArrayList<>();
        this.f51425g = new ArrayList<>();
        this.f51426h = new ArrayList<>();
        this.f51419a = new HandlerThread(C16504c.f51706a, 10);
        this.f51419a.start();
        this.f51420b = new Handler(this.f51419a.getLooper());
    }

    /* renamed from: a */
    public void m22850a(final Context context, final JSONObject jSONObject, final int i, final DplusCacheListener dplusCacheListener) {
        this.f51420b.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache.e.1
            @Override // java.lang.Runnable
            public void run() {
                switch (i) {
                    case C16310c.f50879A /* 24577 */:
                        C16400b.m22945a(context).m22938d(jSONObject);
                        break;
                    case C16310c.f50880B /* 24578 */:
                        C16400b.m22945a(context).m22941a(jSONObject);
                        break;
                    case C16310c.f50881C /* 24579 */:
                        C16400b.m22945a(context).m22940b(jSONObject);
                        break;
                    case C16310c.f50882D /* 24580 */:
                        C16400b.m22945a(context).m22939c(jSONObject);
                        break;
                    case C16310c.f50883E /* 24581 */:
                    case C16310c.f50885G /* 24583 */:
                        C16400b.m22945a(context).m22937e(jSONObject);
                        break;
                    case C16310c.f50884F /* 24582 */:
                    default:
                        C16400b.m22945a(context).m22937e(jSONObject);
                        break;
                }
                dplusCacheListener.mo22894a(null);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject m22852a(android.content.Context r21, int r22) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.net.dplus.cache.C16422e.m22852a(android.content.Context, int):org.json.JSONObject");
    }

    /* renamed from: a */
    public void m22851a(final Context context, final int i, final DplusCacheListener dplusCacheListener) {
        this.f51420b.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache.e.2
            /* JADX WARN: Removed duplicated region for block: B:53:0x016a  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 417
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.net.dplus.cache.C16422e.RunnableC164242.run():void");
            }
        });
    }

    /* renamed from: c */
    private static JSONObject m22845c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("s_sdk_v", "6.7.1");
        jSONObject.put(C16398a.f51307b, C16310c.f50895i);
        return jSONObject;
    }

    /* renamed from: a */
    public void m22853a(final Context context) {
        this.f51420b.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache.e.3
            @Override // java.lang.Runnable
            public void run() {
                if (C16422e.this.f51422d.size() > 0) {
                    C16400b.m22945a(context).m22942a(C16422e.this.f51422d, "s_e");
                    C16422e.this.f51422d.clear();
                }
                if (C16422e.this.f51423e.size() > 0) {
                    C16400b.m22945a(context).m22942a(C16422e.this.f51423e, "auth");
                    C16422e.this.f51423e.clear();
                }
                if (C16422e.this.f51425g.size() > 0) {
                    C16400b.m22945a(context).m22942a(C16422e.this.f51425g, "dau");
                    C16422e.this.f51425g.clear();
                }
                if (C16422e.this.f51424f.size() > 0) {
                    C16400b.m22945a(context).m22942a(C16422e.this.f51424f, "userinfo");
                    C16422e.this.f51424f.clear();
                }
                if (C16422e.this.f51426h.size() > 0) {
                    C16400b.m22945a(context).m22942a(C16422e.this.f51426h, "stats");
                    C16422e.this.f51426h.clear();
                }
            }
        });
    }

    /* renamed from: b */
    public void m22847b(Context context) {
        if (this.f51422d.size() > 0) {
            C16400b.m22945a(context).m22942a(this.f51422d, "s_e");
            this.f51422d.clear();
        }
        if (this.f51423e.size() > 0) {
            C16400b.m22945a(context).m22942a(this.f51423e, "auth");
            this.f51423e.clear();
        }
        if (this.f51425g.size() > 0) {
            C16400b.m22945a(context).m22942a(this.f51425g, "dau");
            this.f51425g.clear();
        }
        if (this.f51424f.size() > 0) {
            C16400b.m22945a(context).m22942a(this.f51424f, "userinfo");
            this.f51424f.clear();
        }
        if (this.f51426h.size() > 0) {
            C16400b.m22945a(context).m22942a(this.f51426h, "stats");
            this.f51426h.clear();
        }
    }

    /* renamed from: c */
    public void m22844c(Context context) {
        C16400b.m22945a(C16502a.m22599a()).m22944a("stats");
    }

    /* renamed from: d */
    public void m22842d(Context context) {
        this.f51420b.post(new Runnable() { // from class: com.umeng.socialize.net.dplus.cache.e.4
            @Override // java.lang.Runnable
            public void run() {
                C16400b.m22945a(C16502a.m22599a()).m22944a("stats");
            }
        });
    }

    /* renamed from: b */
    public static double m22848b() {
        File file = new File(C16399a.f51338a + C16502a.m22597b() + "/databases/", C16399a.f51342e);
        if (file.exists()) {
            return file.length();
        }
        return 0.0d;
    }
}
