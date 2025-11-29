package com.slzhibo.library.download;

import android.app.Dialog;
import android.text.TextUtils;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.NobilityDownLoadEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.MD5Utils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import okhttp3.ResponseBody;

public class NobilityDownLoadManager {
    private final String FILE_FORMAT;

    private NobilityDownLoadManager() {
        this.FILE_FORMAT = ".svga";
    }

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final NobilityDownLoadManager INSTANCE = new NobilityDownLoadManager();

        private SingletonHolder() {
        }
    }

    public static NobilityDownLoadManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void updateAnimOnlineAllRes() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<NobilityDownLoadEntity>>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass3 */
            }).onErrorResumeNext(new HttpResultFunction<List<NobilityDownLoadEntity>>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass2 */
            }).retryWhen(new RetryWithDelayUtils(3, 5)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<List<NobilityDownLoadEntity>>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass1 */

                public void accept(List<NobilityDownLoadEntity> list) {
                    if (!(list == null || list.isEmpty())) {
                        for (NobilityDownLoadEntity nobilityDownLoadEntity : list) {
                            if (NobilityDownLoadManager.this.isDownloadFile(nobilityDownLoadEntity.type) && !TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                                NobilityDownLoadManager.this.downloadFile(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, NobilityDownLoadManager.this.getDESEncryptFileName(nobilityDownLoadEntity.type));
                            }
                        }
                    }
                }
            });
        }
    }

    public void updateAnimOnlineSingleRes(final int i) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<NobilityDownLoadEntity>>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass5 */
            }).flatMap(new Function(i) {
                /* class com.slzhibo.library.download.$$Lambda$NobilityDownLoadManager$0GaCd05hPkymccpqvahYdvnjPyI */
                private final /* synthetic */ int f$1;

                {
                    this.f$1 = r2;
                }

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return NobilityDownLoadManager.this.lambda$updateAnimOnlineSingleRes$0$NobilityDownLoadManager(this.f$1, (List) obj);
                }
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<NobilityDownLoadEntity>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass4 */

                public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
                    if (nobilityDownLoadEntity != null && NobilityDownLoadManager.this.isDownloadFile(nobilityDownLoadEntity.type) && nobilityDownLoadEntity.type == i && !TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                        NobilityDownLoadManager.this.downloadFile(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, NobilityDownLoadManager.this.getDESEncryptFileName(nobilityDownLoadEntity.type));
                    }
                }
            });
        }
    }

    public /* synthetic */ ObservableSource lambda$updateAnimOnlineSingleRes$0$NobilityDownLoadManager(int i, List list) throws Exception {
        return Observable.just(getNobilityItemByType(list, i));
    }

    public void updateAnimOnlineSingleRes(final int i, final Dialog dialog, final ResultCallBack<String> resultCallBack) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<NobilityDownLoadEntity>>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass7 */
            }).flatMap(new Function(i) {
                /* class com.slzhibo.library.download.$$Lambda$NobilityDownLoadManager$EN_EEC6XyH0RETr86S8XPrW9FAU */
                private final /* synthetic */ int f$1;

                {
                    this.f$1 = r2;
                }

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return NobilityDownLoadManager.this.lambda$updateAnimOnlineSingleRes$1$NobilityDownLoadManager(this.f$1, (List) obj);
                }
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<NobilityDownLoadEntity>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass6 */

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    Dialog dialog = dialog;
                    if (dialog != null) {
                        dialog.show();
                    }
                }

                public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
                    if (nobilityDownLoadEntity != null) {
                        if (!NobilityDownLoadManager.this.isDownloadFile(nobilityDownLoadEntity.type)) {
                            ResultCallBack resultCallBack = resultCallBack;
                            if (resultCallBack != null) {
                                resultCallBack.onError(0, "");
                            }
                        } else if (nobilityDownLoadEntity.type != i || TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                            ResultCallBack resultCallBack2 = resultCallBack;
                            if (resultCallBack2 != null) {
                                resultCallBack2.onError(0, "");
                            }
                        } else {
                            NobilityDownLoadManager.this.downloadFile(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, NobilityDownLoadManager.this.getDESEncryptFileName(nobilityDownLoadEntity.type), resultCallBack);
                        }
                    }
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onComplete() {
                    super.onComplete();
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                    ResultCallBack resultCallBack = resultCallBack;
                    if (resultCallBack != null) {
                        resultCallBack.onError(0, th.getMessage());
                    }
                }
            });
        }
    }

    public /* synthetic */ ObservableSource lambda$updateAnimOnlineSingleRes$1$NobilityDownLoadManager(int i, List list) throws Exception {
        return Observable.just(getNobilityItemByType(list, i));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void downloadFile(String str, String str2, String str3) {
        if (AppUtils.isDownloadService()) {
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).map(new Function(str2, str3) {
                /* class com.slzhibo.library.download.$$Lambda$NobilityDownLoadManager$_EBnxfccucr_2klokLh1mTLdyJg */
                private final /* synthetic */ String f$0;
                private final /* synthetic */ String f$1;

                {
                    this.f$0 = r1;
                    this.f$1 = r2;
                }

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return FileUtils.saveFile((ResponseBody) obj, this.f$0, this.f$1);
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<File>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass8 */

                public void accept(File file) {
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void downloadFile(String str, String str2, String str3, final ResultCallBack<String> resultCallBack) {
        if (AppUtils.isDownloadService()) {
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).map(new Function(str2, str3) {
                /* class com.slzhibo.library.download.$$Lambda$NobilityDownLoadManager$WjbBiQ61jfEJHXhXrToll85TH4 */
                private final /* synthetic */ String f$0;
                private final /* synthetic */ String f$1;

                {
                    this.f$0 = r1;
                    this.f$1 = r2;
                }

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return FileUtils.saveFile((ResponseBody) obj, this.f$0, this.f$1);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<File>() {
                /* class com.slzhibo.library.download.NobilityDownLoadManager.AnonymousClass9 */

                public void accept(File file) {
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onComplete() {
                    super.onComplete();
                    ResultCallBack resultCallBack = resultCallBack;
                    if (resultCallBack != null) {
                        resultCallBack.onSuccess("");
                    }
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                    ResultCallBack resultCallBack = resultCallBack;
                    if (resultCallBack != null) {
                        resultCallBack.onError(0, th.getMessage());
                    }
                }
            });
        }
    }

    public String getDESEncryptFileName(int i) {
        return MD5Utils.getMd5(getNobilityName(i)) + ".svga";
    }

    public String getNobilityFilePath(int i) {
        return GiftConfig.INSTANCE.nobilityAnimResRootPath + getDESEncryptFileName(i);
    }

    private String getNobilityName(int i) {
        return "nobilityName_" + i;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isDownloadFile(int i) {
        if (i == 1 || i == 2) {
            return false;
        }
        return !FileUtils.isFileExists(getNobilityFilePath(i));
    }

    private NobilityDownLoadEntity getNobilityItemByType(List<NobilityDownLoadEntity> list, int i) {
        NobilityDownLoadEntity nobilityDownLoadEntity = new NobilityDownLoadEntity();
        for (NobilityDownLoadEntity nobilityDownLoadEntity2 : list) {
            if (nobilityDownLoadEntity2.type == i) {
                return nobilityDownLoadEntity2;
            }
        }
        return nobilityDownLoadEntity;
    }
}
