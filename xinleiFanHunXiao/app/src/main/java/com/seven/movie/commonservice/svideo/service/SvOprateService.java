package com.seven.movie.commonservice.svideo.service;

import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public interface SvOprateService extends ModelService {
    void subscribeUploader(ObservableTransformer observableTransformer, int i, NetModelCallback<String> netModelCallback);

    void unsubscribeUploader(ObservableTransformer observableTransformer, int i, NetModelCallback<String> netModelCallback);
}
