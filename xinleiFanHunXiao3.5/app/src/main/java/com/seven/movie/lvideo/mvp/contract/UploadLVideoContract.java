package com.seven.movie.lvideo.mvp.contract;

import android.graphics.Bitmap;
import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenResponse;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import com.slzhibo.library.analytics.AopConstants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import okhttp3.MultipartBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract;", "", ExifInterface.TAG_MODEL, "View", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public interface UploadLVideoContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\u0003H&J\u001a\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$Model;", "Lcom/jess/arms/mvp/IModel;", "getToken", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/lvideo/bean/UploadTokenResponse;", "path", "", "file", "Lokhttp3/MultipartBody$Part;", "queryHotShortVideoTagList", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/lvideo/mvp/model/entity/TagBean;", "videoTitleCheck", "title", "Lcom/seven/movie/commonservice/lvideo/bean/TitleCheckBean;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<UploadTokenResponse> getToken(@NotNull String str, @NotNull MultipartBody.Part part);

        @NotNull
        Observable<BaseRep<List<TagBean>>> queryHotShortVideoTagList();

        @NotNull
        Observable<BaseRep<?>> videoTitleCheck(@NotNull TitleCheckBean titleCheckBean);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH&J\u001e\u0010\u0017\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00192\u0006\u0010\u001a\u001a\u00020\u0007H&J \u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000eH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000eH&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000eH&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0005H&J\u0018\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001a\u001a\u00020\u0007H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0005H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u000eH&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0005H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0005H&¨\u0006."}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$View;", "Lcom/jess/arms/mvp/IView;", "agreeExplanation", "", "agree", "", "canDownload", "", "getBitmap", "Landroid/graphics/Bitmap;", "getEndreeTime", "getPrice", "getStartFreeTime", "getVideoTitle", "", "getVodTagNames", "Ljava/util/ArrayList;", "Lcom/seven/movie/lvideo/mvp/model/entity/TagBean;", "Lkotlin/collections/ArrayList;", "isSetPrice", "isSet", "setCutVideo", "videoUrl", "setHotLabel", "tags", "", "type", "setMovieDuration", AopConstants.TIME_KEY, "minDuration", "maxDuration", "setPriceInfo", "priceInfo", "setPriceInfoThree", "setPriceInfoTwo", "setSubmitEnable", "enable", "setTips", "uploadInfoConfig", "Lcom/seven/movie/commonservice/lvideo/bean/UploadInfoConfig;", "showAgreeView", "show", "showConfigInfo", "text", "showPrice", "showThreeText", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface View extends IView {
        void agreeExplanation(boolean z);

        int canDownload();

        @NotNull
        Bitmap getBitmap();

        int getEndreeTime();

        int getPrice();

        int getStartFreeTime();

        @NotNull
        String getVideoTitle();

        @NotNull
        ArrayList<TagBean> getVodTagNames();

        void isSetPrice(boolean z);

        void setCutVideo(@Nullable String str);

        void setHotLabel(@NotNull List<? extends TagBean> list, int i);

        void setMovieDuration(int i, int i2, int i3);

        void setPriceInfo(@NotNull String str);

        void setPriceInfoThree(@NotNull String str);

        void setPriceInfoTwo(@NotNull String str);

        void setSubmitEnable(boolean z);

        void setTips(@NotNull UploadInfoConfig uploadInfoConfig, int i);

        void showAgreeView(boolean z);

        void showConfigInfo(@NotNull String str);

        void showPrice(boolean z);

        void showThreeText(boolean z);
    }
}
