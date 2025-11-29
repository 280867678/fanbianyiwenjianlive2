package com.cxw.hv_aq.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_aq.bean.ClassifyListEntity;
import com.cxw.hv_aq.bean.FindListEntity;
import com.cxw.hv_aq.bean.MovieListEntity;
import com.cxw.hv_aq.bean.PicAndNovelDetailListEntity;
import com.cxw.hv_aq.bean.PicAndNovelListEntity;
import com.cxw.hv_aq.bean.ReadPicAndNovelEntity;
import com.cxw.hv_aq.bean.SectionDetailEntity;
import com.cxw.hv_aq.bean.SectionListEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1521j3;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1557k3;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;

/* loaded from: classes3.dex */
public final class AqViewModel extends BaseViewModel {
    public final MutableLiveData<AbstractC1948v0<ClassifyListEntity>> OooO0O0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<SectionListEntity>> OooO0OO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<PicAndNovelListEntity>> OooO0Oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<PicAndNovelDetailListEntity>> OooO0o0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<ReadPicAndNovelEntity>> OooO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<MovieListEntity>> OooO0oO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<FindListEntity>> OooO0oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<SectionDetailEntity>> OooO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqResourceList$1", m951f = "AqViewModel.kt", m950l = {31}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PicAndNovelDetailListEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PicAndNovelDetailListEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqClassifyList$1", m951f = "AqViewModel.kt", m950l = {20}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ClassifyListEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ClassifyListEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqFindList$1", m951f = "AqViewModel.kt", m950l = {43}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<FindListEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<FindListEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqMovieList$1", m951f = "AqViewModel.kt", m950l = {39}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<MovieListEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0OO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<MovieListEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqResourceInfo$1", m951f = "AqViewModel.kt", m950l = {35}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ReadPicAndNovelEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ReadPicAndNovelEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqResponseClassify$1", m951f = "AqViewModel.kt", m950l = {28}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PicAndNovelListEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PicAndNovelListEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqSectionDetail$1", m951f = "AqViewModel.kt", m950l = {47}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<SectionDetailEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<SectionDetailEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_aq.net.AqViewModel$getAqSectionList$1", m951f = "AqViewModel.kt", m950l = {24}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<SectionListEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<SectionListEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1521j3 OooO00o = C1557k3.OooO00o();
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

    public final void OooO() {
        C1268c.OooO0o(this, new OooOOO0(null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooO0O0(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooO00o(a60Var, null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooO0OO(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooO0O0(a60Var, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooO0Oo(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooO0OO(a60Var, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooO0o(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooO(a60Var, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooO0o0(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooO0o(a60Var, null), this.OooO0o, true, null, 8, null);
    }

    public final void OooO0oO() {
        C1268c.OooO0o(this, new OooOO0(null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooO0oo(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooOO0O(a60Var, null), this.OooO, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<ClassifyListEntity>> OooOO0() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<FindListEntity>> OooOO0O() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<MovieListEntity>> OooOO0o() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<ReadPicAndNovelEntity>> OooOOO() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<PicAndNovelListEntity>> OooOOO0() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<PicAndNovelDetailListEntity>> OooOOOO() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<SectionDetailEntity>> OooOOOo() {
        return this.OooO;
    }

    public final MutableLiveData<AbstractC1948v0<SectionListEntity>> OooOOo0() {
        return this.OooO0OO;
    }
}
