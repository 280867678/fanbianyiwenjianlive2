package com.seven.movie.game.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract;", "", ExifInterface.TAG_MODEL, "View", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public interface GameCenterHorizontalContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/seven/movie/game/mvp/contract/GameCenterHorizontalContract$View;", "Lcom/jess/arms/mvp/IView;", "showBigIconFragment", "", "id", "", "showSmallIconFragment", "updateTitle", "title", "", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface View extends IView {
        void showBigIconFragment(int i);

        void showSmallIconFragment(int i);

        void updateTitle(@NotNull String str);
    }
}
