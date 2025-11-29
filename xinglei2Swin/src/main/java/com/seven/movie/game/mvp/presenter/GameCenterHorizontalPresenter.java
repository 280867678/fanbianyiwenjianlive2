package com.seven.movie.game.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract$View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\bJ\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\bH\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/seven/movie/game/mvp/presenter/GameCenterHorizontalPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract$Model;", "Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract$View;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract$Model;Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract$View;)V", "bookMarkId", "", "getBookMarkId", "()I", "setBookMarkId", "(I)V", "mType", "getMType", "setMType", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getType", "init", "", "dataIntent", "Landroid/content/Intent;", "initFragment", "type", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameCenterHorizontalPresenter extends HLWBasePresenter<GameCenterHorizontalContract$Model, GameCenterHorizontalContract$View> {
    private int bookMarkId;
    private int mType = 5;
    @NotNull
    private String name = "";

    @Inject
    public GameCenterHorizontalPresenter(@NotNull GameCenterHorizontalContract$Model gameCenterHorizontalContract$Model, @NotNull GameCenterHorizontalContract$View gameCenterHorizontalContract$View) {
        Intrinsics.checkNotNullParameter(gameCenterHorizontalContract$Model, "model");
        Intrinsics.checkNotNullParameter(gameCenterHorizontalContract$View, "rootView");
        super(gameCenterHorizontalContract$Model, gameCenterHorizontalContract$View);
    }

    public final int getMType() {
        return this.mType;
    }

    public final void setMType(int i) {
        this.mType = i;
    }

    public final int getBookMarkId() {
        return this.bookMarkId;
    }

    public final void setBookMarkId(int i) {
        this.bookMarkId = i;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.GAME_BOOK_MARK_ID, 0);
        }
        this.bookMarkId = i;
        i = 5;
        if (intent != null) {
            i = intent.getIntExtra("type", 5);
        }
        this.mType = i;
        if (intent != null) {
            intent = intent.getStringExtra(ApiConstant.GAME_TITLE);
            if (intent != null) {
                this.name = intent;
                ((GameCenterHorizontalContract$View) this.mRootView).updateTitle(this.name);
                initFragment(getType());
            }
        }
        intent = "";
        this.name = intent;
        ((GameCenterHorizontalContract$View) this.mRootView).updateTitle(this.name);
        initFragment(getType());
    }

    private final void initFragment(int i) {
        if (i == 5) {
            ((GameCenterHorizontalContract$View) this.mRootView).showBigIconFragment(this.bookMarkId);
        } else {
            ((GameCenterHorizontalContract$View) this.mRootView).showSmallIconFragment(this.bookMarkId);
        }
    }

    public final int getType() {
        return this.mType;
    }
}
