package com.seven.movie.community.mvp.p073ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.contract.StoryMenuContract;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.p073ui.widget.CommunityPageView;
import com.seven.movie.community.mvp.presenter.StoryMenuPresenter;
import com.seven.movie.community.p072di.component.DaggerStoryMenuComponent;
import com.seven.movie.community.p072di.module.StoryMenuModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014J\b\u0010\f\u001a\u00020\nH\u0014J\b\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0002J\b\u0010\u0013\u001a\u00020\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/activity/StoryMenuActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/StoryMenuPresenter;", "Lcom/seven/movie/community/mvp/contract/StoryMenuContract$View;", "()V", "isSort", "", "getLayoutId", "", "initTitleBarView", "", "initWidget", "onRightTitleClick", "refreshRequest", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "startRequest", "toggleSort", "toggleSortUi", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.StoryMenuActivity */
/* loaded from: classes11.dex */
public final class StoryMenuActivity extends HLWBaseActivity<StoryMenuPresenter> implements StoryMenuContract.View {
    private HashMap _$_findViewCache;
    private boolean isSort = true;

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerStoryMenuComponent.builder().appComponent(appComponent).storyMenuModule(new StoryMenuModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4334R.C4341layout.activity_story_menu;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        String str;
        PostsMenuRep postsMenuRep = (PostsMenuRep) getIntent().getParcelableExtra(StoryMenuPresenter.DATA);
        String valueOf = postsMenuRep != null ? String.valueOf(postsMenuRep.getMaxSort()) : "";
        TitleTheme titleTheme = this.mTitleBarView;
        if (valueOf.length() == 0) {
            str = "目录";
        } else {
            str = "目录(" + valueOf + "章)";
        }
        titleTheme.hasBackAndTitleAndRTxt(str, "正序");
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.mTitleBarView.updateRightTextAndDrawable("正序", ContextCompat.getDrawable(this, C4334R.mipmap.commu_novel_positive));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        toggleSort();
    }

    private final void toggleSort() {
        this.isSort = !this.isSort;
        StoryMenuPresenter storyMenuPresenter = (StoryMenuPresenter) this.mPresenter;
        if (storyMenuPresenter != null) {
            boolean z = this.isSort;
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "intent");
            if (storyMenuPresenter.checkRequest(z, intent)) {
                toggleSortUi();
            }
        }
    }

    private final void toggleSortUi() {
        if (this.isSort) {
            this.mTitleBarView.updateRightTextAndDrawable("正序", ContextCompat.getDrawable(this, C4334R.mipmap.commu_novel_positive));
        } else {
            this.mTitleBarView.updateRightTextAndDrawable("倒序", ContextCompat.getDrawable(this, C4334R.mipmap.commu_novel_negative));
        }
    }

    @Override // com.seven.movie.community.mvp.contract.StoryMenuContract.View
    public void startRequest() {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            Intrinsics.checkNotNullExpressionValue(bundle, "bundle");
            ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).initData(bundle, 2);
        }
    }

    @Override // com.seven.movie.community.mvp.contract.StoryMenuContract.View
    public void refreshRequest() {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            Intrinsics.checkNotNullExpressionValue(bundle, "bundle");
            ((CommunityPageView) _$_findCachedViewById(C4334R.C4339id.cpv_community_page_view)).refreshData(bundle);
        }
    }
}
