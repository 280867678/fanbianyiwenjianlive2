package com.cxw.hv_zlt.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_zlt.bean.ActressEntity;
import com.cxw.hv_zlt.bean.AuthorVideosEntity;
import com.cxw.hv_zlt.bean.FindEntity;
import com.cxw.hv_zlt.bean.HomeNavEntity;
import com.cxw.hv_zlt.bean.HomeVideosEntity;
import com.cxw.hv_zlt.bean.HotRankAlbumDetailEntity;
import com.cxw.hv_zlt.bean.HotRankEntity;
import com.cxw.hv_zlt.bean.HotRankTopicDetailEntity;
import com.cxw.hv_zlt.bean.PageVideosEntity;
import com.cxw.hv_zlt.bean.RecShortVideosEntity;
import com.cxw.hv_zlt.bean.SelectTagNavEntity;
import com.cxw.hv_zlt.bean.UserEntity;
import com.cxw.hv_zlt.bean.VideoInfoEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1666n6;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1702o6;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Map;

/* loaded from: classes6.dex */
public final class ZltViewModel extends BaseViewModel {
    public final MutableLiveData<AbstractC1948v0<UserEntity>> OooO0O0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<HomeNavEntity>> OooO0OO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<HomeVideosEntity>> OooO0Oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<VideoInfoEntity>> OooO0o0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<AuthorVideosEntity>> OooO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<FindEntity>> OooO0oO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<SelectTagNavEntity>> OooO0oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<PageVideosEntity>> OooO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ActressEntity>> OooOO0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<HotRankAlbumDetailEntity>> OooOO0O = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<HotRankEntity>> OooOO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<HotRankTopicDetailEntity>> OooOOO0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<RecShortVideosEntity>> OooOOO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltHotList$1", m951f = "ZltViewModel.kt", m950l = {66}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HotRankEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HotRankEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltAuthorVodList$1", m951f = "ZltViewModel.kt", m950l = {46}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AuthorVideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AuthorVideosEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltAuthorization$1", m951f = "ZltViewModel.kt", m950l = {30}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<UserEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<UserEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltFind$1", m951f = "ZltViewModel.kt", m950l = {50}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<FindEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<FindEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(map, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltHdModular$1", m951f = "ZltViewModel.kt", m950l = {34}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HomeNavEntity>>, Object> {
        public int OooO0Oo;

        public OooO0o(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HomeNavEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOO(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltHotRankTopicDetails$1", m951f = "ZltViewModel.kt", m950l = {87}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HotRankTopicDetailEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HotRankTopicDetailEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltModularContentNew$1", m951f = "ZltViewModel.kt", m950l = {38}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HomeVideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HomeVideosEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltRankDetailList$1", m951f = "ZltViewModel.kt", m950l = {78}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageVideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageVideosEntity>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltOriGodList$1", m951f = "ZltViewModel.kt", m950l = {62}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ActressEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ActressEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltSearch$1", m951f = "ZltViewModel.kt", m950l = {91}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageVideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageVideosEntity>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltSelSecTag$1", m951f = "ZltViewModel.kt", m950l = {54}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<SelectTagNavEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<SelectTagNavEntity>> huVar) {
            return ((OooOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltSelSec$1", m951f = "ZltViewModel.kt", m950l = {58}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageVideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo00(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageVideosEntity>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltSubjectList$1", m951f = "ZltViewModel.kt", m950l = {74}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class Oooo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HotRankAlbumDetailEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HotRankAlbumDetailEntity>> huVar) {
            return ((Oooo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltShortVideoDetail$1", m951f = "ZltViewModel.kt", m950l = {82}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class Oooo000 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<RecShortVideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<RecShortVideosEntity>> huVar) {
            return ((Oooo000) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltTopList$1", m951f = "ZltViewModel.kt", m950l = {70}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class o000oOoO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HotRankEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HotRankEntity>> huVar) {
            return ((o000oOoO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zlt.net.ZltViewModel$getZltVideoInfo$1", m951f = "ZltViewModel.kt", m950l = {42}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class o0OoOo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideoInfoEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideoInfoEntity>> huVar) {
            return ((o0OoOo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1666n6 OooO00o = C1702o6.OooO00o();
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

    public final MutableLiveData<AbstractC1948v0<PageVideosEntity>> OooO() {
        return this.OooO;
    }

    public final MutableLiveData<AbstractC1948v0<HotRankAlbumDetailEntity>> OooO0O0() {
        return this.OooOO0O;
    }

    public final MutableLiveData<AbstractC1948v0<AuthorVideosEntity>> OooO0OO() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<FindEntity>> OooO0Oo() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<HotRankEntity>> OooO0o() {
        return this.OooOO0o;
    }

    public final MutableLiveData<AbstractC1948v0<HomeNavEntity>> OooO0o0() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<HomeVideosEntity>> OooO0oO() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<ActressEntity>> OooO0oo() {
        return this.OooOO0;
    }

    public final MutableLiveData<AbstractC1948v0<RecShortVideosEntity>> OooOO0() {
        return this.OooOOO;
    }

    public final MutableLiveData<AbstractC1948v0<SelectTagNavEntity>> OooOO0O() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<HotRankTopicDetailEntity>> OooOO0o() {
        return this.OooOOO0;
    }

    public final MutableLiveData<AbstractC1948v0<VideoInfoEntity>> OooOOO() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<UserEntity>> OooOOO0() {
        return this.OooO0O0;
    }

    public final void OooOOOO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO00o(map, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOOOo() {
        C1268c.OooO0o0(this, new OooO0O0(null), this.OooO0O0, true, "加载配置文件中...");
    }

    public final void OooOOo() {
        C1268c.OooO0o(this, new OooO0o(null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooOOo0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO0OO(map, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOOoo(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO(map, null), this.OooOO0o, false, null, 12, null);
    }

    public final void OooOo(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOOO(map, null), this.OooO, false, null, 12, null);
    }

    public final void OooOo0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOO0O(map, null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooOo00(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOO0(map, null), this.OooOOO0, false, null, 12, null);
    }

    public final void OooOo0O(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOO0(map, null), this.OooOO0, false, null, 12, null);
    }

    public final void OooOo0o(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOOO(map, null), this.OooO, false, null, 12, null);
    }

    public final void OooOoO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOo(map, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOoO0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOo00(map, null), this.OooO, false, null, 12, null);
    }

    public final void OooOoOO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new Oooo000(map, null), this.OooOOO, false, null, 12, null);
    }

    public final void OooOoo(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new o000oOoO(map, null), this.OooOO0o, false, null, 12, null);
    }

    public final void OooOoo0(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new Oooo0(map, null), this.OooOO0O, false, null, 12, null);
    }

    public final void OooOooO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new o0OoOo0(map, null), this.OooO0o0, true, null, 8, null);
    }
}
