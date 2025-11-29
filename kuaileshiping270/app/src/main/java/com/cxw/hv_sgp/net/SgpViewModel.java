package com.cxw.hv_sgp.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_sgp.bean.AnchorColumnEntity;
import com.cxw.hv_sgp.bean.AnchorDetailEntity;
import com.cxw.hv_sgp.bean.AnchorVideoEntity;
import com.cxw.hv_sgp.bean.ArticleEntity;
import com.cxw.hv_sgp.bean.FindEntity;
import com.cxw.hv_sgp.bean.HomeEntity;
import com.cxw.hv_sgp.bean.LabelDetailEntity;
import com.cxw.hv_sgp.bean.SearchEntity;
import com.cxw.hv_sgp.bean.TokenEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.AbstractC2026x5;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2063y5;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Map;

/* loaded from: classes5.dex */
public final class SgpViewModel extends BaseViewModel {
    public final MutableLiveData<AbstractC1948v0<HomeEntity>> OooO0O0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<TokenEntity>> OooO0OO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ArticleEntity>> OooO0Oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<AnchorVideoEntity>> OooO0o0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<AnchorColumnEntity>> OooO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<FindEntity>> OooO0oO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<LabelDetailEntity>> OooO0oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<AnchorDetailEntity>> OooO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<SearchEntity>> OooOO0 = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpAuthorization$1", m951f = "SgpViewModel.kt", m950l = {58}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<TokenEntity>>, Object> {
        public int OooO0Oo;

        public OooO(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<TokenEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpAnchorColumn$1", m951f = "SgpViewModel.kt", m950l = {49}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AnchorColumnEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AnchorColumnEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpAnchorDetail$1", m951f = "SgpViewModel.kt", m950l = {35}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AnchorDetailEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AnchorDetailEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpAnchorVideo$1", m951f = "SgpViewModel.kt", m950l = {46}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AnchorVideoEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0OO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AnchorVideoEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpArticleSearch$1", m951f = "SgpViewModel.kt", m950l = {29}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<SearchEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<SearchEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpFind$1", m951f = "SgpViewModel.kt", m950l = {43}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<FindEntity>>, Object> {
        public int OooO0Oo;

        public OooOO0(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<FindEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpHomePage$1", m951f = "SgpViewModel.kt", m950l = {55}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HomeEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HomeEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpLabelDetail$1", m951f = "SgpViewModel.kt", m950l = {39}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<LabelDetailEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<LabelDetailEntity>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_sgp.net.SgpViewModel$sgpHtmlInfo$1", m951f = "SgpViewModel.kt", m950l = {52}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ArticleEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ArticleEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2026x5 OooO00o = C2063y5.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(map, this);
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

    public SgpViewModel() {
        new MutableLiveData();
    }

    public final MutableLiveData<AbstractC1948v0<SearchEntity>> OooO() {
        return this.OooOO0;
    }

    public final MutableLiveData<AbstractC1948v0<AnchorColumnEntity>> OooO0O0() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<AnchorDetailEntity>> OooO0OO() {
        return this.OooO;
    }

    public final MutableLiveData<AbstractC1948v0<AnchorVideoEntity>> OooO0Oo() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<HomeEntity>> OooO0o() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<FindEntity>> OooO0o0() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<ArticleEntity>> OooO0oO() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<LabelDetailEntity>> OooO0oo() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<TokenEntity>> OooOO0() {
        return this.OooO0OO;
    }

    public final void OooOO0O(Map<String, Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO00o(map, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOO0o(Map<String, Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO0O0(map, null), this.OooO, false, null, 12, null);
    }

    public final void OooOOO(Map<String, Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO0o(map, null), this.OooOO0, false, null, 12, null);
    }

    public final void OooOOO0(Map<String, Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO0OO(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOOO() {
        C1268c.OooO0o0(this, new OooO(null), this.OooO0OO, true, "资源文件加载中...");
    }

    public final void OooOOOo() {
        C1268c.OooO0o(this, new OooOO0(null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOOo(Map<String, Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOO0(map, null), this.OooO0Oo, true, null, 8, null);
    }

    public final void OooOOo0(Map<String, Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOO0O(map, null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooOOoo(Map<String, Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOO(map, null), this.OooO0oo, false, null, 12, null);
    }
}
