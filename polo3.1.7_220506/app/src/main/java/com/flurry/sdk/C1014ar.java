package com.flurry.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* renamed from: com.flurry.sdk.ar */
/* loaded from: classes.dex */
public final class C1014ar extends C1409m<C1013aq> {

    /* renamed from: a */
    public BroadcastReceiver f2271a = new BroadcastReceiver() { // from class: com.flurry.sdk.ar.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C1014ar.this.notifyObservers(C1014ar.m19850b());
        }
    };

    public C1014ar() {
        super("LocaleProvider");
        Context a = C1038b.m19815a();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCALE_CHANGED");
        if (a != null) {
            a.registerReceiver(this.f2271a, intentFilter);
        } else {
            C1150cy.m19609a(6, "LocaleProvider", "Context is null when initializing.");
        }
    }

    /* renamed from: b */
    public static C1013aq m19850b() {
        return new C1013aq(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        C1038b.m19815a().unregisterReceiver(this.f2271a);
    }

    @Override // com.flurry.sdk.C1409m
    public final void subscribe(final AbstractC1416o<C1013aq> oVar) {
        super.subscribe(oVar);
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ar.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                oVar.mo19294a(C1014ar.m19850b());
            }
        });
    }

    /* renamed from: a */
    public static String m19852a() {
        return Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry();
    }
}
