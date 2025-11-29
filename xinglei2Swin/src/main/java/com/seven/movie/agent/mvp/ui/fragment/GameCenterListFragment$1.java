package com.seven.movie.agent.mvp.ui.fragment;

import com.seven.movie.agent.mvp.presenter.GameCenterListPresenter;

class GameCenterListFragment$1 implements Runnable {
    final /* synthetic */ GameCenterListFragment this$0;

    GameCenterListFragment$1(GameCenterListFragment gameCenterListFragment) {
        this.this$0 = gameCenterListFragment;
    }

    public void run() {
        ((GameCenterListPresenter) GameCenterListFragment.access$000(this.this$0)).refreshHistory(true);
    }
}
