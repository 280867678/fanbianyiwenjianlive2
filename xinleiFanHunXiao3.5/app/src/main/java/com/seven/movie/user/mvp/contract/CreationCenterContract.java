package com.seven.movie.user.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.CreationInfo;
import com.seven.movie.user.mvp.model.entity.rep.MakeMoneyp;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/CreationCenterContract;", "", ExifInterface.TAG_MODEL, "View", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public interface CreationCenterContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/CreationCenterContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryHowMakeMoney", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/user/mvp/model/entity/rep/MakeMoneyp;", "baseRep", "Lcom/seven/movie/commonservice/api/BasePageReq;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<List<MakeMoneyp>>> queryHowMakeMoney(@NotNull BasePageReq<?> basePageReq);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/CreationCenterContract$View;", "Lcom/jess/arms/mvp/IView;", "setCreatorData", "", "datas", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonres/entity/MyListBean;", "Lkotlin/collections/ArrayList;", "setCreatorInfo", "data", "Lcom/seven/movie/commonservice/user/bean/CreationInfo;", "setCreatorList", "", "Lcom/seven/movie/user/mvp/model/entity/rep/MakeMoneyp;", "setNoRankCreationInfo", "showCreatorRank", "show", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface View extends IView {
        void setCreatorData(@NotNull ArrayList<MyListBean> arrayList);

        void setCreatorInfo(@NotNull CreationInfo creationInfo);

        void setCreatorList(@NotNull List<? extends MakeMoneyp> list);

        void setNoRankCreationInfo(@NotNull CreationInfo creationInfo);

        void showCreatorRank(boolean z);
    }
}
