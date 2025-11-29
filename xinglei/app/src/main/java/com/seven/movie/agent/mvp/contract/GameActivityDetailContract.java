package com.seven.movie.agent.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.game.bean.GameGiftDetailp;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract;", "", ExifInterface.TAG_MODEL, "View", "module_agent_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface GameActivityDetailContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_agent_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract$View;", "Lcom/jess/arms/mvp/IView;", "setData", "", "data", "Lcom/seven/movie/commonservice/game/bean/GameGiftDetailp;", "showEmpty", "show", "", "module_agent_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface View extends IView {
        void setData(@Nullable GameGiftDetailp gameGiftDetailp);

        void showEmpty(boolean z);
    }
}
