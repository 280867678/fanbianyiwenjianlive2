package com.seven.movie.player.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.player.mvp.contract.HPlayerContract.Model;
import com.seven.movie.player.mvp.model.api.Api;
import com.seven.movie.player.mvp.model.entity.req.AddrParamReq;
import com.seven.movie.player.mvp.model.entity.req.DownAdressReq;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.model.entity.req.IsLikeReq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class HPlayerModel extends HBaseModel implements Model {
    @Inject
    public HPlayerModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<PVideoDetail>> getVideoDetail(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchDetail(convertBaseReq(Integer.valueOf(i)));
    }

    public Observable<BaseRep<PVideoAddr>> getPlayAddress(AddressInfoq addressInfoq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPlayAddr(convertBaseReq(addressInfoq));
    }

    @Deprecated
    public Observable<BaseRep<PVideoAddr>> getPlayAddress(AddrParamReq addrParamReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getFcPlayAddr(convertBaseReq(addrParamReq));
    }

    public Observable<BaseRep<PVideoAddr>> getDownloadAddress(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getDownloadAddr(convertBaseReq(Integer.valueOf(i)));
    }

    public Observable<BaseRep<List<PVideoAddr>>> getFcDownloadAddress(DownAdressReq downAdressReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getFcDownloadAddr(convertBaseReq(downAdressReq));
    }

    public Observable<BaseRep<List<VideoListBean>>> searchEpisodePage(PageParamReq pageParamReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchEpisodePage(convertBaseReq(pageParamReq));
    }

    public Observable<BaseRep> submitFeedBack(Feedbackq feedbackq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).submitFeedback(convertBaseReq(feedbackq));
    }

    public Observable<BaseRep> addHistory(HistoryInfoq historyInfoq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).addHistory(convertBaseReq(historyInfoq));
    }

    public Observable<BaseRep<List<PBootADs>>> queryBootAds(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryBootads(convertBaseReq(Integer.valueOf(i)));
    }

    public Observable<BaseRep> userIsLikeSet(IsLikeReq isLikeReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userIsLikeSet(convertBaseReq(isLikeReq));
    }

    public Observable<BaseRep<Sharep>> queryShareAddr(String str) {
        return ((com.seven.movie.common.mvp.model.api.Api) this.mRepositoryManager.obtainRetrofitService(com.seven.movie.common.mvp.model.api.Api.class)).queryShareAddr(convertBaseReq(str));
    }
}
