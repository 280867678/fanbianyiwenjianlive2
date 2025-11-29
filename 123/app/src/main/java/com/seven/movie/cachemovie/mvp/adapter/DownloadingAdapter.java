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
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.api.IDynamicDomain;
import com.okdl.movie.download.api.MultiTaskUIHelper;
import com.okdl.movie.download.api.TaskStateConvert;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.cachemovie.R;
import com.seven.movie.cachemovie.cache.CacheMovieManager;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.dialog.CurrencyDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.session.SessionManager;
import org.simple.eventbus.EventBus;

/* loaded from: classes9.dex */
public class DownloadingAdapter extends HLWBaseAdapter<HEditBean<M3U8DloaderTask>, HLWBaseViewHolder> {
    private HEditHelper hEditHelper;
    MultiTaskUIHelper<HLWBaseViewHolder> multiTaskUIHelper = new AnonymousClass2();

    public long getDownSize(int i, long j) {
        return ((float) j) * (i / 100.0f);
    }

    public DownloadingAdapter() {
        super(R.layout.item_down_load);
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<M3U8DloaderTask> hEditBean) {
        this.multiTaskUIHelper.initHolder(hLWBaseViewHolder, hEditBean.getData());
        if (this.hEditHelper != null) {
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            hLWBaseViewHolder.getView(R.id.v_edit).setOnClickListener(new HOnClickListener(100) { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    DownloadingAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                }
            });
        }
    }

    /* renamed from: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter$2  reason: invalid class name */
    /* loaded from: classes9.dex */
    class AnonymousClass2 extends MultiTaskUIHelper<HLWBaseViewHolder> {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void resetData(HLWBaseViewHolder hLWBaseViewHolder, final M3U8DloaderTask m3U8DloaderTask) {
            final DloadTaskInfo dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo();
            DownloadData downloadData = (DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo();
            hLWBaseViewHolder.getmHImageConfig().providerMyGreyColorRadiusBg();
            if (downloadData != null) {
                ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_poster);
                imageView.setScaleType(downloadData.getType() == 6 ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER_CROP);
                hLWBaseViewHolder.mHImageConfig.loadSaveImg(imageView, downloadData.getVideoPreviewUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
                hLWBaseViewHolder.setText(R.id.tv_user_status, TaskStateConvert.stateConvert(dloadTaskInfo.getDownState()));
                hLWBaseViewHolder.setGone(R.id.ll_play, 3 == dloadTaskInfo.getDownState());
                hLWBaseViewHolder.setText(R.id.tv_new_size, Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getDownSize(dloadTaskInfo.getDownPercent(), downloadData.getTotalSize())));
                hLWBaseViewHolder.setText(R.id.tv_total_size, "/" + Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadingAdapter.this).mContext, downloadData.getTotalSize()));
                ProgressBar progressBar = (ProgressBar) hLWBaseViewHolder.getView(R.id.pb_user);
                progressBar.setProgress(dloadTaskInfo.getDownPercent());
                progressBar.setProgressDrawable(ContextCompat.getDrawable(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getProgressDrawable(dloadTaskInfo.getDownState())));
                if (!TextUtils.isEmpty(downloadData.getLabelUrl())) {
                    hLWBaseViewHolder.setGone(R.id.iv_label, true);
                    hLWBaseViewHolder.mHImageConfig.loadSaveImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_label), downloadData.getLabelUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
                } else {
                    hLWBaseViewHolder.setGone(R.id.iv_label, false);
                }
                if (downloadData.getType() == 2) {
                    hLWBaseViewHolder.setText(R.id.tv_title, downloadData.getVideoTitle());
                    CharSequence stringForTime = TimeUtils.stringForTime(downloadData.getVideoDuration() * 1000);
                    if (!StringUtils.isEmpty(stringForTime)) {
                        hLWBaseViewHolder.setGone(R.id.tv_card_video_duration, true);
                        hLWBaseViewHolder.setText(R.id.tv_card_video_duration, stringForTime);
                    } else {
                        hLWBaseViewHolder.setGone(R.id.tv_card_video_duration, false);
                    }
                } else {
                    String videoTitle = downloadData.getVideoTitle();
                    if (downloadData.getType() == 22 || downloadData.getType() == 23) {
                        videoTitle = "第" + downloadData.getSortNum() + "集 " + videoTitle;
                        hLWBaseViewHolder.setGone(R.id.tv_card_video_duration, false);
                    } else if (downloadData.getType() == 24) {
                        videoTitle = "第" + downloadData.getSortNum() + "期 " + downloadData.getSubTitle();
                        hLWBaseViewHolder.setText(R.id.tv_card_video_duration, downloadData.getPeriod() + "期");
                    } else {
                        hLWBaseViewHolder.setGone(R.id.tv_card_video_duration, false);
                    }
                    hLWBaseViewHolder.setText(R.id.tv_title, videoTitle);
                }
            }
            hLWBaseViewHolder.setGone(R.id.v_edit, DownloadingAdapter.this.hEditHelper != null && DownloadingAdapter.this.hEditHelper.isEdit());
            hLWBaseViewHolder.setOnClickListener(R.id.rl_movie_info_containers, new HOnClickListener() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.1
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
                    } else if (StringUtils.isEmpty(dloadTaskInfo.getOriginUrl())) {
                        m3U8DloaderTask.restart();
                    } else {
                        m3U8DloaderTask.restart(new IDynamicDomain() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.1.2
                            @Override // com.okdl.movie.download.api.IDynamicDomain
                            public String convertUrl(String str) {
                                return SessionManager.getDefault().getVideoHost(str);
                            }
                        });
                    }
                }
            });
            hLWBaseViewHolder.addOnClickListener(R.id.ll_play);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeState(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, final int i) {
            hLWBaseViewHolder.getView(R.id.tv_user_status).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.2
                @Override // java.lang.Runnable
                public void run() {
                    hLWBaseViewHolder.setText(R.id.tv_user_status, TaskStateConvert.stateConvert(i));
                    hLWBaseViewHolder.setGone(R.id.ll_play, 3 == i);
                    EventBus.getDefault().post("", EventBusHub.DownloadTag.DOWNLOADING_STATE_CHANGE);
                    int i2 = i;
                    if (i2 != 13) {
                        if (i2 == 7) {
                            EventBus.getDefault().post("", EventBusHub.DownloadTag.DOWN_FINISH);
                        } else {
                            ((ProgressBar) hLWBaseViewHolder.getView(R.id.pb_user)).setProgressDrawable(ContextCompat.getDrawable(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getProgressDrawable(i)));
                        }
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeSpeed(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull final DloadTaskInfo dloadTaskInfo, final String str, long j) {
            hLWBaseViewHolder.getView(R.id.tv_user_status).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.3
                @Override // java.lang.Runnable
                public void run() {
                    if (dloadTaskInfo.getDownState() == 3) {
                        hLWBaseViewHolder.setText(R.id.tv_user_status, str);
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeProgress(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, final int i) {
            hLWBaseViewHolder.getView(R.id.pb_user).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.4
                @Override // java.lang.Runnable
                public void run() {
                    hLWBaseViewHolder.setProgress(R.id.pb_user, i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeFileSize(@NonNull final HLWBaseViewHolder hLWBaseViewHolder, @NonNull final DloadTaskInfo dloadTaskInfo, long j) {
            hLWBaseViewHolder.getView(R.id.tv_new_size).post(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.2.5
                @Override // java.lang.Runnable
                public void run() {
                    hLWBaseViewHolder.setText(R.id.tv_new_size, Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadingAdapter.this).mContext, DownloadingAdapter.this.getDownSize(dloadTaskInfo.getDownPercent(), ((DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo()).getTotalSize())));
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
        int i2 = R.drawable.bar_color_grey;
        if (i != 0) {
            if (i != 12) {
                if (i == 2) {
                    return R.drawable.bar_color_blue;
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
                    return R.drawable.bar_color_grey;
                }
            }
            return R.drawable.bar_color_red;
        }
        return R.drawable.bar_color_orange;
    }
}
