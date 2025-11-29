package com.seven.movie.commonservice.content.service;

import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfoq;
import com.seven.movie.commonservice.content.bean.McnInfop;
import com.seven.movie.commonservice.content.bean.McnInfoq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;

/* loaded from: classes10.dex */
public interface ContentModelService extends ModelService {
    void addCollect(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback, Likeq likeq);

    void deleteCollect(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback, DeleteLikeq deleteLikeq);

    Observable<BaseRep<PCollect>> queryCollects(Likeq likeq);

    Observable<BaseRep<List<PActress>>> queryGirlList(BasePageReq basePageReq);

    Observable<BaseRep<List<PUpVideoPage>>> queryLongCollects(BasePageReq basePageReq);

    Observable<BaseRep<List<McnInfop>>> queryModulePage(BasePageReq<McnInfoq> basePageReq);

    void queryModuleUpInfo(ObservableTransformer observableTransformer, NetModelCallback<McnInfoDetailInfop> netModelCallback, McnInfoDetailInfoq mcnInfoDetailInfoq);

    Observable<BaseRep<List<PVideoPage>>> queryModuleVodInfoPage(BasePageReq<McnInfoDetailInfoq> basePageReq);
}
