package com.cxw.hv_km.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_km.bean.VideosEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1346e4;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1383f4;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Map;

/* loaded from: classes4.dex */
public final class KmViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideosEntity.C1004T>> OooO0OO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_km.net.KmViewModel$getKmVideoDetail$1", m951f = "KmViewModel.kt", m950l = {20}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity.C1004T>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity.C1004T>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1346e4 OooO00o = C1383f4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_km.net.KmViewModel$getKmVideos$1", m951f = "KmViewModel.kt", m950l = {16}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str, Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1346e4 OooO00o = C1383f4.OooO00o();
                String str = this.OooO0o0;
                Map<String, Object> map = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(str, map, this);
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

    public final MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0O0() {
        return this.OooO0O0;
    }

    public final void OooO0OO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "param");
        C1268c.OooO0o(this, new OooO00o(map, null), this.OooO0OO, true, null, 8, null);
    }

    public final void OooO0Oo(String str, Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(str, "url");
        C1907tw.OooO0o0(map, "param");
        C1268c.OooO0o(this, new OooO0O0(str, map, null), this.OooO0O0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<VideosEntity.C1004T>> OooO0o0() {
        return this.OooO0OO;
    }
}
