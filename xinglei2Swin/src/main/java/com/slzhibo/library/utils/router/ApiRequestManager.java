package com.slzhibo.library.utils.router;

import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.router.callbacks.AnchorAuthCallBack;
import io.reactivex.schedulers.Schedulers;

public class ApiRequestManager {

    private static class SingletonHolder {
        private static final ApiRequestManager INSTANCE = new ApiRequestManager();

        private SingletonHolder() {
        }
    }

    private ApiRequestManager() {
    }

    public static ApiRequestManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void onAnchorAuth(final AnchorAuthCallBack anchorAuthCallBack) {
        ApiRetrofit.getInstance().getApiService().getAnchorAuthService(new RequestParams().getUserIdParams()).map(new ServerResultFunction<AnchorEntity>() {
        }).onErrorResumeNext(new HttpResultFunction<AnchorEntity>() {
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<AnchorEntity>() {
            public void accept(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    AnchorAuthCallBack anchorAuthCallBack = anchorAuthCallBack;
                    if (anchorAuthCallBack != null) {
                        anchorAuthCallBack.onAnchorAuthCallBack(anchorEntity);
                    }
                }
            }
        });
    }
}
