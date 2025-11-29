package com.seven.movie.player.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.model.api.Api;
import com.seven.movie.player.mvp.model.entity.req.AddrParamReq;
import com.seven.movie.player.mvp.model.entity.req.DownAdressReq;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.model.entity.req.IsLikeReq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class HPlayerModel extends HBaseModel implements HPlayerContract.Model {
    @Inject
    public HPlayerModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep<PVideoDetail>> getVideoDetail(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchDetail(convertBaseReq(Integer.valueOf(i)));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep<PVideoAddr>> getPlayAddress(AddressInfoq addressInfoq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPlayAddr(convertBaseReq(addressInfoq));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    @Deprecated
    public Observable<BaseRep<PVideoAddr>> getPlayAddress(AddrParamReq addrParamReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getFcPlayAddr(convertBaseReq(addrParamReq));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep<PVideoAddr>> getDownloadAddress(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getDownloadAddr(convertBaseReq(Integer.valueOf(i)));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep<List<PVideoAddr>>> getFcDownloadAddress(DownAdressReq downAdressReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getFcDownloadAddr(convertBaseReq(downAdressReq));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep<List<VideoListBean>>> searchEpisodePage(PageParamReq pageParamReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchEpisodePage(convertBaseReq(pageParamReq));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep> submitFeedBack(Feedbackq feedbackq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).submitFeedback(convertBaseReq(feedbackq));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep> addHistory(HistoryInfoq historyInfoq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).addHistory(convertBaseReq(historyInfoq));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep<List<PBootADs>>> queryBootAds(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryBootads(convertBaseReq(Integer.valueOf(i)));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep> userIsLikeSet(IsLikeReq isLikeReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userIsLikeSet(convertBaseReq(isLikeReq));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.Model
    public Observable<BaseRep<Sharep>> queryShareAddr(String str) {
        return ((com.seven.movie.common.mvp.model.api.Api) this.mRepositoryManager.obtainRetrofitService(com.seven.movie.common.mvp.model.api.Api.class)).queryShareAddr(convertBaseReq(str));
    }
}
