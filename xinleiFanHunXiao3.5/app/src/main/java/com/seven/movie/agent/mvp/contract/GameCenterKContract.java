package com.seven.movie.agent.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/agent/mvp/contract/GameCenterKContract;", "", ExifInterface.TAG_MODEL, "View", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public interface GameCenterKContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\bH&J\u0016\u0010\u0011\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$View;", "Lcom/jess/arms/mvp/IView;", "addGameHistoryListData", "", "data", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", "addTitleData", "getItemNum", "", "getPostiion", "getTitleData", "", "hiddenDialog", "setCenterData", "setGameHistoryListData", "setPosition", "position", "setTitleData", "showDialog", "smoothMoveToTop", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface View extends IView {
        void addGameHistoryListData(@NotNull GameCenterListp gameCenterListp);

        void addTitleData(@NotNull GameCenterListp gameCenterListp);

        int getItemNum();

        int getPostiion();

        @NotNull
        List<GameCenterListp> getTitleData();

        void hiddenDialog();

        void setCenterData(@NotNull List<GameCenterListp> list);

        void setGameHistoryListData(@NotNull GameCenterListp gameCenterListp);

        void setPosition(int i);

        void setTitleData(@NotNull List<GameCenterListp> list);

        void showDialog();

        void smoothMoveToTop();
    }
}
