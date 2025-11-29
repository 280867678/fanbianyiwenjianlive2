package com.seven.movie.user.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/FeedBackNewContract;", "", ExifInterface.TAG_MODEL, "View", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public interface FeedBackNewContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryQa", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/commonservice/user/bean/QuestionQAp;", "baseRep", "Lcom/seven/movie/commonservice/api/BasePageReq;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<List<QuestionQAp>>> queryQa(@NotNull BasePageReq<?> basePageReq);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH&J\u0018\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\bH&¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$View;", "Lcom/jess/arms/mvp/IView;", "isShowQuestion", "", "show", "", "setData", "datas", "", "Lcom/seven/movie/commonres/entity/MyListBean;", "setFeedBackHistoryRedPoint", "num", "", "setFeedBackOrder", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "setQuestionData", "Lcom/seven/movie/commonservice/user/bean/QuestionQAp;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface View extends IView {
        void isShowQuestion(boolean z);

        void setData(@Nullable List<? extends MyListBean> list);

        void setFeedBackHistoryRedPoint(int i);

        void setFeedBackOrder(@NotNull List<FeedBackHistoryPageInfo> list);

        void setQuestionData(@Nullable List<? extends QuestionQAp> list);
    }
}
