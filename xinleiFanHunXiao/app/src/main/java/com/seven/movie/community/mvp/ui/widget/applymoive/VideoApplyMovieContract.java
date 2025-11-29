package com.seven.movie.community.mvp.ui.widget.applymoive;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract;", "", "()V", ExifInterface.TAG_MODEL, "View", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class VideoApplyMovieContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "showApplyMovieCount", "", "count", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface View extends IPageView {
        void showApplyMovieCount(int i);
    }
}
