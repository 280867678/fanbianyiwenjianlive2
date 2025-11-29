package com.seven.movie.imgsearch.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.imgsearch.mvp.model.entity.ImgSearchDomain;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract;", "", ExifInterface.TAG_MODEL, "View", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes13.dex */
public interface ImgSearchResultContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$Model;", "Lcom/jess/arms/mvp/IModel;", "querySearchImageDomain", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgSearchDomain;", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes13.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<ImgSearchDomain>> querySearchImageDomain();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/contract/ImgSearchResultContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes13.dex */
    public interface View extends IPageView {
    }
}
