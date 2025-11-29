package com.cxw.hv_m91porn.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1488i5;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1523j5;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes7.dex */
public final class M91pornViewModel extends BaseViewModel {
    public final MutableLiveData<AbstractC1948v0<String>> OooO0O0 = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_m91porn.net.M91pornViewModel$getM91PornNavVodList$1", m951f = "M91pornViewModel.kt", m950l = {23}, m949m = "invokeSuspend")
    /* loaded from: classes7.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super String>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;
        public final /* synthetic */ int OooO0oO;
        public final /* synthetic */ Integer OooO0oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, String str2, int i, Integer num, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
            this.OooO0oO = i;
            this.OooO0oo = num;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo, huVar);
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
                AbstractC1488i5 OooO00o = C1523j5.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                int i2 = this.OooO0oO;
                Integer num = this.OooO0oo;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(str, str2, i2, num, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91porn.net.M91pornViewModel$getM91PronVodList$1", m951f = "M91pornViewModel.kt", m950l = {15}, m949m = "invokeSuspend")
    /* loaded from: classes7.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super String>, Object> {
        public int OooO0Oo;

        public OooO0O0(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super String> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1488i5 OooO00o = C1523j5.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(this);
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

    public final void OooO0O0(String str, String str2, int i, Integer num) {
        C1907tw.OooO0o0(str, "category");
        C1907tw.OooO0o0(str2, "viewtype");
        C1268c.OooO(this, new OooO00o(str, str2, i, num, null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooO0OO() {
        C1268c.OooO(this, new OooO0O0(null), this.OooO0O0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<String>> OooO0Oo() {
        return this.OooO0O0;
    }
}
