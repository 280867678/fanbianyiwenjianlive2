package com.seven.movie.community.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityContract;", "", ExifInterface.TAG_MODEL, "View", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public interface CommunityContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryActivityArea", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<List<CmtActivityArea>>> queryActivityArea();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityContract$View;", "Lcom/jess/arms/mvp/IView;", "setActivityAreaData", "", "list", "", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "pages", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes.dex */
    public interface View extends IView {
        void setActivityAreaData(@Nullable List<CmtActivityArea> list, @NotNull List<String> list2);
    }
}
