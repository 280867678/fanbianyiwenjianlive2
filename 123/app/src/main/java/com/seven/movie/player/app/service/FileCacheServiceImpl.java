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
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import com.seven.movie.net.global.CryptoHelper;
import com.seven.movie.player.app.service.FileCacheServiceImpl;
import com.seven.movie.player.mvp.model.api.Api;
import com.seven.movie.player.mvp.model.entity.req.SearchLikeRep;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

@Route(name = "推荐数据", path = RouterHub.SearchComponent.SEARCH_LIKE_SERVICE)
/* loaded from: classes2.dex */
public class FileCacheServiceImpl extends HModelService implements FileCacheService {
    private static final String LIKE_HEADER = "search_like_";
    private List<Thread> threads = new ArrayList();
    private int retryCount = 0;
    AppComponent appComponent = ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp());

    @Override // com.seven.movie.commonservice.lvideo.service.FileCacheService
    public void searchLike(@NotNull final BasePageReq<QVideoInfo> basePageReq, boolean z, @NotNull ObservableTransformer observableTransformer, @NotNull final NetModelCallback<List<PVideoPage>> netModelCallback) {
        if (z) {
            ((Api) this.appComponent.repositoryManager().obtainRetrofitService(Api.class)).searchOptLikeNew(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<PVideoPage>>() { // from class: com.seven.movie.player.app.service.FileCacheServiceImpl.1
                public void onSuccessHandler(List<PVideoPage> list) throws Exception {
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onSuccess(list);
                    }
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    super.onErrorHandlerCode(str);
                    NetModelCallback netModelCallback2 = netModelCallback;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onFail(str);
                    }
                }
            });
        } else {
            ((Api) this.appComponent.repositoryManager().obtainRetrofitService(Api.class)).searchOpLike(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.player.app.service.FileCacheServiceImpl.2
                public void onSuccessHandler(String str) {
                    new DownloadZip(str, String.valueOf(((QVideoInfo) basePageReq.data).getVodId())).fetchFile(new AnonymousClass1());
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: com.seven.movie.player.app.service.FileCacheServiceImpl$2$1  reason: invalid class name */
                /* loaded from: classes2.dex */
                public class AnonymousClass1 implements BizCallback<String> {
                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onError() {
                        BizCallback.CC.$default$onError(this);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onError(int i) {
                        BizCallback.CC.$default$onError(this, i);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onProgress() {
                        BizCallback.CC.$default$onProgress(this);
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public /* synthetic */ void onSuccess() {
                        BizCallback.CC.$default$onSuccess(this);
                    }

                    AnonymousClass1() {
                    }

                    public void onSuccess(final String str) {
                        Log.i("FCS", "onSuccess:" + str);
                        Activity topActivity = AppManager.getAppManager().getTopActivity();
                        AnonymousClass2 r1 = AnonymousClass2.this;
                        final BasePageReq basePageReq = basePageReq;
                        final NetModelCallback netModelCallback = netModelCallback;
                        topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.player.app.service.-$$Lambda$FileCacheServiceImpl$2$1$20p77HzGLR_OTT6kM5rfjiKnM_w
                            @Override // java.lang.Runnable
                            public final void run() {
                                FileCacheServiceImpl.AnonymousClass2.AnonymousClass1.this.lambda$onSuccess$0$FileCacheServiceImpl$2$1(str, basePageReq, netModelCallback);
                            }
                        });
                    }

                    public /* synthetic */ void lambda$onSuccess$0$FileCacheServiceImpl$2$1(String str, BasePageReq basePageReq, NetModelCallback netModelCallback) {
                        T t;
                        BaseRep baseRep = (BaseRep) GsonUtils.fromJson(str, new TypeToken<BaseRep<SearchLikeRep>>() { // from class: com.seven.movie.player.app.service.FileCacheServiceImpl.2.1.1
                        }.getType());
                        if (baseRep != null && baseRep.isSuccess() && (t = baseRep.data) != 0) {
                            FileCacheServiceImpl.this.lambda$handelData$0$FileCacheServiceImpl((SearchLikeRep) t, basePageReq, netModelCallback);
                        }
                    }

                    @Override // com.seven.movie.commonservice.common.BizCallback
                    public void onError(final String str) {
                        Activity topActivity = AppManager.getAppManager().getTopActivity();
                        final NetModelCallback netModelCallback = netModelCallback;
                        topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.player.app.service.-$$Lambda$FileCacheServiceImpl$2$1$eDzfjqLRDcoGa-BgdALlHMO37Ko
                            @Override // java.lang.Runnable
                            public final void run() {
                                NetModelCallback.this.onFail(str);
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.FileCacheService
    public void searchPostsContent(@NotNull int i, @NotNull String str, @NotNull ObservableTransformer observableTransformer, @NotNull NetModelCallback<String> netModelCallback) {
        new DownloadZip(str, String.valueOf(i)).fetchFile(new AnonymousClass3(netModelCallback));
    }

    /* renamed from: com.seven.movie.player.app.service.FileCacheServiceImpl$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass3 implements BizCallback<String> {
        final /* synthetic */ NetModelCallback val$callBack;

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onError() {
            BizCallback.CC.$default$onError(this);
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onError(int i) {
            BizCallback.CC.$default$onError(this, i);
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onProgress() {
            BizCallback.CC.$default$onProgress(this);
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onSuccess() {
            BizCallback.CC.$default$onSuccess(this);
        }

        AnonymousClass3(NetModelCallback netModelCallback) {
            this.val$callBack = netModelCallback;
        }

        public void onSuccess(final String str) {
            Activity topActivity = AppManager.getAppManager().getTopActivity();
            final NetModelCallback netModelCallback = this.val$callBack;
            topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.player.app.service.-$$Lambda$FileCacheServiceImpl$3$CU2muTcsGJ0ludXTP7KR4sw0X-o
                @Override // java.lang.Runnable
                public final void run() {
                    NetModelCallback.this.onSuccess(str);
                }
            });
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public void onError(final String str) {
            Activity topActivity = AppManager.getAppManager().getTopActivity();
            final NetModelCallback netModelCallback = this.val$callBack;
            topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.player.app.service.-$$Lambda$FileCacheServiceImpl$3$pAxvYEN73zlo32JCgRMQsZXAalE
                @Override // java.lang.Runnable
                public final void run() {
                    NetModelCallback.this.onFail(str);
                }
            });
        }
    }

    private void handelData(final SearchLikeRep searchLikeRep, final BasePageReq<QVideoInfo> basePageReq, final NetModelCallback<List<PVideoPage>> netModelCallback) {
        AppManager.getAppManager().getTopActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.player.app.service.-$$Lambda$FileCacheServiceImpl$RQla5CTsii0ilt0Ta7-w-dUt94M
            @Override // java.lang.Runnable
            public final void run() {
                FileCacheServiceImpl.this.lambda$handelData$0$FileCacheServiceImpl(searchLikeRep, basePageReq, netModelCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleList */
    public void lambda$handelData$0$FileCacheServiceImpl(SearchLikeRep searchLikeRep, BasePageReq<QVideoInfo> basePageReq, NetModelCallback<List<PVideoPage>> netModelCallback) {
        ArrayList arrayList = new ArrayList();
        if (searchLikeRep == null) {
            netModelCallback.onSuccess(arrayList);
        } else if (basePageReq.getData().isOnlySame()) {
            netModelCallback.onSuccess(handleList(searchLikeRep.getResultumber(), basePageReq));
        } else {
            netModelCallback.onSuccess(handleList(searchLikeRep.getResult(), basePageReq));
        }
    }

    private List<PVideoPage> handleList(List<PVideoPage> list, BasePageReq<QVideoInfo> basePageReq) {
        ArrayList arrayList = new ArrayList();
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
        return LIKE_HEADER + Md5Utils.to32Str(str);
    }

    private String decryptBody(String str, String str2) throws Exception {
        return new CryptoHelper().decryptBodyWithIV(str, Md5Utils.to16Str(str2));
    }

    private String test() throws Exception {
        return decryptBody("9rWcXt3hL27IOS2PdV0FFy4UoXpY9aHXpf5Y8qPt87M=", "abcdesf");
    }

    @Override // com.seven.movie.commonservice.lvideo.service.FileCacheService
    public void destroy() {
        for (Thread thread : this.threads) {
            thread.interrupt();
        }
        this.threads.clear();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.FileCacheService
    public void searchContent(@NotNull String str, @NotNull ObservableTransformer observableTransformer, @NotNull NetModelCallback<String> netModelCallback) {
        new DownloadZip(str, "").fetchFile(new AnonymousClass4(str, netModelCallback));
    }

    /* renamed from: com.seven.movie.player.app.service.FileCacheServiceImpl$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass4 implements BizCallback<String> {
        final /* synthetic */ NetModelCallback val$callBack;
        final /* synthetic */ String val$url;

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onError() {
            BizCallback.CC.$default$onError(this);
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onError(int i) {
            BizCallback.CC.$default$onError(this, i);
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onProgress() {
            BizCallback.CC.$default$onProgress(this);
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public /* synthetic */ void onSuccess() {
            BizCallback.CC.$default$onSuccess(this);
        }

        AnonymousClass4(String str, NetModelCallback netModelCallback) {
            this.val$url = str;
            this.val$callBack = netModelCallback;
        }

        public void onSuccess(String str) {
            SessionManager.getDefault().putCommonCache(Md5Utils.MD5(this.val$url), new Gson().toJson(FileCacheServiceImpl.this.handleMap(str)));
            Activity topActivity = AppManager.getAppManager().getTopActivity();
            final NetModelCallback netModelCallback = this.val$callBack;
            topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.player.app.service.-$$Lambda$FileCacheServiceImpl$4$0iAYkKuiPG3m1xqx0I59ArQMQ7c
                @Override // java.lang.Runnable
                public final void run() {
                    NetModelCallback.this.onSuccess("");
                }
            });
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public void onError(final String str) {
            Activity topActivity = AppManager.getAppManager().getTopActivity();
            final NetModelCallback netModelCallback = this.val$callBack;
            topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.player.app.service.-$$Lambda$FileCacheServiceImpl$4$55SXQKKnRYH3mjbsKg16_eJsBvI
                @Override // java.lang.Runnable
                public final void run() {
                    NetModelCallback.this.onFail(str);
                }
            });
        }
    }

    public ArrayMap<String, String> handleMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayMap<>();
        }
        String[] split = str.replace(IOUtils.LINE_SEPARATOR_UNIX, "###").replace("\t", "&&&").split("###");
        ArrayMap<String, String> arrayMap = new ArrayMap<>();
        for (String str2 : split) {
            String[] split2 = str2.split("&&&");
            if (split2.length > 1) {
                arrayMap.put(split2[0], split2[1]);
            }
        }
        return arrayMap;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.FileCacheService
    @NotNull
    public ArrayMap<String, String> getSearchContentData() {
        String commonCache = SessionManager.getDefault().getCommonCache(Md5Utils.MD5(SessionManager.getDefault().getSessionBrand().getHotSearchKeyWordUrl()));
        if (!TextUtils.isEmpty(commonCache)) {
            return (ArrayMap) new Gson().fromJson(commonCache, (Class<Object>) ArrayMap.class);
        }
        return null;
    }
}
