package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.view.iview.IHJProductAddView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.io.File;
import java.util.List;

public class HJProductAddPresenter extends BasePresenter<IHJProductAddView> {
    public HJProductAddPresenter(Context context, IHJProductAddView iHJProductAddView) {
        super(context, iHJProductAddView);
    }

    public void sendSubmitProductRequest(HJProductEntity hJProductEntity, List<String> list) {
        addMapSubscription(this.mApiService.productAddService(new RequestParams().getAddProductParams(hJProductEntity, list)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            public void onSuccess(Object obj) {
                ((IHJProductAddView) HJProductAddPresenter.this.getView()).onSubmitProductSuccess();
            }

            public void onError(int i, String str) {
                ((IHJProductAddView) HJProductAddPresenter.this.getView()).onSubmitProductFail();
            }
        }, true));
    }

    public void sendEditProductRequest(HJProductEntity hJProductEntity, List<String> list, List<String> list2) {
        addMapSubscription(this.mApiService.productEditService(new RequestParams().getEditProductParams(hJProductEntity, list, list2)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            public void onSuccess(Object obj) {
                ((IHJProductAddView) HJProductAddPresenter.this.getView()).onSubmitProductSuccess();
            }

            public void onError(int i, String str) {
                ((IHJProductAddView) HJProductAddPresenter.this.getView()).onSubmitProductFail();
            }
        }, true));
    }

    public void sendProductItemCountRequest(String str) {
        addMapSubscription(this.mApiService.getProductItemCountService(new RequestParams().getProductIdParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<HJProductEntity>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(HJProductEntity hJProductEntity) {
                ((IHJProductAddView) HJProductAddPresenter.this.getView()).onProductItemCountSuccess(hJProductEntity != null ? NumberUtils.string2int(hJProductEntity.productItemCount) : null);
            }
        }));
    }

    public void sendUploadCoverImgRequest(String str) {
        addMapSubscription(this.mApiService.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(str))), new HttpRxObserver(getContext(), new ResultCallBack<UploadFileEntity>() {
            public void onSuccess(UploadFileEntity uploadFileEntity) {
                ((IHJProductAddView) HJProductAddPresenter.this.getView()).onUploadCoverImgSuccess(uploadFileEntity);
            }

            public void onError(int i, String str) {
                ((IHJProductAddView) HJProductAddPresenter.this.getView()).onUploadCoverImgFail();
            }
        }, true));
    }
}
