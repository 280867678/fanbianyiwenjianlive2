package com.cxw.hv_lsj.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_lsj.bean.AuthorEntity;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.bean.ChoiceEntity;
import com.cxw.hv_lsj.bean.GoldBean;
import com.cxw.hv_lsj.bean.HomeRecommendBean;
import com.cxw.hv_lsj.bean.ImageAuthorEntity;
import com.cxw.hv_lsj.bean.ImageHeaderBean;
import com.cxw.hv_lsj.bean.ImageMoreBean;
import com.cxw.hv_lsj.bean.NewVideoBean;
import com.cxw.hv_lsj.bean.ReadImageEntity;
import com.cxw.hv_lsj.bean.StationMoreBean;
import com.cxw.hv_lsj.bean.StationsEntity;
import com.cxw.hv_lsj.bean.UpActivityEntity;
import com.cxw.hv_lsj.bean.UserEntity;
import com.cxw.hv_lsj.bean.V6Entity;
import com.cxw.hv_lsj.bean.VodListBean;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1628m4;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1664n4;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;

/* loaded from: classes4.dex */
public final class LsjViewModel extends BaseViewModel {
    public final MutableLiveData<AbstractC1948v0<HomeRecommendBean>> OooO0O0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<VodListBean>> OooO0OO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<StationsEntity>> OooO0Oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<StationMoreBean>> OooO0o0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ChoiceEntity>> OooO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<AuthorEntity>> OooO0oO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<NewVideoBean>> OooO0oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<GoldBean>> OooO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<UpActivityEntity>> OooOO0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<V6Entity>> OooOO0O = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ImageHeaderBean>> OooOO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ImageAuthorEntity>> OooOOO0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ImageMoreBean>> OooOOO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ReadImageEntity>> OooOOOO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<UserEntity>> OooOOOo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1005T>> OooOOo0 = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjExclusiveStationVideo$1", m951f = "LsjViewModel.kt", m950l = {85}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<StationMoreBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<StationMoreBean>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO(i2, i3, 30, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjActorVodList$1", m951f = "LsjViewModel.kt", m950l = {57}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VodListBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VodListBean>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOoo(30, i2, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjChoiceType$1", m951f = "LsjViewModel.kt", m950l = {71}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ChoiceEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ChoiceEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOo0O(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjClassifyActivity$1", m951f = "LsjViewModel.kt", m950l = {104}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<UpActivityEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<UpActivityEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjExclusiveList$1", m951f = "LsjViewModel.kt", m950l = {93}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<V6Entity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<V6Entity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0o(i2, 30, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjGoldVideo$1", m951f = "LsjViewModel.kt", m950l = {52}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<GoldBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<GoldBean>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(i2, 30, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjHomeVideos$1", m951f = "LsjViewModel.kt", m950l = {39}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HomeRecommendBean>>, Object> {
        public int OooO0Oo;

        public OooOO0O(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HomeRecommendBean>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjImgPortrayByUser$1", m951f = "LsjViewModel.kt", m950l = {120}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ImageMoreBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ImageMoreBean>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOo(i2, 20, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjImageAuthor$1", m951f = "LsjViewModel.kt", m950l = {108}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ImageAuthorEntity>>, Object> {
        public int OooO0Oo;

        public OooOOO0(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO0(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ImageAuthorEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(1, 50, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjOriginalGodRecommendList$1", m951f = "LsjViewModel.kt", m950l = {89}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AuthorEntity>>, Object> {
        public int OooO0Oo;

        public OooOOOO(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOOO(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AuthorEntity>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjQueryNewVideoMore$1", m951f = "LsjViewModel.kt", m950l = {98}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<StationMoreBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(int i, String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<StationMoreBean>> huVar) {
            return ((OooOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                String str = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(i2, 30, str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjQueryNewVideo$1", m951f = "LsjViewModel.kt", m950l = {43}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<NewVideoBean>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<NewVideoBean>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjQueryVideoByTag$1", m951f = "LsjViewModel.kt", m950l = {61}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VodListBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo0(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VodListBean>> huVar) {
            return ((Oooo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOo0(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjQueryVideoByChoice$1", m951f = "LsjViewModel.kt", m950l = {66}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo000 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VodListBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo000(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo000(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VodListBean>> huVar) {
            return ((Oooo000) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjReadImgList$1", m951f = "LsjViewModel.kt", m950l = {116}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o000oOoO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ReadImageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o000oOoO(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o000oOoO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ReadImageEntity>> huVar) {
            return ((o000oOoO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOo00(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjStationPortrayList$1", m951f = "LsjViewModel.kt", m950l = {112}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00O0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ImageHeaderBean>>, Object> {
        public int OooO0Oo;

        public o00O0O(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00O0O(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ImageHeaderBean>> huVar) {
            return ((o00O0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjStationPortrayMore$1", m951f = "LsjViewModel.kt", m950l = {125}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00Oo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ImageMoreBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o00Oo0(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00Oo0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ImageMoreBean>> huVar) {
            return ((o00Oo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOO(i2, 30, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjStations$1", m951f = "LsjViewModel.kt", m950l = {76}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00Ooo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<StationsEntity>>, Object> {
        public int OooO0Oo;

        public o00Ooo(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00Ooo(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<StationsEntity>> huVar) {
            return ((o00Ooo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOo(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjUserTraveler$1", m951f = "LsjViewModel.kt", m950l = {36}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00oO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<UserEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o00oO0o(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00oO0o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<UserEntity>> huVar) {
            return ((o00oO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjSearch$1", m951f = "LsjViewModel.kt", m950l = {48}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o0OoOo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VodListBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0OoOo0(String str, int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o0OoOo0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VodListBean>> huVar) {
            return ((o0OoOo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0O(30, str, i2, 1, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjVideoById$1", m951f = "LsjViewModel.kt", m950l = {32}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o0ooOOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1005T>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0ooOOo(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o0ooOOo(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1005T>> huVar) {
            return ((o0ooOOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOo0(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_lsj.net.LsjViewModel$getLsjStationsMore$1", m951f = "LsjViewModel.kt", m950l = {80}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class oo000o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<StationMoreBean>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oo000o(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new oo000o(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<StationMoreBean>> huVar) {
            return ((oo000o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1628m4 OooO00o = C1664n4.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(i2, i3, 30, this);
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

    public static /* synthetic */ void OooOOoo(LsjViewModel lsjViewModel, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        lsjViewModel.OooOOo(i, i2, z);
    }

    public final MutableLiveData<AbstractC1948v0<ImageAuthorEntity>> OooO() {
        return this.OooOOO0;
    }

    public final MutableLiveData<AbstractC1948v0<VodListBean>> OooO0O0() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<AuthorEntity>> OooO0OO() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<ChoiceEntity>> OooO0Oo() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<HomeRecommendBean>> OooO0o() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<GoldBean>> OooO0o0() {
        return this.OooO;
    }

    public final MutableLiveData<AbstractC1948v0<ImageMoreBean>> OooO0oO() {
        return this.OooOOO;
    }

    public final MutableLiveData<AbstractC1948v0<ImageHeaderBean>> OooO0oo() {
        return this.OooOO0o;
    }

    public final void OooOO0(int i, int i2, boolean z) {
        C1268c.OooO0o(this, new OooO00o(i2, i, null), this.OooO0OO, z, null, 8, null);
    }

    public final void OooOO0O(int i) {
        C1268c.OooO0o(this, new OooO0O0(i, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOO0o() {
        C1268c.OooO0o(this, new OooO0OO(null), this.OooOO0, false, null, 12, null);
    }

    public final void OooOOO(int i, int i2, boolean z) {
        C1268c.OooO0o(this, new OooO(i, i2, null), this.OooO0o0, z, null, 8, null);
    }

    public final void OooOOO0(int i, boolean z) {
        C1268c.OooO0o(this, new OooO0o(i, null), this.OooOO0O, z, null, 8, null);
    }

    public final void OooOOOO(int i, int i2) {
        C1268c.OooO0o(this, new OooOO0(i, i2, null), this.OooO, false, null, 12, null);
    }

    public final void OooOOOo() {
        C1268c.OooO0o(this, new OooOO0O(null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooOOo(int i, int i2, boolean z) {
        C1268c.OooO0o(this, new OooOOO(i, i2, null), this.OooOOO, z, null, 8, null);
    }

    public final void OooOOo0() {
        C1268c.OooO0o(this, new OooOOO0(null), this.OooOOO0, false, null, 12, null);
    }

    public final void OooOo(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new Oooo0(a60Var, null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooOo0() {
        C1268c.OooO0o(this, new OooOo00(null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOo00() {
        C1268c.OooO0o(this, new OooOOOO(null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOo0O(int i, String str) {
        C1907tw.OooO0o0(str, "recommendDate");
        C1268c.OooO0o(this, new OooOo(i, str, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOo0o(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new Oooo000(a60Var, null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooOoO(String str, int i, boolean z) {
        C1907tw.OooO0o0(str, "k");
        C1268c.OooO0o(this, new o0OoOo0(str, i, null), this.OooO0OO, z, null, 8, null);
    }

    public final void OooOoO0(int i) {
        C1268c.OooO0o(this, new o000oOoO(i, null), this.OooOOOO, true, null, 8, null);
    }

    public final void OooOoOO() {
        C1268c.OooO0o(this, new o00O0O(null), this.OooOO0o, false, null, 12, null);
    }

    public final void OooOoo() {
        C1268c.OooO0o(this, new o00Ooo(null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooOoo0(int i, int i2, boolean z) {
        C1268c.OooO0o(this, new o00Oo0(i, i2, null), this.OooOOO, z, null, 8, null);
    }

    public final void OooOooO(int i, int i2) {
        C1268c.OooO0o(this, new oo000o(i, i2, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOooo(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o0(this, new o00oO0o(a60Var, null), this.OooOOOo, true, "加载配置文件中...");
    }

    public final MutableLiveData<AbstractC1948v0<StationMoreBean>> Oooo0() {
        return this.OooO0o0;
    }

    public final void Oooo000(int i) {
        C1268c.OooO0o(this, new o0ooOOo(i, null), this.OooOOo0, true, null, 8, null);
    }

    public final MutableLiveData<AbstractC1948v0<NewVideoBean>> Oooo00O() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<ReadImageEntity>> Oooo00o() {
        return this.OooOOOO;
    }

    public final MutableLiveData<AbstractC1948v0<StationsEntity>> Oooo0O0() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<UpActivityEntity>> Oooo0OO() {
        return this.OooOO0;
    }

    public final MutableLiveData<AbstractC1948v0<V6Entity>> Oooo0o() {
        return this.OooOO0O;
    }

    public final MutableLiveData<AbstractC1948v0<UserEntity>> Oooo0o0() {
        return this.OooOOOo;
    }

    public final MutableLiveData<AbstractC1948v0<C1005T>> Oooo0oO() {
        return this.OooOOo0;
    }
}
