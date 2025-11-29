package com.seven.movie.cachemovie.mvp.adapter;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.IDynamicDomain;
import com.okdl.movie.download.api.MultiTaskUIHelper;
import com.okdl.movie.download.api.TaskStateConvert;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.cachemovie.C3850R;
import com.seven.movie.cachemovie.cache.CacheMovieManager;
import com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.dialog.CurrencyDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.model.HPlayerModel;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import org.simple.eventbus.EventBus;

/* loaded from: classes9.dex */
public class DownloadingAdapter extends HLWBaseAdapter<HEditBean<M3U8DloaderTask>, HLWBaseViewHolder> {
    private HEditHelper hEditHelper;
    MultiTaskUIHelper<HLWBaseViewHolder> multiTaskUIHelper = new C38952();

    public long getDownSize(int i, long j) {
        return ((float) j) * (i / 100.0f);
    }

    public DownloadingAdapter() {
        super(C3850R.C3857layout.item_down_load);
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<M3U8DloaderTask> hEditBean) {
        this.multiTaskUIHelper.initHolder(hLWBaseViewHolder, hEditBean.getData());
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C3850R.C3855id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(C3850R.C3855id.v_edit).setOnClickListener(new HOnClickListener(100) { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    DownloadingAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                }
            });
        }
    }

    /* renamed from: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter$2 */
    /* loaded from: classes9.dex */
    class C38952 extends MultiTaskUIHelper<HLWBaseViewHolder> {
        C38952() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void resetData(HLWBaseViewHolder hLWBaseViewHolder, final M3U8DloaderTask m3U8DloaderTask) {
            final DloadTaskInfo dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo();
            final DownloadData downloadData = (DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo();
            hLWBaseViewHolder.getmHImageConfig().providerMyGreyColorRadiusBg();
            if (downloadData != null) {
                ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C3850R.C3855id.iv_poster);
                imageView.setScaleType(downloadData.getType() == 6 ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER_CROP);
                hLWBaseViewHolder.mHImageConfig.loadSaveImg(imageView, downloadData.getVideoPreviewUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
                hLWBaseViewHolder.setText(C3850R.C3855id.tv_user_status, TaskStateConvert.stateConvert(dloadTaskInfo.getDownState()));
                hLWBaseViewHolder.setGone(C3850R.C3855id.ll_play, 3 == dloadTaskInfo.getDownState());
                hLWBaseViewHolder.setText(C3850R.C3855id.tv_new_size, Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getDownSize(dloadTaskInfo.getDownPercent(), downloadData.getTotalSize())));
                hLWBaseViewHolder.setText(C3850R.C3855id.tv_total_size, "/" + Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadingAdapter.this).mContext, downloadData.getTotalSize()));
                ProgressBar progressBar = (ProgressBar) hLWBaseViewHolder.getView(C3850R.C3855id.pb_user);
                progressBar.setProgress(dloadTaskInfo.getDownPercent());
                progressBar.setProgressDrawable(ContextCompat.getDrawable(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getProgressDrawable(dloadTaskInfo.getDownState())));
                if (!TextUtils.isEmpty(downloadData.getLabelUrl())) {
                    hLWBaseViewHolder.setGone(C3850R.C3855id.iv_label, true);
                    hLWBaseViewHolder.mHImageConfig.loadSaveImg((ImageView) hLWBaseViewHolder.getView(C3850R.C3855id.iv_label), downloadData.getLabelUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
                } else {
                    hLWBaseViewHolder.setGone(C3850R.C3855id.iv_label, false);
                }
                if (downloadData.getType() == 2) {
                    hLWBaseViewHolder.setText(C3850R.C3855id.tv_title, downloadData.getVideoTitle());
                    CharSequence stringForTime = TimeUtils.stringForTime(downloadData.getVideoDuration() * 1000);
                    if (!StringUtils.isEmpty(stringForTime)) {
                        hLWBaseViewHolder.setGone(C3850R.C3855id.tv_card_video_duration, true);
                        hLWBaseViewHolder.setText(C3850R.C3855id.tv_card_video_duration, stringForTime);
                    } else {
                        hLWBaseViewHolder.setGone(C3850R.C3855id.tv_card_video_duration, false);
                    }
                } else {
                    String videoTitle = downloadData.getVideoTitle();
                    if (downloadData.getType() == 22 || downloadData.getType() == 23) {
                        videoTitle = "第" + downloadData.getSortNum() + "集 " + videoTitle;
                        hLWBaseViewHolder.setGone(C3850R.C3855id.tv_card_video_duration, false);
                    } else if (downloadData.getType() == 24) {
                        videoTitle = "第" + downloadData.getSortNum() + "期 " + downloadData.getSubTitle();
                        hLWBaseViewHolder.setText(C3850R.C3855id.tv_card_video_duration, downloadData.getPeriod() + "期");
                    } else {
                        hLWBaseViewHolder.setGone(C3850R.C3855id.tv_card_video_duration, false);
                    }
                    hLWBaseViewHolder.setText(C3850R.C3855id.tv_title, videoTitle);
                }
            }
            hLWBaseViewHolder.setGone(C3850R.C3855id.v_edit, DownloadingAdapter.this.hEditHelper != null && DownloadingAdapter.this.hEditHelper.isEdit());
            hLWBaseViewHolder.setOnClickListener(C3850R.C3855id.rl_movie_info_containers, new HOnClickListener() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    int downState = dloadTaskInfo.getDownState();
                    if (!NetworkUtils.isConnected()) {
                        ToastUtils.showShort("网络已断开");
                    } else if (downState == 2 || downState == 3) {
                        m3U8DloaderTask.pauseAndProcessCalls();
                    } else if (downState == 14) {
                        CurrencyDialog currencyDialog = new CurrencyDialog(((BaseQuickAdapter) DownloadingAdapter.this).mContext);
                        currencyDialog.setTitle("温馨提示");
                        currencyDialog.setContent("当前为非WiFi环境，您已设置该状态不允许缓存。如仍需缓存请在\"设置\"中更改");
                        currencyDialog.setCancelText("仅Wi-Fi下缓存");
                        currencyDialog.setOkText("更改设置");
                        currencyDialog.setOnDialogCallBack(new CurrencyDialog.DialogCallBack() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.1.1
                            @Override // com.seven.movie.commonres.widget.dialog.CurrencyDialog.DialogCallBack
                            public void onCancel() {
                            }

                            @Override // com.seven.movie.commonres.widget.dialog.CurrencyDialog.DialogCallBack
                            public void onSure() {
                                Utils.navigation(((BaseQuickAdapter) DownloadingAdapter.this).mContext, RouterHub.UserComponent.USER_SETTING);
                            }
                        });
                        currencyDialog.show();
                    } else if (downState != 16) {
                        if (StringUtils.isEmpty(dloadTaskInfo.getOriginUrl())) {
                            m3U8DloaderTask.restart();
                        } else {
                            m3U8DloaderTask.restart(new IDynamicDomain() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.1.3
                                @Override // com.okdl.movie.download.api.IDynamicDomain
                                public String convertUrl(String str) {
                                    return SessionManager.getDefault().getVideoHost(str);
                                }
                            });
                        }
                    } else if (SessionManager.getDefault().isFreePlayPermissions()) {
                        C38952.this.fetchVideoUrl(m3U8DloaderTask, downloadData);
                    } else {
                        C38952.this.showDownCheck("取消", "重新获取", "地址已失效，需要重新获取\n非当日下载完成，点击此会消耗次数", new BizCallback() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.1.2
                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public void onError() {
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onError(int i) {
                                BizCallback.CC.$default$onError(this, i);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onError(String str) {
                                BizCallback.CC.$default$onError(this, str);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onProgress() {
                                BizCallback.CC.$default$onProgress(this);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onSuccess(T t) {
                                BizCallback.CC.$default$onSuccess(this, t);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public void onSuccess() {
                                C38961 r0 = C38961.this;
                                C38952.this.fetchVideoUrl(m3U8DloaderTask, downloadData);
                            }
                        });
                    }
                }
            });
            hLWBaseViewHolder.addOnClickListener(C3850R.C3855id.ll_play);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showDownCheck(String str, String str2, String str3, final BizCallback bizCallback) {
            CurrencyDialog currencyDialog = new CurrencyDialog(((BaseQuickAdapter) DownloadingAdapter.this).mContext);
            currencyDialog.setTitle("温馨提示");
            currencyDialog.setContent(str3);
            currencyDialog.setOkText(str2);
            if (StringUtils.isEmpty(str)) {
                currencyDialog.disLeftBtnHidden();
            } else {
                currencyDialog.setCancelText(str);
            }
            currencyDialog.setOnDialogCallBack(new CurrencyDialog.DialogCallBack() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.2
                @Override // com.seven.movie.commonres.widget.dialog.CurrencyDialog.DialogCallBack
                public void onCancel() {
                }

                @Override // com.seven.movie.commonres.widget.dialog.CurrencyDialog.DialogCallBack
                public void onSure() {
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onSuccess();
                    }
                }
            });
            currencyDialog.show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fetchVideoUrl(final M3U8DloaderTask m3U8DloaderTask, final DownloadData downloadData) {
            int type = downloadData.getType();
            final long videoId = downloadData.getVideoId();
            if (type == 6) {
                ((LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE)).queryDownAddr(Transformer.getInstance().composeNoLoading(), (int) videoId, new NetModelCallback<LVideoAddr>() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.3
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    public void onSuccess(final LVideoAddr lVideoAddr) {
                        m3U8DloaderTask.deleteM3U8File();
                        m3U8DloaderTask.restart(new IDynamicDomain() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.3.1
                            @Override // com.okdl.movie.download.api.IDynamicDomain
                            public String convertUrl(String str) {
                                return SessionManager.getDefault().getVideoHost(lVideoAddr.getPlayAddr());
                            }
                        });
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str) {
                        char c;
                        int hashCode = str.hashCode();
                        if (hashCode != 1567039) {
                            if (hashCode == 1568035 && str.equals(ResultCode.PLAYER_VIDEO_NEED_PAY)) {
                                c = 1;
                            }
                            c = 65535;
                        } else {
                            if (str.equals(ResultCode.PLAYER_VIDEO_DOWN)) {
                                c = 0;
                            }
                            c = 65535;
                        }
                        if (c == 0) {
                            C38952.this.showDownCheck("", "删除缓存", "影片已经下架，无法下载", new BizCallback() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.3.2
                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError() {
                                    BizCallback.CC.$default$onError(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(int i) {
                                    BizCallback.CC.$default$onError(this, i);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(String str2) {
                                    BizCallback.CC.$default$onError(this, str2);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onProgress() {
                                    BizCallback.CC.$default$onProgress(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onSuccess(T t) {
                                    BizCallback.CC.$default$onSuccess(this, t);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public void onSuccess() {
                                    M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
                                    EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
                                    EventBus.getDefault().post("", MyCachePresenter.REFRESH_LOCAL_CACHE_FILE);
                                }
                            });
                        } else if (c == 1) {
                            C38952.this.showDownCheck("关闭", "查看影片", "影片未购买，无法下载", new BizCallback() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.3.3
                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError() {
                                    BizCallback.CC.$default$onError(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(int i) {
                                    BizCallback.CC.$default$onError(this, i);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(String str2) {
                                    BizCallback.CC.$default$onError(this, str2);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onProgress() {
                                    BizCallback.CC.$default$onProgress(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onSuccess(T t) {
                                    BizCallback.CC.$default$onSuccess(this, t);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public void onSuccess() {
                                    StartActivityUtils.openLVideoPlayerActivity((int) videoId);
                                }
                            });
                        }
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str, String str2) {
                        ToastUtils.showShort(str2 + "错误码：" + str);
                    }
                });
            } else {
                new HPlayerModel(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager()).getDownloadAddress((int) videoId).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<PVideoAddr>() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.4
                    public void onSuccessHandler(PVideoAddr pVideoAddr) throws Exception {
                        m3U8DloaderTask.deleteM3U8File();
                        final String m3u8FormatByClarity = ResolutionUtils.getM3u8FormatByClarity(pVideoAddr.getM3u8FormatMap(), Integer.parseInt(downloadData.getQuality()));
                        m3U8DloaderTask.restart(new IDynamicDomain() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.4.1
                            @Override // com.okdl.movie.download.api.IDynamicDomain
                            public String convertUrl(String str) {
                                return SessionManager.getDefault().getVideoHost(m3u8FormatByClarity);
                            }
                        });
                    }

                    @Override // com.seven.movie.common.net.ResultHandleSubscriber
                    public void onErrorHandlerCode(String str) {
                        char c;
                        super.onErrorHandlerCode(str);
                        int hashCode = str.hashCode();
                        if (hashCode != 1567039) {
                            if (hashCode == 1568035 && str.equals(ResultCode.PLAYER_VIDEO_NEED_PAY)) {
                                c = 1;
                            }
                            c = 65535;
                        } else {
                            if (str.equals(ResultCode.PLAYER_VIDEO_DOWN)) {
                                c = 0;
                            }
                            c = 65535;
                        }
                        if (c == 0) {
                            C38952.this.showDownCheck("", "删除缓存", "影片已经下架，无法下载", new BizCallback() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.4.2
                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError() {
                                    BizCallback.CC.$default$onError(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(int i) {
                                    BizCallback.CC.$default$onError(this, i);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(String str2) {
                                    BizCallback.CC.$default$onError(this, str2);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onProgress() {
                                    BizCallback.CC.$default$onProgress(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onSuccess(T t) {
                                    BizCallback.CC.$default$onSuccess(this, t);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public void onSuccess() {
                                    M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
                                    EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
                                    EventBus.getDefault().post("", MyCachePresenter.REFRESH_LOCAL_CACHE_FILE);
                                }
                            });
                        } else if (c != 1) {
                            ToastUtils.showShort(this.mBaseResponse.getDescription() + "错误码：" + str);
                        } else {
                            C38952.this.showDownCheck("关闭", "查看影片", "影片未购买，无法下载", new BizCallback() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.4.3
                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError() {
                                    BizCallback.CC.$default$onError(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(int i) {
                                    BizCallback.CC.$default$onError(this, i);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onError(String str2) {
                                    BizCallback.CC.$default$onError(this, str2);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onProgress() {
                                    BizCallback.CC.$default$onProgress(this);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public /* synthetic */ void onSuccess(T t) {
                                    BizCallback.CC.$default$onSuccess(this, t);
                                }

                                @Override // com.seven.movie.commonservice.common.BizCallback
                                public void onSuccess() {
                                    StartActivityUtils.playerActivity((int) videoId);
                                }
                            });
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeState(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, final int i) {
            hLWBaseViewHolder.getView(C3850R.C3855id.tv_user_status).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.5
                @Override // java.lang.Runnable
                public void run() {
                    hLWBaseViewHolder.setText(C3850R.C3855id.tv_user_status, TaskStateConvert.stateConvert(i));
                    hLWBaseViewHolder.setGone(C3850R.C3855id.ll_play, 3 == i);
                    EventBus.getDefault().post("", EventBusHub.DownloadTag.DOWNLOADING_STATE_CHANGE);
                    int i2 = i;
                    if (i2 != 13) {
                        if (i2 == 7) {
                            EventBus.getDefault().post("", EventBusHub.DownloadTag.DOWN_FINISH);
                        } else {
                            ((ProgressBar) hLWBaseViewHolder.getView(C3850R.C3855id.pb_user)).setProgressDrawable(ContextCompat.getDrawable(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getProgressDrawable(i)));
                        }
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeSpeed(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull final DloadTaskInfo dloadTaskInfo, final String str, long j) {
            hLWBaseViewHolder.getView(C3850R.C3855id.tv_user_status).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.6
                @Override // java.lang.Runnable
                public void run() {
                    if (dloadTaskInfo.getDownState() == 3) {
                        hLWBaseViewHolder.setText(C3850R.C3855id.tv_user_status, str);
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeProgress(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, final int i) {
            hLWBaseViewHolder.getView(C3850R.C3855id.pb_user).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.7
                @Override // java.lang.Runnable
                public void run() {
                    hLWBaseViewHolder.setProgress(C3850R.C3855id.pb_user, i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeFileSize(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull final DloadTaskInfo dloadTaskInfo, long j) {
            hLWBaseViewHolder.getView(C3850R.C3855id.tv_new_size).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.8
                @Override // java.lang.Runnable
                public void run() {
                    hLWBaseViewHolder.setText(C3850R.C3855id.tv_new_size, Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getDownSize(dloadTaskInfo.getDownPercent(), ((DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo()).getTotalSize())));
                }
            });
        }
    }

    private void startPlay(M3U8DloaderTask m3U8DloaderTask, DownloadData downloadData) {
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.DOWN.DOWNLOAD_KEY, m3U8DloaderTask.getId());
        bundle.putSerializable(EventBusHub.DOWN.DOWNLOAD_DATA, downloadData);
        ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(bundle).navigation(this.mContext);
    }

    public int getProgressDrawable(int i) {
        int i2 = C3850R.C3854drawable.bar_color_grey;
        if (i != 0) {
            if (i != 12) {
                if (i == 2) {
                    return C3850R.C3854drawable.bar_color_blue;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            switch (i) {
                                case 8:
                                    break;
                                case 9:
                                    break;
                                case 10:
                                    break;
                                default:
                                    return i2;
                            }
                        }
                    }
                    return C3850R.C3854drawable.bar_color_grey;
                }
            }
            return C3850R.C3854drawable.bar_color_red;
        }
        return C3850R.C3854drawable.bar_color_orange;
    }
}
