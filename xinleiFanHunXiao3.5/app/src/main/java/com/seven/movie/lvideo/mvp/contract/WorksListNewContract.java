package com.seven.movie.lvideo.mvp.contract;

import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.p051ms.banner.view.BannerViewPager;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import java.util.List;

/* loaded from: classes14.dex */
public interface WorksListNewContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        BannerViewPager getBannerViewPager();

        void setBarProgress(int i);

        void setData(UploadTask uploadTask);

        void setStatus(boolean z, boolean z2);

        void setSuccess();

        void setViewPager(List<Fragment> list, String[] strArr);

        void showUploadView(boolean z);
    }
}
