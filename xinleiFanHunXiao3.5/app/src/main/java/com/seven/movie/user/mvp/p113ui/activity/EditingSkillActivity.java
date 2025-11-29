package com.seven.movie.user.mvp.p113ui.activity;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.EditingSkillAdapter;
import com.seven.movie.user.mvp.contract.EditingSkillContract;
import com.seven.movie.user.mvp.model.entity.rep.EditingSkillp;
import com.seven.movie.user.mvp.presenter.EditingSkillPresenter;
import com.seven.movie.user.p112di.component.DaggerEditingSkillComponent;
import com.seven.movie.user.p112di.module.EditingSkillModule;
import com.seven.movie.user.widget.SkillVideoView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_EDITING_SKILL)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u0019H\u0014J\b\u0010 \u001a\u00020\u0019H\u0014J\b\u0010!\u001a\u00020\u0019H\u0016J\u0018\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0019H\u0014J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010+\u001a\u00020\u0019H\u0014J\b\u0010,\u001a\u00020\u0019H\u0014J\u0016\u0010-\u001a\u00020\u00192\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H\u0016J\u0010\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u000206H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u00067"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/EditingSkillActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/EditingSkillPresenter;", "Lcom/seven/movie/user/mvp/contract/EditingSkillContract$View;", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "()V", "editingSkillAdapter", "Lcom/seven/movie/user/mvp/adapter/EditingSkillAdapter;", "getEditingSkillAdapter", "()Lcom/seven/movie/user/mvp/adapter/EditingSkillAdapter;", "setEditingSkillAdapter", "(Lcom/seven/movie/user/mvp/adapter/EditingSkillAdapter;)V", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "getListener", "()Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "setListener", "(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V", "addVideo2FullScreen", "", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "backViewToListView", "getLayoutId", "", "initTitleBarView", "initWidget", "onBackPressed", "onClosePlay", "id", "position", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onFullScreen", "onPause", "onResume", "queryCrateListSuccess", "data", "", "Lcom/seven/movie/user/mvp/model/entity/rep/EditingSkillp;", "setOrientationMode", "ifFull", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.EditingSkillActivity */
/* loaded from: classes6.dex */
public final class EditingSkillActivity extends HLWBaseActivity<EditingSkillPresenter> implements EditingSkillContract.View, VideoOperationListener {
    private HashMap _$_findViewCache;
    @Nullable
    private EditingSkillAdapter editingSkillAdapter;
    @Nullable
    private LinearLayoutManager layoutManager;
    @NotNull
    private RecyclerView.OnScrollListener listener = new RecyclerView.OnScrollListener() { // from class: com.seven.movie.user.mvp.ui.activity.EditingSkillActivity$listener$1
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            LinearLayoutManager layoutManager = EditingSkillActivity.this.getLayoutManager();
            int i2 = -1;
            int findFirstVisibleItemPosition = layoutManager != null ? layoutManager.findFirstVisibleItemPosition() : -1;
            LinearLayoutManager layoutManager2 = EditingSkillActivity.this.getLayoutManager();
            if (layoutManager2 != null) {
                i2 = layoutManager2.findLastVisibleItemPosition();
            }
            EditingSkillPresenter access$getMPresenter$p = EditingSkillActivity.access$getMPresenter$p(EditingSkillActivity.this);
            if (access$getMPresenter$p != null) {
                access$getMPresenter$p.refreshPlayerStatus(findFirstVisibleItemPosition, i2);
            }
        }
    };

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

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onClosePlay(int i, long j) {
    }

    public static final /* synthetic */ EditingSkillPresenter access$getMPresenter$p(EditingSkillActivity editingSkillActivity) {
        return (EditingSkillPresenter) editingSkillActivity.mPresenter;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void buyComplete(@NotNull View videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        VideoOperationListener.DefaultImpls.buyComplete(this, videoView);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onPlay() {
        VideoOperationListener.DefaultImpls.onPlay(this);
    }

    @Nullable
    public final EditingSkillAdapter getEditingSkillAdapter() {
        return this.editingSkillAdapter;
    }

    public final void setEditingSkillAdapter(@Nullable EditingSkillAdapter editingSkillAdapter) {
        this.editingSkillAdapter = editingSkillAdapter;
    }

    @Nullable
    public final LinearLayoutManager getLayoutManager() {
        return this.layoutManager;
    }

    public final void setLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
        this.layoutManager = linearLayoutManager;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerEditingSkillComponent.builder().appComponent(appComponent).editingSkillModule(new EditingSkillModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_editing_skill;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.hasBackAndTitle("剪辑创作技巧");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        PlayerPageManager.getInstance().useActivity();
        this.editingSkillAdapter = new EditingSkillAdapter();
        EditingSkillAdapter editingSkillAdapter = this.editingSkillAdapter;
        if (editingSkillAdapter != null) {
            editingSkillAdapter.setOperationListener(this);
        }
        EditingSkillAdapter editingSkillAdapter2 = this.editingSkillAdapter;
        if (editingSkillAdapter2 != null) {
            editingSkillAdapter2.bindToRecyclerView((RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_recycler_skill));
        }
        RecyclerView rv_recycler_skill = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_recycler_skill);
        Intrinsics.checkNotNullExpressionValue(rv_recycler_skill, "rv_recycler_skill");
        RecyclerView.LayoutManager layoutManager = rv_recycler_skill.getLayoutManager();
        if (layoutManager != null) {
            this.layoutManager = (LinearLayoutManager) layoutManager;
            ((RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_recycler_skill)).addOnScrollListener(this.listener);
            EditingSkillAdapter editingSkillAdapter3 = this.editingSkillAdapter;
            if (editingSkillAdapter3 != null) {
                editingSkillAdapter3.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.EditingSkillActivity$initWidget$1
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                        EditingSkillPresenter access$getMPresenter$p;
                        View viewByPosition = baseQuickAdapter != null ? baseQuickAdapter.getViewByPosition(i, C5753R.C5758id.svv_editing) : null;
                        if (viewByPosition != null) {
                            SkillVideoView skillVideoView = (SkillVideoView) viewByPosition;
                            if (skillVideoView != null) {
                                Intrinsics.checkNotNullExpressionValue(view, "view");
                                int id = view.getId();
                                if (id == skillVideoView.getLlContainer().getId()) {
                                    EditingSkillPresenter access$getMPresenter$p2 = EditingSkillActivity.access$getMPresenter$p(EditingSkillActivity.this);
                                    if (access$getMPresenter$p2 != null) {
                                        EditingSkillAdapter editingSkillAdapter4 = EditingSkillActivity.this.getEditingSkillAdapter();
                                        Intrinsics.checkNotNull(editingSkillAdapter4);
                                        access$getMPresenter$p2.doPlay(editingSkillAdapter4.getItem(i), skillVideoView);
                                    }
                                } else if (id == skillVideoView.getIvPlay().getId() && (access$getMPresenter$p = EditingSkillActivity.access$getMPresenter$p(EditingSkillActivity.this)) != null) {
                                    EditingSkillAdapter editingSkillAdapter5 = EditingSkillActivity.this.getEditingSkillAdapter();
                                    Intrinsics.checkNotNull(editingSkillAdapter5);
                                    access$getMPresenter$p.doPlay(editingSkillAdapter5.getItem(i), skillVideoView);
                                }
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.user.widget.SkillVideoView");
                        }
                    }
                });
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
    }

    @Override // com.seven.movie.user.mvp.contract.EditingSkillContract.View
    public void queryCrateListSuccess(@NotNull List<EditingSkillp> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EditingSkillAdapter editingSkillAdapter = this.editingSkillAdapter;
        if (editingSkillAdapter != null) {
            editingSkillAdapter.setNewData(data);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onFullScreen(@NotNull UpPlayerVideoView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        addVideo2FullScreen(videoView);
    }

    @NotNull
    public final RecyclerView.OnScrollListener getListener() {
        return this.listener;
    }

    public final void setListener(@NotNull RecyclerView.OnScrollListener onScrollListener) {
        Intrinsics.checkNotNullParameter(onScrollListener, "<set-?>");
        this.listener = onScrollListener;
    }

    private final void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        View titleView = this.titleView;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        titleView.setVisibility(8);
        ViewParent parent = upPlayerVideoView.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(upPlayerVideoView);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(C5753R.C5758id.rl_skill_player_container);
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "relativeLayout");
            relativeLayout.setVisibility(0);
            relativeLayout.addView(upPlayerVideoView);
            setRequestedOrientation(0);
            upPlayerVideoView.onFullScreen();
            upPlayerVideoView.setIfCurrentIsFullscreen(true);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        View titleView = this.titleView;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        if (titleView.getVisibility() == 8) {
            EditingSkillPresenter editingSkillPresenter = (EditingSkillPresenter) this.mPresenter;
            if (editingSkillPresenter != null) {
                editingSkillPresenter.backPressed();
                return;
            }
            return;
        }
        super.onBackPressed();
        PlayerPageManager.getInstance().notUseActivity();
    }

    @Override // com.seven.movie.user.mvp.contract.EditingSkillContract.View
    public void backViewToListView(@NotNull UpPlayerVideoView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        View titleView = this.titleView;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        titleView.setVisibility(0);
        ViewParent parent = videoView.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(videoView);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(C5753R.C5758id.rl_skill_player_container);
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "relativeLayout");
            relativeLayout.setVisibility(8);
            setRequestedOrientation(1);
            videoView.quiteFullScreen();
            videoView.setIfCurrentIsFullscreen(false);
            videoView.finishScreen();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        if (i == 1) {
            setOrientationMode(false);
        } else if (i == 2) {
            setOrientationMode(true);
        }
    }

    private final void setOrientationMode(boolean z) {
        if (z) {
            ArmsUtils.setFullScreen(this);
            ArmsUtils.hideNavKey(this);
            return;
        }
        ArmsUtils.removeFullScreen(this);
        ArmsUtils.showNavKey(this);
        ImmersionBar.with(this).init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        EditingSkillPresenter editingSkillPresenter = (EditingSkillPresenter) this.mPresenter;
        if (editingSkillPresenter != null) {
            editingSkillPresenter.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        EditingSkillPresenter editingSkillPresenter = (EditingSkillPresenter) this.mPresenter;
        if (editingSkillPresenter != null) {
            editingSkillPresenter.resume();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EditingSkillPresenter editingSkillPresenter = (EditingSkillPresenter) this.mPresenter;
        if (editingSkillPresenter != null) {
            editingSkillPresenter.destroy();
        }
    }
}
