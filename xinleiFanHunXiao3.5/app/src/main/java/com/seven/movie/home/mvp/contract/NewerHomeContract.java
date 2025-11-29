package com.seven.movie.home.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.p051ms.banner.holder.BannerData;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/home/mvp/contract/NewerHomeContract;", "", ExifInterface.TAG_MODEL, "View", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public interface NewerHomeContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;", "Lcom/jess/arms/mvp/IModel;", "homepageTabList", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<List<HomePageTabRep>>> homepageTabList();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J,\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007H&J\u001e\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0003H&J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bH&¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;", "Lcom/jess/arms/mvp/IView;", "getCurrentItem", "", "setBannerData", "", "data", "", "Lcom/ms/banner/holder/BannerData;", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "titles", "", "setBannerShow", "show", "", "setMarqueeData", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "setPageData", "pageData", "Lcom/seven/movie/home/mvp/model/entity/rep/HomePageTabRep;", "selectPosition", "setPageSelect", "gameSelectPosition", "setSubTitle", "subTitle", "setUserInfo", "userName", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface View extends IView {
        int getCurrentItem();

        void setBannerData(@Nullable List<? extends BannerData<PBootADs>> list, @NotNull List<String> list2);

        void setBannerShow(boolean z);

        void setMarqueeData(@Nullable List<? extends SessionNotice> list);

        void setPageData(@NotNull List<HomePageTabRep> list, int i);

        void setPageSelect(int i);

        void setSubTitle(@Nullable String str);

        void setUserInfo(@Nullable String str);
    }
}
