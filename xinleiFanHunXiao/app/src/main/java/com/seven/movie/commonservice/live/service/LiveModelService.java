package com.seven.movie.commonservice.live.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.bean.LiveConfigResponse;
import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public interface LiveModelService extends ModelService {
    void queryConfig(ObservableTransformer observableTransformer, NetModelCallback<LiveConfigResponse> netModelCallback);
}
