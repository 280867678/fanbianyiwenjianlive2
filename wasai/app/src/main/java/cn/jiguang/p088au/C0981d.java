package cn.jiguang.p088au;

import android.annotation.SuppressLint;
import android.content.Context;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p089av.C0982a;
import cn.jiguang.p090aw.C0987b;
import cn.jiguang.p090aw.C0989c;
import cn.jiguang.p090aw.C0991e;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import org.json.JSONArray;

/* renamed from: cn.jiguang.au.d */
/* loaded from: classes.dex */
public class C0981d extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static volatile C0981d f5391b;

    /* renamed from: a */
    private Context f5392a;

    /* renamed from: c */
    private C0982a f5393c;

    /* renamed from: a */
    public static C0981d m20646a() {
        if (f5391b == null) {
            synchronized (C0981d.class) {
                if (f5391b == null) {
                    f5391b = new C0981d();
                }
            }
        }
        return f5391b;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f5392a = context;
        C0991e.f5439a = true;
        return "JWakeReport";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    public boolean mo18993b(Context context, String str) {
        return C1229b.m19177d(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        this.f5393c = C0987b.m20629b(context);
        super.mo18962c(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (this.f5393c.f5413t) {
            JSONArray b = C0989c.m20614b(context);
            if (b == null || b.length() == 0) {
                C0972a.m20678b("JWakeReport", "no report wakeData");
            } else {
                C0972a.m20678b("JWakeReport", "report wakeData:" + b);
                C1232d.m19127a(context, b);
                C0989c.m20609c(context);
            }
        } else {
            C0972a.m20675e("JWakeReport", "server set do not report wake data.");
        }
        if (this.f5393c.f5414u) {
            JSONArray a = C0991e.m20606a(context);
            if (a == null || a.length() == 0) {
                C0972a.m20678b("JWakeReport", "no report wakedData");
            } else {
                C0972a.m20678b("JWakeReport", "report wakedData:" + a);
                C1232d.m19127a(context, a);
                C0991e.m20595d(context);
            }
        } else {
            C0972a.m20675e("JWakeReport", "server set do not report waked data.");
        }
        super.mo18961d(context, str);
    }
}
