package com.cxw.hv_fulao2.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_fulao2.bean.ActorEntity;
import com.cxw.hv_fulao2.bean.ActorVideosEntity;
import com.cxw.hv_fulao2.bean.Item1;
import com.cxw.hv_fulao2.bean.Item2;
import com.cxw.hv_fulao2.bean.Item3;
import com.cxw.hv_fulao2.bean.Item4;
import com.cxw.hv_fulao2.bean.Item5;
import com.cxw.hv_fulao2.bean.Item6;
import com.cxw.hv_fulao2.bean.Item7;
import com.cxw.hv_fulao2.bean.Item8;
import com.cxw.hv_fulao2.bean.NavEntity;
import com.cxw.hv_fulao2.bean.VideoCategoryEntity;
import com.cxw.hv_fulao2.bean.VideoEntity;
import com.cxw.hv_fulao2.bean.VideosEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1951v3;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1988w3;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes4.dex */
public final class Fl2ViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<NavEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideoEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<String>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ActorEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ActorVideosEntity>> OooO0oO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideoCategoryEntity>> OooO0oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item1>> OooO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item2>> OooOO0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item3>> OooOO0O = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item4>> OooOO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item5>> OooOOO0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item6>> OooOOO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item7>> OooOOOO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Item8>> OooOOOo = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2Nav$1", m951f = "Fl2ViewModel.kt", m950l = {48}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<NavEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<NavEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2ActorVideos$1", m951f = "Fl2ViewModel.kt", m950l = {40}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ActorVideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int i, String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ActorVideosEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                int i2 = this.OooO0o0;
                String str = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOOo(i2, str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2Actors$1", m951f = "Fl2ViewModel.kt", m950l = {36}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ActorEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ActorEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2CategoryLong$1", m951f = "Fl2ViewModel.kt", m950l = {52}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideoCategoryEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0OO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideoCategoryEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2M3u8$1", m951f = "Fl2ViewModel.kt", m950l = {65}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super String>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super String> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2Popular$1", m951f = "Fl2ViewModel.kt", m950l = {101}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem1$1", m951f = "Fl2ViewModel.kt", m950l = {69}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item1>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item1>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem3$1", m951f = "Fl2ViewModel.kt", m950l = {77}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item3>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item3>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem2$1", m951f = "Fl2ViewModel.kt", m950l = {73}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item2>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item2>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem4$1", m951f = "Fl2ViewModel.kt", m950l = {81}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item4>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOOO(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOOO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item4>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem6$1", m951f = "Fl2ViewModel.kt", m950l = {89}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item6>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item6>> huVar) {
            return ((OooOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem5$1", m951f = "Fl2ViewModel.kt", m950l = {85}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item5>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo00(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item5>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(str, str2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem8$1", m951f = "Fl2ViewModel.kt", m950l = {97}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item8>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo0(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item8>> huVar) {
            return ((Oooo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2RecItem7$1", m951f = "Fl2ViewModel.kt", m950l = {93}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class Oooo000 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<Item7>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo000(String str, String str2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo000(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<Item7>> huVar) {
            return ((Oooo000) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2SearchVideos$1", m951f = "Fl2ViewModel.kt", m950l = {44}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o000oOoO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ String OooO0o0;
        public final /* synthetic */ String OooO0oO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o000oOoO(String str, String str2, String str3, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = str2;
            this.OooO0oO = str3;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o000oOoO(this.OooO0o0, this.OooO0o, this.OooO0oO, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((o000oOoO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                String str3 = this.OooO0oO;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(str, str2, str3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2Videos$1", m951f = "Fl2ViewModel.kt", m950l = {56}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o00O0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o00O0O(int i, String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new o00O0O(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((o00O0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                int i2 = this.OooO0o0;
                String str = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0o(i2, str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_fulao2.net.Fl2ViewModel$getFl2Video$1", m951f = "Fl2ViewModel.kt", m950l = {60}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class o0OoOo0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideoEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideoEntity>> huVar) {
            return ((o0OoOo0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1951v3 OooO00o = C1988w3.OooO00o();
                String str = this.OooO0o0;
                String str2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO0(str, str2, this);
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

    public final void OooO(String str) {
        C1907tw.OooO0o0(str, "payload");
        C1268c.OooO0o(this, new OooOO0(str, null), this.OooO0OO, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<ActorEntity>> OooO0O0() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<ActorVideosEntity>> OooO0OO() {
        return this.OooO0oO;
    }

    public final void OooO0Oo(int i, String str) {
        C1907tw.OooO0o0(str, "payload");
        C1268c.OooO0o(this, new OooO00o(i, str, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooO0o(String str) {
        C1907tw.OooO0o0(str, "payload");
        C1268c.OooO0o(this, new OooO0OO(str, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooO0o0(String str) {
        C1907tw.OooO0o0(str, "payload");
        C1268c.OooO0o(this, new OooO0O0(str, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooO0oO(String str) {
        C1907tw.OooO0o0(str, "url");
        C1268c.OooO(this, new OooO0o(str, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooO0oo(String str) {
        C1907tw.OooO0o0(str, "payload");
        C1268c.OooO0o(this, new OooO(str, null), this.OooO0O0, true, null, 8, null);
    }

    public final void OooOO0(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new OooOO0O(str, str2, null), this.OooO, false, null, 12, null);
    }

    public final void OooOO0O(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new OooOOO0(str, str2, null), this.OooOO0, false, null, 12, null);
    }

    public final void OooOO0o(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new OooOOO(str, str2, null), this.OooOO0O, false, null, 12, null);
    }

    public final void OooOOO(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new OooOo00(str, str2, null), this.OooOOO0, false, null, 12, null);
    }

    public final void OooOOO0(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new OooOOOO(str, str2, null), this.OooOO0o, false, null, 12, null);
    }

    public final void OooOOOO(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new OooOo(str, str2, null), this.OooOOO, false, null, 12, null);
    }

    public final void OooOOOo(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new Oooo000(str, str2, null), this.OooOOOO, false, null, 12, null);
    }

    public final void OooOOo(String str, String str2, String str3) {
        C1907tw.OooO0o0(str, "code");
        C1907tw.OooO0o0(str2, "key");
        C1907tw.OooO0o0(str3, "payload");
        C1268c.OooO0o(this, new o000oOoO(str, str2, str3, null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooOOo0(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new Oooo0(str, str2, null), this.OooOOOo, false, null, 12, null);
    }

    public final void OooOOoo(String str, String str2) {
        C1907tw.OooO0o0(str, "videoId");
        C1907tw.OooO0o0(str2, "payload");
        C1268c.OooO0o(this, new o0OoOo0(str, str2, null), this.OooO0Oo, true, null, 8, null);
    }

    public final MutableLiveData<AbstractC1948v0<Item4>> OooOo() {
        return this.OooOO0o;
    }

    public final MutableLiveData<AbstractC1948v0<Item1>> OooOo0() {
        return this.OooO;
    }

    public final void OooOo00(int i, String str) {
        C1907tw.OooO0o0(str, "payload");
        C1268c.OooO0o(this, new o00O0O(i, str, null), this.OooO0OO, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<Item2>> OooOo0O() {
        return this.OooOO0;
    }

    public final MutableLiveData<AbstractC1948v0<Item3>> OooOo0o() {
        return this.OooOO0O;
    }

    public final MutableLiveData<AbstractC1948v0<Item6>> OooOoO() {
        return this.OooOOO;
    }

    public final MutableLiveData<AbstractC1948v0<Item5>> OooOoO0() {
        return this.OooOOO0;
    }

    public final MutableLiveData<AbstractC1948v0<Item7>> OooOoOO() {
        return this.OooOOOO;
    }

    public final MutableLiveData<AbstractC1948v0<NavEntity>> OooOoo() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<Item8>> OooOoo0() {
        return this.OooOOOo;
    }

    public final MutableLiveData<AbstractC1948v0<String>> OooOooO() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<VideoEntity>> OooOooo() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<VideoCategoryEntity>> Oooo000() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<VideosEntity>> Oooo00O() {
        return this.OooO0OO;
    }
}
