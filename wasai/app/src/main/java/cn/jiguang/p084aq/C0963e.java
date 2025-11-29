package cn.jiguang.p084aq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import org.json.JSONObject;

/* renamed from: cn.jiguang.aq.e */
/* loaded from: classes.dex */
public class C0963e extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static volatile C0963e f5354b;

    /* renamed from: a */
    private Context f5355a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.aq.e$a */
    /* loaded from: classes.dex */
    public class C0964a extends AbstractRunnableC1233e {

        /* renamed from: c */
        private Context f5357c;

        public C0964a(Context context) {
            this.f5357c = context;
            this.f6278b = "JLocationv2#RequestConfigAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            String b = C0962d.m20715a().m20711b(this.f5357c);
            C1229b.m19175e(this.f5357c, "JLocationv2_cfg");
            if (!TextUtils.isEmpty(b)) {
                C0962d.m20713a(this.f5357c, b);
                C1229b.m19205B(this.f5357c, b);
                C0963e.this.mo18962c(this.f5357c, "JLocationv2");
            }
        }
    }

    /* renamed from: a */
    public static C0963e m20710a() {
        if (f5354b == null) {
            synchronized (C0963e.class) {
                if (f5354b == null) {
                    f5354b = new C0963e();
                }
            }
        }
        return f5354b;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f5355a = context;
        if (!C1199a.m19304a().m19303a(1500)) {
            return "JLocationv2";
        }
        try {
            String r = C1229b.m19150r(context);
            C0972a.m20678b("JLocationv2", "locationConfig:" + r);
            C0962d.m20713a(context, r);
            if (System.currentTimeMillis() - C1229b.m19173f(context, "JLocationv2_cfg") <= JConstants.DAY) {
                return "JLocationv2";
            }
            m20709b(context, C1199a.m19304a().m19298b(1500));
            return "JLocationv2";
        } catch (Throwable unused) {
            return "JLocationv2";
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        return C1199a.m19304a().m19303a(1500);
    }

    /* renamed from: b */
    public void m20709b(Context context, int i) {
        try {
            C1232d.m19116a(new C0964a(context), i);
        } catch (Throwable th) {
            C0972a.m20675e("JLocationv2", "[requestConfig failed] " + th.getMessage());
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        if (!C1199a.m19304a().m19303a(1500)) {
            return false;
        }
        return C1229b.m19161l(this.f5355a, "JLocation");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    public boolean mo18993b(Context context, String str) {
        if (!C1199a.m19304a().m19303a(1500)) {
            return false;
        }
        return C1229b.m19177d(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (C1199a.m19304a().m19303a(1500)) {
            C0972a.m20678b("JLocationv2", " doBusiness , gpsEnanble:" + C0961c.f5336b + ",wifiEnanble :" + C0961c.f5335a + ",cellEnanble:" + C0961c.f5337c);
            if (C0961c.f5336b && C1199a.m19304a().m19303a(1502)) {
                C0965f.m20707a(context).m20701b();
                if (C1229b.m19188b(context, "JLocationv2_g")) {
                    C0965f.m20707a(context).m20697c();
                    C1229b.m19175e(context, "JLocationv2_g");
                }
            }
            if (C1229b.m19188b(context, "JLocationv2_w") && C0961c.f5335a && C1199a.m19304a().m19303a(1505)) {
                C0965f.m20707a(context).m20708a();
                C1229b.m19175e(context, "JLocationv2_w");
            }
            if (C1229b.m19188b(context, "JLocationv2_c") && C0961c.f5337c && C1199a.m19304a().m19303a(1501)) {
                C0965f.m20707a(context).m20696d();
                C1229b.m19175e(context, "JLocationv2_c");
            }
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    protected boolean mo18963c() {
        return C1229b.m19163k(this.f5355a, "JLocationv2");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1500)) {
            JSONObject e = C0965f.m20707a(context).m20695e();
            if (e == null) {
                C0972a.m20678b("JLocationv2", "there are no data to report");
                return;
            }
            C1232d.m19122a(context, e, "loc_info_v2");
            C1232d.m19127a(context, (Object) e);
            C0972a.m20678b("JLocationv2", "clean cache");
            C0965f.m20707a(context).m20694f();
            super.mo18961d(context, str);
        }
    }
}
