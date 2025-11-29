package com.tomatolive.library.download;

import android.app.Dialog;
import android.text.TextUtils;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.http.utils.RetryWithDelayUtils;
import com.tomatolive.library.model.NobilityDownLoadEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.MD5Utils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.List;
import okhttp3.AbstractC19979ae;

/* loaded from: classes3.dex */
public class NobilityDownLoadManager {
    private final String FILE_FORMAT;

    private NobilityDownLoadManager() {
        this.FILE_FORMAT = ".svga";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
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
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<NobilityDownLoadEntity>>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.3
            }).m15070v(new HttpResultFunction<List<NobilityDownLoadEntity>>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.2
            }).m15528A(new RetryWithDelayUtils(3, 5)).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<List<NobilityDownLoadEntity>>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.1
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
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<NobilityDownLoadEntity>>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.5
            }).m15097o(new AbstractC17774h() { // from class: com.tomatolive.library.download.-$$Lambda$NobilityDownLoadManager$byfWSvmIyv83lwnkEt9pbQxHKjE
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    return NobilityDownLoadManager.this.lambda$updateAnimOnlineSingleRes$0$NobilityDownLoadManager(i, (List) obj);
                }
            }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<NobilityDownLoadEntity>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.4
                public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
                    if (nobilityDownLoadEntity != null && NobilityDownLoadManager.this.isDownloadFile(nobilityDownLoadEntity.type) && nobilityDownLoadEntity.type == i && !TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                        NobilityDownLoadManager.this.downloadFile(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, NobilityDownLoadManager.this.getDESEncryptFileName(nobilityDownLoadEntity.type));
                    }
                }
            });
        }
    }

    public /* synthetic */ AbstractC17740ae lambda$updateAnimOnlineSingleRes$0$NobilityDownLoadManager(int i, List list) throws Exception {
        return AbstractC18590z.m15369a(getNobilityItemByType(list, i));
    }

    public void updateAnimOnlineSingleRes(final int i, final Dialog dialog, final ResultCallBack<String> resultCallBack) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<NobilityDownLoadEntity>>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.7
            }).m15097o(new AbstractC17774h() { // from class: com.tomatolive.library.download.-$$Lambda$NobilityDownLoadManager$OyyrOL_LImB_p7xA1Mn2H3LwGbA
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    return NobilityDownLoadManager.this.lambda$updateAnimOnlineSingleRes$1$NobilityDownLoadManager(i, (List) obj);
                }
            }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<NobilityDownLoadEntity>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.6
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                    Dialog dialog2 = dialog;
                    if (dialog2 != null) {
                        dialog2.show();
                    }
                }

                public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
                    if (nobilityDownLoadEntity != null) {
                        if (!NobilityDownLoadManager.this.isDownloadFile(nobilityDownLoadEntity.type)) {
                            ResultCallBack resultCallBack2 = resultCallBack;
                            if (resultCallBack2 != null) {
                                resultCallBack2.onError(0, "");
                            }
                        } else if (nobilityDownLoadEntity.type != i || TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                            ResultCallBack resultCallBack3 = resultCallBack;
                            if (resultCallBack3 != null) {
                                resultCallBack3.onError(0, "");
                            }
                        } else {
                            NobilityDownLoadManager.this.downloadFile(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, NobilityDownLoadManager.this.getDESEncryptFileName(nobilityDownLoadEntity.type), resultCallBack);
                        }
                    }
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onComplete() {
                    super.onComplete();
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    super.onError(th);
                    ResultCallBack resultCallBack2 = resultCallBack;
                    if (resultCallBack2 != null) {
                        resultCallBack2.onError(0, th.getMessage());
                    }
                }
            });
        }
    }

    public /* synthetic */ AbstractC17740ae lambda$updateAnimOnlineSingleRes$1$NobilityDownLoadManager(int i, List list) throws Exception {
        return AbstractC18590z.m15369a(getNobilityItemByType(list, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadFile(String str, final String str2, final String str3) {
        if (AppUtils.isDownloadService()) {
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.download.-$$Lambda$NobilityDownLoadManager$YqH0rFxvbhso4Z-pP1jpKvlQHvU
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    File saveFile;
                    saveFile = FileUtils.saveFile((AbstractC19979ae) obj, str2, str3);
                    return saveFile;
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<File>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.8
                public void accept(File file) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadFile(String str, final String str2, final String str3, final ResultCallBack<String> resultCallBack) {
        if (AppUtils.isDownloadService()) {
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.download.-$$Lambda$NobilityDownLoadManager$CaZ7F6Sj3PskTdXUG7jcxhM8SKM
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    File saveFile;
                    saveFile = FileUtils.saveFile((AbstractC19979ae) obj, str2, str3);
                    return saveFile;
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<File>() { // from class: com.tomatolive.library.download.NobilityDownLoadManager.9
                public void accept(File file) {
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onComplete() {
                    super.onComplete();
                    ResultCallBack resultCallBack2 = resultCallBack;
                    if (resultCallBack2 != null) {
                        resultCallBack2.onSuccess("");
                    }
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    super.onError(th);
                    ResultCallBack resultCallBack2 = resultCallBack;
                    if (resultCallBack2 != null) {
                        resultCallBack2.onError(0, th.getMessage());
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDownloadFile(int i) {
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
