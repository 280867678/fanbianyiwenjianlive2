package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.m9 */
/* loaded from: classes6.dex */
public final class C1633m9 extends C1820rg<C1598l9> {
    public boolean OooOOO = false;
    public String OooOOO0;
    public C1964vg OooOOOO;
    public AbstractC1893tg<C2001wg> OooOOOo;

    /* renamed from: com.google.android.exoplayer2.util.m9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C2001wg> {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C2001wg wgVar) {
            C1633m9 m9Var = C1633m9.this;
            m9Var.OooOOo(new C1598l9(m9Var.OooOOO0, C1633m9.this.OooOOO));
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.m9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1893tg OooO0o;
        public final /* synthetic */ C1598l9 OooO0oO;

        public OooO0O0(C1633m9 m9Var, AbstractC1893tg tgVar, C1598l9 l9Var) {
            this.OooO0o = tgVar;
            this.OooO0oO = l9Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            this.OooO0o.OooO00o(this.OooO0oO);
        }
    }

    public C1633m9(C1964vg vgVar) {
        super("NotificationProvider");
        OooO00o oooO00o = new OooO00o();
        this.OooOOOo = oooO00o;
        this.OooOOOO = vgVar;
        vgVar.OooOo00(oooO00o);
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOo00(AbstractC1893tg<C1598l9> tgVar) {
        super.OooOo00(tgVar);
        OooOO0O(new OooO0O0(this, tgVar, new C1598l9(this.OooOOO0, this.OooOOO)));
    }
}
