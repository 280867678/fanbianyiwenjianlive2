package com.seven.movie.commonservice.share.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.ObservableTransformer;

public interface ShareModelService extends ModelService {
    void queryShareAddr(ObservableTransformer observableTransformer, NetModelCallback<Sharep> netModelCallback);
}
