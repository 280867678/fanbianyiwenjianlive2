package com.seven.movie.player.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.player.mvp.model.entity.req.AddrParamReq;
import com.seven.movie.player.mvp.model.entity.req.DownAdressReq;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.model.entity.req.IsLikeReq;
import io.reactivex.Observable;
import java.util.List;

public interface HPlayerContract {

    public interface Model extends IModel {
        Observable<BaseRep> addHistory(HistoryInfoq historyInfoq);

        Observable<BaseRep<PVideoAddr>> getDownloadAddress(int i);

        Observable<BaseRep<List<PVideoAddr>>> getFcDownloadAddress(DownAdressReq downAdressReq);

        Observable<BaseRep<PVideoAddr>> getPlayAddress(AddressInfoq addressInfoq);

        Observable<BaseRep<PVideoAddr>> getPlayAddress(AddrParamReq addrParamReq);

        Observable<BaseRep<PVideoDetail>> getVideoDetail(int i);

        Observable<BaseRep<List<PBootADs>>> queryBootAds(int i);

        Observable<BaseRep<Sharep>> queryShareAddr(String str);

        Observable<BaseRep<List<VideoListBean>>> searchEpisodePage(PageParamReq pageParamReq);

        Observable<BaseRep> submitFeedBack(Feedbackq feedbackq);

        Observable<BaseRep> userIsLikeSet(IsLikeReq isLikeReq);
    }
}
