package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C2068ya;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.wa */
/* loaded from: classes6.dex */
public final class C1995wa<RequestObjectType, ResponseObjectType> extends C2068ya {
    public OooO0O0<RequestObjectType, ResponseObjectType> OooOoOO;
    public ResponseObjectType OooOoo;
    public RequestObjectType OooOoo0;
    public AbstractC1529jb<RequestObjectType> OooOooO;
    public AbstractC1529jb<ResponseObjectType> OooOooo;

    /* renamed from: com.google.android.exoplayer2.util.wa$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements C2068ya.OooO0o {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.C2068ya.OooO0o
        public final void OooO00o(InputStream inputStream) throws Exception {
            if (C1995wa.this.OooOooo != null) {
                C1995wa waVar = C1995wa.this;
                waVar.OooOoo = waVar.OooOooo.OooO00o(inputStream);
            }
        }

        @Override // com.google.android.exoplayer2.util.C2068ya.OooO0o
        public final void OooO0O0(OutputStream outputStream) throws Exception {
            if (C1995wa.this.OooOoo0 != null && C1995wa.this.OooOooO != null) {
                C1995wa.this.OooOooO.OooO0O0(outputStream, C1995wa.this.OooOoo0);
            }
        }

        @Override // com.google.android.exoplayer2.util.C2068ya.OooO0o
        /* renamed from: a */
        public final void mo941a() {
            C1995wa.OooOO0O(C1995wa.this);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.wa$OooO0O0 */
    /* loaded from: classes6.dex */
    public interface OooO0O0<RequestObjectType, ResponseObjectType> {
        void OooO00o(C1995wa<RequestObjectType, ResponseObjectType> waVar, ResponseObjectType responseobjecttype);
    }

    public static /* synthetic */ void OooOO0O(C1995wa waVar) {
        if (waVar.OooOoOO != null && !waVar.OooO0Oo()) {
            waVar.OooOoOO.OooO00o(waVar, waVar.OooOoo);
        }
    }

    @Override // com.google.android.exoplayer2.util.C2068ya, com.google.android.exoplayer2.util.AbstractRunnableC1888tb
    public final void OooO00o() {
        this.OooOOOO = new OooO00o();
        super.OooO00o();
    }
}
