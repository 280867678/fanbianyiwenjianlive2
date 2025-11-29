package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.w9 */
/* loaded from: classes6.dex */
public final class C1994w9 extends C1820rg<C1957v9> {
    public C1813r9 OooOOO;
    public C1241b9 OooOOO0;
    public C1278c9 OooOOOO;
    public AbstractC1893tg<C1778q9> OooOOOo = new OooO00o();
    public AbstractC1893tg<C1241b9> OooOOo0 = new OooO0O0();

    /* renamed from: com.google.android.exoplayer2.util.w9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C1778q9> {

        /* renamed from: com.google.android.exoplayer2.util.w9$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3040OooO00o extends AbstractRunnableC1888tb {
            public final /* synthetic */ C1778q9 OooO0o;

            public C3040OooO00o(C1778q9 q9Var) {
                this.OooO0o = q9Var;
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() throws Exception {
                C1957v9 v9Var;
                if (this.OooO0o.OooO0o0.equals(EnumC1849s9.SESSION_START)) {
                    v9Var = new C1957v9(true, C1994w9.this.OooOOO0);
                } else {
                    v9Var = new C1957v9(false, C1994w9.this.OooOOO0);
                }
                C1994w9.this.OooOOo(v9Var);
            }
        }

        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C1778q9 q9Var) {
            C1994w9.this.OooOO0O(new C3040OooO00o(q9Var));
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.w9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC1893tg<C1241b9> {

        /* renamed from: com.google.android.exoplayer2.util.w9$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o extends AbstractRunnableC1888tb {
            public final /* synthetic */ C1241b9 OooO0o;

            public OooO00o(C1241b9 b9Var) {
                this.OooO0o = b9Var;
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() throws Exception {
                C1779qa.OooO0OO(3, "SessionPropertyProvider", "Receive instant app data");
                C1994w9.this.OooOOO0 = this.OooO0o;
            }
        }

        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C1241b9 b9Var) {
            C1994w9.this.OooOO0O(new OooO00o(b9Var));
        }
    }

    public C1994w9(C1813r9 r9Var, C1278c9 c9Var) {
        super("SessionPropertyProvider");
        this.OooOOO = r9Var;
        r9Var.OooOo00(this.OooOOOo);
        this.OooOOOO = c9Var;
        c9Var.OooOo00(this.OooOOo0);
    }
}
