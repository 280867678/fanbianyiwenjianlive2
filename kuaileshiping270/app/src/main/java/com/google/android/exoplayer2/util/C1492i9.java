package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.location.Location;
import android.location.LocationManager;

/* renamed from: com.google.android.exoplayer2.util.i9 */
/* loaded from: classes6.dex */
public final class C1492i9 extends C1820rg<C1458h9> {
    public Location OooOOOo;
    public AbstractC1893tg<C2001wg> OooOOo;
    public C1964vg OooOOo0;
    public boolean OooOOO0 = true;
    public boolean OooOOO = false;
    public boolean OooOOOO = false;

    /* renamed from: com.google.android.exoplayer2.util.i9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C2001wg> {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C2001wg wgVar) {
            C1492i9.this.OooOOOO = wgVar.OooO0O0 == EnumC1928ug.FOREGROUND;
            if (C1492i9.this.OooOOOO) {
                C1492i9.this.OooOooO();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.i9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1893tg OooO0o;

        public OooO0O0(AbstractC1893tg tgVar) {
            this.OooO0o = tgVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            Location OooOo0O = C1492i9.this.OooOo0O();
            if (OooOo0O != null) {
                C1492i9.this.OooOOOo = OooOo0O;
            }
            this.OooO0o.OooO00o(new C1458h9(C1492i9.this.OooOOO0, C1492i9.this.OooOOO, C1492i9.this.OooOOOo));
        }
    }

    public C1492i9(C1964vg vgVar) {
        super("LocationProvider");
        OooO00o oooO00o = new OooO00o();
        this.OooOOo = oooO00o;
        this.OooOOo0 = vgVar;
        vgVar.OooOo00(oooO00o);
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOo00(AbstractC1893tg<C1458h9> tgVar) {
        super.OooOo00(tgVar);
        OooOO0O(new OooO0O0(tgVar));
    }

    @SuppressLint({"MissingPermission"})
    public final Location OooOo0O() {
        if (this.OooOOO0 && this.OooOOOO) {
            if (C1281cc.OooO00o("android.permission.ACCESS_FINE_LOCATION") || C1281cc.OooO00o("android.permission.ACCESS_COARSE_LOCATION")) {
                String str = C1281cc.OooO00o("android.permission.ACCESS_FINE_LOCATION") ? "passive" : "network";
                this.OooOOO = true;
                LocationManager locationManager = (LocationManager) C1742p9.OooO00o().getSystemService("location");
                if (locationManager != null) {
                    return locationManager.getLastKnownLocation(str);
                }
            } else {
                this.OooOOO = false;
                return null;
            }
        }
        return null;
    }

    public final void OooOooO() {
        Location OooOo0O = OooOo0O();
        if (OooOo0O != null) {
            this.OooOOOo = OooOo0O;
        }
        OooOOo(new C1458h9(this.OooOOO0, this.OooOOO, this.OooOOOo));
    }
}
