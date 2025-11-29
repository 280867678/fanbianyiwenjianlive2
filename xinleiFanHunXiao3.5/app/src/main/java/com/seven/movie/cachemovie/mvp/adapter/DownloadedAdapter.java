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
import com.seven.movie.cachemovie.C3850R;
import com.seven.movie.cachemovie.cache.CacheMovieManager;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.SaveVideoUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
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
    MultiTaskUIHelper<HLWBaseViewHolder> multiTaskUIHelper = new C38912();
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    public DownloadedAdapter() {
        super(C3850R.C3857layout.item_cache_edit);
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
            final ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C3850R.C3855id.img_edit);
            this.hEditHelper.bindItemView(imageView, hEditBean);
            if (this.hEditHelper.isEdit()) {
                hLWBaseViewHolder.setOnClickListener(C3850R.C3855id.rl_user_cache, new HOnClickListener() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter.1
                    @Override // com.common.use.delayclick.HOnClickListener
                    public void onMultiClick(View view) {
                        DownloadedAdapter.this.hEditHelper.onEditOnClick(imageView, hEditBean);
                    }
                });
            } else {
                hLWBaseViewHolder.addOnClickListener(C3850R.C3855id.rl_user_cache);
            }
        }
    }

    /* renamed from: com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter$2 */
    /* loaded from: classes9.dex */
    class C38912 extends MultiTaskUIHelper<HLWBaseViewHolder> {
        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeProgress(@NonNull HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, int i) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeSpeed(@NonNull HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void curTaskChangeState(@NonNull HLWBaseViewHolder hLWBaseViewHolder, @NonNull DloadTaskInfo dloadTaskInfo, int i) {
        }

        C38912() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void resetData(HLWBaseViewHolder hLWBaseViewHolder, final M3U8DloaderTask m3U8DloaderTask) {
            int i;
            final DloadTaskInfo dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo();
            final DownloadData downloadData = (DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo();
            hLWBaseViewHolder.getmHImageConfig().providerMyGreyColorRadiusBg();
            if (downloadData != null) {
                ImageView imageView = (ImageView) hLWBaseViewHolder.getView(C3850R.C3855id.iv_poster);
                imageView.setScaleType(downloadData.getType() == 6 ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER_CROP);
                hLWBaseViewHolder.mHImageConfig.loadSaveImg(imageView, downloadData.getVideoPreviewUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
                hLWBaseViewHolder.setText(C3850R.C3855id.tv_type, downloadData.getDescribe());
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
                    str = String.format(((BaseQuickAdapter) DownloadedAdapter.this).mContext.getResources().getString(C3850R.string.user_proportion), i + "%");
                } else if (watchSize != 0 && watchSize < 0) {
                    str = "已看完";
                }
                hLWBaseViewHolder.setText(C3850R.C3855id.tv_proportion, str);
                hLWBaseViewHolder.setText(C3850R.C3855id.tv_length, Formatter.formatShortFileSize(((BaseQuickAdapter) DownloadedAdapter.this).mContext, downloadData.getTotalSize()));
                if (downloadData.getType() == 2) {
                    String stringForTime = TimeUtils.stringForTime(downloadData.getVideoDuration() * 1000);
                    hLWBaseViewHolder.setText(C3850R.C3855id.tv_title, StringUtils.emptyString(downloadData.getVideoTitle()));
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
            if (!TextUtils.isEmpty(downloadData.getLabelUrl())) {
                hLWBaseViewHolder.setGone(C3850R.C3855id.iv_label, true);
                hLWBaseViewHolder.mHImageConfig.loadSaveImg((ImageView) hLWBaseViewHolder.getView(C3850R.C3855id.iv_label), downloadData.getLabelUrl(), CacheMovieManager.getInstance().getVideoImgFolder());
            } else {
                hLWBaseViewHolder.setGone(C3850R.C3855id.iv_label, false);
            }
            hLWBaseViewHolder.setText(C3850R.C3855id.tv_download_album, isDownloadAlbum(m3U8DloaderTask, downloadData) ? "已经下载" : "下载到相册");
            hLWBaseViewHolder.setOnClickListener(C3850R.C3855id.tv_download_album, new HOnClickListener() { // from class: com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter.2.1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    if (System.currentTimeMillis() - DownloadedAdapter.this.clickTime >= 1000) {
                        DownloadedAdapter.this.clickTime = System.currentTimeMillis();
                        if (C38912.this.isDownloadAlbum(m3U8DloaderTask, downloadData)) {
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
                                C38921 r3 = C38921.this;
                                C38912.this.saveM3u8DloaderTask(m3U8DloaderTask, true);
                                EventBus.getDefault().post("", EventBusHub.REFRESH_ABLUM_DOWN_DATA);
                            }
                        });
                    }
                }
            });
        }

        public boolean isDownloadAlbum(M3U8DloaderTask m3U8DloaderTask, DownloadData downloadData) {
            String md5MovieId6 = NumberUtils.getMd5MovieId6(downloadData.getId());
            Map map = DownloadedAdapter.this.map;
            if (map.containsKey(getTitle(downloadData.getVideoTitle()) + md5MovieId6 + ".mp4")) {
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
