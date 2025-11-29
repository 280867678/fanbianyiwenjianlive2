package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.g9 */
/* loaded from: classes6.dex */
public final class C1423g9 extends C1820rg<C1388f9> {
    public BroadcastReceiver OooOOO0 = new OooO00o();

    /* renamed from: com.google.android.exoplayer2.util.g9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends BroadcastReceiver {
        public OooO00o() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C1423g9.this.OooOOo(C1423g9.OooOo0o());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.g9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1893tg OooO0o;

        public OooO0O0(C1423g9 g9Var, AbstractC1893tg tgVar) {
            this.OooO0o = tgVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            this.OooO0o.OooO00o(C1423g9.OooOo0o());
        }
    }

    public C1423g9() {
        super("LocaleProvider");
        Context OooO00o2 = C1742p9.OooO00o();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCALE_CHANGED");
        if (OooO00o2 != null) {
            OooO00o2.registerReceiver(this.OooOOO0, intentFilter);
        } else {
            C1779qa.OooO0OO(6, "LocaleProvider", "Context is null when initializing.");
        }
    }

    public static C1388f9 OooOo0o() {
        return new C1388f9(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOo00(AbstractC1893tg<C1388f9> tgVar) {
        super.OooOo00(tgVar);
        OooOO0O(new OooO0O0(this, tgVar));
    }
}
