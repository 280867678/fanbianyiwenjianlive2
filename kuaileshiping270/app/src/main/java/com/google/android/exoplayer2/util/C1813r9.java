package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.exoplayer2.util.r9 */
/* loaded from: classes6.dex */
public final class C1813r9 extends C1820rg<C1778q9> {
    public long OooOOOo;
    public long OooOOo0;
    public C1964vg OooOOoo;
    public AtomicLong OooOOO0 = new AtomicLong(0);
    public AtomicLong OooOOO = new AtomicLong(0);
    public AtomicBoolean OooOOOO = new AtomicBoolean(true);
    public AbstractC1893tg<C2001wg> OooOo00 = new OooO00o();
    public List<AbstractC1562k8> OooOOo = new ArrayList();

    /* renamed from: com.google.android.exoplayer2.util.r9$OooO */
    /* loaded from: classes6.dex */
    public class OooO extends AbstractRunnableC1888tb {
        public final /* synthetic */ EnumC1886t9 OooO0o;
        public final /* synthetic */ boolean OooO0oO;

        public OooO(EnumC1886t9 t9Var, boolean z) {
            this.OooO0o = t9Var;
            this.OooO0oO = z;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1779qa.OooO0OO(3, "ReportingProvider", "Start session: " + this.OooO0o.name() + ", isManualSession: " + this.OooO0oO);
            C1813r9.OooOoO(C1813r9.this, this.OooO0o, EnumC1849s9.SESSION_START, this.OooO0oO);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C2001wg> {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C2001wg wgVar) {
            int i = OooOO0O.OooO00o[wgVar.OooO0O0.ordinal()];
            if (i == 1) {
                C1813r9.this.OooOoOO(EnumC1886t9.FOREGROUND, false);
            } else if (i == 2) {
                C1813r9.this.OooOoo0(EnumC1886t9.FOREGROUND, false);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1813r9.this.OooOOo0 = C1318dc.OooO0o("initial_run_time", Long.MIN_VALUE);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r9$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends AbstractRunnableC1888tb {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1813r9.this.OooOOo0 = Long.MIN_VALUE;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r9$OooO0o */
    /* loaded from: classes6.dex */
    public class OooO0o extends AbstractRunnableC1888tb {
        public final /* synthetic */ List OooO0o;

        public OooO0o(C1813r9 r9Var, List list) {
            this.OooO0o = list;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            for (AbstractC1562k8 k8Var : this.OooO0o) {
                if (k8Var != null) {
                    k8Var.OooO00o();
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r9$OooOO0 */
    /* loaded from: classes6.dex */
    public class OooOO0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ EnumC1886t9 OooO0o;
        public final /* synthetic */ boolean OooO0oO;

        public OooOO0(EnumC1886t9 t9Var, boolean z) {
            this.OooO0o = t9Var;
            this.OooO0oO = z;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1779qa.OooO0OO(3, "ReportingProvider", "End session: " + this.OooO0o.name() + ", isManualSession: " + this.OooO0oO);
            C1813r9.OooOoO(C1813r9.this, this.OooO0o, EnumC1849s9.SESSION_END, this.OooO0oO);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.r9$OooOO0O */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class OooOO0O {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC1928ug.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC1928ug.FOREGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC1928ug.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C1813r9(C1964vg vgVar) {
        super("ReportingProvider");
        this.OooOOoo = vgVar;
        vgVar.OooOo00(this.OooOo00);
        OooOO0O(new OooO0O0());
    }

    public static /* synthetic */ void OooOoO(C1813r9 r9Var, EnumC1886t9 t9Var, EnumC1849s9 s9Var, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (r9Var.OooOOo0 == Long.MIN_VALUE) {
            r9Var.OooOOo0 = currentTimeMillis;
            C1318dc.OooO0OO("initial_run_time", currentTimeMillis);
            C1779qa.OooO0OO(3, "ReportingProvider", "Refresh initial timestamp");
        }
        r9Var.OooOOo(new C1778q9(t9Var, currentTimeMillis, r9Var.OooOOo0, t9Var.equals(EnumC1886t9.FOREGROUND) ? r9Var.OooOOOo : DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS, s9Var, z));
    }

    public final void OooOo(long j, long j2) {
        this.OooOOO0.set(j);
        this.OooOOO.set(j2);
        if (!this.OooOOo.isEmpty()) {
            OooOOOo(new OooO0o(this, new ArrayList(this.OooOOo)));
        }
    }

    public final String OooOo0o() {
        return String.valueOf(this.OooOOO0.get());
    }

    public final void OooOoO0(AbstractC1562k8 k8Var) {
        if (k8Var == null) {
            C1779qa.OooO0OO(2, "ReportingProvider", "Cannot register with null listener");
        } else {
            this.OooOOo.add(k8Var);
        }
    }

    public final void OooOoOO(EnumC1886t9 t9Var, boolean z) {
        OooOO0O(new OooO(t9Var, z));
    }

    public final void OooOoo0(EnumC1886t9 t9Var, boolean z) {
        OooOO0O(new OooOO0(t9Var, z));
    }
}
