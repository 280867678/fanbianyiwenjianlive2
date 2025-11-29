package d.e.b.g;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v4.app.FragmentActivity;
import com.alipay.sdk.app.PayTask;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.util.a0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.q0;
import com.duoduo.util.s;
import com.duoduo.util.w;
import com.duoduo.util.w0.d;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.f.n;
import d.e.d.d1.a;
import d.e.d.o;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;

/* compiled from: PayMgr.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7986a = "PayMgr";

    /* renamed from: b  reason: collision with root package name */
    private static final String f7987b = k0.b((int) R.string.sync_vip_info);

    /* renamed from: c  reason: collision with root package name */
    private static final String f7988c = k0.b((int) R.string.sync_contract_vip_info);

    /* renamed from: d  reason: collision with root package name */
    private static int f7989d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f7990e = false;

    /* renamed from: f  reason: collision with root package name */
    private static k f7991f = k.Weixin;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class a implements d.b {
        a() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            n0.d(k0.b((int) R.string.server_err));
        }
    }

    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    static class b implements a0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f7992a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f7993b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f7994c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f7995d;

        b(FragmentActivity fragmentActivity, k kVar, long j2, String str) {
            this.f7992a = fragmentActivity;
            this.f7993b = kVar;
            this.f7994c = j2;
            this.f7995d = str;
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            m.b(this.f7992a, this.f7993b, this.f7994c, this.f7995d, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class c implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f7996a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q0 f7997b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f7998c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PayMgr.java */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ JSONObject f7999a;

            a(JSONObject jSONObject) {
                this.f7999a = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                if (cVar.f7996a) {
                    m.c(cVar.f7997b, this.f7999a, cVar.f7998c);
                } else {
                    m.d(cVar.f7997b, this.f7999a, cVar.f7998c);
                }
            }
        }

        c(boolean z, q0 q0Var, boolean z2) {
            this.f7996a = z;
            this.f7997b = q0Var;
            this.f7998c = z2;
        }

        public void a(JSONObject jSONObject) {
            w.a(w.b.NET, new a(jSONObject));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class d implements d.b {
        d() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            o0.d(o0.EVENT_BUY_VIP_WX_RESULT, "OrderNetworkError");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class e implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f8001a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f8002b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f8003c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PayMgr.java */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ JSONObject f8004a;

            a(JSONObject jSONObject) {
                this.f8004a = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                if (eVar.f8001a) {
                    m.b(eVar.f8002b, this.f8004a, eVar.f8003c);
                } else {
                    m.b(eVar.f8002b, eVar.f8003c, this.f8004a);
                }
            }
        }

        e(boolean z, Activity activity, boolean z2) {
            this.f8001a = z;
            this.f8002b = activity;
            this.f8003c = z2;
        }

        public void a(JSONObject jSONObject) {
            w.a(w.b.NET, new a(jSONObject));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class f implements d.b {
        f() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            n0.c(k0.b((int) R.string.pay_no_net));
            o0.d(o0.EVENT_BUY_VIP_ALI_RESULT, "NetworkFailed");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class g extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f8006e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f8007f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f8008g;

        /* compiled from: PayMgr.java */
        /* loaded from: classes.dex */
        class a implements a.d {
            a() {
            }

            @Override // d.e.d.d1.a.d
            public void a() {
                n0.c(k0.b((int) R.string.alipay_verify_fail));
                o0.d(o0.EVENT_BUY_VIP_ALI_RESULT, "VerifyFailed");
            }

            @Override // d.e.d.d1.a.d
            public void b() {
                if (g.this.f8007f) {
                    q.k().f8059c.v = 1;
                } else {
                    q.b(1);
                }
                i.b.a.c.e().c(new n(d.e.b.f.h.VipPay, k.Ali, true));
                i.b.a.c.e().c(new n(d.e.b.f.h.VipInfoChanged));
                g gVar = g.this;
                m.a(5, gVar.f8008g, gVar.f8007f);
            }
        }

        g(String str, boolean z, int i2) {
            this.f8006e = str;
            this.f8007f = z;
            this.f8008g = i2;
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            new d.e.d.d1.a(this.f8006e).a(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class h implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f8010a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8011b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8012c;

        h(boolean z, int i2, int i3) {
            this.f8010a = z;
            this.f8011b = i2;
            this.f8012c = i3;
        }

        public void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                int a2 = s.a(jSONObject, "RetCode", 0);
                String a3 = s.a(jSONObject, "ErrMsg", k0.b((int) R.string.pay_unknown_err));
                if (a2 == 0) {
                    m.a(this.f8011b - 1, this.f8012c, this.f8010a);
                } else if (a2 == 200) {
                    n0.d(k0.b((int) R.string.ctcc_pay_suc));
                    com.duoduo.util.v0.a.b(m.f7986a, "支付成功");
                    q.k().a(this.f8010a);
                } else if (a2 <= 0 || a2 >= 199) {
                    n0.d(k0.b((int) R.string.pay_fail));
                    com.duoduo.util.v0.a.b(m.f7986a, "支付失败:" + a3);
                } else {
                    n0.d(String.format(k0.b((int) R.string.pay_err_info), Integer.valueOf(a2), a3));
                    com.duoduo.util.v0.a.b(m.f7986a, "支付未完成");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class i implements d.b {
        i() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            n0.d(k0.b((int) R.string.server_err));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public static class j implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f8013a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8014b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f8015c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f8016d;

        j(boolean z, int i2, k kVar, int i3) {
            this.f8013a = z;
            this.f8014b = i2;
            this.f8015c = kVar;
            this.f8016d = i3;
        }

        public void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                com.duoduo.util.v0.a.b(m.f7986a, "response::" + jSONObject.toString());
                int a2 = s.a(jSONObject, "RetCode", 0);
                String a3 = s.a(jSONObject, "ErrMsg", k0.b((int) R.string.pay_unknown_err));
                if (a2 != 0) {
                    if (a2 == 200) {
                        int a4 = s.a(jSONObject, "Oid", 0);
                        if (a4 != 0) {
                            n0.d(k0.b((int) R.string.check_contract_suc));
                            m.a(5, a4, this.f8013a);
                        } else {
                            n0.d(String.format(k0.b((int) R.string.check_contract_fail_tips), Integer.valueOf(a2), a3));
                        }
                    } else {
                        n0.d(String.format(k0.b((int) R.string.check_contract_fail_tips), Integer.valueOf(a2), a3));
                    }
                    m.b();
                } else if (this.f8014b == 1) {
                    n0.d(k0.b((int) R.string.sync_data_fail));
                    m.b(this.f8014b - 1, this.f8015c, this.f8016d, this.f8013a);
                }
            }
        }
    }

    /* compiled from: PayMgr.java */
    /* loaded from: classes.dex */
    public enum k {
        Ali("Ali"),
        Weixin("Weixin"),
        DianXin("Dianxin");
        

        /* renamed from: a  reason: collision with root package name */
        private String f8018a;

        k(String str) {
            this.f8018a = str;
        }

        public static k a(String str) {
            if (k0.e(str)) {
                return null;
            }
            if (str.equals("Ali")) {
                return Ali;
            }
            if (str.equals("Weixin")) {
                return Weixin;
            }
            if (str.equals("Dianxian")) {
                return DianXin;
            }
            return null;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f8018a;
        }
    }

    public static void c(FragmentActivity fragmentActivity, k kVar, long j2, String str, boolean z) {
        boolean z2;
        v vVar = q.k().f8059c;
        boolean z3 = vVar != null && vVar.g();
        if (!z3) {
            q.m();
        }
        if (z) {
            if (z3) {
                z2 = vVar.C;
            } else {
                z2 = q.o();
            }
            if (z2) {
                a0.a(fragmentActivity, k0.b((int) R.string.is_auto_pay), k0.b((int) R.string.go_on_pay), new b(fragmentActivity, kVar, j2, str), k0.b((int) R.string.cancel_pay), null, false);
                return;
            }
        }
        b(fragmentActivity, kVar, j2, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(q0 q0Var, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            n0.c(k0.b((int) R.string.creating_order_fail));
            o0.d(o0.EVENT_BUY_VIP_WX_RESULT, "NoResponse");
        } else if (s.a(jSONObject, "RetCode", 0) == 200) {
            com.duoduo.util.v0.a.b(f7986a, "wx pay call app");
            q0Var.a(jSONObject, z);
        } else {
            int a2 = s.a(jSONObject, "RetCode", 0);
            o0.d(o0.EVENT_BUY_VIP_WX_RESULT, "ServerErrCode_" + a2);
            n0.c(k0.b((int) R.string.wx_create_order_fail) + a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(FragmentActivity fragmentActivity, k kVar, long j2, String str, boolean z) {
        if (kVar == k.Ali) {
            a((Activity) fragmentActivity, j2, str, z);
        } else if (kVar == k.Weixin) {
            b((Activity) fragmentActivity, j2, str, z);
        } else {
            o.j(fragmentActivity);
        }
    }

    public static boolean a() {
        if (f7989d == 0) {
            return false;
        }
        b(f7991f == k.Weixin ? 1 : 5, f7991f, f7989d, f7990e);
        return true;
    }

    public static void b() {
        f7989d = 0;
    }

    private static void b(Activity activity, long j2, String str, boolean z) {
        com.duoduo.util.w0.f fVar;
        q0 a2 = q0.a(activity);
        if (!a2.a()) {
            n0.c(k0.b((int) R.string.have_not_wx));
            o0.d(o0.EVENT_BUY_VIP_WX_RESULT, "NotInstallApp");
            return;
        }
        n0.c(k0.b((int) R.string.creating_order));
        v vVar = q.k().f8059c;
        String str2 = com.duoduo.util.h.DEVICE_ID;
        boolean z2 = vVar != null && vVar.g();
        if (z2) {
            fVar = d.e.b.c.a(k.Weixin, vVar.f3717a, str2, j2, vVar.f3720d, str);
        } else {
            k kVar = k.Weixin;
            fVar = d.e.b.c.a(kVar, 0, str2, j2, "设备" + str2, str);
        }
        if (fVar == null) {
            n0.c(k0.b((int) R.string.pay_fail_url_err));
            return;
        }
        com.duoduo.util.v0.a.b(f7986a, "wx pay start");
        com.duoduo.util.w0.k.b().b(fVar, new c(z, a2, z2), new d());
    }

    private static void a(Activity activity, long j2, String str, boolean z) {
        com.duoduo.util.w0.f fVar;
        v vVar = q.k().f8059c;
        boolean z2 = vVar != null && vVar.g();
        String str2 = com.duoduo.util.h.DEVICE_ID;
        if (z2) {
            fVar = d.e.b.c.a(k.Ali, vVar.f3717a, str2, j2, vVar.f3720d, str);
        } else {
            k kVar = k.Ali;
            fVar = d.e.b.c.a(kVar, 0, str2, j2, "设备" + str2, str);
        }
        if (fVar == null) {
            n0.c(k0.b((int) R.string.ctcc_pay_fail));
            return;
        }
        com.duoduo.util.v0.a.b(f7986a, "ali pay start");
        com.duoduo.util.w0.k.b().b(fVar, new e(z, activity, z2), new f());
        n0.c(k0.b((int) R.string.creating_order));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(q0 q0Var, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            n0.c(k0.b((int) R.string.creating_order_fail));
            o0.d(o0.EVENT_SIGN_WX_RESULT, "ContractNoResponse");
        } else if (s.a(jSONObject, "RetCode", 0) == 200) {
            String a2 = s.a(jSONObject, "Data", "");
            if (k0.e(a2)) {
                n0.c(k0.b((int) R.string.create_order_err));
                return;
            }
            f7989d = s.a(jSONObject, "Cid", 0);
            f7990e = z;
            f7991f = k.Weixin;
            q0Var.b(a2);
        } else {
            n0.c(k0.b((int) R.string.create_wx_order_fail));
            o0.d(o0.EVENT_SIGN_WX_RESULT, "ContractErrCode_" + s.a(jSONObject, "RetCode", 0));
        }
    }

    public static void a(int i2, int i3, boolean z) {
        if (i2 > 0) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            n0.d(f7987b);
            com.duoduo.util.v0.a.b("pay", "尝试同步服务数据：" + i2);
            com.duoduo.util.w0.k.b().b(d.e.b.c.a(i3), new h(z, i2, i3), new i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public static void b(Activity activity, boolean z, JSONObject jSONObject) {
        if (!com.duoduo.util.c.a((Context) App.d(), "com.eg.android.AlipayGphone")) {
            n0.d(k0.b((int) R.string.have_not_alipay));
        }
        int a2 = s.a(jSONObject, "RetCode", 200);
        if (a2 != 200) {
            n0.c(k0.b((int) R.string.pay_order_fail));
            o0.d(o0.EVENT_BUY_VIP_ALI_RESULT, "PayOrder_" + a2);
            return;
        }
        String a3 = s.a(jSONObject, "data", "");
        if (k0.e(a3)) {
            n0.c(k0.b((int) R.string.pay_order_get_info_fail));
            o0.d(o0.EVENT_BUY_VIP_ALI_RESULT, "OrderEmptyData");
            return;
        }
        int a4 = s.a(jSONObject, "Oid", 0);
        String pay = new PayTask(activity).pay(a3, true);
        if (k0.e(pay)) {
            n0.c(k0.b((int) R.string.open_alipay_fail));
            o0.d(o0.EVENT_BUY_VIP_ALI_RESULT, "CallAppFailed");
            return;
        }
        d.e.a.a.c.b().b(new g(pay, z, a4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Activity activity, JSONObject jSONObject, boolean z) {
        int a2 = s.a(jSONObject, "RetCode", 200);
        if (a2 != 200) {
            n0.c(k0.b((int) R.string.pay_order_fail));
            o0.d(o0.EVENT_BUY_VIP_ALI_RESULT, "ContractOrder_" + a2);
            com.duoduo.util.v0.a.b(f7986a, "alipay error:" + a2);
            return;
        }
        String a3 = s.a(jSONObject, "Data", "");
        if (k0.e(a3)) {
            n0.c(k0.b((int) R.string.pay_order_get_info_fail));
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startapp?appId=20000067&url=" + URLEncoder.encode(a3, "utf-8")));
            f7989d = s.a(jSONObject, "Cid", 0);
            f7990e = z;
            f7991f = k.Ali;
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e2) {
            e2.printStackTrace();
            n0.a("请检查您的手机是否有安装支付宝");
        } catch (UnsupportedEncodingException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i2, k kVar, int i3, boolean z) {
        if (i3 != 0 && i2 > 0) {
            n0.d(f7988c);
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            com.duoduo.util.v0.a.b("pay", "尝试同步服务数据：" + i2);
            boolean z2 = true;
            if (i2 != 1) {
                z2 = false;
            }
            com.duoduo.util.w0.k.b().c(d.e.b.c.a(kVar, i3, z2), new j(z, i2, kVar, i3), new a());
        }
    }
}
