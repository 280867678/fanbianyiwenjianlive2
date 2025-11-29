package tencent.p558r7;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import tencent.p279i7.C2384c;
import tencent.p465o7.C3843lb;
import tencent.p465o7.C4052zc;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.p9 */
/* loaded from: classes.dex */
public final class C4954p9 {

    /* renamed from: a */
    public final /* synthetic */ C4966q9 f19300a;

    public C4954p9(C4966q9 q9Var) {
        this.f19300a = q9Var;
    }

    /* renamed from: a */
    public final void m3974a() {
        this.f19300a.mo4266h();
        C4925n4 t = this.f19300a.f18755a.m4158t();
        Objects.requireNonNull((C2384c) this.f19300a.f18755a.f18962n);
        if (t.m4046t(System.currentTimeMillis())) {
            this.f19300a.f18755a.m4158t().f19220l.m4180a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.f19300a.f18755a.mo4174d().f19586n.m3909a("Detected application was in foreground");
                Objects.requireNonNull((C2384c) this.f19300a.f18755a.f18962n);
                m3972c(System.currentTimeMillis(), false);
            }
        }
    }

    /* renamed from: b */
    public final void m3973b(long j, boolean z) {
        this.f19300a.mo4266h();
        this.f19300a.m3954l();
        if (this.f19300a.f18755a.m4158t().m4046t(j)) {
            this.f19300a.f18755a.m4158t().f19220l.m4180a(true);
            C4052zc.m5444b();
            if (this.f19300a.f18755a.f18955g.m4241v(null, C4924n3.f19133G0)) {
                this.f19300a.f18755a.m4161q().m3947o();
            }
        }
        this.f19300a.f18755a.m4158t().f19223o.m4118b(j);
        if (this.f19300a.f18755a.m4158t().f19220l.m4179b()) {
            m3972c(j, z);
        }
    }

    /* renamed from: c */
    public final void m3972c(long j, boolean z) {
        this.f19300a.mo4266h();
        if (this.f19300a.f18755a.m4171g()) {
            this.f19300a.f18755a.m4158t().f19223o.m4118b(j);
            Objects.requireNonNull((C2384c) this.f19300a.f18755a.f18962n);
            this.f19300a.f18755a.mo4174d().f19586n.m3908b("Session started, time", Long.valueOf(SystemClock.elapsedRealtime()));
            Long valueOf = Long.valueOf(j / 1000);
            this.f19300a.f18755a.m4156v().m4113C("auto", "_sid", valueOf, j);
            this.f19300a.f18755a.m4158t().f19220l.m4180a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", valueOf.longValue());
            if (this.f19300a.f18755a.f18955g.m4241v(null, C4924n3.f19161b0) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.f19300a.f18755a.m4156v().m4100q("auto", "_s", j, bundle);
            C3843lb.m5987b();
            if (this.f19300a.f18755a.f18955g.m4241v(null, C4924n3.f19167e0)) {
                String a = this.f19300a.f18755a.m4158t().f19228t.m4055a();
                if (!TextUtils.isEmpty(a)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_ffr", a);
                    this.f19300a.f18755a.m4156v().m4100q("auto", "_ssr", j, bundle2);
                }
            }
        }
    }
}
