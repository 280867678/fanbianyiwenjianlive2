package tencent.p343k9;

import java.util.Objects;
import tencent.p188f9.FirebaseApp;
import tencent.p467o9.C4082v;
import tencent.p467o9.CallableC4084w;
import tencent.p467o9.CrashlyticsCore;

/* compiled from: FirebaseCrashlytics.java */
/* renamed from: tencent.k9.i */
/* loaded from: classes.dex */
public class C2879i {

    /* renamed from: a */
    public final CrashlyticsCore f12747a;

    public C2879i(CrashlyticsCore a0Var) {
        this.f12747a = a0Var;
    }

    /* renamed from: a */
    public static C2879i m7398a() {
        FirebaseApp b = FirebaseApp.m8607b();
        b.m8608a();
        C2879i iVar = (C2879i) b.f9154d.mo7753a(C2879i.class);
        Objects.requireNonNull(iVar, "FirebaseCrashlytics component is not present.");
        return iVar;
    }

    /* renamed from: b */
    public void m7397b(String str) {
        CrashlyticsCore a0Var = this.f12747a;
        Objects.requireNonNull(a0Var);
        long currentTimeMillis = System.currentTimeMillis() - a0Var.f16209c;
        C4082v vVar = a0Var.f16212f;
        vVar.f16319d.m5393b(new CallableC4084w(vVar, currentTimeMillis, str));
    }
}
