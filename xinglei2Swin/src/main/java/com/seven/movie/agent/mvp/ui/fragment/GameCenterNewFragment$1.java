package com.seven.movie.agent.mvp.ui.fragment;

import com.seven.movie.agent.mvp.presenter.GameCenterNewPresenter;

class GameCenterNewFragment$1 implements Runnable {
    final /* synthetic */ GameCenterNewFragment this$0;

    GameCenterNewFragment$1(GameCenterNewFragment gameCenterNewFragment) {
        this.this$0 = gameCenterNewFragment;
    }

    public void run() {
        ((GameCenterNewPresenter) GameCenterNewFragment.access$000(this.this$0)).queryGameList();
    }
}
