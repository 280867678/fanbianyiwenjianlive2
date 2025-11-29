package tencent.p558r7;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Objects;
import tencent.p465o7.C3671a4;
import tencent.p465o7.C3686b4;
import tencent.p465o7.C3731e4;
import tencent.p465o7.C3746f4;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.j5 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4878j5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ BinderC4783b6 f18994a;

    /* renamed from: b */
    public final /* synthetic */ String f18995b;

    /* renamed from: c */
    public final /* synthetic */ Bundle f18996c;

    public /* synthetic */ RunnableC4878j5(BinderC4783b6 b6Var, String str, Bundle bundle) {
        this.f18994a = b6Var;
        this.f18995b = str;
        this.f18996c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4992t tVar;
        BinderC4783b6 b6Var = this.f18994a;
        String str = this.f18995b;
        Bundle bundle = this.f18996c;
        C4908m mVar = b6Var.f18720a.f18906c;
        C4859ha.m4221I(mVar);
        mVar.mo4266h();
        mVar.m3916i();
        C4866i5 i5Var = mVar.f18755a;
        C5817h0.m2436n(str);
        C5817h0.m2436n("dep");
        TextUtils.isEmpty("");
        if (bundle == null || bundle.isEmpty()) {
            tVar = new C4992t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    i5Var.mo4174d().f19578f.m3909a("Param name can't be null");
                    it.remove();
                } else {
                    Object o = i5Var.m4178A().m3997o(next, bundle2.get(next));
                    if (o == null) {
                        i5Var.mo4174d().f19581i.m3908b("Param value can't be null", i5Var.f18961m.m3922e(next));
                        it.remove();
                    } else {
                        i5Var.m4178A().m4037B(bundle2, next, o);
                    }
                }
            }
            tVar = new C4992t(bundle2);
        }
        C4883ja jaVar = mVar.f19470b.f18910g;
        C4859ha.m4221I(jaVar);
        C3671a4 w = C3686b4.m6368w();
        if (w.f16030c) {
            w.m5787k();
            w.f16030c = false;
        }
        C3686b4.m6377I((C3686b4) w.f16029b, 0L);
        for (String str2 : tVar.f19427a.keySet()) {
            C3731e4 w2 = C3746f4.m6207w();
            w2.m6279m(str2);
            Object z = tVar.m3937z(str2);
            Objects.requireNonNull(z, "null reference");
            jaVar.m4141H(w2, z);
            w.m6408o(w2);
        }
        byte[] i = ((C3686b4) w.m5789i()).m5991i();
        mVar.f18755a.mo4174d().f19586n.m3907c("Saving default event parameters, appId, data size", mVar.f18755a.f18961m.m3923d(str), Integer.valueOf(i.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", i);
        try {
            if (mVar.m4089A().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                mVar.f18755a.mo4174d().f19578f.m3908b("Failed to insert default event parameters (got -1). appId", C5068z3.m3890t(str));
            }
        } catch (SQLiteException e) {
            mVar.f18755a.mo4174d().f19578f.m3907c("Error storing default event parameters. appId", C5068z3.m3890t(str), e);
        }
    }
}
