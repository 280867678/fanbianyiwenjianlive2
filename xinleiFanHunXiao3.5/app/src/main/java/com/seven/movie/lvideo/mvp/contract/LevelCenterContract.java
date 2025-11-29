package com.seven.movie.lvideo.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract;", "", ExifInterface.TAG_MODEL, "View", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public interface LevelCenterContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;", "Lcom/jess/arms/mvp/IView;", "setBtnEnable", "", "boolean", "", "setData", "levelDataBean", "Lcom/seven/movie/commonservice/lvideo/bean/LevelDataBean;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface View extends IView {
        void setBtnEnable(boolean z);

        void setData(@Nullable LevelDataBean levelDataBean);
    }
}
