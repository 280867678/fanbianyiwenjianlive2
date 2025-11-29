package com.seven.movie.community.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityEditListContract;", "", ExifInterface.TAG_MODEL, "View", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public interface CommunityEditListContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J(\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00070\u00040\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$Model;", "Lcom/jess/arms/mvp/IModel;", "batchPostsDel", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "list", "", "queryAppPostsList", "Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<Integer>> batchPostsDel(@NotNull List<Integer> list);

        @NotNull
        Observable<BaseRep<List<PageEditRep>>> queryAppPostsList(@NotNull BasePageReq<Object> basePageReq);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\b\u0010\f\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\u0005H&¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "getRefreshTotalNumListener", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "setDataCount", "", "totalNum", "", "setEditOperation", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "", "showDeleteSuccess", "showItemSelectState", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface View extends IPageView {
        @Nullable
        RefreshTotalNumListener getRefreshTotalNumListener();

        void setDataCount(int i);

        void setEditOperation(@NotNull HEditHelper<Object> hEditHelper);

        void showDeleteSuccess();

        void showItemSelectState();
    }
}
