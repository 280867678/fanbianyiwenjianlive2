package com.cxw.hv_yxfm.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.hv_yxfm.bean.AnchorListEntity;
import com.cxw.hv_yxfm.bean.RadioDetailEntity;
import com.cxw.hv_yxfm.bean.TypeListEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1385f6;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1420g6;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1877t0;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1985w0;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Map;

/* loaded from: classes7.dex */
public final class YxFmViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<TypeListEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AnchorListEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<RadioDetailEntity>> OooO0Oo = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_yxfm.net.YxFmViewModel$getYxFm$1", m951f = "YxFmViewModel.kt", m950l = {26}, m949m = "invokeSuspend")
    /* loaded from: classes7.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super String>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, this.OooO0o, huVar);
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
                AbstractC1385f6 OooO00o = C1420g6.OooO00o();
                String str = this.OooO0o0;
                long currentTimeMillis = System.currentTimeMillis();
                Map<String, Object> map = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(str, currentTimeMillis, map, this);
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

    /* loaded from: classes7.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i) {
            super(1);
            this.OooO0o0 = i;
        }

        public final void OooO0O0(String str) {
            C1907tw.OooO0o0(str, "it");
            int i = this.OooO0o0;
            if (i == 3) {
                String OooO00o = C1877t0.OooO00o(str);
                C1907tw.OooO0Oo(OooO00o, "YxFmSecret.decrypt(it)");
                AnchorListEntity anchorListEntity = (AnchorListEntity) C1623m.OooO0O0(OooO00o, AnchorListEntity.class);
                if (anchorListEntity.getStatus() == 1) {
                    C1985w0.OooO0Oo(YxFmViewModel.this.OooO0O0(), anchorListEntity);
                } else {
                    C1985w0.OooO00o(YxFmViewModel.this.OooO0O0(), anchorListEntity.getStatus(), anchorListEntity.getMsg());
                }
            } else if (i != 4) {
                String OooO00o2 = C1877t0.OooO00o(str);
                C1907tw.OooO0Oo(OooO00o2, "YxFmSecret.decrypt(it)");
                TypeListEntity typeListEntity = (TypeListEntity) C1623m.OooO0O0(OooO00o2, TypeListEntity.class);
                if (typeListEntity.getStatus() == 1) {
                    C1985w0.OooO0Oo(YxFmViewModel.this.OooO0Oo(), typeListEntity);
                } else {
                    C1985w0.OooO00o(YxFmViewModel.this.OooO0Oo(), typeListEntity.getStatus(), typeListEntity.getMsg());
                }
            } else {
                String OooO00o3 = C1877t0.OooO00o(str);
                C1907tw.OooO0Oo(OooO00o3, "YxFmSecret.decrypt(it)");
                RadioDetailEntity radioDetailEntity = (RadioDetailEntity) C1623m.OooO0O0(OooO00o3, RadioDetailEntity.class);
                if (radioDetailEntity.getStatus() == 1) {
                    C1985w0.OooO0Oo(YxFmViewModel.this.OooO0OO(), radioDetailEntity);
                } else {
                    C1985w0.OooO00o(YxFmViewModel.this.OooO0OO(), radioDetailEntity.getStatus(), radioDetailEntity.getMsg());
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
            OooO0O0(str);
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(C2057y yVar) {
            C1907tw.OooO0o0(yVar, "it");
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
            OooO0O0(yVar);
            return C2122zs.OooO00o;
        }
    }

    public final MutableLiveData<AbstractC1948v0<AnchorListEntity>> OooO0O0() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<RadioDetailEntity>> OooO0OO() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<TypeListEntity>> OooO0Oo() {
        return this.OooO0O0;
    }

    public final void OooO0o0(String str, Map<String, ? extends Object> map, int i, boolean z) {
        C1907tw.OooO0o0(str, "referer");
        C1907tw.OooO0o0(map, "map");
        C1268c.OooOO0(this, new OooO00o(str, map, null), new OooO0O0(i), OooO0OO.OooO0Oo, z, null, 16, null);
    }
}
