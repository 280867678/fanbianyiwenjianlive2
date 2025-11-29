package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1601lc;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.oc */
/* loaded from: classes6.dex */
public final class C1709oc extends AbstractC1781qc {
    public List<AbstractC2070yc> OooOOOo;
    public AbstractC2033xc OooOOo0 = new OooO0O0();

    /* renamed from: com.google.android.exoplayer2.util.oc$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1499ig OooO0o;

        public OooO00o(AbstractC1499ig igVar) {
            this.OooO0o = igVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1709oc.OooOo0o(C1709oc.this, this.OooO0o);
            C1709oc.this.OooOo0(this.OooO0o);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.oc$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC2033xc {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2033xc
        public final void OooO00o(AbstractC1499ig igVar) {
            C1709oc.this.OooO0oo(igVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2033xc
        public final void OooO0O0(Runnable runnable) {
            C1709oc.this.OooOO0O(runnable);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2033xc
        public final void OooO0OO(AbstractC1499ig igVar) {
            C1709oc.this.OooOo0(igVar);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.oc$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1499ig OooO0o;

        public OooO0OO(AbstractC1499ig igVar) {
            this.OooO0o = igVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1709oc.OooOo0o(C1709oc.this, this.OooO0o);
        }
    }

    public C1709oc(AbstractC1601lc lcVar) {
        super("PolicyModule", lcVar);
        ArrayList arrayList = new ArrayList();
        this.OooOOOo = arrayList;
        arrayList.add(new C2107zc(this.OooOOo0));
    }

    public static /* synthetic */ void OooOo0o(C1709oc ocVar, AbstractC1499ig igVar) {
        for (AbstractC2070yc ycVar : ocVar.OooOOOo) {
            ycVar.OooO00o(igVar);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1781qc
    public final void OooO00o(AbstractC1499ig igVar) {
        OooOO0O(new OooO00o(igVar));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1781qc, com.google.android.exoplayer2.util.AbstractC1601lc
    public final AbstractC1601lc.OooO00o OooO0OO(AbstractC1499ig igVar) {
        OooOO0O(new OooO0OO(igVar));
        return super.OooO0OO(igVar);
    }
}
