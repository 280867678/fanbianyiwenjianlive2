package cn.jiguang.p125o;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import org.json.JSONObject;

/* renamed from: cn.jiguang.o.a */
/* loaded from: classes.dex */
public abstract class AbstractC1225a {

    /* renamed from: cn.jiguang.o.a$a */
    /* loaded from: classes.dex */
    public class C1226a extends AbstractRunnableC1233e {

        /* renamed from: c */
        private Context f6258c;

        /* renamed from: d */
        private String f6259d;

        /* renamed from: e */
        private Bundle f6260e;

        C1226a(Context context, String str, Bundle bundle) {
            this.f6258c = context;
            this.f6259d = str;
            this.f6260e = bundle;
            this.f6278b = str + "#BundleAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            try {
                AbstractC1225a.this.m19221a(this.f6258c, this.f6259d, this.f6260e);
            } catch (Throwable th) {
                C0972a.m20675e("JCommon", "BundleAction failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: cn.jiguang.o.a$b */
    /* loaded from: classes.dex */
    public class C1227b extends AbstractRunnableC1233e {

        /* renamed from: c */
        private Context f6262c;

        /* renamed from: d */
        private String f6263d;

        C1227b(Context context, String str) {
            this.f6262c = context;
            this.f6263d = str;
            this.f6278b = str + "#CommonAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            try {
                C1199a.m19304a().m19301a(this.f6263d);
                AbstractC1225a.this.m19208e(this.f6262c, this.f6263d);
            } catch (Throwable th) {
                C0972a.m20675e("JCommon", "dealAction failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: cn.jiguang.o.a$c */
    /* loaded from: classes.dex */
    public class C1228c extends AbstractRunnableC1233e {

        /* renamed from: c */
        private Context f6265c;

        /* renamed from: d */
        private String f6266d;

        /* renamed from: e */
        private JSONObject f6267e;

        C1228c(Context context, String str, JSONObject jSONObject) {
            this.f6265c = context;
            this.f6266d = str;
            this.f6267e = jSONObject;
            this.f6278b = str + "#JsonAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            try {
                AbstractC1225a.this.m19220a(this.f6265c, this.f6266d, this.f6267e);
            } catch (Throwable th) {
                C0972a.m20675e("JCommon", "JsonAction-deal failed:" + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19221a(Context context, String str, Bundle bundle) {
        mo19215a(str, bundle);
        boolean d = mo19210d();
        C0972a.m20678b("JCommon", str + " isActionBundleEnable:" + d);
        if (d) {
            mo18962c(context, str);
            mo18961d(context, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19220a(Context context, String str, JSONObject jSONObject) {
        mo18964a(str, jSONObject);
        if (jSONObject.optInt("cmd") != 45) {
            boolean c = mo18963c();
            C0972a.m20678b("JCommon", str + " isActionCommandEnable:" + c);
            if (c) {
                mo18962c(context, str);
                mo18961d(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m19208e(Context context, String str) {
        boolean a = mo18986a(context, str);
        C0972a.m20678b("JCommon", str + " isBusinessEnable:" + a);
        if (a) {
            mo18962c(context, str);
        }
        boolean b = mo18993b(context, str);
        C0972a.m20678b("JCommon", str + " isReportEnable:" + b);
        if (b) {
            mo18961d(context, str);
        }
    }

    /* renamed from: f */
    private boolean m19207f(Context context, String str) {
        boolean b = mo19214b();
        boolean c = mo18963c();
        boolean d = mo19209d(context);
        boolean z = b && c && d;
        C0972a.m20678b("JCommon", str + " isActionEnable:" + z + ",actionUserEnable:" + b + ",actionCommandEnable:" + c + ",actionUidEnable:" + d);
        return z;
    }

    /* renamed from: a */
    protected abstract String mo18965a(Context context);

    /* renamed from: a */
    public void m19223a(Context context, int i) {
        String a = mo18965a(context);
        C0972a.m20678b("JCommon", "executeActionSingle: [" + a + "] from heartBeat, will delay " + i + "ms execute");
        boolean f = m19207f(context, a);
        boolean a2 = mo18986a(context, a);
        C0972a.m20678b("JCommon", a + " isActionEnable:" + f + ", isBusinessEnable:" + a2);
        if (f && a2) {
            C1232d.m19116a(new C1227b(context, a), i);
        }
    }

    /* renamed from: a */
    public void m19222a(Context context, Bundle bundle) {
        String a = mo18965a(context);
        C0972a.m20678b("JCommon", "executeBundleAction: [" + a + "] from bundle");
        boolean b = mo19214b();
        C0972a.m20678b("JCommon", a + " isActionUserEnable:" + b);
        if (b) {
            C1232d.m19117a(new C1226a(context, a, bundle));
        }
    }

    /* renamed from: a */
    public void m19219a(Context context, JSONObject jSONObject) {
        String a = mo18965a(context);
        C0972a.m20678b("JCommon", "executeJsonAction: [" + a + "] from cmd");
        boolean b = mo19214b();
        C0972a.m20678b("JCommon", a + " isActionUserEnable:" + b);
        if (b) {
            C1232d.m19117a(new C1228c(context, a, jSONObject));
        }
    }

    /* renamed from: a */
    protected void mo19215a(String str, Bundle bundle) {
        if (bundle != null) {
            C0972a.m20678b("JCommon", str + " parseJson:" + bundle.toString());
        }
    }

    /* renamed from: a */
    protected void mo18964a(String str, JSONObject jSONObject) {
    }

    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        return C1229b.m19198a(context, str);
    }

    /* renamed from: b */
    public void m19213b(Context context) {
        try {
            String a = mo18965a(context);
            C0972a.m20678b("JCommon", "executeAction: [" + a + "] from heartBeat");
            boolean f = m19207f(context, a);
            boolean a2 = mo18986a(context, a);
            C0972a.m20678b("JCommon", a + " - isActionEnable:" + f + ", isBusinessEnable:" + a2);
            if (f && a2) {
                C1232d.m19117a(new C1227b(context, a));
            }
        } catch (Throwable th) {
            C0972a.m20678b("JCommon", "executeAction failed, error:" + th);
        }
    }

    /* renamed from: b */
    public void m19212b(Context context, JSONObject jSONObject) {
        String a = mo18965a(context);
        C0972a.m20678b("JCommon", "executeCommandActionSingle: [" + a + "] from cmd");
        boolean b = mo19214b();
        C0972a.m20678b("JCommon", a + " isActionUserEnable:" + b);
        if (b) {
            C1232d.m19117a(new C1228c(context, a, jSONObject));
        }
    }

    /* renamed from: b */
    protected boolean mo19214b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public boolean mo18993b(Context context, String str) {
        return C1229b.m19181c(context, str);
    }

    /* renamed from: c */
    public void m19211c(Context context) {
        String a = mo18965a(context);
        C0972a.m20678b("JCommon", "executeCommandAction: [" + a + "] from cmd");
        if (m19207f(context, a)) {
            C1232d.m19117a(new C1227b(context, a));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        C1229b.m19175e(context, str);
    }

    /* renamed from: c */
    protected boolean mo18963c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        C1229b.m19169h(context, str);
    }

    /* renamed from: d */
    protected boolean mo19210d() {
        return true;
    }

    /* renamed from: d */
    protected boolean mo19209d(Context context) {
        return C1232d.m19106c(context) > 0;
    }

    /* renamed from: e */
    public Object mo18992e(Context context) {
        return null;
    }
}
