package com.cxw.comment.base.viewmodel;

import androidx.lifecycle.ViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1687ns;
import com.kunminx.architecture.p032ui.callback.UnPeekLiveData;

/* loaded from: classes3.dex */
public class BaseViewModel extends ViewModel {
    public final AbstractC1615ls OooO00o = C1687ns.OooO0O0(new OooO0O0());

    /* loaded from: classes3.dex */
    public final class OooO00o {
        public final AbstractC1615ls OooO00o = C1687ns.OooO0O0(OooO0O0.OooO0Oo);
        public final AbstractC1615ls OooO0O0 = C1687ns.OooO0O0(C2784OooO00o.OooO0Oo);

        /* renamed from: com.cxw.comment.base.viewmodel.BaseViewModel$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2784OooO00o extends AbstractC1943uw implements AbstractC1618lv<UnPeekLiveData<Boolean>> {
            public static final C2784OooO00o OooO0Oo = new C2784OooO00o();

            public C2784OooO00o() {
                super(0);
            }

            /* renamed from: OooO0O0 */
            public final UnPeekLiveData<Boolean> invoke() {
                return new UnPeekLiveData<>();
            }
        }

        /* loaded from: classes3.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<UnPeekLiveData<String>> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
                super(0);
            }

            /* renamed from: OooO0O0 */
            public final UnPeekLiveData<String> invoke() {
                return new UnPeekLiveData<>();
            }
        }

        public OooO00o(BaseViewModel baseViewModel) {
        }

        public final UnPeekLiveData<Boolean> OooO00o() {
            return (UnPeekLiveData) this.OooO0O0.getValue();
        }

        public final UnPeekLiveData<String> OooO0O0() {
            return (UnPeekLiveData) this.OooO00o.getValue();
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<OooO00o> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final OooO00o invoke() {
            return new OooO00o(BaseViewModel.this);
        }
    }

    public final OooO00o OooO00o() {
        return (OooO00o) this.OooO00o.getValue();
    }
}
