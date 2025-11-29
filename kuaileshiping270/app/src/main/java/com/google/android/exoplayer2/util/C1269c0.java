package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.util.eb0;
import com.google.android.exoplayer2.util.p80;
import com.google.android.exoplayer2.util.w50;
import java.io.File;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.exoplayer2.util.c0 */
/* loaded from: classes3.dex */
public final class C1269c0 {
    public static final OooO0O0 OooO0O0 = new OooO0O0(null);
    public static final AbstractC1615ls OooO00o = C1687ns.OooO00o(EnumC1724os.SYNCHRONIZED, OooO00o.OooO0Oo);

    /* renamed from: com.google.android.exoplayer2.util.c0$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<C1269c0> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final C1269c0 invoke() {
            return new C1269c0();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.c0$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        public final C1269c0 OooO00o() {
            AbstractC1615ls lsVar = C1269c0.OooO00o;
            OooO0O0 oooO0O0 = C1269c0.OooO0O0;
            return (C1269c0) lsVar.getValue();
        }

        public /* synthetic */ OooO0O0(C1728ow owVar) {
            this();
        }
    }

    public final <T> T OooO0O0(Class<T> cls, String str) {
        C1907tw.OooO0o0(cls, "serviceClass");
        C1907tw.OooO0o0(str, "baseUrl");
        eb0.OooO0O0 oooO0O0 = new eb0.OooO0O0();
        oooO0O0.OooO0O0(str);
        oooO0O0.OooO0o(OooO0OO());
        C1907tw.OooO0Oo(oooO0O0, "retrofitBuilder");
        OooO0o0(oooO0O0);
        return (T) oooO0O0.OooO0Oo().OooO0O0(cls);
    }

    public final w50 OooO0OO() {
        w50.OooO0O0 oooO0O0 = new w50.OooO0O0();
        OooO0Oo(oooO0O0);
        w50 OooO0O02 = oooO0O0.OooO0O0();
        C1907tw.OooO0Oo(OooO0O02, "builder.build()");
        return OooO0O02;
    }

    public final w50.OooO0O0 OooO0Oo(w50.OooO0O0 oooO0O0) {
        p80 p80Var = new p80();
        p80Var.OooO0Oo(p80.OooO00o.BODY);
        oooO0O0.OooO0oo(true);
        oooO0O0.OooO0OO(new a50(new File(O0OO00.OooO00o().getCacheDir(), "happyVideo"), Mp4Extractor.MAXIMUM_READ_AHEAD_BYTES_STREAM));
        oooO0O0.OooO00o(new C1306d0());
        oooO0O0.OooO00o(new C1342e0());
        oooO0O0.OooO00o(p80Var);
        oooO0O0.OooO(C1379f0.OooO00o());
        oooO0O0.OooO0Oo(10L, TimeUnit.SECONDS);
        oooO0O0.OooO0oO(5L, TimeUnit.SECONDS);
        oooO0O0.OooOO0(5L, TimeUnit.SECONDS);
        oooO0O0.OooO0o(Proxy.NO_PROXY);
        return oooO0O0;
    }

    public final eb0.OooO0O0 OooO0o0(eb0.OooO0O0 oooO0O0) {
        oooO0O0.OooO00o(wb0.OooO0o());
        oooO0O0.OooO00o(jb0.OooO0o());
        return oooO0O0;
    }
}
