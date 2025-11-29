package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1996wb;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.rg */
/* loaded from: classes6.dex */
public class C1820rg<T> extends C2106zb {
    public Set<AbstractC1893tg<T>> OooOO0o;

    /* renamed from: com.google.android.exoplayer2.util.rg$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1893tg OooO0o;

        public OooO00o(AbstractC1893tg tgVar) {
            this.OooO0o = tgVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1820rg.this.OooOO0o.add(this.OooO0o);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.rg$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1893tg OooO0o;

        public OooO0O0(AbstractC1893tg tgVar) {
            this.OooO0o = tgVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1820rg.this.OooOO0o.remove(this.OooO0o);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.rg$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends AbstractRunnableC1888tb {
        public final /* synthetic */ Object OooO0o;

        /* renamed from: com.google.android.exoplayer2.util.rg$OooO0OO$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o extends AbstractRunnableC1888tb {
            public final /* synthetic */ AbstractC1893tg OooO0o;

            public OooO00o(AbstractC1893tg tgVar) {
                this.OooO0o = tgVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() {
                this.OooO0o.OooO00o(OooO0OO.this.OooO0o);
            }
        }

        public OooO0OO(Object obj) {
            this.OooO0o = obj;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            for (AbstractC1893tg<T> tgVar : C1820rg.this.OooOO0o) {
                C1820rg.this.OooOO0O(new OooO00o(tgVar));
            }
        }
    }

    public C1820rg(String str) {
        super(str, C1996wb.OooO00o(C1996wb.OooO0O0.PROVIDER));
        this.OooOO0o = null;
        this.OooOO0o = new HashSet();
    }

    public void OooOOo(T t) {
        OooOO0O(new OooO0OO(t));
    }

    public void OooOOoo() {
    }

    public void OooOo0(AbstractC1893tg<T> tgVar) {
        OooOO0O(new OooO0O0(tgVar));
    }

    public void OooOo00(AbstractC1893tg<T> tgVar) {
        if (tgVar != null) {
            OooOO0O(new OooO00o(tgVar));
        }
    }
}
