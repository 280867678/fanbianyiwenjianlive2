package com.seven.movie.lvideo.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract;", "", ExifInterface.TAG_MODEL, "View", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public interface UploadVideoContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "setEditOperation", "", "editOperation", "Lcom/seven/movie/common/view/HEditListView$IEditOperation;", "showDeleteSuccess", "showItemSelectState", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface View extends IPageView {
        void setEditOperation(@NotNull HEditListView.IEditOperation iEditOperation);

        void showDeleteSuccess();

        void showItemSelectState();
    }
}
