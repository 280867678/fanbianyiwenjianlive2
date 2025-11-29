package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.StatusView;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0015J\u0016\u0010\u001d\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010J\u000e\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020#J\u000e\u0010&\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0015J\u000e\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006,"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityApplyMovieItemView;", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "applyMovieItemView", "Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;", "getApplyMovieItemView", "()Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;", "setApplyMovieItemView", "(Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;)V", "addAskVideoItemData", "", "askVideoItems", "", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "addHeadAskVideoItemData", "addMoney", "money", "", "initView", "onClickTotalBounty", "setApplyMovieListener", "communityItemApplyClickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemApplyClickListener;", "setApplyMovieNum", "num", "setAskVideoItemData", "setData", "applyMoviePage", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "setDetailActivity", "isDetailActivity", "", "setLike", "like", "setLikeNum", "setMoneyListener", "listener", "Lcom/seven/movie/community/mvp/ui/widget/StatusView$RefreshDataListener;", "setStatus", "status", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieItemView extends CommunityItemView {
    private HashMap _$_findViewCache;
    @Nullable
    private ApplyMovieMoneyView applyMovieItemView;

    @Override // com.seven.movie.community.mvp.p073ui.widget.CommunityItemView
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.seven.movie.community.mvp.p073ui.widget.CommunityItemView
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityApplyMovieItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CommunityApplyMovieItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final ApplyMovieMoneyView getApplyMovieItemView() {
        return this.applyMovieItemView;
    }

    public final void setApplyMovieItemView(@Nullable ApplyMovieMoneyView applyMovieMoneyView) {
        this.applyMovieItemView = applyMovieMoneyView;
    }

    @Override // com.seven.movie.community.mvp.p073ui.widget.CommunityItemView
    public void initView() {
        super.initView();
        LinearLayout ll_community = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community);
        Intrinsics.checkNotNullExpressionValue(ll_community, "ll_community");
        setVisible(8, ll_community);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.applyMovieItemView = new ApplyMovieMoneyView(context, null, 2, null);
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_item)).addView(this.applyMovieItemView, new FrameLayout.LayoutParams(-1, -2));
    }

    public final void setData(@NotNull ApplyMoviePage applyMoviePage) {
        Intrinsics.checkNotNullParameter(applyMoviePage, "applyMoviePage");
        CommunityItemView.bindData$default(this, applyMoviePage.convertPageResponse(), false, false, true, 0, 22, null);
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setMoney(applyMoviePage.getCommunityData().get(2).intValue());
        }
        ApplyMovieMoneyView applyMovieMoneyView2 = this.applyMovieItemView;
        if (applyMovieMoneyView2 != null) {
            applyMovieMoneyView2.setAskStatus(applyMoviePage);
        }
        setApplyMovieNum(applyMoviePage.getCommunityData().get(1).intValue());
        setLikeNum(applyMoviePage.getCommunityData().get(0).intValue());
    }

    public final void setStatus(int i) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setMoneyStatus(i);
        }
    }

    public final void setMoneyListener(@NotNull StatusView.RefreshDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setMoneyListener(listener);
        }
    }

    public final void setApplyMovieListener(@NotNull CommunityItemApplyClickListener communityItemApplyClickListener) {
        Intrinsics.checkNotNullParameter(communityItemApplyClickListener, "communityItemApplyClickListener");
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setApplyMovieListener(communityItemApplyClickListener);
        }
    }

    public final void setApplyMovieNum(int i) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setApplyMovieNum(i);
        }
    }

    public final void setLikeNum(int i) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setLikeNum(i);
        }
    }

    public final void setLike(boolean z) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setLike(z);
        }
    }

    public final void addMoney(int i) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.addMoney(i);
        }
    }

    public final void setDetailActivity(boolean z) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setDetailActivity(z);
        }
    }

    public final void setAskVideoItemData(@Nullable List<AskVideoItemp> list) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setAskVideoItemData(list);
        }
    }

    public final void addAskVideoItemData(@Nullable List<AskVideoItemp> list) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.addAskVideoItemData(list);
        }
    }

    public final void addHeadAskVideoItemData(@NotNull AskVideoItemp askVideoItems) {
        Intrinsics.checkNotNullParameter(askVideoItems, "askVideoItems");
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.addHeadAskVideoItemData(askVideoItems);
        }
    }

    public final void onClickTotalBounty() {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.onClickTotalBounty();
        }
    }
}
