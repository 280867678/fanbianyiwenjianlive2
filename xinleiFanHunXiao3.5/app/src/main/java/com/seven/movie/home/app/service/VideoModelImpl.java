package com.seven.movie.home.app.service;

import com.common.use.util.ArrayUtils;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.hview.precache.PreVideoCache;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.player.bean.PreVideo;
import com.seven.movie.home.mvp.model.api.Api;
import java.util.List;

/* loaded from: classes12.dex */
public class VideoModelImpl extends HModelService {
    public void queryGifAddrs(List<Integer> list, final BizCallback<List<String>> bizCallback) {
        List<Integer> filterData = PreVideoCache.INSTANCE.filterData(list);
        if (!ArrayUtils.isEmpty(filterData)) {
            ((Api) getApi(Api.class)).queryGifAddrs(convertReq(filterData)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<PreVideo>>() { // from class: com.seven.movie.home.app.service.VideoModelImpl.1
                public void onSuccessHandler(List<PreVideo> list2) throws Exception {
                    PreVideoCache.INSTANCE.putData(list2);
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onSuccess();
                    }
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    super.onErrorHandlerCode(str);
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onError(str);
                    }
                }
            });
        }
    }
}
