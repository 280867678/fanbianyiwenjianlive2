package com.seven.movie.player.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.player.mvp.model.entity.rep.PHotSearch;
import com.seven.movie.player.mvp.model.entity.rep.SearchTypeBean;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import com.seven.movie.player.mvp.model.entity.req.QActress;
import com.seven.movie.player.mvp.model.entity.req.QVideo;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes3.dex */
public interface IVideoModel extends IModel {
    Observable<BaseRep<PVideoAddr>> getPlayAddr(Integer num);

    Observable<BaseRep<List<PBootADs>>> queryBootads(Integer num);

    Observable<BaseRep<List<PActress>>> queryFemaleByModuleParams(BasePageReq basePageReq);

    Observable<BaseRep<List<PActress>>> queryFemaleByParams(BasePageReq<AvQueryBean> basePageReq);

    Observable<BaseRep<List<PVideoPage>>> queryHomePage(BasePageReq<QVideo> basePageReq);

    Observable<BaseRep<List<PVideoPage>>> queryHomeRankPage(BasePageReq<Integer> basePageReq);

    Observable<BaseRep<PHotSearch>> queryHotSearch(Integer num);

    Observable<BaseRep<PCollect>> queryLikes(Likeq likeq);

    Observable<BaseRep<List<PVideoPage>>> queryVodByFemaleId(BasePageReq<QActress> basePageReq);

    Observable recommendType(Integer num);

    Observable<BaseRep<List<String>>> searchByContent(BasePageReq basePageReq);

    Observable<BaseRep<PVideoDetail>> searchDetail(Integer num);

    Observable<BaseRep<List<SearchTypeBean>>> searchType(Integer num);
}
