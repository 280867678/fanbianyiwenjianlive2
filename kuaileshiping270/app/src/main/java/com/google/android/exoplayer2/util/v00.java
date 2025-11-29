package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import java.io.Closeable;

/* loaded from: classes5.dex */
public abstract class v00 extends AbstractC1875sz implements Closeable {

    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1407fu<AbstractC1875sz, v00> {

        /* renamed from: com.google.android.exoplayer2.util.v00$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C3037OooO00o extends AbstractC1943uw implements AbstractC2015wv<AbstractC1582ku.OooO0O0, v00> {
            public static final C3037OooO00o OooO0Oo = new C3037OooO00o();

            public C3037OooO00o() {
                super(1);
            }

            /* renamed from: OooO0O0 */
            public final v00 invoke(AbstractC1582ku.OooO0O0 oooO0O0) {
                if (!(oooO0O0 instanceof v00)) {
                    oooO0O0 = null;
                }
                return (v00) oooO0O0;
            }
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }

        public OooO00o() {
            super(AbstractC1875sz.Key, C3037OooO00o.OooO0Oo);
        }
    }

    static {
        new OooO00o(null);
    }
}
