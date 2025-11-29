package com.cxw.hv_mt.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_mt.bean.ChoicesTopicsEntity;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.cxw.hv_mt.bean.CoverTitlesEntity;
import com.cxw.hv_mt.bean.NavEntity;
import com.cxw.hv_mt.bean.OriginalEntity;
import com.cxw.hv_mt.bean.PageEntity;
import com.cxw.hv_mt.bean.PopularActressEntity;
import com.cxw.hv_mt.bean.UserEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1882t5;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1917u5;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;

/* loaded from: classes5.dex */
public final class MtViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<NavEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<OriginalEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<PageEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<CoverTitlesEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<CoverTitleEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<PopularActressEntity>> OooO0oO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ChoicesTopicsEntity>> OooO0oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<UserEntity>> OooO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtHomeRec$1", m951f = "MtViewModel.kt", m950l = {31}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtChoices$1", m951f = "MtViewModel.kt", m950l = {84}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ChoicesTopicsEntity>>, Object> {
        public int OooO0Oo;

        public OooO00o(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ChoicesTopicsEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtFeaturedContentList$1", m951f = "MtViewModel.kt", m950l = {80}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PopularActressEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PopularActressEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtFinds$1", m951f = "MtViewModel.kt", m950l = {39}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtHomeNav$1", m951f = "MtViewModel.kt", m950l = {43}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<NavEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<NavEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtOriginal$1", m951f = "MtViewModel.kt", m950l = {52}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<OriginalEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<OriginalEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(i2, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtOriginalAuthorDetail$1", m951f = "MtViewModel.kt", m950l = {65}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0O(i2, i3, 30, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtQueryVideoMore$1", m951f = "MtViewModel.kt", m950l = {72}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0o(i2, i3, 30, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtQueryVideoByChoice$1", m951f = "MtViewModel.kt", m950l = {60}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtSearch$1", m951f = "MtViewModel.kt", m950l = {35}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOOO(String str, int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOOO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO0(30, str, i2, 1, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtUserTraveler$1", m951f = "MtViewModel.kt", m950l = {27}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<UserEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<UserEntity>> huVar) {
            return ((OooOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtTagsByClassify$1", m951f = "MtViewModel.kt", m950l = {48}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo00(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PageEntity>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtVideos$1", m951f = "MtViewModel.kt", m950l = {56}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class Oooo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<CoverTitlesEntity>> huVar) {
            return ((Oooo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mt.net.MtViewModel$getMtVideoById$1", m951f = "MtViewModel.kt", m950l = {76}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class Oooo000 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<CoverTitleEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo000(int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo000(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<CoverTitleEntity>> huVar) {
            return ((Oooo000) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1882t5 OooO00o = C1917u5.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(i2, this);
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

    public final void OooO(int i, int i2) {
        C1268c.OooO0o(this, new OooOO0O(i, i2, null), this.OooO0o0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<CoverTitlesEntity>> OooO0O0() {
        return this.OooO0o0;
    }

    public final void OooO0OO() {
        C1268c.OooO0o(this, new OooO00o(null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooO0Oo() {
        C1268c.OooO0o(this, new OooO0O0(null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooO0o() {
        C1268c.OooO0o(this, new OooO0o(null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooO0o0() {
        C1268c.OooO0o(this, new OooO0OO(null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooO0oO(int i) {
        C1268c.OooO0o(this, new OooO(i, null), this.OooO0Oo, true, null, 8, null);
    }

    public final void OooO0oo(int i, int i2) {
        C1268c.OooO0o(this, new OooOO0(i, i2, null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooOO0(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooOOO0(a60Var, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOO0O(int i, int i2) {
        C1268c.OooO0o(this, new OooOOO(i, i2, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOO0o(String str, int i) {
        C1907tw.OooO0o0(str, "k");
        C1268c.OooO0o(this, new OooOOOO(str, i, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOO(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o0(this, new OooOo(a60Var, null), this.OooO, true, "加载配置文件中...");
    }

    public final void OooOOO0(int i) {
        C1268c.OooO0o(this, new OooOo00(i, null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooOOOO(int i) {
        C1268c.OooO0o(this, new Oooo000(i, null), this.OooO0o, true, null, 8, null);
    }

    public final void OooOOOo(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new Oooo0(a60Var, null), this.OooO0o0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<OriginalEntity>> OooOOo() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<NavEntity>> OooOOo0() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<PageEntity>> OooOOoo() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<ChoicesTopicsEntity>> OooOo0() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<PopularActressEntity>> OooOo00() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<UserEntity>> OooOo0O() {
        return this.OooO;
    }

    public final MutableLiveData<AbstractC1948v0<CoverTitleEntity>> OooOo0o() {
        return this.OooO0o;
    }
}
