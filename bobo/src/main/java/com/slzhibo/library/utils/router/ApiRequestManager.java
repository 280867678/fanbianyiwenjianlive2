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
    private ApiRequestManager() {
    }

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final ApiRequestManager INSTANCE = new ApiRequestManager();

        private SingletonHolder() {
        }
    }

    public static ApiRequestManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void onAnchorAuth(final AnchorAuthCallBack anchorAuthCallBack) {
        ApiRetrofit.getInstance().getApiService().getAnchorAuthService(new RequestParams().getUserIdParams()).map(new ServerResultFunction<AnchorEntity>() {
            /* class com.slzhibo.library.utils.router.ApiRequestManager.AnonymousClass3 */
        }).onErrorResumeNext(new HttpResultFunction<AnchorEntity>() {
            /* class com.slzhibo.library.utils.router.ApiRequestManager.AnonymousClass2 */
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<AnchorEntity>() {
            /* class com.slzhibo.library.utils.router.ApiRequestManager.AnonymousClass1 */

            public void accept(AnchorEntity anchorEntity) {
                AnchorAuthCallBack anchorAuthCallBack;
                if (anchorEntity != null && (anchorAuthCallBack = anchorAuthCallBack) != null) {
                    anchorAuthCallBack.onAnchorAuthCallBack(anchorEntity);
                }
            }
        });
    }
}
