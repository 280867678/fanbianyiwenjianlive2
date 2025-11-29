package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.common.use.util.StringUtils;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.adapter.FeedBackDetailAdapter;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.ConversionRenameService;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.bean.FeedBackDetailBean;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.FeedBackDetailContract;
import com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

@ActivityScope
/* loaded from: classes6.dex */
public class FeedBackDetailPresenter extends HLWBasePresenter<FeedBackDetailContract.Model, FeedBackDetailContract.View> {
    private List<Integer> list;
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;
    private Runnable mRunnable;
    private List<PostFile> postFiles;
    private List<String> datas = Arrays.asList("无法播放", "标题与内容不符", "充值不成功", "无法缓存", "无字幕或声音", "播放速度慢", "播放卡顿", "代理充值", "在线充值", "其他");
    private List<Integer> types = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 8, 9, 7);
    private boolean isSubmit = false;
    private PhoneMedia mPhoneMedia = new PhoneMedia();
    private Handler mHandler = new Handler();
    private UserModelService mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
    private UploadService uploadService = (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    private ConversionRenameService mConversionRenameService = (ConversionRenameService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_CONVERSION_RENAME_SERVICE);

    @Inject
    public FeedBackDetailPresenter(FeedBackDetailContract.Model model, FeedBackDetailContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        initPhoneMedia();
        getFeedbackUploadToken();
    }

    public void submitFeedback(Feedbackq feedbackq) {
        ((FeedBackDetailContract.Model) this.mModel).submitFeedBack(feedbackq).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter.1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) {
                ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).killMyself();
                ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).showMessage("提交成功");
            }
        });
    }

    public void initPhoneMedia() {
        UploadTokenFeedBackResponse uploadConfig = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig();
        this.mPhoneMedia.setMaxDuration(uploadConfig.getUploadMaxDuration());
        this.mPhoneMedia.setMinDuration(uploadConfig.getUploadMinDuration());
        this.mPhoneMedia.setFileMaxSize(uploadConfig.getUploadMaxSize());
        ((FeedBackDetailContract.View) this.mRootView).setPhoneMedia(this.mPhoneMedia);
    }

    public void getFeedbackUploadToken() {
        ((FeedBackDetailContract.View) this.mRootView).showNewLoading();
        this.mUserModelService.getFeedbackUploadToken(composeNoLoading(), new NetModelCallback<UploadTokenFeedBackResponse>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UploadTokenFeedBackResponse uploadTokenFeedBackResponse) {
                ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).hiddenNewLoading();
                FeedBackDetailPresenter.this.mPhoneMedia.setMaxDuration(uploadTokenFeedBackResponse.getUploadMaxDuration());
                FeedBackDetailPresenter.this.mPhoneMedia.setMinDuration(uploadTokenFeedBackResponse.getUploadMinDuration());
                FeedBackDetailPresenter.this.mPhoneMedia.setFileMaxSize(uploadTokenFeedBackResponse.getUploadMaxSize());
                ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).setPhoneMedia(FeedBackDetailPresenter.this.mPhoneMedia);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).hiddenNewLoading();
            }
        });
    }

    public List<FeedBackDetailBean> initData() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.datas.size(); i++) {
            FeedBackDetailBean feedBackDetailBean = new FeedBackDetailBean();
            feedBackDetailBean.setText(this.datas.get(i));
            feedBackDetailBean.setChecked(false);
            arrayList.add(feedBackDetailBean);
        }
        return arrayList;
    }

    public void setUserFeedBackTextNum(int i) {
        if (i == 0) {
            this.isSubmit = false;
        } else {
            this.isSubmit = true;
        }
    }

    public void setSubmitEvent(List<Integer> list) {
        this.list = list;
        this.postFiles = ((FeedBackDetailContract.View) this.mRootView).getPostfile();
        if (list.size() == 0) {
            ((FeedBackDetailContract.View) this.mRootView).showMessage("请选择一个选项");
        } else if (!this.isSubmit) {
            ((FeedBackDetailContract.View) this.mRootView).showMessage("请写下意见");
        } else if ((this.postFiles.size() != 1 || this.postFiles.get(0).getViewType() == 0) && this.postFiles.size() <= 1) {
            setSubmitFeedBack(list);
        } else {
            uploadVideo();
        }
    }

    private void uploadVideo() {
        PostContent postContent = new PostContent();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.postFiles.size(); i++) {
            PostFile postFile = this.postFiles.get(i);
            int viewType = postFile.getViewType();
            if (viewType == 1) {
                arrayList.add(postFile.getFilePath());
            } else if (viewType == 2) {
                postContent.setVodPath(postFile.getFilePath());
            }
        }
        postContent.setImgs(arrayList);
        if (!TextUtils.isEmpty(postContent.getVodPath())) {
            setVideoInfo(postContent);
        } else {
            sendPost(postContent);
        }
    }

    private void setVideoInfo(final PostContent postContent) {
        this.mConversionRenameService.getVideoInfo(postContent, new NetModelCallback<PostContent>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(PostContent postContent2) {
                FeedBackDetailPresenter.this.sendPost(postContent);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (!TextUtils.isEmpty(str)) {
                    ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).showMessage(str);
                }
            }
        });
    }

    private void setSubmitFeedBack(List<Integer> list) {
        Feedbackq feedbackq = new Feedbackq();
        feedbackq.setContent(((FeedBackDetailContract.View) this.mRootView).getEtUserFeedBackText());
        feedbackq.setTypeList(StringUtils.listToString(list));
        submitFeedback(feedbackq);
    }

    public List<Integer> getSelected(FeedBackDetailAdapter feedBackDetailAdapter) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < feedBackDetailAdapter.getData().size(); i++) {
            if (feedBackDetailAdapter.getData().get(i).isChecked()) {
                arrayList.add(this.types.get(i));
            }
        }
        return arrayList;
    }

    public void sendPost(PostContent postContent) {
        UploadTask uploadTask = new UploadTask();
        uploadTask.setDimension(postContent.getDimension());
        uploadTask.setDuration(postContent.getDuration());
        uploadTask.setRotate(postContent.getRotate());
        uploadTask.setTotalSize(postContent.getSize());
        uploadTask.setLocalImages(postContent.getImgs());
        uploadTask.setVideoLocalUrl(postContent.getVodPath());
        uploadTask.setFromType(104);
        uploadTask.setType(5);
        uploadTask.setFeedbackContent(((FeedBackDetailContract.View) this.mRootView).getEtUserFeedBackText());
        List<Integer> list = this.list;
        if (list == null || list.size() == 0) {
            uploadTask.setTypeList("");
        } else {
            uploadTask.setTypeList(StringUtils.listToString(this.list));
        }
        this.uploadService.setUploadTask(uploadTask);
        this.uploadService.startUploadVideo(uploadTask);
        this.mPopupWindowService.uploadProgressBar(((FeedBackDetailContract.View) this.mRootView).getHActivity(), new View$OnClickListenerC58934());
        initRunabale();
        this.mHandler.postDelayed(this.mRunnable, 300L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter$4 */
    /* loaded from: classes6.dex */
    public class View$OnClickListenerC58934 implements View.OnClickListener {
        View$OnClickListenerC58934() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedBackDetailPresenter.this.mPopupWindowService.cancelUploadView(((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).getHActivity(), new OnConfirm() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$FeedBackDetailPresenter$4$H_iPstEUmxCtX7tLuW-8mJSuH88
                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                public final void onConfirm() {
                    FeedBackDetailPresenter.View$OnClickListenerC58934.this.lambda$onClick$0$FeedBackDetailPresenter$4();
                }
            }, new OnConfirm() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$FeedBackDetailPresenter$4$B6fdTOccSMT93EoGI9LJbYO-cJw
                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                public final void onConfirm() {
                    FeedBackDetailPresenter.View$OnClickListenerC58934.this.lambda$onClick$1$FeedBackDetailPresenter$4();
                }
            });
        }

        public /* synthetic */ void lambda$onClick$0$FeedBackDetailPresenter$4() {
            FeedBackDetailPresenter.this.uploadService.cancelUploadTask();
            FeedBackDetailPresenter.this.uploadService.deleteAllTask();
            FeedBackDetailPresenter.this.mPopupWindowService.hiddenUploadLoading();
        }

        public /* synthetic */ void lambda$onClick$1$FeedBackDetailPresenter$4() {
            ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).showMessage("已取消上传");
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
        UploadService uploadService = this.uploadService;
        if (uploadService != null) {
            uploadService.removeCallBack();
        }
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void initRunabale() {
        this.mRunnable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter.5
            @Override // java.lang.Runnable
            public void run() {
                FeedBackDetailPresenter.this.uploadService.setListener(new DownloadCallBack() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetailPresenter.5.1
                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void workOrdersuccess(UploadTask uploadTask) {
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void success(String str) {
                        FeedBackDetailPresenter.this.mPopupWindowService.setUploadProgress(100L, 3);
                        FeedBackDetailPresenter.this.mPopupWindowService.hiddenUploadLoading();
                        ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).showMessage("提交成功");
                        ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).killMyself();
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void onProgress(int i) {
                        FeedBackDetailPresenter.this.mPopupWindowService.setUploadProgress(i, 1);
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void onFail(String str) {
                        FeedBackDetailPresenter.this.mPopupWindowService.hiddenUploadLoading();
                        FeedBackDetailPresenter.this.uploadService.cancelUploadTask();
                        FeedBackDetailPresenter.this.uploadService.deleteAllTask();
                        ((FeedBackDetailContract.View) ((BasePresenter) FeedBackDetailPresenter.this).mRootView).showMessage(str);
                    }
                });
            }
        };
    }
}
