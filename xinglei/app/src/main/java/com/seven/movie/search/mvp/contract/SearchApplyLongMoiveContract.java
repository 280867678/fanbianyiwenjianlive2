package com.seven.movie.search.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/search/mvp/contract/SearchApplyLongMoiveContract;", "", ExifInterface.TAG_MODEL, "View", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public interface SearchApplyLongMoiveContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/search/mvp/contract/SearchApplyLongMoiveContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/search/mvp/contract/SearchApplyLongMoiveContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "getRefreshTotalNumListener", "Lcom/seven/movie/commonres/listener/RefreshTotalNumListener;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface View extends IPageView {
        @Nullable
        RefreshTotalNumListener getRefreshTotalNumListener();
    }
}
