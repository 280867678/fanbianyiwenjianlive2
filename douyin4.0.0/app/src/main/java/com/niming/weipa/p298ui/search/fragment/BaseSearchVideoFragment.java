package com.niming.weipa.p298ui.search.fragment;

import android.view.View;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.p298ui.search.view.FinallySearchEmptyViewV2;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseSearchVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0006\u0010\u001f\u001a\u00020\u001eJ\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0007J\b\u0010#\u001a\u00020\u001eH&J\b\u0010$\u001a\u00020\u001eH&J\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u000fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006)"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "isShowHeader", "", "()Z", "setShowHeader", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "onSearchResultListenner", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "getOnSearchResultListenner", "()Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "setOnSearchResultListenner", "(Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;)V", "searchBuyKeyCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getSearchBuyKeyCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setSearchBuyKeyCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "searchByRecomandCallback", "getSearchByRecomandCallback", "setSearchByRecomandCallback", "getVideoInfo", "", "hiddenNodataHeader", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "searchBuyKey", "searchBuyRecommend", "searchKey", "setOnSearchResultListener", "searchResultListener", "OnSearchResultListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class BaseSearchVideoFragment extends BaseLongVideoFragment {
    @Nullable

    /* renamed from: m */
    private AbstractC6301a f31945m;

    /* renamed from: q */
    private HashMap f31949q;
    @NotNull

    /* renamed from: j */
    private String f31944j = "";

    /* renamed from: n */
    private boolean f31946n = true;
    @NotNull

    /* renamed from: o */
    private AbsHttpCallback f31947o = new C6302b();
    @NotNull

    /* renamed from: p */
    private AbsHttpCallback f31948p = new C6303c();

    /* compiled from: BaseSearchVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6301a {
        /* renamed from: a */
        void mo7338a(boolean z);
    }

    /* renamed from: B */
    public abstract void mo7231B();

    /* renamed from: C */
    public abstract void mo7230C();

    /* renamed from: F */
    public void mo7229F() {
        HashMap hashMap = this.f31949q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public View mo7228a(int i) {
        if (this.f31949q == null) {
            this.f31949q = new HashMap();
        }
        View view = (View) this.f31949q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31949q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo7229F();
    }

    /* renamed from: b */
    public final void m7388b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31944j = str;
    }

    @NotNull
    /* renamed from: t */
    public final String m7384t() {
        return this.f31944j;
    }

    /* renamed from: a */
    public final void m7395a(@Nullable AbstractC6301a aVar) {
        this.f31945m = aVar;
    }

    @Nullable
    /* renamed from: x */
    public final AbstractC6301a m7383x() {
        return this.f31945m;
    }

    /* renamed from: c */
    public final void m7386c(boolean z) {
        this.f31946n = z;
    }

    /* renamed from: z */
    public final boolean m7382z() {
        return this.f31946n;
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7385s() {
        if (this.f31944j.length() == 0) {
            this.f31946n = false;
            AbstractC6301a aVar = this.f31945m;
            if (aVar != null) {
                aVar.mo7338a(false);
            }
            mo7230C();
            return;
        }
        this.f31946n = true;
        mo7231B();
    }

    /* renamed from: c */
    public final void m7387c(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.f31944j = key;
        mo7385s();
    }

    /* renamed from: A */
    public final void m7400A() {
        BaseEmptyAdapter bVar = this.f31412k;
        if (bVar != null) {
            bVar.removeHeaderView();
        }
    }

    /* renamed from: b */
    public final void m7390b(@NotNull AbstractC6301a searchResultListener) {
        Intrinsics.checkParameterIsNotNull(searchResultListener, "searchResultListener");
        this.f31945m = searchResultListener;
    }

    /* compiled from: BaseSearchVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$searchBuyKeyCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.b$b */
    /* loaded from: classes2.dex */
    public static final class C6302b extends AbsHttpCallback {
        C6302b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            BaseSearchVideoFragment.this.m11483q();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@Nullable Result result) {
            if (result == null) {
                Intrinsics.throwNpe();
            }
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (BaseSearchVideoFragment.this.f31412k != null) {
                    AbstractC6301a x = BaseSearchVideoFragment.this.m7383x();
                    if (x != null) {
                        x.mo7338a(true);
                    }
                    if (BaseSearchVideoFragment.this.f29122h != 1) {
                        BaseSearchVideoFragment.this.f31412k.addAll(b);
                        if (ObjectUtils.m30709a((Collection) b)) {
                            BaseSearchVideoFragment bVar = BaseSearchVideoFragment.this;
                            bVar.f29122h--;
                        }
                    } else if (b.size() == 0) {
                        BaseSearchVideoFragment.this.mo7230C();
                        return;
                    } else {
                        BaseSearchVideoFragment.this.f31412k.replaceAll(b);
                    }
                    BaseSearchVideoFragment.this.f31412k.removeHeaderView();
                } else {
                    return;
                }
            }
            BaseSearchVideoFragment.this.setStatusComplete();
            if (BaseSearchVideoFragment.this.refreshLayout != null) {
                BaseSearchVideoFragment.this.refreshLayout.mo5826q();
                BaseSearchVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    @NotNull
    /* renamed from: D */
    public final AbsHttpCallback m7399D() {
        return this.f31947o;
    }

    /* renamed from: a */
    public final void m7397a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31947o = aVar;
    }

    /* compiled from: BaseSearchVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$searchByRecomandCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.b$c */
    /* loaded from: classes2.dex */
    public static final class C6303c extends AbsHttpCallback {
        C6303c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@Nullable Result result) {
            if (result == null) {
                Intrinsics.throwNpe();
            }
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                List list = b;
                if (ObjectUtils.m30695b((Collection) list)) {
                    if (BaseSearchVideoFragment.this.f31412k != null) {
                        BaseSearchVideoFragment.this.f31412k.removeHeaderView();
                        if (BaseSearchVideoFragment.this.m7382z() && BaseSearchVideoFragment.this.getContext() != null) {
                            BaseSearchVideoFragment.this.f31412k.addHeaderView(new FinallySearchEmptyViewV2(BaseSearchVideoFragment.this.getContext()));
                        }
                    } else {
                        return;
                    }
                }
                if (BaseSearchVideoFragment.this.f29122h == 1) {
                    BaseSearchVideoFragment.this.f31412k.replaceAll(b);
                } else {
                    BaseSearchVideoFragment.this.f31412k.addAll(b);
                    if (ObjectUtils.m30709a((Collection) list)) {
                        BaseSearchVideoFragment bVar = BaseSearchVideoFragment.this;
                        bVar.f29122h--;
                    }
                }
            }
            BaseSearchVideoFragment.this.setStatusComplete();
            if (BaseSearchVideoFragment.this.refreshLayout != null) {
                BaseSearchVideoFragment.this.refreshLayout.mo5826q();
                BaseSearchVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    @NotNull
    /* renamed from: E */
    public final AbsHttpCallback m7398E() {
        return this.f31948p;
    }

    /* renamed from: b */
    public final void m7391b(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31948p = aVar;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7396a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() != 2 && this.recyclerView != null) {
                LogUtils.m31414b("BaseSearchVideoFragment", "recycledViewPool.clear");
                m8173y();
            }
        }
    }
}
