package com.seven.movie.lvideo.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract;", "", ExifInterface.TAG_MODEL, "View", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public interface SelectPicContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$View;", "Lcom/jess/arms/mvp/IView;", "setData", "", "list", "", "Lcom/seven/movie/lvideo/mvp/model/entity/UploadVideoInfo;", "setImageViewWidthHeight", "uploadVideoInfo", "setPosition", "position", "", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface View extends IView {
        void setData(@NotNull List<? extends UploadVideoInfo> list);

        void setImageViewWidthHeight(@NotNull UploadVideoInfo uploadVideoInfo);

        void setPosition(int i);
    }
}
