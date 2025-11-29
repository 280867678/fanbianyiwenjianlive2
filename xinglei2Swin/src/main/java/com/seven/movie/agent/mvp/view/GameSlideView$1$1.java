package com.seven.movie.agent.mvp.view;

class GameSlideView$1$1 implements Runnable {
    final /* synthetic */ GameSlideView$1 this$1;

    GameSlideView$1$1(GameSlideView$1 gameSlideView$1) {
        this.this$1 = gameSlideView$1;
    }

    public void run() {
        this.this$1.this$0.viewPager.setCurrentItem(this.this$1.this$0.mPosition);
    }
}
