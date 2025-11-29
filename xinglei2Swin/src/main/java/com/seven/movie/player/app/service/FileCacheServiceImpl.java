package com.seven.movie.player.app.service;

import android.app.Activity;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.GsonUtils;
import com.common.use.util.Md5Utils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import com.seven.movie.net.global.CryptoHelper;
import com.seven.movie.player.mvp.model.api.Api;
import com.seven.movie.player.mvp.model.entity.req.SearchLikeRep;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

@Route(name = "推荐数据", path = "/search_like/service/SearchLikeService")
public class FileCacheServiceImpl extends HModelService implements FileCacheService {
    private static final String LIKE_HEADER = "search_like_";
    AppComponent appComponent = ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp());
    private int retryCount = 0;
    private List<Thread> threads = new ArrayList();

    public void searchLike(@NotNull final BasePageReq<QVideoInfo> basePageReq, boolean z, @NotNull ObservableTransformer observableTransformer, @NotNull final NetModelCallback<List<PVideoPage>> netModelCallback) {
        Class cls = Api.class;
        if (z) {
            ((Api) this.appComponent.repositoryManager().obtainRetrofitService(cls)).searchOptLikeNew(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<PVideoPage>>() {
                public void onSuccessHandler(List<PVideoPage> list) throws Exception {
                    NetModelCallback netModelCallback = netModelCallback;
                    if (netModelCallback != null) {
                        netModelCallback.onSuccess(list);
                    }
                }

                public void onErrorHandlerCode(String str) {
                    super.onErrorHandlerCode(str);
                    NetModelCallback netModelCallback = netModelCallback;
                    if (netModelCallback != null) {
                        netModelCallback.onFail(str);
                    }
                }
            });
        } else {
            ((Api) this.appComponent.repositoryManager().obtainRetrofitService(cls)).searchOpLike(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
                public void onSuccessHandler(String str) {
                    new DownloadZip(str, String.valueOf(((QVideoInfo) basePageReq.data).getVodId())).fetchFile(new BizCallback<String>() {
                        public /* synthetic */ void onError() {
                            -CC.$default$onError(this);
                        }

                        public /* synthetic */ void onError(int i) {
                            -CC.$default$onError(this, i);
                        }

                        public /* synthetic */ void onProgress() {
                            -CC.$default$onProgress(this);
                        }

                        public /* synthetic */ void onSuccess() {
                            -CC.$default$onSuccess(this);
                        }

                        public void onSuccess(String str) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("onSuccess:");
                            stringBuilder.append(str);
                            Log.i("FCS", stringBuilder.toString());
                            Activity topActivity = AppManager.getAppManager().getTopActivity();
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            topActivity.runOnUiThread(new -$$Lambda$FileCacheServiceImpl$2$1$20p77HzGLR_OTT6kM5rfjiKnM_w(this, str, basePageReq, netModelCallback));
                        }

                        public /* synthetic */ void lambda$onSuccess$0$FileCacheServiceImpl$2$1(String str, BasePageReq basePageReq, NetModelCallback netModelCallback) {
                            BaseRep baseRep = (BaseRep) GsonUtils.fromJson(str, new TypeToken<BaseRep<SearchLikeRep>>() {
                            }.getType());
                            if (baseRep != null && baseRep.isSuccess()) {
                                str = baseRep.data;
                                if (str != null) {
                                    FileCacheServiceImpl.this.handleList((SearchLikeRep) str, basePageReq, netModelCallback);
                                }
                            }
                        }

                        public void onError(String str) {
                            AppManager.getAppManager().getTopActivity().runOnUiThread(new -$$Lambda$FileCacheServiceImpl$2$1$eDzfjqLRDcoGa-BgdALlHMO37Ko(netModelCallback, str));
                        }
                    });
                }
            });
        }
    }

    public void searchPostsContent(@NotNull int i, @NotNull String str, @NotNull ObservableTransformer observableTransformer, @NotNull final NetModelCallback<String> netModelCallback) {
        new DownloadZip(str, String.valueOf(i)).fetchFile(new BizCallback<String>() {
            public /* synthetic */ void onError() {
                -CC.$default$onError(this);
            }

            public /* synthetic */ void onError(int i) {
                -CC.$default$onError(this, i);
            }

            public /* synthetic */ void onProgress() {
                -CC.$default$onProgress(this);
            }

            public /* synthetic */ void onSuccess() {
                -CC.$default$onSuccess(this);
            }

            public void onSuccess(String str) {
                AppManager.getAppManager().getTopActivity().runOnUiThread(new -$$Lambda$FileCacheServiceImpl$3$CU2muTcsGJ0ludXTP7KR4sw0X-o(netModelCallback, str));
            }

            public void onError(String str) {
                AppManager.getAppManager().getTopActivity().runOnUiThread(new -$$Lambda$FileCacheServiceImpl$3$pAxvYEN73zlo32JCgRMQsZXAalE(netModelCallback, str));
            }
        });
    }

    private void handelData(SearchLikeRep searchLikeRep, BasePageReq<QVideoInfo> basePageReq, NetModelCallback<List<PVideoPage>> netModelCallback) {
        AppManager.getAppManager().getTopActivity().runOnUiThread(new -$$Lambda$FileCacheServiceImpl$RQla5CTsii0ilt0Ta7-w-dUt94M(this, searchLikeRep, basePageReq, netModelCallback));
    }

    public /* synthetic */ void lambda$handelData$0$FileCacheServiceImpl(SearchLikeRep searchLikeRep, BasePageReq basePageReq, NetModelCallback netModelCallback) {
        handleList(searchLikeRep, basePageReq, netModelCallback);
    }

    private void handleList(SearchLikeRep searchLikeRep, BasePageReq<QVideoInfo> basePageReq, NetModelCallback<List<PVideoPage>> netModelCallback) {
        ArrayList arrayList = new ArrayList();
        if (searchLikeRep == null) {
            netModelCallback.onSuccess(arrayList);
            return;
        }
        if (((QVideoInfo) basePageReq.getData()).isOnlySame()) {
            netModelCallback.onSuccess(handleList(searchLikeRep.getResultumber(), basePageReq));
        } else {
            netModelCallback.onSuccess(handleList(searchLikeRep.getResult(), basePageReq));
        }
    }

    private List<PVideoPage> handleList(List<PVideoPage> list, BasePageReq<QVideoInfo> basePageReq) {
        List<PVideoPage> arrayList = new ArrayList();
        int currentPage = basePageReq.getCurrentPage() * basePageReq.getPageSize();
        int currentPage2 = ((basePageReq.getCurrentPage() + 1) * basePageReq.getPageSize()) - 1;
        if (list == null || currentPage >= list.size()) {
            return arrayList;
        }
        if (currentPage2 < list.size()) {
            return list.subList(currentPage, currentPage2);
        }
        return list.subList(currentPage, list.size());
    }

    private String getCacheFileName(String str) throws Exception {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(LIKE_HEADER);
        stringBuilder.append(Md5Utils.to32Str(str));
        return stringBuilder.toString();
    }

    private String decryptBody(String str, String str2) throws Exception {
        return new CryptoHelper().decryptBodyWithIV(str, Md5Utils.to16Str(str2));
    }

    private String test() throws Exception {
        return decryptBody("9rWcXt3hL27IOS2PdV0FFy4UoXpY9aHXpf5Y8qPt87M=", "abcdesf");
    }

    public void destroy() {
        for (Thread interrupt : this.threads) {
            interrupt.interrupt();
        }
        this.threads.clear();
    }

    public void searchContent(@NotNull final String str, @NotNull ObservableTransformer observableTransformer, @NotNull final NetModelCallback<String> netModelCallback) {
        new DownloadZip(str, "").fetchFile(new BizCallback<String>() {
            public /* synthetic */ void onError() {
                -CC.$default$onError(this);
            }

            public /* synthetic */ void onError(int i) {
                -CC.$default$onError(this, i);
            }

            public /* synthetic */ void onProgress() {
                -CC.$default$onProgress(this);
            }

            public /* synthetic */ void onSuccess() {
                -CC.$default$onSuccess(this);
            }

            public void onSuccess(String str) {
                SessionManager.getDefault().putCommonCache(Md5Utils.MD5(str), new Gson().toJson(FileCacheServiceImpl.this.handleMap(str)));
                AppManager.getAppManager().getTopActivity().runOnUiThread(new -$$Lambda$FileCacheServiceImpl$4$0iAYkKuiPG3m1xqx0I59ArQMQ7c(netModelCallback));
            }

            public void onError(String str) {
                AppManager.getAppManager().getTopActivity().runOnUiThread(new -$$Lambda$FileCacheServiceImpl$4$55SXQKKnRYH3mjbsKg16_eJsBvI(netModelCallback, str));
            }
        });
    }

    public ArrayMap<String, String> handleMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayMap();
        }
        Object obj = "###";
        Object obj2 = "&&&";
        str = str.replace(IOUtils.LINE_SEPARATOR_UNIX, obj).replace("\t", obj2).split(obj);
        ArrayMap<String, String> arrayMap = new ArrayMap();
        for (String split : str) {
            String[] split2 = split.split(obj2);
            if (split2.length > 1) {
                arrayMap.put(split2[0], split2[1]);
            }
        }
        return arrayMap;
    }

    @NotNull
    public ArrayMap<String, String> getSearchContentData() {
        Object commonCache = SessionManager.getDefault().getCommonCache(Md5Utils.MD5(SessionManager.getDefault().getSessionBrand().getHotSearchKeyWordUrl()));
        return !TextUtils.isEmpty(commonCache) ? (ArrayMap) new Gson().fromJson(commonCache, ArrayMap.class) : null;
    }
}
