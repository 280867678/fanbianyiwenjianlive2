package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.LinearLayout;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemApplyClickListener;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieEditView;", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "applyMovieItemView", "Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;", "getApplyMovieItemView", "()Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;", "setApplyMovieItemView", "(Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;)V", "initView", "", "setApplyMovieListener", "communityItemApplyClickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemApplyClickListener;", "setData", "applyMoviePage", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "showAllBtn", "", "setLikeNum", "num", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ApplyMovieEditView extends CommunityItemView {
    private HashMap _$_findViewCache;
    @Nullable
    private ApplyMovieMoneyView applyMovieItemView;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public ApplyMovieEditView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
    }

    public /* synthetic */ ApplyMovieEditView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @Nullable
    public final ApplyMovieMoneyView getApplyMovieItemView() {
        return this.applyMovieItemView;
    }

    public final void setApplyMovieItemView(@Nullable ApplyMovieMoneyView applyMovieMoneyView) {
        this.applyMovieItemView = applyMovieMoneyView;
    }

    public void initView() {
        super.initView();
        View[] viewArr = new View[1];
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_community);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_community");
        viewArr[0] = linearLayout;
        setVisible(8, viewArr);
        setEdit(true);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.applyMovieItemView = new ApplyMovieMoneyView(context, null, 2, null);
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.showBottomView(false);
        }
        ((LinearLayout) _$_findCachedViewById(R.id.ll_community_item)).addView(this.applyMovieItemView, new LayoutParams(-1, -2));
    }

    public final void setData(@NotNull ApplyMoviePage applyMoviePage, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(applyMoviePage, "applyMoviePage");
        PageResponse convertPageResponse = applyMoviePage.convertPageResponse();
        Integer askStatus = applyMoviePage.getAskStatus();
        int i = 0;
        if (askStatus != null) {
            if (askStatus.intValue() == 3 && z) {
                z2 = true;
                bindData(convertPageResponse, false, z2, true, applyMoviePage.getCommentNum());
                z = this.applyMovieItemView;
                if (z) {
                    askStatus = applyMoviePage.getAllBounty();
                    if (askStatus != null) {
                        i = askStatus.intValue();
                    }
                    z.setMoney(i);
                }
                z = this.applyMovieItemView;
                if (z) {
                    z.setAskStatus(applyMoviePage);
                }
            }
        }
        z2 = false;
        bindData(convertPageResponse, false, z2, true, applyMoviePage.getCommentNum());
        z = this.applyMovieItemView;
        if (z) {
            askStatus = applyMoviePage.getAllBounty();
            if (askStatus != null) {
                i = askStatus.intValue();
            }
            z.setMoney(i);
        }
        z = this.applyMovieItemView;
        if (z) {
            z.setAskStatus(applyMoviePage);
        }
    }

    public final void setApplyMovieListener(@NotNull CommunityItemApplyClickListener communityItemApplyClickListener) {
        Intrinsics.checkNotNullParameter(communityItemApplyClickListener, "communityItemApplyClickListener");
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setApplyMovieListener(communityItemApplyClickListener);
        }
    }

    public final void setLikeNum(int i) {
        ApplyMovieMoneyView applyMovieMoneyView = this.applyMovieItemView;
        if (applyMovieMoneyView != null) {
            applyMovieMoneyView.setLikeNum(i);
        }
    }
}
