package com.google.android.exoplayer2.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.util.v8 */
/* loaded from: classes6.dex */
public final class C1956v8 extends C1820rg<C2103z8> {
    public C1964vg OooOOO;
    public C2103z8 OooOOO0;
    public AtomicBoolean OooOOo = new AtomicBoolean(false);
    public AbstractC1893tg<C2001wg> OooOOoo = new OooO0o();
    public C2029x8 OooOOOO = new C2029x8();
    public C1920u8 OooOOOo = new C1920u8();
    public C1885t8 OooOOo0 = new C1885t8();

    /* renamed from: com.google.android.exoplayer2.util.v8$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1956v8.this.OooOOOO.OooO00o();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.v8$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1921u9.OooO00o();
            C1921u9.OooO0o("IdProvider: Provider start", Collections.emptyMap());
            C1956v8.this.OooO0O0();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.v8$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends AbstractRunnableC1888tb {

        /* renamed from: com.google.android.exoplayer2.util.v8$OooO0OO$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o extends AbstractRunnableC1888tb {
            public final /* synthetic */ boolean OooO0o;
            public final /* synthetic */ String OooO0oO;

            public OooO00o(boolean z, String str) {
                this.OooO0o = z;
                this.OooO0oO = str;
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() throws Exception {
                C1956v8.this.OooOOo0.m953a();
                boolean z = this.OooO0o;
                C1885t8 t8Var = C1956v8.this.OooOOo0;
                if (z != t8Var.OooOOO0 || !this.OooO0oO.equals(t8Var.OooOO0o)) {
                    C1921u9.OooO00o();
                    C1921u9.OooO0o("IdProvider: Advertising Info update", Collections.emptyMap());
                    C1956v8.this.OooO0O0();
                }
            }
        }

        public OooO0OO() {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(19:2|65|3|(1:5)(1:6)|7|(1:9)|10|(1:12)|67|15|(5:17|(3:22|24|(8:26|(1:36)|69|39|(5:41|(1:43)(1:44)|45|(3:47|(1:49)(2:50|(1:52)(1:53))|54)(1:55)|56)|(1:58)|61|(2:63|64)(1:71))(3:27|(3:29|(1:31)|32)|33))|23|24|(0)(0))|34|(0)|69|39|(0)|(0)|61|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x01cb, code lost:
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x01cc, code lost:
            com.google.android.exoplayer2.util.C1779qa.OooO0OO(6, "IdProvider", "Error Fetching Install Id - " + r2.getLocalizedMessage());
            com.google.android.exoplayer2.util.C1921u9.OooO00o();
            com.google.android.exoplayer2.util.C1921u9.OooO0OO("Error fetching Install Id", "Exception happened during fetching Install Id", r2);
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00dc A[Catch: Exception -> 0x013c, TryCatch #1 {Exception -> 0x013c, blocks: (B:15:0x009e, B:17:0x00aa, B:19:0x00ba, B:22:0x00c9, B:24:0x00d5, B:27:0x00dc, B:29:0x00e6, B:31:0x00f0, B:32:0x0129, B:33:0x012c, B:34:0x012e, B:36:0x0132), top: B:67:0x009e }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0132 A[Catch: Exception -> 0x013c, TRY_LEAVE, TryCatch #1 {Exception -> 0x013c, blocks: (B:15:0x009e, B:17:0x00aa, B:19:0x00ba, B:22:0x00c9, B:24:0x00d5, B:27:0x00dc, B:29:0x00e6, B:31:0x00f0, B:32:0x0129, B:33:0x012c, B:34:0x012e, B:36:0x0132), top: B:67:0x009e }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0165 A[Catch: Exception -> 0x01cb, TryCatch #2 {Exception -> 0x01cb, blocks: (B:39:0x015c, B:41:0x0165, B:43:0x016b, B:44:0x016e, B:45:0x0170, B:47:0x017a, B:50:0x018f, B:52:0x019e, B:53:0x01af, B:54:0x01b3, B:56:0x01b9, B:58:0x01bd), top: B:69:0x015c }] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01bd A[Catch: Exception -> 0x01cb, TRY_LEAVE, TryCatch #2 {Exception -> 0x01cb, blocks: (B:39:0x015c, B:41:0x0165, B:43:0x016b, B:44:0x016e, B:45:0x0170, B:47:0x017a, B:50:0x018f, B:52:0x019e, B:53:0x01af, B:54:0x01b3, B:56:0x01b9, B:58:0x01bd), top: B:69:0x015c }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01fa  */
        /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void OooO00o() {
            /*
                Method dump skipped, instructions count: 518
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1956v8.OooO0OO.OooO00o():void");
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.v8$OooO0o */
    /* loaded from: classes6.dex */
    public class OooO0o implements AbstractC1893tg<C2001wg> {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C2001wg wgVar) {
            C1956v8.this.OooO0O0();
            C1956v8.OooOo(wgVar);
        }
    }

    public C1956v8(C1964vg vgVar) {
        super("IdProvider");
        this.OooOOO0 = null;
        this.OooOOO = vgVar;
        this.OooOOO0 = new C2103z8();
        this.OooOOO.OooOo00(this.OooOOoo);
    }

    public static /* synthetic */ void OooOo(C2001wg wgVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("previous_state", wgVar.OooO00o.name());
        hashMap.put("current_state", wgVar.OooO0O0.name());
        C1921u9.OooO00o();
        C1921u9.OooO0o("IdProvider: App State Change", hashMap);
    }

    public final void OooO0O0() {
        OooOO0O(new OooO0OO());
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOOoo() {
        OooOO0O(new OooO00o());
        OooOO0O(new OooO0O0());
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOo00(AbstractC1893tg<C2103z8> tgVar) {
        super.OooOo00(tgVar);
    }

    /* renamed from: c */
    public final boolean m947c() {
        boolean z = this.OooOOo.get();
        C2103z8 z8Var = this.OooOOO0;
        return z && (z8Var != null && z8Var.OooO00o() != null && this.OooOOO0.OooO00o().size() > 0);
    }
}
