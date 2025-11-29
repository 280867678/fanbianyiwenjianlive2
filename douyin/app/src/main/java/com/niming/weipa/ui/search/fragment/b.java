package com.niming.weipa.ui.search.fragment;

import android.view.View;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.ui.search.view.FinallySearchEmptyViewV2;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0006\u0010\u001f\u001a\u00020\u001eJ\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0007J\b\u0010#\u001a\u00020\u001eH&J\b\u0010$\u001a\u00020\u001eH&J\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u000fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006)"}, d2 = {"Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "isShowHeader", "", "()Z", "setShowHeader", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "onSearchResultListenner", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "getOnSearchResultListenner", "()Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;", "setOnSearchResultListenner", "(Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment$OnSearchResultListener;)V", "searchBuyKeyCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getSearchBuyKeyCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setSearchBuyKeyCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "searchByRecomandCallback", "getSearchByRecomandCallback", "setSearchByRecomandCallback", "getVideoInfo", "", "hiddenNodataHeader", "onNoticeEvent", FeedbackReplyActivity.x0, "Lcom/niming/weipa/model/NoticeEvent;", "searchBuyKey", "searchBuyRecommend", "searchKey", "setOnSearchResultListener", "searchResultListener", "OnSearchResultListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public abstract class b extends BaseLongVideoFragment {
    @Nullable
    private a E0;
    private HashMap I0;
    @NotNull
    private String D0 = "";
    private boolean F0 = true;
    @NotNull
    private com.niming.weipa.e.a G0 = new C0336b();
    @NotNull
    private com.niming.weipa.e.a H0 = new c();

    /* compiled from: BaseSearchVideoFragment.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(boolean z);
    }

    /* compiled from: BaseSearchVideoFragment.kt */
    /* renamed from: com.niming.weipa.ui.search.fragment.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0336b extends com.niming.weipa.e.a {
        C0336b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            b.this.o();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@Nullable Result result) {
            if (result == null) {
                Intrinsics.throwNpe();
            }
            if (result.isOk()) {
                List a2 = g.a(result.getData(), VideoInfo2.class);
                if (((BaseLongVideoFragment) b.this).B0 != null) {
                    a B = b.this.B();
                    if (B != null) {
                        B.a(true);
                    }
                    if (((com.niming.weipa.base.a) b.this).w0 != 1) {
                        ((BaseLongVideoFragment) b.this).B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            b bVar = b.this;
                            ((com.niming.weipa.base.a) bVar).w0--;
                        }
                    } else if (a2.size() == 0) {
                        b.this.H();
                        return;
                    } else {
                        ((BaseLongVideoFragment) b.this).B0.replaceAll(a2);
                    }
                    ((BaseLongVideoFragment) b.this).B0.removeHeaderView();
                } else {
                    return;
                }
            }
            b.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = b.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                b.this.refreshLayout.b();
            }
        }
    }

    /* compiled from: BaseSearchVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@Nullable Result result) {
            if (result == null) {
                Intrinsics.throwNpe();
            }
            if (result.isOk()) {
                List a2 = g.a(result.getData(), VideoInfo2.class);
                if (k0.b((Collection) a2)) {
                    if (((BaseLongVideoFragment) b.this).B0 != null) {
                        ((BaseLongVideoFragment) b.this).B0.removeHeaderView();
                        if (b.this.F() && b.this.getContext() != null) {
                            ((BaseLongVideoFragment) b.this).B0.addHeaderView(new FinallySearchEmptyViewV2(b.this.getContext()));
                        }
                    } else {
                        return;
                    }
                }
                if (((com.niming.weipa.base.a) b.this).w0 == 1) {
                    ((BaseLongVideoFragment) b.this).B0.replaceAll(a2);
                } else {
                    ((BaseLongVideoFragment) b.this).B0.addAll(a2);
                    if (k0.a((Collection) a2)) {
                        b bVar = b.this;
                        ((com.niming.weipa.base.a) bVar).w0--;
                    }
                }
            }
            b.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = b.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                b.this.refreshLayout.b();
            }
        }
    }

    @NotNull
    public final String A() {
        return this.D0;
    }

    @Nullable
    public final a B() {
        return this.E0;
    }

    @NotNull
    public final com.niming.weipa.e.a C() {
        return this.G0;
    }

    @NotNull
    public final com.niming.weipa.e.a D() {
        return this.H0;
    }

    public final void E() {
        com.niming.baseadapter.b bVar = this.B0;
        if (bVar != null) {
            bVar.removeHeaderView();
        }
    }

    public final boolean F() {
        return this.F0;
    }

    public abstract void G();

    public abstract void H();

    public View a(int i) {
        if (this.I0 == null) {
            this.I0 = new HashMap();
        }
        View view = (View) this.I0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.I0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.D0 = str;
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        z();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void u() {
        if (this.D0.length() == 0) {
            this.F0 = false;
            a aVar = this.E0;
            if (aVar != null) {
                aVar.a(false);
            }
            H();
            return;
        }
        this.F0 = true;
        G();
    }

    public void z() {
        HashMap hashMap = this.I0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void b(@Nullable a aVar) {
        this.E0 = aVar;
    }

    public final void c(boolean z) {
        this.F0 = z;
    }

    public final void b(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.D0 = key;
        u();
    }

    public final void a(@NotNull a searchResultListener) {
        Intrinsics.checkParameterIsNotNull(searchResultListener, "searchResultListener");
        this.E0 = searchResultListener;
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.G0 = aVar;
    }

    public final void b(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.H0 = aVar;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() != 2 && this.recyclerView != null) {
                LogUtils.b("BaseSearchVideoFragment", "recycledViewPool.clear");
                x();
            }
        }
    }
}
