package com.seven.movie.cachemovie.mvp.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.MultiTaskUIHelper;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.cachemovie.R;
import com.seven.movie.cachemovie.cache.CacheMovieManager;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.SaveVideoUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.Map;
import org.simple.eventbus.EventBus;

/* loaded from: classes9.dex */
public class DownloadedAdapter extends HLWBaseAdapter<HEditBean<M3U8DloaderTask>, HLWBaseViewHolder> {
    private long clickTime;
    private HEditHelper hEditHelper;
    private Map<String, String> map;
    MultiTaskUIHelper<HLWBaseViewHolder> multiTaskUIHelper = new AnonymousClass2();
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    public DownloadedAdapter() {
        super(R.layout.item_cache_edit);
        initMap();
    }

    public void initMap() {
        this.map = SaveVideoUtils.getAlbumMp4File();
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
            if (this.hEditHelper.isEdit()) {
                hLWBaseViewHolder.setOnClickListener(R.id.rl_user_cache, new HOnClickListener() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter.1
                    @Override // com.common.use.delayclick.HOnClickListener
                    public void onMultiClick(View view) {
                        DownloadedAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                    }
                });
            } else {
                hLWBaseViewHolder.addOnClickListener(R.id.rl_user_cache);
            }
        }
    }

    /* renamed from: com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter$2  reason: invalid class name */
    /* loaded from: classes9.dex */
    class AnonymousClass2 extends MultiTaskUIHelper<HLWBaseViewHolder> {
        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeProgress(@NonNull HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, int i) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeSpeed(@NonNull HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeState(@NonNull HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, int i) {
        }

        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void resetData(HLWBaseViewHolder hLWBaseViewHolder, final M3U8DloaderTask m3U8DloaderTask) {
            int i;
            final DloadTaskInfo dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo();
            final DownloadData downloadData = (DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo();
            hLWBaseViewHolder.getmHImageConfig().providerMyGreyColorRadiusBg();
            if (downloadData != null) {
                ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_poster);
                imageView.setScaleType(downloadData.getType() == 6 ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER_CROP);
                hLWBaseViewHolder.mHImageConfig.loadSaveImg(imageView, downloadData.getVideoPreviewUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
                hLWBaseViewHolder.setText(R.id.tv_type, downloadData.getDescribe());
                int watchSize = downloadData.getWatchSize();
                String str = "未观看";
                if (watchSize > 0) {
                    if (downloadData.getVideoDuration() > 0) {
                        i = ((downloadData.getWatchSize() * 100) / 1000) / downloadData.getVideoDuration();
                        if (i < 1) {
                            i = 1;
                        }
                        if (i > 100) {
                            i = 100;
                        }
                    } else {
                        i = 1;
                    }
                    str = String.format(((BaseQuickAdapter) DownloadedAdapter.this).mContext.getResources().getString(R.string.user_proportion), i + "%");
                } else if (watchSize != 0 && watchSize < 0) {
                    str = "已看完";
                }
                hLWBaseViewHolder.setText(R.id.tv_proportion, str);
                hLWBaseViewHolder.setText(R.id.tv_length, Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadedAdapter.this).mContext, downloadData.getTotalSize()));
                if (downloadData.getType() == 2) {
                    String stringForTime = TimeUtils.stringForTime(downloadData.getVideoDuration() * 1000);
                    hLWBaseViewHolder.setText(R.id.tv_title, StringUtils.emptyString(downloadData.getVideoTitle()));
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
            if (!TextUtils.isEmpty(downloadData.getLabelUrl())) {
                hLWBaseViewHolder.setGone(R.id.iv_label, true);
                hLWBaseViewHolder.mHImageConfig.loadSaveImg((ImageView) hLWBaseViewHolder.getView(R.id.iv_label), downloadData.getLabelUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
            } else {
                hLWBaseViewHolder.setGone(R.id.iv_label, false);
            }
            hLWBaseViewHolder.setText(R.id.tv_download_album, isDownloadAlbum(m3U8DloaderTask, downloadData) ? "已经下载" : "下载到相册");
            hLWBaseViewHolder.setOnClickListener(R.id.tv_download_album, new HOnClickListener() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter.2.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    if (System.currentTimeMillis() - DownloadedAdapter.this.clickTime >= 1000) {
                        DownloadedAdapter.this.clickTime = System.currentTimeMillis();
                        if (AnonymousClass2.this.isDownloadAlbum(m3U8DloaderTask, downloadData)) {
                            DownloadedAdapter.this.showSuccessDialog();
                            return;
                        }
                        m3U8DloaderTask.checkLocalTask();
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != 7) {
                            EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
                            ToastUtils.showShort("该影片有缺失，请重新下载缺失文件！");
                            return;
                        }
                        PopupWindowService popupWindowService = DownloadedAdapter.this.mPopupWindowService;
                        Activity topActivity = AppManager.getAppManager().getTopActivity();
                        popupWindowService.lVideoDown(topActivity, dloadTaskInfo.getMoviePath() + "index.m3u8", StringUtils.emptyString(downloadData.getVideoTitle()), downloadData.getPhotoType(), MoneyUtils.getRealMoney(downloadData.getId()), downloadData.getTotalSize(), 1, new EncodeVideoListener() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter.2.1.1
                            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
                            public void onError(String str2) {
                            }

                            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
                            public void onProgress(int i2) {
                            }

                            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
                            public void onSuccess(String str2) {
                                downloadData.setDownloadedAlbum(true);
                                AnonymousClass1 r3 = AnonymousClass1.this;
                                AnonymousClass2.this.saveM3u8DloaderTask(m3U8DloaderTask, true);
                                EventBus.getDefault().post("", EventBusHub.REFRESH_ABLUM_DOWN_DATA);
                            }
                        });
                    }
                }
            });
        }

        public boolean isDownloadAlbum(M3U8DloaderTask m3U8DloaderTask, DownloadData downloadData) {
            Map map = DownloadedAdapter.this.map;
            if (map.containsKey(getTitle(downloadData.getVideoTitle()) + ".mp4")) {
                return true;
            }
            if (downloadData.isDownloadedAlbum()) {
                saveM3u8DloaderTask(m3U8DloaderTask, false);
            }
            return downloadData.isDownloadedAlbum();
        }

        public String getTitle(String str) {
            return !TextUtils.isEmpty(str) ? VideoPathUtils.removeSpecialStr15(str) : "";
        }

        public void saveM3u8DloaderTask(M3U8DloaderTask m3U8DloaderTask, boolean z) {
            ((DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).setDownloadedAlbum(z);
            M3U8ParallelDloader.with().addTask(m3U8DloaderTask);
        }
    }

    public void showSuccessDialog() {
        this.mPopupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "视频已经下载，若在相册看不到视频，请到文件管理-Movies-video查看", "确定", null);
    }
}
