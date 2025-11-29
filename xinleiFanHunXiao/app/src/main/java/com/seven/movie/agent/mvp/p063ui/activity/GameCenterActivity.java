package com.seven.movie.agent.mvp.p063ui.activity;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.adapter.GameCenterAdapter;
import com.seven.movie.agent.mvp.adapter.GameTitleAdapter;
import com.seven.movie.agent.mvp.contract.GameCenterContract;
import com.seven.movie.agent.mvp.presenter.GameCenterPresenter;
import com.seven.movie.agent.p062di.component.DaggerGameCenterComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import java.util.List;

@Route(path = RouterHub.AGENT_GAME_CENTER)
/* renamed from: com.seven.movie.agent.mvp.ui.activity.GameCenterActivity */
/* loaded from: classes9.dex */
public class GameCenterActivity extends HLWBaseActivity<GameCenterPresenter> implements GameCenterContract.View {
    private GameCenterAdapter mGameCenterAdapter;
    private GameTitleAdapter mGameTitleAdapter;
    private RecyclerView.LayoutManager mGameTitleManager;
    private RecyclerView.LayoutManager mLayoutManager;
    @BindView(2131427909)
    RecyclerView rvGame;
    @BindView(2131427910)
    RecyclerView rvGameTitle;
    private boolean isScroll = true;
    private boolean isGameOnClick = false;

    @Override // com.seven.movie.agent.mvp.contract.GameCenterContract.View
    public void setCenterData(List<GameCenterp> list) {
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterContract.View
    public void setTitleData(List<GameCenterp> list) {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerGameCenterComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3727R.C3734layout.activity_game_center;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("游戏中心");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initGameCenter();
        initGameTitle();
    }

    public void initGameCenter() {
        this.mGameCenterAdapter = new GameCenterAdapter();
        this.mLayoutManager = new LinearLayoutManager(this);
        this.rvGame.setLayoutManager(this.mLayoutManager);
        this.rvGame.setAdapter(this.mGameCenterAdapter);
        initScrollListener();
    }

    public void initGameTitle() {
        this.mGameTitleAdapter = new GameTitleAdapter();
        this.mGameTitleManager = new LinearLayoutManager(this);
        this.rvGameTitle.setLayoutManager(this.mGameTitleManager);
        this.rvGameTitle.setAdapter(this.mGameTitleAdapter);
        this.mGameTitleAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.-$$Lambda$GameCenterActivity$5Pianr5vYm1nFuHW7A-dPN_Tf9M
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GameCenterActivity.this.lambda$initGameTitle$0$GameCenterActivity(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initGameTitle$0$GameCenterActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.isGameOnClick = true;
        this.mGameTitleAdapter.notifyDataSetChanged();
        smoothMoveToPosition(this.rvGame, i);
    }

    public void initScrollListener() {
        final int[] iArr = {0};
        this.rvGame.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.seven.movie.agent.mvp.ui.activity.GameCenterActivity.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                int findFirstVisibleItemPosition = ((LinearLayoutManager) GameCenterActivity.this.rvGame.getLayoutManager()).findFirstVisibleItemPosition();
                if (iArr[0] != findFirstVisibleItemPosition && GameCenterActivity.this.isScroll) {
                    iArr[0] = findFirstVisibleItemPosition;
                    GameCenterActivity.this.mGameTitleAdapter.notifyDataSetChanged();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (!GameCenterActivity.this.isGameOnClick) {
                    return;
                }
                if (i == 0) {
                    if (!GameCenterActivity.this.isScroll) {
                        GameCenterActivity.this.isScroll = true;
                        GameCenterActivity.this.isGameOnClick = false;
                    }
                } else if (GameCenterActivity.this.isScroll) {
                    GameCenterActivity.this.isScroll = false;
                }
            }
        });
    }

    private void smoothMoveToPosition(RecyclerView recyclerView, int i) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        if (i < childLayoutPosition) {
            recyclerView.smoothScrollToPosition(i);
        } else if (i <= childLayoutPosition2) {
            int i2 = i - childLayoutPosition;
            if (i2 >= 0 && i2 < recyclerView.getChildCount()) {
                recyclerView.smoothScrollBy(0, recyclerView.getChildAt(i2).getTop());
            }
        } else {
            recyclerView.smoothScrollToPosition(i);
        }
    }
}
