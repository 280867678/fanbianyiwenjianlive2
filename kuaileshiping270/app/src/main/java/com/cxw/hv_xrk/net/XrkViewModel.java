package com.cxw.hv_xrk.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_xrk.bean.ActorEntity;
import com.cxw.hv_xrk.bean.ActorVideosEntity;
import com.cxw.hv_xrk.bean.ClassifyNavEntity;
import com.cxw.hv_xrk.bean.PlayVideoEntity;
import com.cxw.hv_xrk.bean.VideosEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1238b6;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1275c6;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes5.dex */
public final class XrkViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<ClassifyNavEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ActorEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<PlayVideoEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ActorVideosEntity>> OooO0o = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_xrk.net.XrkViewModel$getXrkPlayVideo$1", m951f = "XrkViewModel.kt", m950l = {25}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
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
                AbstractC1238b6 OooO00o = C1275c6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xrk.net.XrkViewModel$getXrkActor$1", m951f = "XrkViewModel.kt", m950l = {37}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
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
                AbstractC1238b6 OooO00o = C1275c6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xrk.net.XrkViewModel$getXrkActorVideos$1", m951f = "XrkViewModel.kt", m950l = {33}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ActorVideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(this.OooO0o0, this.OooO0o, huVar);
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
                AbstractC1238b6 OooO00o = C1275c6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xrk.net.XrkViewModel$getXrkClassifyNav$1", m951f = "XrkViewModel.kt", m950l = {41}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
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
                AbstractC1238b6 OooO00o = C1275c6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xrk.net.XrkViewModel$getXrkClassifyNavVideos$1", m951f = "XrkViewModel.kt", m950l = {47}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VideosEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ int OooO0o0;
        public final /* synthetic */ String OooO0oO;
        public final /* synthetic */ int OooO0oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(int i, String str, String str2, int i2, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = str;
            this.OooO0oO = str2;
            this.OooO0oo = i2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo, huVar);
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
                AbstractC1238b6 OooO00o = C1275c6.OooO00o();
                int i2 = this.OooO0o0;
                String str = this.OooO0o;
                String str2 = this.OooO0oO;
                int i3 = this.OooO0oo;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(i2, str, str2, i3, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xrk.net.XrkViewModel$getXrkRankVideos$1", m951f = "XrkViewModel.kt", m950l = {29}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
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
                AbstractC1238b6 OooO00o = C1275c6.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(str, i2, this);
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
        C1268c.OooO0o(this, new OooO0OO(null), this.OooO0O0, true, null, 8, null);
    }

    public final MutableLiveData<AbstractC1948v0<ActorEntity>> OooO0O0() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<ActorVideosEntity>> OooO0OO() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<ClassifyNavEntity>> OooO0Oo() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<VideosEntity>> OooO0o() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<PlayVideoEntity>> OooO0o0() {
        return this.OooO0o0;
    }

    public final void OooO0oO() {
        C1268c.OooO0o(this, new OooO00o(null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooO0oo(int i, int i2) {
        C1268c.OooO0o(this, new OooO0O0(i, i2, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOO0(int i, String str, String str2, int i2) {
        C1268c.OooO0o(this, new OooO0o(i, str, str2, i2, null), this.OooO0OO, false, null, 12, null);
    }

    public final void OooOO0O(int i) {
        C1268c.OooO0o(this, new OooO(i, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOO0o(String str, int i) {
        C1907tw.OooO0o0(str, "type");
        C1268c.OooO0o(this, new OooOO0(str, i, null), this.OooO0OO, false, null, 12, null);
    }
}
