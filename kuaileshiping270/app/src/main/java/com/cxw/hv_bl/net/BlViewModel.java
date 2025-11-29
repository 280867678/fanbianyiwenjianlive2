package com.cxw.hv_bl.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_bl.bean.ActorEntity;
import com.cxw.hv_bl.bean.ActorVideosEntity;
import com.cxw.hv_bl.bean.ClassifyNavEntity;
import com.cxw.hv_bl.bean.PlayVideoEntity;
import com.cxw.hv_bl.bean.VideosEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1592l3;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1627m3;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;

/* loaded from: classes3.dex */
public final class BlViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<ClassifyNavEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ActorEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<PlayVideoEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ActorVideosEntity>> OooO0o = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_bl.net.BlViewModel$getBlPlayVideo$1", m951f = "BlViewModel.kt", m950l = {26}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<PlayVideoEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<PlayVideoEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1592l3 OooO00o = C1627m3.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_bl.net.BlViewModel$getBlActor$1", m951f = "BlViewModel.kt", m950l = {38}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ActorEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ActorEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1592l3 OooO00o = C1627m3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_bl.net.BlViewModel$getBlActorVideos$1", m951f = "BlViewModel.kt", m950l = {34}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ActorVideosEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ActorVideosEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1592l3 OooO00o = C1627m3.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_bl.net.BlViewModel$getBlClassifyNav$1", m951f = "BlViewModel.kt", m950l = {42}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ClassifyNavEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ClassifyNavEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1592l3 OooO00o = C1627m3.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_bl.net.BlViewModel$getBlClassifyNavVideos$1", m951f = "BlViewModel.kt", m950l = {48}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ a60 OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(int i, a60 a60Var, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = a60Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1592l3 OooO00o = C1627m3.OooO00o();
                int i2 = this.OooO0o0;
                a60 a60Var = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(i2, a60Var, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_bl.net.BlViewModel$getBlRankVideos$1", m951f = "BlViewModel.kt", m950l = {30}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(String str, int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(this.OooO0o0, this.OooO0o, huVar);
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
                AbstractC1592l3 OooO00o = C1627m3.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(str, i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_bl.net.BlViewModel$getBlSearch$1", m951f = "BlViewModel.kt", m950l = {22}, m949m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(String str, int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0O(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VideosEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1592l3 OooO00o = C1627m3.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(str, i2, this);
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

    public final void OooO(String str, int i) {
        C1907tw.OooO0o0(str, "type");
        C1268c.OooO0o(this, new OooOO0(str, i, null), this.OooO0OO, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<ActorEntity>> OooO0O0() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<ActorVideosEntity>> OooO0OO() {
        return this.OooO0o;
    }

    public final void OooO0Oo() {
        C1268c.OooO0o(this, new OooO00o(null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooO0o() {
        C1268c.OooO0o(this, new OooO0OO(null), this.OooO0O0, true, null, 8, null);
    }

    public final void OooO0o0(int i) {
        C1268c.OooO0o(this, new OooO0O0(i, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooO0oO(int i, a60 a60Var) {
        C1907tw.OooO0o0(a60Var, "body");
        C1268c.OooO0o(this, new OooO0o(i, a60Var, null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooO0oo(int i) {
        C1268c.OooO0o(this, new OooO(i, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOO0(String str, int i) {
        C1907tw.OooO0o0(str, "keyWords");
        C1268c.OooO0o(this, new OooOO0O(str, i, null), this.OooO0OO, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<ClassifyNavEntity>> OooOO0O() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<PlayVideoEntity>> OooOO0o() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<VideosEntity>> OooOOO0() {
        return this.OooO0OO;
    }
}
