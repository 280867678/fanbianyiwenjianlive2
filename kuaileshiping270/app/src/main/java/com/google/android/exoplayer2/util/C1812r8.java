package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.C1813r9;
import com.google.android.gms.common.GoogleApiAvailability;

/* renamed from: com.google.android.exoplayer2.util.r8 */
/* loaded from: classes6.dex */
public final class C1812r8 extends C1820rg<C1848s8> {
    public String OooOOO0;
    public C1241b9 OooOOOo;
    public C1278c9 OooOOo;
    public C1964vg OooOOoo;
    public boolean OooOOO = false;
    public boolean OooOOOO = false;
    public AbstractC1893tg<C1241b9> OooOOo0 = new OooO00o();
    public AbstractC1893tg<C2001wg> OooOo00 = new OooO0O0();

    /* renamed from: com.google.android.exoplayer2.util.r8$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C1241b9> {

        /* renamed from: com.google.android.exoplayer2.util.r8$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3032OooO00o extends AbstractRunnableC1888tb {
            public final /* synthetic */ C1241b9 OooO0o;

            public C3032OooO00o(C1241b9 b9Var) {
                this.OooO0o = b9Var;
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() throws Exception {
                C1779qa.OooO0OO(3, "FlurryProvider", "isInstantApp: " + this.OooO0o.OooO00o);
                C1812r8.this.OooOOOo = this.OooO0o;
                C1812r8.this.m956a();
                C1812r8.this.OooOOo.OooOo0(C1812r8.this.OooOOo0);
            }
        }

        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C1241b9 b9Var) {
            C1812r8.this.OooOO0O(new C3032OooO00o(b9Var));
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r8$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC1893tg<C2001wg> {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* bridge */ /* synthetic */ void OooO00o(C2001wg wgVar) {
            C1812r8.this.m956a();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r8$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends AbstractRunnableC1888tb {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1812r8.OooOoo0(C1812r8.this);
            C1812r8.this.m956a();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r8$OooO0o */
    /* loaded from: classes6.dex */
    public enum OooO0o {
        UNAVAILABLE(-2),
        UNKNOWN(-1),
        SUCCESS(0),
        SERVICE_MISSING(1),
        SERVICE_UPDATING(2),
        SERVICE_VERSION_UPDATE_REQUIRED(3),
        SERVICE_DISABLED(4),
        SERVICE_INVALID(5);
        
        public int OooO0Oo;

        OooO0o(int i) {
            this.OooO0Oo = i;
        }
    }

    public C1812r8(C1278c9 c9Var, C1964vg vgVar) {
        super("FlurryProvider");
        this.OooOOo = c9Var;
        c9Var.OooOo00(this.OooOOo0);
        this.OooOOoo = vgVar;
        vgVar.OooOo00(this.OooOo00);
    }

    public static OooO0o OooOoO0() {
        try {
            int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(C1742p9.OooO00o());
            if (isGooglePlayServicesAvailable == 0) {
                return OooO0o.SUCCESS;
            }
            if (isGooglePlayServicesAvailable == 1) {
                return OooO0o.SERVICE_MISSING;
            }
            if (isGooglePlayServicesAvailable == 2) {
                return OooO0o.SERVICE_VERSION_UPDATE_REQUIRED;
            }
            if (isGooglePlayServicesAvailable == 3) {
                return OooO0o.SERVICE_DISABLED;
            }
            if (isGooglePlayServicesAvailable == 9) {
                return OooO0o.SERVICE_INVALID;
            }
            if (isGooglePlayServicesAvailable != 18) {
                return OooO0o.UNAVAILABLE;
            }
            return OooO0o.SERVICE_UPDATING;
        } catch (Exception | NoClassDefFoundError unused) {
            C1779qa.OooO0OO(3, "FlurryProvider", "Error retrieving Google Play Services Availability. This probably means google play services is unavailable.");
            return OooO0o.UNAVAILABLE;
        }
    }

    public static /* synthetic */ void OooOoo0(C1812r8 r8Var) {
        if (TextUtils.isEmpty(r8Var.OooOOO0)) {
            C1779qa.OooO0OO(6, "FlurryProvider", "Streaming API Key is invalid");
            return;
        }
        int OooO0o0 = C1318dc.OooO0o0("prev_streaming_api_key", 0);
        int hashCode = C1318dc.OooO0oO("api_key", "").hashCode();
        int hashCode2 = r8Var.OooOOO0.hashCode();
        if (OooO0o0 != hashCode2 && hashCode != hashCode2) {
            C1779qa.OooO0OO(3, "FlurryProvider", "Streaming API key is refreshed");
            C1318dc.OooO0O0("prev_streaming_api_key", hashCode2);
            C1813r9 r9Var = C1856sg.OooO00o().OooOO0O;
            C1779qa.OooO0OO(3, "ReportingProvider", "Reset initial timestamp.");
            r9Var.OooOO0O(new C1813r9.OooO0OO());
        }
    }

    /* renamed from: a */
    public final void m956a() {
        if (!TextUtils.isEmpty(this.OooOOO0) && this.OooOOOo != null) {
            OooOOo(new C1848s8(C2067y9.OooO00o().OooO0O0(), this.OooOOO, OooOoO0(), this.OooOOOo));
        }
    }
}
