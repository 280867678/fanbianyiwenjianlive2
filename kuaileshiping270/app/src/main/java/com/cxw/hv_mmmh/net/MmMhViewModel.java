package com.cxw.hv_mmmh.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_mmmh.bean.AnimEntity;
import com.cxw.hv_mmmh.bean.AnimPageEntity;
import com.cxw.hv_mmmh.bean.ComicChapterEntity;
import com.cxw.hv_mmmh.bean.ComicEntity;
import com.cxw.hv_mmmh.bean.ComicPageEntity;
import com.cxw.hv_mmmh.bean.ComicUrlsEntity;
import com.cxw.hv_mmmh.bean.NovelEntity;
import com.cxw.hv_mmmh.bean.NovelPageEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1738p5;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1774q5;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.gms.actions.SearchIntents;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class MmMhViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<ComicEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ComicChapterEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ComicUrlsEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AnimEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<NovelEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<String>> OooO0oO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<ComicPageEntity>> OooO0oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AnimPageEntity>> OooO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<NovelPageEntity>> OooOO0 = new MutableLiveData<>();
    public MutableLiveData<String> OooOO0O = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhComicChapter$1", m951f = "MmMhViewModel.kt", m950l = {44}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ComicChapterEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ComicChapterEntity>> huVar) {
            return ((OooO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                int i2 = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0O0(i2, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhAnim$1", m951f = "MmMhViewModel.kt", m950l = {64}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AnimEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Integer OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Integer num, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = num;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AnimEntity>> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                Integer num = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(num, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhAnimClassify$1", m951f = "MmMhViewModel.kt", m950l = {60}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AnimPageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ HashMap OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str, HashMap hashMap, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = hashMap;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0O0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AnimPageEntity>> huVar) {
            return ((OooO0O0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                String str = this.OooO0o0;
                HashMap hashMap = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOOO0(str, hashMap, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhAnimM3u8$1", m951f = "MmMhViewModel.kt", m950l = {77}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<String>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<String>> huVar) {
            return ((OooO0OO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhComic$1", m951f = "MmMhViewModel.kt", m950l = {30}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ComicEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Integer OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(Integer num, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = num;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO0o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ComicEntity>> huVar) {
            return ((OooO0o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                Integer num = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0O(num, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhComicClassify$1", m951f = "MmMhViewModel.kt", m950l = {52}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ComicPageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ HashMap OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(String str, HashMap hashMap, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = hashMap;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOO0(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ComicPageEntity>> huVar) {
            return ((OooOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                String str = this.OooO0o0;
                HashMap hashMap = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO(str, hashMap, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhComicUrls$1", m951f = "MmMhViewModel.kt", m950l = {95}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ComicUrlsEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ComicUrlsEntity>> huVar) {
            return ((OooOO0O) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                int i2 = this.OooO0o0;
                int i3 = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oO(i2, i3, 1, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhNovelClassify$1", m951f = "MmMhViewModel.kt", m950l = {56}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<NovelPageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ HashMap OooO0o;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO(String str, HashMap hashMap, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
            this.OooO0o = hashMap;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOO(this.OooO0o0, this.OooO0o, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<NovelPageEntity>> huVar) {
            return ((OooOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                String str = this.OooO0o0;
                HashMap hashMap = this.OooO0o;
                this.OooO0Oo = 1;
                obj = OooO00o.OooOO0o(str, hashMap, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhNovel$1", m951f = "MmMhViewModel.kt", m950l = {73}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOO0 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<NovelEntity>>, Object> {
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
        public final Object invoke(AbstractC1476hu<? super ApiResponse<NovelEntity>> huVar) {
            return ((OooOOO0) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhReadNovel$1", m951f = "MmMhViewModel.kt", m950l = {99}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOOOO extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super String>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ String OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOOO(String str, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOOOO(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super String> huVar) {
            return ((OooOOOO) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                String str = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o0(str, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhSearchComic$1", m951f = "MmMhViewModel.kt", m950l = {81}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOo extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<ComicPageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ HashMap OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(HashMap hashMap, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = hashMap;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<ComicPageEntity>> huVar) {
            return ((OooOo) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                HashMap hashMap = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0OO(hashMap, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhSearchAnim$1", m951f = "MmMhViewModel.kt", m950l = {85}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class OooOo00 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<AnimPageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ HashMap OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(HashMap hashMap, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = hashMap;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooOo00(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<AnimPageEntity>> huVar) {
            return ((OooOo00) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                HashMap hashMap = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0oo(hashMap, this);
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

    @AbstractC1941uu(m952c = "com.cxw.hv_mmmh.net.MmMhViewModel$getMmMhSearchNovel$1", m951f = "MmMhViewModel.kt", m950l = {90}, m949m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class Oooo000 extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super ApiResponse<NovelPageEntity>>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ HashMap OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo000(HashMap hashMap, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = hashMap;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new Oooo000(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super ApiResponse<NovelPageEntity>> huVar) {
            return ((Oooo000) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1738p5 OooO00o = C1774q5.OooO00o();
                HashMap hashMap = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO0o(hashMap, this);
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

    public MmMhViewModel() {
        new MutableLiveData();
    }

    public final MutableLiveData<String> OooO() {
        return this.OooOO0O;
    }

    public final MutableLiveData<AbstractC1948v0<AnimEntity>> OooO0O0() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<String>> OooO0OO() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<AnimPageEntity>> OooO0Oo() {
        return this.OooO;
    }

    public final MutableLiveData<AbstractC1948v0<ComicEntity>> OooO0o() {
        return this.OooO0O0;
    }

    public final MutableLiveData<AbstractC1948v0<ComicChapterEntity>> OooO0o0() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<ComicPageEntity>> OooO0oO() {
        return this.OooO0oo;
    }

    public final MutableLiveData<AbstractC1948v0<ComicUrlsEntity>> OooO0oo() {
        return this.OooO0Oo;
    }

    public final void OooOO0(Integer num) {
        C1268c.OooO0o(this, new OooO00o(num, null), this.OooO0o0, false, null, 12, null);
    }

    public final void OooOO0O(String str, HashMap<String, Object> hashMap) {
        C1907tw.OooO0o0(str, SearchIntents.EXTRA_QUERY);
        C1907tw.OooO0o0(hashMap, "map");
        C1268c.OooO0o(this, new OooO0O0(str, hashMap, null), this.OooO, false, null, 12, null);
    }

    public final void OooOO0o(String str) {
        C1907tw.OooO0o0(str, "m3u8");
        C1268c.OooO0o(this, new OooO0OO(str, null), this.OooO0oO, true, null, 8, null);
    }

    public final void OooOOO(int i) {
        C1268c.OooO0o(this, new OooO(i, null), this.OooO0OO, true, null, 8, null);
    }

    public final void OooOOO0(Integer num) {
        C1268c.OooO0o(this, new OooO0o(num, null), this.OooO0O0, false, null, 12, null);
    }

    public final void OooOOOO(String str, HashMap<String, Object> hashMap) {
        C1907tw.OooO0o0(str, SearchIntents.EXTRA_QUERY);
        C1907tw.OooO0o0(hashMap, "map");
        C1268c.OooO0o(this, new OooOO0(str, hashMap, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOOOo(int i, int i2) {
        C1268c.OooO0o(this, new OooOO0O(i, i2, null), this.OooO0Oo, true, null, 8, null);
    }

    public final void OooOOo(String str, HashMap<String, Object> hashMap) {
        C1907tw.OooO0o0(str, SearchIntents.EXTRA_QUERY);
        C1907tw.OooO0o0(hashMap, "map");
        C1268c.OooO0o(this, new OooOOO(str, hashMap, null), this.OooOO0, false, null, 12, null);
    }

    public final void OooOOo0() {
        C1268c.OooO0o(this, new OooOOO0(null), this.OooO0o, false, null, 12, null);
    }

    public final void OooOOoo(String str) {
        C1907tw.OooO0o0(str, "url");
        C1268c.OooO(this, new OooOOOO(str, null), this.OooO0oO, true, null, 8, null);
    }

    public final MutableLiveData<AbstractC1948v0<NovelPageEntity>> OooOo() {
        return this.OooOO0;
    }

    public final void OooOo0(HashMap<String, Object> hashMap) {
        C1907tw.OooO0o0(hashMap, "map");
        C1268c.OooO0o(this, new OooOo(hashMap, null), this.OooO0oo, false, null, 12, null);
    }

    public final void OooOo00(HashMap<String, Object> hashMap) {
        C1907tw.OooO0o0(hashMap, "map");
        C1268c.OooO0o(this, new OooOo00(hashMap, null), this.OooO, false, null, 12, null);
    }

    public final void OooOo0O(HashMap<String, Object> hashMap) {
        C1907tw.OooO0o0(hashMap, "map");
        C1268c.OooO0o(this, new Oooo000(hashMap, null), this.OooOO0, false, null, 12, null);
    }

    public final MutableLiveData<AbstractC1948v0<NovelEntity>> OooOo0o() {
        return this.OooO0o;
    }

    public final void OooOoO0(String str) {
        C1907tw.OooO0o0(str, "key");
        this.OooOO0O.setValue(str);
    }
}
