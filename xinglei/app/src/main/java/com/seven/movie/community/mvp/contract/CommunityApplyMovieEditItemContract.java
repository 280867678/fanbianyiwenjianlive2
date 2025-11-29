package com.seven.movie.community.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.mvp.IPageView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract;", "", ExifInterface.TAG_MODEL, "View", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface CommunityApplyMovieEditItemContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "setEditOperation", "", "hEditHelper", "Lcom/seven/movie/common/helper/HEditNewHelper;", "showDeleteSuccess", "showItemSelectState", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface View extends IPageView {
        void setEditOperation(@Nullable HEditNewHelper hEditNewHelper);

        void showDeleteSuccess();

        void showItemSelectState();
    }
}
