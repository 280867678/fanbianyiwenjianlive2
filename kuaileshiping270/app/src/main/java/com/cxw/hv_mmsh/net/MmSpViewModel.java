package com.cxw.hv_mmsh.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_mmsh.bean.AvNavEntity;
import com.cxw.hv_mmsh.bean.AvRecEntity;
import com.cxw.hv_mmsh.bean.TopicEntity;
import com.cxw.hv_mmsh.bean.UserEntity;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.bean.VideosEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1809r5;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1845s5;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;

/* loaded from: classes5.dex */
public final class MmSpViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<UserEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AvNavEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AvRecEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<Video>> OooO0oO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<TopicEntity>> OooO0oo = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpAvRecSectionVideo$1", m951f = "MmSpViewModel.kt", m950l = {44}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(i2, 30, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpAuthorVideos$1", m951f = "MmSpViewModel.kt", m950l = {40}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(i2, 30, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpAvNav$1", m951f = "MmSpViewModel.kt", m950l = {48}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AvNavEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AvNavEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0O(this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpAvNavVideo$1", m951f = "MmSpViewModel.kt", m950l = {56}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0OO(this.OooO0o0, this.OooO0o, huVar);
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
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(i2, 10, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpAvRec$1", m951f = "MmSpViewModel.kt", m950l = {52}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AvRecEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AvRecEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpHomeVideo$1", m951f = "MmSpViewModel.kt", m950l = {28}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpPlayVideo$1", m951f = "MmSpViewModel.kt", m950l = {31}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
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
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpTopic$1", m951f = "MmSpViewModel.kt", m950l = {35}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<TopicEntity>>, Object> {
        public int OooO0Oo;

        public OooOOO(AbstractC1476hu huVar) {
            super(1, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<TopicEntity>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpSearch$1", m951f = "MmSpViewModel.kt", m950l = {61}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0o0;
        public final /* synthetic */ int OooO0oO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(String str, int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = i;
            this.OooO0oO = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO0(this.OooO0o0, this.OooO0o, this.OooO0oO, huVar);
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
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                int i3 = this.OooO0oO;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(str, 30, i2, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpUser$1", m951f = "MmSpViewModel.kt", m950l = {19}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<UserEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<UserEntity>> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                a60 a60Var = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO(a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmsh.net.MmSpViewModel$getMmSpVideoByLabel$1", m951f = "MmSpViewModel.kt", m950l = {23}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(String str, a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = a60Var;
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
                AbstractC1809r5 OooO00o = C1845s5.OooO00o();
                String str = this.OooO0o0;
                a60 a60Var = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0(str, a60Var, this);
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
        C1268c.OooO0o(this, new OooOO0(null), this.OooO0OO, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<AvNavEntity>> OooO0O0() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0OO() {
        return this.OooO0OO;
    }

    public final void OooO0Oo(int i, int i2) {
        C1268c.OooO0o(this, new OooO00o(i, i2, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooO0o(int i, int i2) {
        C1268c.OooO0o(this, new OooO0OO(i, i2, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooO0o0() {
        C1268c.OooO0o(this, new OooO0O0(null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooO0oO() {
        C1268c.OooO0o(this, new OooO0o(null), this.OooO0o, false, null, 12, null);
    }

    public final void OooO0oo(int i, int i2) {
        C1268c.OooO0o(this, new OooO(i, i2, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOO0(int i) {
        C1268c.OooO0o(this, new OooOO0O(i, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOO0O(String str, int i, int i2) {
        C1907tw.OooO0o0(str, "title");
        C1268c.OooO0o(this, new OooOOO0(str, i, i2, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOO0o() {
        C1268c.OooO0o(this, new OooOOO(null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOOO(String str, a60 a60Var) {
        C1907tw.OooO0o0(str, "url");
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooOo00(str, a60Var, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOOO0(a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o0(this, new OooOOOO(a60Var, null), this.OooO0O0, true, "加载配置文件中...");
    }

    public final MutableLiveData<AbstractC1948v0<AvRecEntity>> OooOOOO() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<TopicEntity>> OooOOOo() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<Video>> OooOOo() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<UserEntity>> OooOOo0() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<VideosEntity>> OooOOoo() {
        return this.OooO0o0;
    }
}
