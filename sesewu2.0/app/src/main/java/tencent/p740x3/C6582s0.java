package tencent.p740x3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.TimeZone;

/* renamed from: tencent.x3.s0 */
/* loaded from: classes.dex */
public final class C6582s0 extends C6423g7<String> {

    /* renamed from: j */
    public BroadcastReceiver f24616j = new C6583a();

    /* renamed from: tencent.x3.s0$a */
    /* loaded from: classes.dex */
    public class C6583a extends BroadcastReceiver {
        public C6583a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C6582s0 s0Var = C6582s0.this;
            s0Var.mo1542e(new C6452i7(s0Var, TimeZone.getDefault().getID()));
        }
    }

    /* renamed from: tencent.x3.s0$b */
    /* loaded from: classes.dex */
    public class C6584b extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6480k7 f24618a;

        public C6584b(C6582s0 s0Var, AbstractC6480k7 k7Var) {
            this.f24618a = k7Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            this.f24618a.mo1472a(TimeZone.getDefault().getID());
        }
    }

    public C6582s0() {
        super("TimeZoneProvider");
        Context context = C6431h0.f24264a;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.TIMEZONE_CHANGED");
        if (context != null) {
            context.registerReceiver(this.f24616j, intentFilter);
        }
    }

    @Override // tencent.p740x3.C6423g7
    /* renamed from: j */
    public final void mo1506j(AbstractC6480k7<String> k7Var) {
        super.mo1506j(k7Var);
        mo1542e(new C6584b(this, k7Var));
    }
}
