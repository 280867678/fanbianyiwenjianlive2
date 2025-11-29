package com.seven.movie.commonservice.ad.service;

import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import retrofit2.http.Body;

/* loaded from: classes10.dex */
public interface ADModelService extends ModelService {
    void loadAdData(ObservableTransformer observableTransformer, NetModelCallback<PBootADs> netModelCallback);

    void loadSelectNotice(ObservableTransformer observableTransformer, NetModelCallback netModelCallback);

    Observable<BaseRep<List<PBootADs>>> queryBootads(@Body BaseReq<Integer> baseReq);
}
