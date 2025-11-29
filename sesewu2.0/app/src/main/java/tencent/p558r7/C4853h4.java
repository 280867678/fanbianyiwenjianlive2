package tencent.p558r7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.h4 */
/* loaded from: classes.dex */
public final class C4853h4 extends BroadcastReceiver {

    /* renamed from: a */
    public final C4859ha f18882a;

    /* renamed from: b */
    public boolean f18883b;

    /* renamed from: c */
    public boolean f18884c;

    public C4853h4(C4859ha haVar) {
        this.f18882a = haVar;
    }

    /* renamed from: a */
    public final void m4233a() {
        this.f18882a.m4210g();
        this.f18882a.mo4177a().mo4266h();
        this.f18882a.mo4177a().mo4266h();
        if (this.f18883b) {
            this.f18882a.mo4174d().f19586n.m3909a("Unregistering connectivity change receiver");
            this.f18883b = false;
            this.f18884c = false;
            try {
                this.f18882a.f18915l.f18949a.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.f18882a.mo4174d().f19578f.m3908b("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f18882a.m4210g();
        String action = intent.getAction();
        this.f18882a.mo4174d().f19586n.m3908b("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            C4829f4 f4Var = this.f18882a.f18905b;
            C4859ha.m4221I(f4Var);
            boolean l = f4Var.m4268l();
            if (this.f18884c != l) {
                this.f18884c = l;
                this.f18882a.mo4177a().m4262r(new RunnableC4841g4(this, l));
                return;
            }
            return;
        }
        this.f18882a.mo4174d().f19581i.m3908b("NetworkBroadcastReceiver received unknown action", action);
    }
}
