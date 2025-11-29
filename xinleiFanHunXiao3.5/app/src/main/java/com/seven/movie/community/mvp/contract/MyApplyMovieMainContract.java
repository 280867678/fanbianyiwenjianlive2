package com.seven.movie.community.mvp.contract;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.p051ms.banner.view.BannerViewPager;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract;", "", ExifInterface.TAG_MODEL, "View", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public interface MyApplyMovieMainContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0005H&J(\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011H&J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\rH&¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;", "Lcom/jess/arms/mvp/IView;", "getBannerViewPager", "Lcom/ms/banner/view/BannerViewPager;", "setBarProgress", "", NotificationCompat.CATEGORY_PROGRESS, "", "setData", "uploadTask", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "setStatus", "isEdit", "", "setSuccess", "setViewPager", "mFragments", "", "Landroidx/fragment/app/Fragment;", "titles", "", "showUploadView", "show", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes.dex */
    public interface View extends IView {
        @Nullable
        BannerViewPager getBannerViewPager();

        void setBarProgress(int i);

        void setData(@Nullable UploadTask uploadTask);

        void setStatus(boolean z);

        void setSuccess();

        void setViewPager(@Nullable List<? extends Fragment> list, @Nullable List<String> list2);

        void showUploadView(boolean z);
    }
}
