package com.seven.movie.user.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.user.mvp.model.entity.rep.EditingSkillp;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/EditingSkillContract;", "", ExifInterface.TAG_MODEL, "View", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public interface EditingSkillContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/EditingSkillContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryEditCreateList", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/user/mvp/model/entity/rep/EditingSkillp;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<List<EditingSkillp>>> queryEditCreateList();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/EditingSkillContract$View;", "Lcom/jess/arms/mvp/IView;", "backViewToListView", "", "view", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "queryCrateListSuccess", "data", "", "Lcom/seven/movie/user/mvp/model/entity/rep/EditingSkillp;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface View extends IView {
        void backViewToListView(@NotNull UpPlayerVideoView upPlayerVideoView);

        void queryCrateListSuccess(@NotNull List<EditingSkillp> list);
    }
}
