package com.slzhibo.library.ui.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.model.HJProductPreUploadEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.view.iview.IProductContentView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UriUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class ProductContentPresenter extends BasePresenter<IProductContentView> {
    private CompositeDisposable compositeDisposable;

    public ProductContentPresenter(Context context, IProductContentView iProductContentView) {
        super(context, iProductContentView);
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new CompositeDisposable();
        }
    }

    public void clearCompositeDisposable() {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public void compositeDisposableAdd(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    public void getProductKey() {
        this.mApiService.productKeyService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJProductKeyEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HJProductKeyEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                ProductContentPresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(HJProductKeyEntity hJProductKeyEntity) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onProductKeySuccess(hJProductKeyEntity);
            }

            public void onError(int i, String str) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onProductKeyFail();
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void preUpload(HJProductContentEntity hJProductContentEntity) {
        Observable.just(hJProductContentEntity).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Consumer<HJProductContentEntity>() {
            public void accept(HJProductContentEntity hJProductContentEntity) throws IOException {
                final File uri2File = ProductContentPresenter.this.uri2File(hJProductContentEntity.getUri());
                final HJProductContentEntity hJProductContentEntity2 = hJProductContentEntity;
                ProductContentPresenter.this.mApiService.productPreUploadService(new RequestParams().getProductPreUploadParam(uri2File.getName(), FileUtils.getFileMD5ToString(uri2File))).map(new ServerResultFunction<HJProductPreUploadEntity>() {
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HJProductPreUploadEntity>(ProductContentPresenter.this.getContext(), false) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        ProductContentPresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(HJProductPreUploadEntity hJProductPreUploadEntity) {
                        HJProductContentEntity hJProductContentEntity = hJProductContentEntity2;
                        hJProductContentEntity.objectKey = hJProductPreUploadEntity.objectKey;
                        hJProductContentEntity.bucket = hJProductPreUploadEntity.bucket;
                        hJProductContentEntity.uploadId = hJProductPreUploadEntity.uploadId;
                        hJProductContentEntity.onLineStatus = hJProductPreUploadEntity.uploadStatus;
                        ((IProductContentView) ProductContentPresenter.this.getView()).onPreUploadSuccess(hJProductContentEntity2, uri2File);
                    }

                    public void onError(int i, String str) {
                        ((IProductContentView) ProductContentPresenter.this.getView()).onPreUploadFail(hJProductContentEntity2);
                    }
                });
            }
        });
    }

    public void uploadComplete(final HJProductContentEntity hJProductContentEntity) {
        this.mApiService.productUploadCompleteService(new RequestParams().getProductUploadCompleteParam(hJProductContentEntity.uploadId, String.valueOf(hJProductContentEntity.duration / 1000), String.valueOf(hJProductContentEntity.fileSize))).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                ProductContentPresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                obj = hJProductContentEntity;
                obj.isUploadComplete = true;
                obj.uploadStatus = 9;
                ((IProductContentView) ProductContentPresenter.this.getView()).onUploadComplete(hJProductContentEntity);
            }

            public void onError(int i, String str) {
                i = hJProductContentEntity;
                i.isUploadComplete = null;
                i.uploadStatus = 10;
                ((IProductContentView) ProductContentPresenter.this.getView()).onUploadCompleteFail(hJProductContentEntity);
            }
        });
    }

    public void getOnLineProductList(String str, boolean z, int i, final boolean z2) {
        if (TextUtils.isEmpty(str)) {
            str = new RequestParams().getPageListParams(i, 100);
            if (z) {
                ApiRetrofit.getInstance().getApiService().getMLImageListService(str).map(new ServerResultFunction<HttpResultPageModel<HJProductContentEntity>>() {
                }).flatMap(new Function<HttpResultPageModel<HJProductContentEntity>, ObservableSource<HttpResultPageModel<HJProductContentEntity>>>() {
                    public ObservableSource<HttpResultPageModel<HJProductContentEntity>> apply(HttpResultPageModel<HJProductContentEntity> httpResultPageModel) throws Exception {
                        for (HJProductContentEntity hJProductContentEntity : httpResultPageModel.dataList) {
                            hJProductContentEntity.uploadStatus = 24;
                        }
                        return Observable.just(httpResultPageModel);
                    }
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HttpResultPageModel<HJProductContentEntity>>(getContext()) {
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        ProductContentPresenter.this.baseCompositeDisposableAdd(disposable);
                    }

                    public void accept(HttpResultPageModel<HJProductContentEntity> httpResultPageModel) {
                        ((IProductContentView) ProductContentPresenter.this.getView()).onLineListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                    }

                    public void onError(Throwable th) {
                        super.onError(th);
                        ((IProductContentView) ProductContentPresenter.this.getView()).onLineListFail();
                    }
                });
                return;
            } else {
                addMapSubscription(this.mApiService.getMLVideoListService(str), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<HJProductContentEntity>>() {
                    public void onSuccess(HttpResultPageModel<HJProductContentEntity> httpResultPageModel) {
                        if (httpResultPageModel != null) {
                            ((IProductContentView) ProductContentPresenter.this.getView()).onLineListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                        }
                    }

                    public void onError(int i, String str) {
                        ((IProductContentView) ProductContentPresenter.this.getView()).onLineListFail();
                    }
                }));
                return;
            }
        }
        addMapSubscription(this.mApiService.getOnLineProductListService(new RequestParams().getOnLineProductListParams(i, str)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<HJProductContentEntity>>() {
            public void onSuccess(HttpResultPageModel<HJProductContentEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IProductContentView) ProductContentPresenter.this.getView()).onLineListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            public void onError(int i, String str) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onLineListFail();
            }
        }));
    }

    public void sendImageUploadRequest(File file, final HJProductContentEntity hJProductContentEntity) {
        addMapSubscription(this.mApiService.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(file)), new HttpRxObserver(getContext(), new ResultCallBack<UploadFileEntity>() {
            public void onSuccess(UploadFileEntity uploadFileEntity) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onUploadImageComplete(hJProductContentEntity, uploadFileEntity);
            }

            public void onError(int i, String str) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onUploadImageFail(hJProductContentEntity);
            }
        }, null));
    }

    public File uri2File(Uri uri) {
        return UriUtils.uri2File(uri);
    }

    public void sendVideoImageListUpdateRequest(boolean z, List<String> list, List<String> list2) {
        list2 = StringUtils.getCommaSpliceStrByList(list2);
        list = StringUtils.getCommaSpliceStrByList(list);
        if (z) {
            addMapSubscription(this.mApiService.getMLImageListUpdateService(new RequestParams().getMLUpdateImgListParams(list2, list)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(Object obj) {
                    ((IProductContentView) ProductContentPresenter.this.getView()).onVideoImageListUpdateSuccess();
                }
            }, true));
        } else {
            addMapSubscription(this.mApiService.getMLVideoListUpdateService(new RequestParams().getMLUpdateVideoListParams(list2, list)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(Object obj) {
                    ((IProductContentView) ProductContentPresenter.this.getView()).onVideoImageListUpdateSuccess();
                }
            }, true));
        }
    }
}
