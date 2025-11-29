package com.seven.movie.game.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.game.bean.GameBookMarkp;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract;", "", ExifInterface.TAG_MODEL, "View", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public interface GameCenterSecondListContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$View;", "Lcom/jess/arms/mvp/IView;", "initFragment", "", "datas", "", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkp;", "id", "", "position", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface View extends IView {
        void initFragment(@Nullable List<GameBookMarkp> list, int i, int i2);
    }
}
