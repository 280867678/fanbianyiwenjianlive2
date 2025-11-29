package com.one.cucumber.entity.event;

import com.one.cucumber.entity.GameBean;

/* loaded from: classes4.dex */
public class GameEvent {
    private GameBean gameBean;
    public int what;

    public GameEvent(int i, GameBean gameBean) {
        this.what = i;
        this.gameBean = gameBean;
    }

    public GameBean getGameBean() {
        return this.gameBean;
    }

    public void setGameBean(GameBean gameBean) {
        this.gameBean = gameBean;
    }
}
