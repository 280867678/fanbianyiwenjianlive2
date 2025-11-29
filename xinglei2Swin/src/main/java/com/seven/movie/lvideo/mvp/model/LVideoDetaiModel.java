package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract$Model;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LVideoDetaiModel extends HBaseModel implements LVideoDetaiContract$Model {
    @Inject
    public LVideoDetaiModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<List<LVideoPage>>> queryNextPage(String str, BasePageReq basePageReq) {
        Class cls = Api.class;
        if (str.equals("worksVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).worksVideoList(basePageReq);
        }
        if (str.equals("likesVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).likesVideoList(basePageReq);
        }
        if (str.equals("tagVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).tagVideoList(basePageReq);
        }
        if (str.equals("queryShortRank")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).queryShortRank(basePageReq);
        }
        if (str.equals("queryUserUploadArea")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).queryUserUploadArea(basePageReq);
        }
        if (str.equals("uploadVideoList")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).uploadVideoList(basePageReq);
        }
        if (str.equals("shortVideoBuy")) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).buyShortVideoList(basePageReq);
        }
        return str.equals("searchShortVodOptScoll") != null ? ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).searchShortVodOptScoll(basePageReq) : null;
    }
}
