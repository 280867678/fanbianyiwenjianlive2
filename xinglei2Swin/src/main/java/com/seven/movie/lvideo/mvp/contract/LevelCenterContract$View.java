package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;", "Lcom/jess/arms/mvp/IView;", "setBtnEnable", "", "boolean", "", "setData", "levelDataBean", "Lcom/seven/movie/commonservice/lvideo/bean/LevelDataBean;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface LevelCenterContract$View extends IView {
    void setBtnEnable(boolean z);

    void setData(@Nullable LevelDataBean levelDataBean);
}
