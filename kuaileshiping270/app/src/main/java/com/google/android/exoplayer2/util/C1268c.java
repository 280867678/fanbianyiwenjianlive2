package com.google.android.exoplayer2.util;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.C1831rs;
import com.tencent.smtt.sdk.TbsListener;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.google.android.exoplayer2.util.c */
/* loaded from: classes3.dex */
public final class C1268c {

    @AbstractC1941uu(m952c = "com.cxw.comment.ext.BaseViewModelExtKt$request$1", m951f = "BaseViewModelExt.kt", m950l = {98}, m949m = "invokeSuspend")
    /* renamed from: com.google.android.exoplayer2.util.c$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC1227aw<AbstractC2056xz, AbstractC1476hu<? super C2122zs>, Object> {
        public final /* synthetic */ String OooO;
        public /* synthetic */ Object OooO0Oo;
        public final /* synthetic */ BaseViewModel OooO0o;
        public int OooO0o0;
        public final /* synthetic */ boolean OooO0oO;
        public final /* synthetic */ MutableLiveData OooO0oo;
        public final /* synthetic */ AbstractC2015wv OooOO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(BaseViewModel baseViewModel, boolean z, MutableLiveData mutableLiveData, String str, AbstractC2015wv wvVar, AbstractC1476hu huVar) {
            super(2, huVar);
            this.OooO0o = baseViewModel;
            this.OooO0oO = z;
            this.OooO0oo = mutableLiveData;
            this.OooO = str;
            this.OooOO0 = wvVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            OooO00o oooO00o = new OooO00o(this.OooO0o, this.OooO0oO, this.OooO0oo, this.OooO, this.OooOO0, huVar);
            oooO00o.OooO0Oo = obj;
            return oooO00o;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public final Object invoke(AbstractC2056xz xzVar, AbstractC1476hu<? super C2122zs> huVar) {
            return ((OooO00o) create(xzVar, huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0o0;
            try {
                if (i == 0) {
                    C1868ss.OooO0O0(obj);
                    AbstractC2056xz xzVar = (AbstractC2056xz) this.OooO0Oo;
                    C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                    if (this.OooO0oO) {
                        this.OooO0oo.setValue(AbstractC1948v0.OooO00o.OooO0O0(this.OooO));
                    }
                    AbstractC2015wv wvVar = this.OooOO0;
                    this.OooO0o0 = 1;
                    C1872sw.OooO0OO(6);
                    obj = wvVar.invoke(this);
                    C1872sw.OooO0OO(7);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                } else if (i == 1) {
                    C1868ss.OooO0O0(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = (ApiResponse) obj;
                C1831rs.OooO00o(obj2);
            } catch (Throwable th) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                obj2 = C1868ss.OooO00o(th);
                C1831rs.OooO00o(obj2);
            }
            if (C1831rs.OooO0Oo(obj2)) {
                this.OooO0o.OooO00o().OooO00o().postValue(C1797qu.OooO00o(false));
                C1985w0.OooO0OO(this.OooO0oo, (ApiResponse) obj2);
            }
            Throwable OooO0O0 = C1831rs.OooO0O0(obj2);
            if (OooO0O0 != null) {
                String message = OooO0O0.getMessage();
                if (message != null) {
                    C1588l.OooO0O0(message, "HttpErr");
                }
                C1985w0.OooO0O0(this.OooO0oo, OooO0O0);
            }
            return C2122zs.OooO00o;
        }
    }

    @AbstractC1941uu(m952c = "com.cxw.comment.ext.BaseViewModelExtKt$requestNoCheck$1", m951f = "BaseViewModelExt.kt", m950l = {TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1}, m949m = "invokeSuspend")
    /* renamed from: com.google.android.exoplayer2.util.c$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC1227aw<AbstractC2056xz, AbstractC1476hu<? super C2122zs>, Object> {
        public final /* synthetic */ AbstractC2015wv OooO;
        public /* synthetic */ Object OooO0Oo;
        public final /* synthetic */ boolean OooO0o;
        public int OooO0o0;
        public final /* synthetic */ MutableLiveData OooO0oO;
        public final /* synthetic */ String OooO0oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(boolean z, MutableLiveData mutableLiveData, String str, AbstractC2015wv wvVar, AbstractC1476hu huVar) {
            super(2, huVar);
            this.OooO0o = z;
            this.OooO0oO = mutableLiveData;
            this.OooO0oo = str;
            this.OooO = wvVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            OooO0O0 oooO0O0 = new OooO0O0(this.OooO0o, this.OooO0oO, this.OooO0oo, this.OooO, huVar);
            oooO0O0.OooO0Oo = obj;
            return oooO0O0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public final Object invoke(AbstractC2056xz xzVar, AbstractC1476hu<? super C2122zs> huVar) {
            return ((OooO0O0) create(xzVar, huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0o0;
            try {
                if (i == 0) {
                    C1868ss.OooO0O0(obj);
                    AbstractC2056xz xzVar = (AbstractC2056xz) this.OooO0Oo;
                    C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                    if (this.OooO0o) {
                        this.OooO0oO.setValue(AbstractC1948v0.OooO00o.OooO0O0(this.OooO0oo));
                    }
                    AbstractC2015wv wvVar = this.OooO;
                    this.OooO0o0 = 1;
                    C1872sw.OooO0OO(6);
                    obj = wvVar.invoke(this);
                    C1872sw.OooO0OO(7);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                } else if (i == 1) {
                    C1868ss.OooO0O0(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1831rs.OooO00o(obj);
            } catch (Throwable th) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                obj = C1868ss.OooO00o(th);
                C1831rs.OooO00o(obj);
            }
            if (C1831rs.OooO0Oo(obj)) {
                C1985w0.OooO0Oo(this.OooO0oO, obj);
            }
            Throwable OooO0O0 = C1831rs.OooO0O0(obj);
            if (OooO0O0 != null) {
                String message = OooO0O0.getMessage();
                if (message != null) {
                    C1588l.OooO0O0(message, "HttpErr");
                }
                C1985w0.OooO0O0(this.OooO0oO, OooO0O0);
            }
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.c$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(C2057y yVar) {
            C1907tw.OooO0o0(yVar, "it");
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
            OooO0O0(yVar);
            return C2122zs.OooO00o;
        }
    }

    @AbstractC1941uu(m952c = "com.cxw.comment.ext.BaseViewModelExtKt$requestNoCheck$3", m951f = "BaseViewModelExt.kt", m950l = {TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM}, m949m = "invokeSuspend")
    /* renamed from: com.google.android.exoplayer2.util.c$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC1227aw<AbstractC2056xz, AbstractC1476hu<? super C2122zs>, Object> {
        public final /* synthetic */ AbstractC2015wv OooO;
        public /* synthetic */ Object OooO0Oo;
        public final /* synthetic */ BaseViewModel OooO0o;
        public int OooO0o0;
        public final /* synthetic */ AbstractC2015wv OooO0oO;
        public final /* synthetic */ AbstractC2015wv OooO0oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(BaseViewModel baseViewModel, AbstractC2015wv wvVar, AbstractC2015wv wvVar2, AbstractC2015wv wvVar3, AbstractC1476hu huVar) {
            super(2, huVar);
            this.OooO0o = baseViewModel;
            this.OooO0oO = wvVar;
            this.OooO0oo = wvVar2;
            this.OooO = wvVar3;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            OooO0o oooO0o = new OooO0o(this.OooO0o, this.OooO0oO, this.OooO0oo, this.OooO, huVar);
            oooO0o.OooO0Oo = obj;
            return oooO0o;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public final Object invoke(AbstractC2056xz xzVar, AbstractC1476hu<? super C2122zs> huVar) {
            return ((OooO0o) create(xzVar, huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0o0;
            try {
                if (i == 0) {
                    C1868ss.OooO0O0(obj);
                    AbstractC2056xz xzVar = (AbstractC2056xz) this.OooO0Oo;
                    C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                    AbstractC2015wv wvVar = this.OooO0oO;
                    this.OooO0o0 = 1;
                    C1872sw.OooO0OO(6);
                    obj = wvVar.invoke(this);
                    C1872sw.OooO0OO(7);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                } else if (i == 1) {
                    C1868ss.OooO0O0(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1831rs.OooO00o(obj);
            } catch (Throwable th) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                obj = C1868ss.OooO00o(th);
                C1831rs.OooO00o(obj);
            }
            if (C1831rs.OooO0Oo(obj)) {
                this.OooO0o.OooO00o().OooO00o().postValue(C1797qu.OooO00o(false));
                this.OooO0oo.invoke(obj);
            }
            Throwable OooO0O0 = C1831rs.OooO0O0(obj);
            if (OooO0O0 != null) {
                this.OooO0o.OooO00o().OooO00o().postValue(C1797qu.OooO00o(false));
                String message = OooO0O0.getMessage();
                if (message != null) {
                    C1588l.OooO0O0(message, "HttpErr");
                }
                this.OooO.invoke(C1197a0.OooO00o.OooO00o(OooO0O0));
            }
            return C2122zs.OooO00o;
        }
    }

    public static /* synthetic */ c10 OooO(BaseViewModel baseViewModel, AbstractC2015wv wvVar, MutableLiveData mutableLiveData, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = "请求网络中...";
        }
        return OooO0oO(baseViewModel, wvVar, mutableLiveData, z, str);
    }

    public static final <T> void OooO00o(BaseActivity<?, ?> baseActivity, AbstractC1948v0<? extends T> v0Var, AbstractC2015wv<? super T, C2122zs> wvVar, AbstractC2015wv<? super C2057y, C2122zs> wvVar2, AbstractC1618lv<C2122zs> lvVar) {
        C1907tw.OooO0o0(baseActivity, "$this$parseState");
        C1907tw.OooO0o0(v0Var, "resultState");
        C1907tw.OooO0o0(wvVar, "onSuccess");
        if (v0Var instanceof AbstractC1948v0.OooO0OO) {
            baseActivity.OooOO0(((AbstractC1948v0.OooO0OO) v0Var).OooO00o());
        } else if (v0Var instanceof AbstractC1948v0.OooO0o) {
            baseActivity.OooO0OO();
            wvVar.invoke((Object) ((AbstractC1948v0.OooO0o) v0Var).OooO00o());
        } else if (v0Var instanceof AbstractC1948v0.OooO0O0) {
            baseActivity.OooO0OO();
            if (wvVar2 != null) {
                wvVar2.invoke(((AbstractC1948v0.OooO0O0) v0Var).OooO00o());
            }
        }
    }

    public static final <T> void OooO0O0(BaseFragment<?, ?> baseFragment, AbstractC1948v0<? extends T> v0Var, AbstractC2015wv<? super T, C2122zs> wvVar, AbstractC2015wv<? super C2057y, C2122zs> wvVar2, AbstractC1618lv<C2122zs> lvVar) {
        C1907tw.OooO0o0(baseFragment, "$this$parseState");
        C1907tw.OooO0o0(v0Var, "resultState");
        C1907tw.OooO0o0(wvVar, "onSuccess");
        if (v0Var instanceof AbstractC1948v0.OooO0OO) {
            baseFragment.OooOOOo(((AbstractC1948v0.OooO0OO) v0Var).OooO00o());
            if (lvVar != null) {
                lvVar.invoke();
            }
        } else if (v0Var instanceof AbstractC1948v0.OooO0o) {
            baseFragment.OooO0o();
            wvVar.invoke((Object) ((AbstractC1948v0.OooO0o) v0Var).OooO00o());
        } else if (v0Var instanceof AbstractC1948v0.OooO0O0) {
            baseFragment.OooO0o();
            if (wvVar2 != null) {
                wvVar2.invoke(((AbstractC1948v0.OooO0O0) v0Var).OooO00o());
            }
        }
    }

    public static /* synthetic */ void OooO0OO(BaseActivity baseActivity, AbstractC1948v0 v0Var, AbstractC2015wv wvVar, AbstractC2015wv wvVar2, AbstractC1618lv lvVar, int i, Object obj) {
        if ((i & 4) != 0) {
            wvVar2 = null;
        }
        if ((i & 8) != 0) {
            lvVar = null;
        }
        OooO00o(baseActivity, v0Var, wvVar, wvVar2, lvVar);
    }

    public static /* synthetic */ void OooO0Oo(BaseFragment baseFragment, AbstractC1948v0 v0Var, AbstractC2015wv wvVar, AbstractC2015wv wvVar2, AbstractC1618lv lvVar, int i, Object obj) {
        if ((i & 4) != 0) {
            wvVar2 = null;
        }
        if ((i & 8) != 0) {
            lvVar = null;
        }
        OooO0O0(baseFragment, v0Var, wvVar, wvVar2, lvVar);
    }

    public static /* synthetic */ c10 OooO0o(BaseViewModel baseViewModel, AbstractC2015wv wvVar, MutableLiveData mutableLiveData, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = "请求网络中...";
        }
        return OooO0o0(baseViewModel, wvVar, mutableLiveData, z, str);
    }

    public static final <T> c10 OooO0o0(BaseViewModel baseViewModel, AbstractC2015wv<? super AbstractC1476hu<? super ApiResponse<T>>, ? extends Object> wvVar, MutableLiveData<AbstractC1948v0<T>> mutableLiveData, boolean z, String str) {
        c10 OooO0O02;
        C1907tw.OooO0o0(baseViewModel, "$this$request");
        C1907tw.OooO0o0(wvVar, "block");
        C1907tw.OooO0o0(mutableLiveData, "resultState");
        C1907tw.OooO0o0(str, "loadingMessage");
        OooO0O02 = C2055xy.OooO0O0(ViewModelKt.getViewModelScope(baseViewModel), null, null, new OooO00o(baseViewModel, z, mutableLiveData, str, wvVar, null), 3, null);
        return OooO0O02;
    }

    public static final <T> c10 OooO0oO(BaseViewModel baseViewModel, AbstractC2015wv<? super AbstractC1476hu<? super T>, ? extends Object> wvVar, MutableLiveData<AbstractC1948v0<T>> mutableLiveData, boolean z, String str) {
        c10 OooO0O02;
        C1907tw.OooO0o0(baseViewModel, "$this$requestNoCheck");
        C1907tw.OooO0o0(wvVar, "block");
        C1907tw.OooO0o0(mutableLiveData, "resultState");
        C1907tw.OooO0o0(str, "loadingMessage");
        OooO0O02 = C2055xy.OooO0O0(ViewModelKt.getViewModelScope(baseViewModel), null, null, new OooO0O0(z, mutableLiveData, str, wvVar, null), 3, null);
        return OooO0O02;
    }

    public static final <T> c10 OooO0oo(BaseViewModel baseViewModel, AbstractC2015wv<? super AbstractC1476hu<? super T>, ? extends Object> wvVar, AbstractC2015wv<? super T, C2122zs> wvVar2, AbstractC2015wv<? super C2057y, C2122zs> wvVar3, boolean z, String str) {
        c10 OooO0O02;
        C1907tw.OooO0o0(baseViewModel, "$this$requestNoCheck");
        C1907tw.OooO0o0(wvVar, "block");
        C1907tw.OooO0o0(wvVar2, "success");
        C1907tw.OooO0o0(wvVar3, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
        C1907tw.OooO0o0(str, "loadingMessage");
        if (z) {
            baseViewModel.OooO00o().OooO0O0().postValue(str);
        }
        OooO0O02 = C2055xy.OooO0O0(ViewModelKt.getViewModelScope(baseViewModel), null, null, new OooO0o(baseViewModel, wvVar, wvVar2, wvVar3, null), 3, null);
        return OooO0O02;
    }

    public static /* synthetic */ c10 OooOO0(BaseViewModel baseViewModel, AbstractC2015wv wvVar, AbstractC2015wv wvVar2, AbstractC2015wv wvVar3, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            wvVar3 = OooO0OO.OooO0Oo;
        }
        AbstractC2015wv wvVar4 = wvVar3;
        boolean z2 = (i & 8) != 0 ? false : z;
        if ((i & 16) != 0) {
            str = "请求网络中...";
        }
        return OooO0oo(baseViewModel, wvVar, wvVar2, wvVar4, z2, str);
    }
}
