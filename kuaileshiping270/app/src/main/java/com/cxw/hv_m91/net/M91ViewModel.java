package com.cxw.hv_m91.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1347e5;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1201a5;
import com.google.android.exoplayer2.util.C1237b5;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1274c5;
import com.google.android.exoplayer2.util.C1384f5;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1773q4;
import com.google.android.exoplayer2.util.C1808r4;
import com.google.android.exoplayer2.util.C1844s4;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1881t4;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1916u4;
import com.google.android.exoplayer2.util.C1989w4;
import com.google.android.exoplayer2.util.C2025x4;
import com.google.android.exoplayer2.util.C2062y4;
import com.google.android.exoplayer2.util.C2099z4;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.c60;
import java.util.Map;

/* loaded from: classes4.dex */
public final class M91ViewModel extends BaseViewModel {
    public final MutableLiveData<AbstractC1948v0<C1989w4>> OooO0O0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1274c5>> OooO0OO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<c60>> OooO0Oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1201a5>> OooO0o0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1881t4>> OooO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1916u4>> OooO0oO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1808r4>> OooO0oo = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1844s4>> OooO = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1237b5>> OooOO0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C2025x4>> OooOO0O = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C1773q4>> OooOO0o = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C2062y4>> OooOOO0 = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1948v0<C2099z4>> OooOOO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91AvNavInRec$1", m951f = "M91ViewModel.kt", m950l = {73}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1881t4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1881t4>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOo00(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91ActressVideos$1", m951f = "M91ViewModel.kt", m950l = {65}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1773q4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1773q4>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOO(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91AllFilms$1", m951f = "M91ViewModel.kt", m950l = {32}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1808r4>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1808r4>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91AvChild$1", m951f = "M91ViewModel.kt", m950l = {45}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1808r4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0OO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1808r4>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91AvNavInActress$1", m951f = "M91ViewModel.kt", m950l = {28}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1844s4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1844s4>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0o(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91AvNavInTopic$1", m951f = "M91ViewModel.kt", m950l = {69}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1916u4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1916u4>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91Choice$1", m951f = "M91ViewModel.kt", m950l = {90}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1989w4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1989w4>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(str, 10, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91LabelByIdVideos$1", m951f = "M91ViewModel.kt", m950l = {49}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1808r4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1808r4>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91FilmVideo$1", m951f = "M91ViewModel.kt", m950l = {77}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C2025x4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C2025x4>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOo(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91Labels$1", m951f = "M91ViewModel.kt", m950l = {41}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C2062y4>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C2062y4>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91M3u8$1", m951f = "M91ViewModel.kt", m950l = {103}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super c60>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super c60> huVar) {
            return ((OooOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOo0(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91LabelsSort$1", m951f = "M91ViewModel.kt", m950l = {37}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C2099z4>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C2099z4>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91Search$1", m951f = "M91ViewModel.kt", m950l = {95, 95}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1808r4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ boolean OooO0o0;
        public final /* synthetic */ String OooO0oO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo0(boolean z, String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = z;
            this.OooO0o = str;
            this.OooO0oO = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo0(this.OooO0o0, this.OooO0o, this.OooO0oO, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1808r4>> huVar) {
            return ((Oooo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                if (this.OooO0o0) {
                    AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                    String str = this.OooO0o;
                    String str2 = this.OooO0oO;
                    this.OooO0Oo = 1;
                    obj = OooO00o.OooOOo(str, str2, this);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                } else {
                    AbstractC1347e5 OooO00o2 = C1384f5.OooO00o();
                    String str3 = this.OooO0o;
                    String str4 = this.OooO0oO;
                    this.OooO0Oo = 2;
                    obj = OooO00o2.OooOOO(str3, str4, "short_video", this);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                }
            } else if (i == 1 || i == 2) {
                C1868ss.OooO0O0(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (ApiResponse) obj;
        }
    }

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91Nav$1", m951f = "M91ViewModel.kt", m950l = {86}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo000 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1201a5>>, Object> {
        public int OooO0Oo;

        public Oooo000(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo000(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1201a5>> huVar) {
            return ((Oooo000) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91SectionMore$1", m951f = "M91ViewModel.kt", m950l = {61, 61}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o000oOoO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1808r4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ boolean OooO0o0;
        public final /* synthetic */ String OooO0oO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o000oOoO(boolean z, String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = z;
            this.OooO0o = str;
            this.OooO0oO = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o000oOoO(this.OooO0o0, this.OooO0o, this.OooO0oO, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1808r4>> huVar) {
            return ((o000oOoO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                if (this.OooO0o0) {
                    AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                    String str = this.OooO0o;
                    String str2 = this.OooO0oO;
                    this.OooO0Oo = 1;
                    obj = OooO00o.OooOO0(str, str2, this);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                } else {
                    AbstractC1347e5 OooO00o2 = C1384f5.OooO00o();
                    String str3 = this.OooO0oO;
                    String str4 = this.OooO0o;
                    this.OooO0Oo = 2;
                    obj = OooO00o2.OooO(str3, str4, this);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                }
            } else if (i == 1 || i == 2) {
                C1868ss.OooO0O0(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (ApiResponse) obj;
        }
    }

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91ShortVideoNavInRec$1", m951f = "M91ViewModel.kt", m950l = {81}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00O0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1237b5>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o00O0O(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00O0O(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1237b5>> huVar) {
            return ((o00O0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91UserVideos$1", m951f = "M91ViewModel.kt", m950l = {57}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00Oo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1989w4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o00Oo0(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00Oo0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1989w4>> huVar) {
            return ((o00Oo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOo0(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91Video$1", m951f = "M91ViewModel.kt", m950l = {99}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00Ooo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1274c5>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o00Ooo(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00Ooo(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1274c5>> huVar) {
            return ((o00Ooo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOoo(str, "short_video", this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_m91.net.M91ViewModel$getM91ShortVideoChild$1", m951f = "M91ViewModel.kt", m950l = {53}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o0OoOo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<C1808r4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o0OoOo0(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o0OoOo0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<C1808r4>> huVar) {
            return ((o0OoOo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1347e5 OooO00o = C1384f5.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0O(str, str2, this);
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

    public static /* synthetic */ void OooOOO0(M91ViewModel m91ViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        m91ViewModel.OooOO0o(str, str2);
    }

    public static /* synthetic */ void OooOOOo(M91ViewModel m91ViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        m91ViewModel.OooOOOO(str, str2);
    }

    public static /* synthetic */ void OooOOo(M91ViewModel m91ViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        m91ViewModel.OooOOo0(str);
    }

    public static /* synthetic */ void OooOo(M91ViewModel m91ViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        m91ViewModel.OooOo0o(str);
    }

    public static /* synthetic */ void OooOo00(M91ViewModel m91ViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        m91ViewModel.OooOOoo(str);
    }

    public static /* synthetic */ void OooOo0O(M91ViewModel m91ViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        m91ViewModel.OooOo0(str);
    }

    public static /* synthetic */ void OooOoOO(M91ViewModel m91ViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        m91ViewModel.OooOoO(str, str2);
    }

    public static /* synthetic */ void Oooo0(M91ViewModel m91ViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        m91ViewModel.Oooo00o(str, str2, z);
    }

    public static /* synthetic */ void Oooo00O(M91ViewModel m91ViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        m91ViewModel.Oooo000(str, str2, z);
    }

    public static /* synthetic */ void Oooo0OO(M91ViewModel m91ViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        m91ViewModel.Oooo0O0(str, str2);
    }

    public static /* synthetic */ void Oooo0o(M91ViewModel m91ViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        m91ViewModel.Oooo0o0(str);
    }

    public static /* synthetic */ void Oooo0oo(M91ViewModel m91ViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        m91ViewModel.Oooo0oO(str, str2);
    }

    public final MutableLiveData<AbstractC1948v0<C2062y4>> OooO() {
        return this.OooOOO0;
    }

    public final MutableLiveData<AbstractC1948v0<C1773q4>> OooO0O0() {
        return this.OooOO0o;
    }

    public final MutableLiveData<AbstractC1948v0<C1808r4>> OooO0OO() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<C1844s4>> OooO0Oo() {
        return this.OooO;
    }

    public final MutableLiveData<AbstractC1948v0<C1916u4>> OooO0o() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<C1881t4>> OooO0o0() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<C1989w4>> OooO0oO() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<C2025x4>> OooO0oo() {
        return this.OooOO0O;
    }

    public final MutableLiveData<AbstractC1948v0<C2099z4>> OooOO0() {
        return this.OooOOO;
    }

    public final MutableLiveData<AbstractC1948v0<c60>> OooOO0O() {
        return this.OooO0Oo;
    }

    public final void OooOO0o(String str, String str2) {
        C1907tw.OooO0o0(str, "id");
        C1268c.OooO0o(this, new OooO00o(str, str2, null), this.OooOO0o, false, null, 12, null);
    }

    public final void OooOOO(Map<String, ? extends Object> map) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooO0o(this, new OooO0O0(map, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOOOO(String str, String str2) {
        C1907tw.OooO0o0(str, "category");
        C1268c.OooO0o(this, new OooO0OO(str, str2, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOOo0(String str) {
        C1268c.OooO0o(this, new OooO0o(str, null), this.OooO, false, null, 12, null);
    }

    public final void OooOOoo(String str) {
        C1268c.OooO0o(this, new OooO(str, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOo0(String str) {
        C1268c.OooO0o(this, new OooOO0(str, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOo0o(String str) {
        C1268c.OooO0o(this, new OooOO0O(str, null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooOoO(String str, String str2) {
        C1907tw.OooO0o0(str, "category");
        C1268c.OooO0o(this, new OooOOO(str2, str, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOoO0(String str) {
        C1907tw.OooO0o0(str, "filmId");
        C1268c.OooO0o(this, new OooOOO0(str, null), this.OooOO0O, false, null, 12, null);
    }

    public final void OooOoo() {
        C1268c.OooO0o(this, new OooOo00(null), this.OooOOO, false, null, 12, null);
    }

    public final void OooOoo0() {
        C1268c.OooO0o(this, new OooOOOO(null), this.OooOOO0, true, null, 8, null);
    }

    public final void OooOooO(String str) {
        C1907tw.OooO0o0(str, "url");
        C1268c.OooO(this, new OooOo(str, null), this.OooO0Oo, true, null, 8, null);
    }

    public final void OooOooo() {
        C1268c.OooO0o(this, new Oooo000(null), this.OooO0o0, true, null, 8, null);
    }

    public final void Oooo(String str) {
        C1907tw.OooO0o0(str, "snsId");
        C1268c.OooO0o(this, new o00Ooo(str, null), this.OooO0OO, true, null, 8, null);
    }

    public final void Oooo000(String str, String str2, boolean z) {
        C1907tw.OooO0o0(str, "key");
        C1268c.OooO0o(this, new Oooo0(z, str2, str, null), this.OooO0oo, false, null, 12, null);
    }

    public final void Oooo00o(String str, String str2, boolean z) {
        C1268c.OooO0o(this, new o000oOoO(z, str2, str, null), this.OooO0oo, false, null, 12, null);
    }

    public final void Oooo0O0(String str, String str2) {
        C1907tw.OooO0o0(str, "category");
        C1268c.OooO0o(this, new o0OoOo0(str, str2, null), this.OooO0oo, false, null, 12, null);
    }

    public final void Oooo0o0(String str) {
        C1268c.OooO0o(this, new o00O0O(str, null), this.OooOO0, false, null, 12, null);
    }

    public final void Oooo0oO(String str, String str2) {
        C1907tw.OooO0o0(str, "id");
        C1268c.OooO0o(this, new o00Oo0(str2, str, null), this.OooO0O0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<C1237b5>> OoooO0() {
        return this.OooOO0;
    }

    public final MutableLiveData<AbstractC1948v0<C1201a5>> OoooO00() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<C1274c5>> OoooO0O() {
        return this.OooO0OO;
    }
}
