package com.seven.movie.commonservice.wallet.bean;

import com.seven.movie.commonservice.game.bean.GameGiftp;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\b¨\u0006'"}, d2 = {"Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", "", "()V", "bookmarkIconUrl", "", "getBookmarkIconUrl", "()Ljava/lang/String;", "setBookmarkIconUrl", "(Ljava/lang/String;)V", "bookmarkName", "getBookmarkName", "setBookmarkName", "bookmarkType", "", "getBookmarkType", "()I", "setBookmarkType", "(I)V", "gameGiftp", "", "Lcom/seven/movie/commonservice/game/bean/GameGiftp;", "getGameGiftp", "()Ljava/util/List;", "setGameGiftp", "(Ljava/util/List;)V", "games", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "getGames", "setGames", "isSelect", "", "()Z", "setSelect", "(Z)V", "platformCode", "getPlatformCode", "setPlatformCode", "toString", "Companion", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class GameCenterListp {
    public static final Companion Companion = new Companion();
    private static final int PLATFORM = 1;
    private static final int THEME = 2;
    @Nullable
    private String bookmarkIconUrl;
    @Nullable
    private String bookmarkName;
    private int bookmarkType = 2;
    @Nullable
    private List<GameGiftp> gameGiftp;
    @Nullable
    private List<? extends Gamep> games;
    private boolean isSelect;
    @Nullable
    private String platformCode;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp$Companion;", "", "()V", "PLATFORM", "", "getPLATFORM", "()I", "THEME", "getTHEME", "CommonService_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public final int getPLATFORM() {
            return GameCenterListp.PLATFORM;
        }

        public final int getTHEME() {
            return GameCenterListp.THEME;
        }
    }

    @Nullable
    public final String getBookmarkName() {
        return this.bookmarkName;
    }

    public final void setBookmarkName(@Nullable String str) {
        this.bookmarkName = str;
    }

    @Nullable
    public final List<Gamep> getGames() {
        return this.games;
    }

    public final void setGames(@Nullable List<? extends Gamep> list) {
        this.games = list;
    }

    public final int getBookmarkType() {
        return this.bookmarkType;
    }

    public final void setBookmarkType(int i) {
        this.bookmarkType = i;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    @Nullable
    public final String getPlatformCode() {
        return this.platformCode;
    }

    public final void setPlatformCode(@Nullable String str) {
        this.platformCode = str;
    }

    @Nullable
    public final String getBookmarkIconUrl() {
        return this.bookmarkIconUrl;
    }

    public final void setBookmarkIconUrl(@Nullable String str) {
        this.bookmarkIconUrl = str;
    }

    @Nullable
    public final List<GameGiftp> getGameGiftp() {
        return this.gameGiftp;
    }

    public final void setGameGiftp(@Nullable List<GameGiftp> list) {
        this.gameGiftp = list;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GameCenterListp(bookmarkName=");
        stringBuilder.append(this.bookmarkName);
        stringBuilder.append(", games=");
        stringBuilder.append(this.games);
        stringBuilder.append(", bookmarkType=");
        stringBuilder.append(this.bookmarkType);
        stringBuilder.append(", isSelect=");
        stringBuilder.append(this.isSelect);
        stringBuilder.append(", platformCode=");
        stringBuilder.append(this.platformCode);
        stringBuilder.append(", bookmarkIconUrl=");
        stringBuilder.append(this.bookmarkIconUrl);
        stringBuilder.append(", gameGiftp=");
        stringBuilder.append(this.gameGiftp);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
