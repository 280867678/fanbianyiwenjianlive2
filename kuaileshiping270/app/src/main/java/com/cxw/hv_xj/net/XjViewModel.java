package com.cxw.hv_xj.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_xj.bean.ChannelEntity;
import com.cxw.hv_xj.bean.ChannelSectionMoreEntity;
import com.cxw.hv_xj.bean.ClassifyEntity;
import com.cxw.hv_xj.bean.HomeEntity;
import com.cxw.hv_xj.bean.HotSpotEntity;
import com.cxw.hv_xj.bean.VodInfoEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.AbstractC2100z5;
import com.google.android.exoplayer2.util.C1202a6;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes5.dex */
public final class XjViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<HomeEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VodInfoEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ChannelEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ChannelSectionMoreEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<HotSpotEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ClassifyEntity>> OooO0oO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjHotSpot$1", m951f = "XjViewModel.kt", m950l = {26}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HotSpotEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(String str, int i, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HotSpotEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
                String str = this.OooO0o0;
                int i2 = this.OooO0o;
                long currentTimeMillis = System.currentTimeMillis();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(str, i2, currentTimeMillis, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjChannel$1", m951f = "XjViewModel.kt", m950l = {46}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ChannelEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ChannelEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjChannelSectionMore$1", m951f = "XjViewModel.kt", m950l = {38}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ChannelSectionMoreEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ChannelSectionMoreEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjClassify$1", m951f = "XjViewModel.kt", m950l = {22}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ClassifyEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ClassifyEntity>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
                String str = this.OooO0o0;
                long currentTimeMillis = System.currentTimeMillis();
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0Oo(str, currentTimeMillis, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjHome$1", m951f = "XjViewModel.kt", m950l = {42}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HomeEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HomeEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjSearch$1", m951f = "XjViewModel.kt", m950l = {34}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HotSpotEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(int i, String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = i;
            this.OooO0o = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HotSpotEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
                int i2 = this.OooO0o0;
                String str = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(i2, str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjSmallVideo$1", m951f = "XjViewModel.kt", m950l = {30}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<HotSpotEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<HotSpotEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_xj.net.XjViewModel$getXjVodInfo$1", m951f = "XjViewModel.kt", m950l = {50}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<VodInfoEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<VodInfoEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC2100z5 OooO00o = C1202a6.OooO00o();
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

    public final void OooO(String str) {
        C1907tw.OooO0o0(str, "id");
        C1268c.OooO0o(this, new OooO0O0(str, null), this.OooO0o0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<ChannelEntity>> OooO0O0() {
        return this.OooO0Oo;
    }

    public final MutableLiveData<AbstractC1948v0<ChannelSectionMoreEntity>> OooO0OO() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<ClassifyEntity>> OooO0Oo() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<HotSpotEntity>> OooO0o() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<HomeEntity>> OooO0o0() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<VodInfoEntity>> OooO0oO() {
        return this.OooO0OO;
    }

    public final void OooO0oo(int i) {
        C1268c.OooO0o(this, new OooO00o(i, null), this.OooO0Oo, false, null, 12, null);
    }

    public final void OooOO0(String str) {
        C1907tw.OooO0o0(str, "path");
        C1268c.OooO0o(this, new OooO0OO(str, null), this.OooO0oO, false, null, 12, null);
    }

    public final void OooOO0O() {
        C1268c.OooO0o(this, new OooO0o(null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooOO0o(String str, int i) {
        C1907tw.OooO0o0(str, "type");
        C1268c.OooO0o(this, new OooO(str, i, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOOO(String str) {
        C1907tw.OooO0o0(str, "path");
        C1268c.OooO0o(this, new OooOO0O(str, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOOO0(int i, String str) {
        C1907tw.OooO0o0(str, "pw");
        C1268c.OooO0o(this, new OooOO0(i, str, null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOOOO(String str, String str2) {
        C1907tw.OooO0o0(str, "path");
        C1907tw.OooO0o0(str2, "vodId");
        C1268c.OooO0o(this, new OooOOO0(str, str2, null), this.OooO0OO, true, null, 8, null);
    }
}
