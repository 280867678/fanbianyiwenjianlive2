package com.google.android.exoplayer2.util;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.C1315d9;
import com.google.android.instantapps.InstantApps;

/* renamed from: com.google.android.exoplayer2.util.c9 */
/* loaded from: classes6.dex */
public final class C1278c9 extends C1820rg<C1241b9> {
    public boolean OooOOO;
    public ComponentCallbacks2C1351e9 OooOOO0;
    public String OooOOOO;
    public String OooOOOo;
    public AbstractC1893tg<C1315d9> OooOOo0;

    /* renamed from: com.google.android.exoplayer2.util.c9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C1315d9> {

        /* renamed from: com.google.android.exoplayer2.util.c9$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3014OooO00o extends AbstractRunnableC1888tb {
            public final /* synthetic */ C1315d9 OooO0o;

            public C3014OooO00o(C1315d9 d9Var) {
                this.OooO0o = d9Var;
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() throws Exception {
                if (C1278c9.this.OooOOOO == null && this.OooO0o.OooO00o.equals(C1315d9.OooO00o.CREATED)) {
                    C1278c9.this.OooOOOO = this.OooO0o.OooO0O0.getString("activity_name");
                    C1278c9.this.OooO0O0();
                    C1278c9.this.OooOOO0.OooOo0(C1278c9.this.OooOOo0);
                }
            }
        }

        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C1315d9 d9Var) {
            C1278c9.this.OooOO0O(new C3014OooO00o(d9Var));
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.c9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            Context OooO00o = C1742p9.OooO00o();
            if (OooO00o == null) {
                C1779qa.OooO0OO(6, "InstantAppProvider", "Context is null");
                return;
            }
            try {
                Class.forName("com.google.android.instantapps.InstantApps");
                C1278c9.this.OooOOO = InstantApps.isInstantApp(OooO00o);
                C1779qa.OooO0OO(3, "InstantAppProvider", "isInstantApp: " + String.valueOf(C1278c9.this.OooOOO));
            } catch (ClassNotFoundException unused) {
                C1779qa.OooO0OO(3, "InstantAppProvider", "isInstantApps dependency is not added");
            }
            C1278c9.this.OooO0O0();
        }
    }

    public C1278c9(ComponentCallbacks2C1351e9 e9Var) {
        super("InstantAppProvider");
        OooO00o oooO00o = new OooO00o();
        this.OooOOo0 = oooO00o;
        this.OooOOO0 = e9Var;
        e9Var.OooOo00(oooO00o);
    }

    public final void OooO0O0() {
        if (!this.OooOOO || OooOo0O() != null) {
            boolean z = this.OooOOO;
            OooOOo(new C1241b9(z, z ? OooOo0O() : null));
            return;
        }
        C1779qa.OooO0OO(3, "InstantAppProvider", "Fetching instant app name");
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOOoo() {
        OooOO0O(new OooO0O0());
    }

    public final String OooOo0O() {
        if (!this.OooOOO) {
            return null;
        }
        return !TextUtils.isEmpty(this.OooOOOo) ? this.OooOOOo : this.OooOOOO;
    }
}
