package com.cxw.hv_khsp.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_khsp.bean.ChannelEntity;
import com.cxw.hv_khsp.bean.ChoiceEntity;
import com.cxw.hv_khsp.bean.ConfigEntity;
import com.cxw.hv_khsp.bean.PageEntity;
import com.cxw.hv_khsp.bean.SearchEntity;
import com.cxw.hv_khsp.bean.VideoEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1273c4;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1310d4;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Map;

/* loaded from: classes4.dex */
public final class KhSpViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<String>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideoEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ChoiceEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<PageEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ConfigEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ChannelEntity>> OooO0oO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<SearchEntity>> OooO0oo = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpChoice$1", m951f = "KhSpViewModel.kt", m950l = {25}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ChoiceEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ChoiceEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpActorProducts$1", m951f = "KhSpViewModel.kt", m950l = {57}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOo0(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpBossRecommendProducts$1", m951f = "KhSpViewModel.kt", m950l = {80}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0o(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpChannelGroups$1", m951f = "KhSpViewModel.kt", m950l = {67}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<String>>, Object> {
        public int OooO0Oo;

        public OooO0OO(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0OO(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<String>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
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

    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<ApiResponse<String>, C2122zs> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(ApiResponse<String> apiResponse) {
            C1907tw.OooO0o0(apiResponse, "it");
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(ApiResponse<String> apiResponse) {
            OooO0O0(apiResponse);
            return C2122zs.OooO00o;
        }
    }

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpCompetitiveProducts$1", m951f = "KhSpViewModel.kt", m950l = {97}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpConfig$1", m951f = "KhSpViewModel.kt", m950l = {33}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ConfigEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ConfigEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0O(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpLabelListWithClassifyId$1", m951f = "KhSpViewModel.kt", m950l = {89}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpLabelClassify$1", m951f = "KhSpViewModel.kt", m950l = {49}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpLabelProducts$1", m951f = "KhSpViewModel.kt", m950l = {93}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOOO(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOOO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpModulePages$1", m951f = "KhSpViewModel.kt", m950l = {71}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOO(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpMasterChannel$1", m951f = "KhSpViewModel.kt", m950l = {53}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ChannelEntity>>, Object> {
        public int OooO0Oo;

        public OooOo00(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo00(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ChannelEntity>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpScreeningSearch$1", m951f = "KhSpViewModel.kt", m950l = {63}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo0(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((Oooo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpModules$1", m951f = "KhSpViewModel.kt", m950l = {60}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo000 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo000(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo000(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((Oooo000) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpSearch$1", m951f = "KhSpViewModel.kt", m950l = {84}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o000oOoO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<SearchEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o000oOoO(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o000oOoO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<SearchEntity>> huVar) {
            return ((o000oOoO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOo(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpVideoDetail$1", m951f = "KhSpViewModel.kt", m950l = {29}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00O0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideoEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o00O0O(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00O0O(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideoEntity>> huVar) {
            return ((o00O0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getTbrRequestTime$1", m951f = "KhSpViewModel.kt", m950l = {21}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00Oo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<String>>, Object> {
        public int OooO0Oo;

        public o00Oo0(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00Oo0(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<String>> huVar) {
            return ((o00Oo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO0(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_khsp.net.KhSpViewModel$getKhSpShortVideo$1", m951f = "KhSpViewModel.kt", m950l = {75}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o0OoOo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0OoOo0(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o0OoOo0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((o0OoOo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1273c4 OooO00o = C1310d4.OooO00o();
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

    public final void OooO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOO0(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<ChannelEntity>> OooO0O0() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<ChoiceEntity>> OooO0OO() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<ConfigEntity>> OooO0Oo() {
        return this.OooO0o;
    }

    public final void OooO0o(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO0O0(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooO0o0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO00o(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooO0oO() {
        C1268c.OooOO0(this, new OooO0OO(null), OooO0o.OooO0Oo, null, false, null, 28, null);
    }

    public final void OooO0oo() {
        C1268c.OooO0o(this, new OooO(null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooOO0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOO0O(map, null), this.OooO0o, true, null, 8, null);
    }

    public final void OooOO0O(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOO0(map, null), this.OooO0o0, true, null, 8, null);
    }

    public final void OooOO0o(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOO(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOO() {
        C1268c.OooO0o(this, new OooOo00(null), this.OooO0oO, true, null, 8, null);
    }

    public final void OooOOO0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOOO(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOOO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOo(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOOo(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new Oooo000(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOo(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new o000oOoO(map, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOOo0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new Oooo0(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOoo(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new o0OoOo0(map, null), this.OooO0o0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<String>> OooOo() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<PageEntity>> OooOo0() {
        return this.OooO0o0;
    }

    public final void OooOo00(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new o00O0O(map, null), this.OooO0OO, true, null, 8, null);
    }

    public final MutableLiveData<AbstractC1948v0<SearchEntity>> OooOo0O() {
        return this.OooO0oo;
    }

    public final void OooOo0o() {
        C1268c.OooO0o0(this, new o00Oo0(null), this.OooO0O0, true, "加载配置文件中...");
    }

    public final MutableLiveData<AbstractC1948v0<VideoEntity>> OooOoO0() {
        return this.OooO0OO;
    }
}
