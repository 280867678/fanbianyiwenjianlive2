package com.cxw.hv_zy.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_zy.bean.ActressInfoEntity;
import com.cxw.hv_zy.bean.ChoiceTopicEntity;
import com.cxw.hv_zy.bean.HomeNavEntity;
import com.cxw.hv_zy.bean.HomeNavRecEntity;
import com.cxw.hv_zy.bean.UserEntity;
import com.cxw.hv_zy.bean.Video;
import com.cxw.hv_zy.bean.VideosEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1739p6;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1775q6;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import java.util.Map;

/* loaded from: classes6.dex */
public final class ZYViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<HomeNavEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<UserEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Video>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<HomeNavRecEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ChoiceTopicEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0oO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ActressInfoEntity>> OooO0oo = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyHomeNavRec$1", m951f = "ZYViewModel.kt", m950l = {28}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HomeNavRecEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HomeNavRecEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getChoiceTopic$1", m951f = "ZYViewModel.kt", m950l = {32}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ChoiceTopicEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ChoiceTopicEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(i2, 15, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyActressInfo$1", m951f = "ZYViewModel.kt", m950l = {63}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ActressInfoEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ActressInfoEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyFilm$1", m951f = "ZYViewModel.kt", m950l = {53}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyHomeNav$1", m951f = "ZYViewModel.kt", m950l = {40}, m949m = "invokeSuspend")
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
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyHomeNavVideos$1", m951f = "ZYViewModel.kt", m950l = {44}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyPlayVideo$1", m951f = "ZYViewModel.kt", m950l = {36}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Video>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Video>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0O(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyUserTraveler$1", m951f = "ZYViewModel.kt", m950l = {24}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<UserEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<UserEntity>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZySearch$1", m951f = "ZYViewModel.kt", m950l = {67}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(String str, int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(30, str, i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyVideoByChoice$1", m951f = "ZYViewModel.kt", m950l = {48}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOOO(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOOO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_zy.net.ZYViewModel$getZyVideoMore$1", m951f = "ZYViewModel.kt", m950l = {58}, m949m = "invokeSuspend")
    /* loaded from: classes6.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(String str, Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo00(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1739p6 OooO00o = C1775q6.OooO00o();
                String str = this.OooO0o0;
                Map<String, Object> map = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO(str, map, this);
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

    public final MutableLiveData<AbstractC1948v0<VideosEntity>> OooO() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<ActressInfoEntity>> OooO0O0() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<ChoiceTopicEntity>> OooO0OO() {
        return this.OooO0o;
    }

    public final void OooO0Oo(int i) {
        C1268c.OooO0o(this, new OooO00o(i, null), this.OooO0o, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<HomeNavRecEntity>> OooO0o() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<HomeNavEntity>> OooO0o0() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<UserEntity>> OooO0oO() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<Video>> OooO0oo() {
        return this.OooO0Oo;
    }

    public final void OooOO0() {
        C1268c.OooO0o(this, new OooO0O0(null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOO0O() {
        C1268c.OooO0o(this, new OooO0OO(null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOO0o() {
        C1268c.OooO0o(this, new OooO0o(null), this.OooO0O0, true, null, 8, null);
    }

    public final void OooOOO(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooOO0(a60Var, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOOO0() {
        C1268c.OooO0o(this, new OooO(null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOOO(int i) {
        C1268c.OooO0o(this, new OooOO0O(i, null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooOOOo(String str, int i) {
        C1907tw.OooO0o0(str, "k");
        C1268c.OooO0o(this, new OooOOO0(str, i, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOOo(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooOOOO(a60Var, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOOo0(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o0(this, new OooOOO(a60Var, null), this.OooO0OO, true, "加载配置文件中...");
    }

    public final void OooOOoo(String str, Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(str, "type");
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooOo00(str, map, null), this.OooO0oO, false, null, 12, null);
    }
}
