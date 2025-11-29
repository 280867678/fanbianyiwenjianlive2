package com.seven.movie.user.mvp.contract;

import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.widget.C1065j;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract;", "", ExifInterface.TAG_MODEL, "View", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public interface FeedBackDetail2Contract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$Model;", "Lcom/jess/arms/mvp/IModel;", "submitFeedBack", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "feedbackq", "Lcom/seven/movie/commonservice/user/bean/Feedbackq;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<Boolean>> submitFeedBack(@NotNull Feedbackq feedbackq);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\nH&J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\nH&¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$View;", "Lcom/jess/arms/mvp/IView;", "getEtUserFeedBackText", "", "getFrameLayout", "Landroid/widget/FrameLayout;", "getPostfile", "", "Lcom/seven/movie/commonres/entity/PostFile;", "hiddenNewLoading", "", "refreshBtn", "enable", "", "setExampleHeaderView", "setPhoneMedia", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", C1065j.f695d, "title", "showNewLoading", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface View extends IView {
        @NotNull
        String getEtUserFeedBackText();

        @NotNull
        FrameLayout getFrameLayout();

        @Nullable
        List<PostFile> getPostfile();

        void hiddenNewLoading();

        void refreshBtn(boolean z);

        void setExampleHeaderView();

        void setPhoneMedia(@NotNull PhoneMedia phoneMedia);

        void setTitle(@NotNull String str);

        void showNewLoading();
    }
}
