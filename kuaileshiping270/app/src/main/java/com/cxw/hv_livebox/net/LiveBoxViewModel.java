package com.cxw.hv_livebox.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.hv_livebox.bean.LiveBoxEntity;
import com.cxw.hv_livebox.bean.LiveListEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1558k4;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1593l4;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1985w0;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes4.dex */
public final class LiveBoxViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<LiveBoxEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<LiveListEntity>> OooO0OO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_livebox.net.LiveBoxViewModel$getLiveInfo$1", m951f = "LiveBoxViewModel.kt", m950l = {21}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super String>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super String> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1558k4 OooO00o = C1593l4.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(str, this);
                if (obj == OooO0OO) {
                    return OooO0OO;
                }
            } else if (i == 1) {
                C1868ss.OooO0O0(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i) {
            super(1);
            this.OooO0o0 = i;
        }

        public final void OooO0O0(String str) {
            C1907tw.OooO0o0(str, "it");
            if (this.OooO0o0 == 0) {
                C1985w0.OooO0Oo(LiveBoxViewModel.this.OooO0OO(), (LiveBoxEntity) C1623m.OooO0O0(str, LiveBoxEntity.class));
                return;
            }
            C1985w0.OooO0Oo(LiveBoxViewModel.this.OooO0Oo(), (LiveListEntity) C1623m.OooO0O0(str, LiveListEntity.class));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
            OooO0O0(str);
            return C2122zs.OooO00o;
        }
    }

    public final void OooO0O0(String str, int i) {
        C1907tw.OooO0o0(str, "par");
        C1268c.OooOO0(this, new OooO00o(str, null), new OooO0O0(i), null, false, null, 28, null);
    }

    public final MutableLiveData<AbstractC1948v0<LiveBoxEntity>> OooO0OO() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<LiveListEntity>> OooO0Oo() {
        return this.OooO0OO;
    }
}
