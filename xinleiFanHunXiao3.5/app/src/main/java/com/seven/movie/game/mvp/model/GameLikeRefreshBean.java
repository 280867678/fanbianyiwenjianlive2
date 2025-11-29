package com.seven.movie.game.mvp.model;

import com.seven.movie.commonservice.wallet.bean.Gamep;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/game/mvp/model/GameLikeRefreshBean;", "", "()V", "gameId", "", "getGameId", "()I", "setGameId", "(I)V", "gameTypeId", "getGameTypeId", "setGameTypeId", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "getGamep", "()Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "setGamep", "(Lcom/seven/movie/commonservice/wallet/bean/Gamep;)V", "isSearch", "", "()Z", "setSearch", "(Z)V", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class GameLikeRefreshBean {
    private int gameId;
    private int gameTypeId;
    @Nullable
    private Gamep gamep;
    private boolean isSearch;

    public final int getGameId() {
        return this.gameId;
    }

    public final void setGameId(int i) {
        this.gameId = i;
    }

    public final int getGameTypeId() {
        return this.gameTypeId;
    }

    public final void setGameTypeId(int i) {
        this.gameTypeId = i;
    }

    @Nullable
    public final Gamep getGamep() {
        return this.gamep;
    }

    public final void setGamep(@Nullable Gamep gamep) {
        this.gamep = gamep;
    }

    public final boolean isSearch() {
        return this.isSearch;
    }

    public final void setSearch(boolean z) {
        this.isSearch = z;
    }
}
