package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IView;

public interface LVideoContract$View extends IView {
    void showBackView(boolean z);

    void showUpload(boolean z);

    void videoResume();
}
