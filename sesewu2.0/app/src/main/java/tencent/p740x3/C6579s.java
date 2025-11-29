package tencent.p740x3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* renamed from: tencent.x3.s */
/* loaded from: classes.dex */
public final class C6579s extends C6423g7<C6562r> {

    /* renamed from: j */
    public BroadcastReceiver f24613j = new C6580a();

    /* renamed from: tencent.x3.s$a */
    /* loaded from: classes.dex */
    public class C6580a extends BroadcastReceiver {
        public C6580a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C6579s sVar = C6579s.this;
            sVar.mo1542e(new C6452i7(sVar, C6579s.m1521k()));
        }
    }

    /* renamed from: tencent.x3.s$b */
    /* loaded from: classes.dex */
    public class C6581b extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6480k7 f24615a;

        public C6581b(C6579s sVar, AbstractC6480k7 k7Var) {
            this.f24615a = k7Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            this.f24615a.mo1472a(C6579s.m1521k());
        }
    }

    public C6579s() {
        super("LocaleProvider");
        Context context = C6431h0.f24264a;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCALE_CHANGED");
        if (context != null) {
            context.registerReceiver(this.f24613j, intentFilter);
        }
    }

    /* renamed from: k */
    public static C6562r m1521k() {
        return new C6562r(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
    }

    @Override // tencent.p740x3.C6423g7
    /* renamed from: j */
    public final void mo1506j(AbstractC6480k7<C6562r> k7Var) {
        super.mo1506j(k7Var);
        mo1542e(new C6581b(this, k7Var));
    }
}
