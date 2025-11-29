package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVideoDetaiModel extends HBaseModel implements LVideoDetaiContract.Model {
    @Inject
    public LVideoDetaiModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract.Model
    public Observable<BaseRep<List<LVideoPage>>> queryNextPage(String str, BasePageReq basePageReq) {
        if (str.equals("worksVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).worksVideoList(basePageReq);
        }
        if (str.equals("likesVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).likesVideoList(basePageReq);
        }
        if (str.equals("tagVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).tagVideoList(basePageReq);
        }
        if (str.equals("queryShortRank")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShortRank(basePageReq);
        }
        if (str.equals("queryUserUploadArea")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryUserUploadArea(basePageReq);
        }
        if (str.equals("uploadVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).uploadVideoList(basePageReq);
        }
        if (str.equals("shortVideoBuy")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).buyShortVideoList(basePageReq);
        }
        if (str.equals("searchShortVodOptScoll")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchShortVodOptScoll(basePageReq);
        }
        return null;
    }
}
