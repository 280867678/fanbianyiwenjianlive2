package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.TimeZone;

/* renamed from: com.google.android.exoplayer2.util.x9 */
/* loaded from: classes6.dex */
public final class C2030x9 extends C1820rg<String> {
    public BroadcastReceiver OooOOO0 = new OooO00o();

    /* renamed from: com.google.android.exoplayer2.util.x9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends BroadcastReceiver {
        public OooO00o() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C2030x9.this.OooOOo(TimeZone.getDefault().getID());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.x9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1893tg OooO0o;

        public OooO0O0(C2030x9 x9Var, AbstractC1893tg tgVar) {
            this.OooO0o = tgVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            this.OooO0o.OooO00o(TimeZone.getDefault().getID());
        }
    }

    public C2030x9() {
        super("TimeZoneProvider");
        Context OooO00o2 = C1742p9.OooO00o();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.TIMEZONE_CHANGED");
        if (OooO00o2 != null) {
            OooO00o2.registerReceiver(this.OooOOO0, intentFilter);
        } else {
            C1779qa.OooO0OO(6, "TimeZoneProvider", "Context is null when initializing.");
        }
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOo00(AbstractC1893tg<String> tgVar) {
        super.OooOo00(tgVar);
        OooOO0O(new OooO0O0(this, tgVar));
    }
}
