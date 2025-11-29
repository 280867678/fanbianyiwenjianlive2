package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes13.dex */
public interface LVideoDetaiContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<LVideoPage>>> queryNextPage(String str, BasePageReq basePageReq);
    }

    /* loaded from: classes14.dex */
    public interface View extends IPageLVideoView {
        void onBack();

        @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
        void selectPos(int i);
    }
}
