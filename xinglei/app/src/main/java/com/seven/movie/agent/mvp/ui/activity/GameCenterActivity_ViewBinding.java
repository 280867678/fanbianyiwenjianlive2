package com.seven.movie.agent.mvp.ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.agent.R;

/* loaded from: classes9.dex */
public class GameCenterActivity_ViewBinding implements Unbinder {
    private GameCenterActivity target;

    @UiThread
    public GameCenterActivity_ViewBinding(GameCenterActivity gameCenterActivity) {
        this(gameCenterActivity, gameCenterActivity.getWindow().getDecorView());
    }

    @UiThread
    public GameCenterActivity_ViewBinding(GameCenterActivity gameCenterActivity, View view) {
        this.target = gameCenterActivity;
        gameCenterActivity.rvGameTitle = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_game_title, "field 'rvGameTitle'", RecyclerView.class);
        gameCenterActivity.rvGame = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_game, "field 'rvGame'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        GameCenterActivity gameCenterActivity = this.target;
        if (gameCenterActivity != null) {
            this.target = null;
            gameCenterActivity.rvGameTitle = null;
            gameCenterActivity.rvGame = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
