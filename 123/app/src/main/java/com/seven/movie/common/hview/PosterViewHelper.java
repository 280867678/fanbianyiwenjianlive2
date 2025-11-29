package com.seven.movie.common.hview;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.PosterGroupInfo;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.view.HPreVideoView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.CollectMovieModule;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.shuyu.gsyvideoplayer.builder.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import org.simple.eventbus.EventBus;

/* loaded from: classes9.dex */
public class PosterViewHelper {
    private String filmTitle;
    private boolean isPlayPreVideo = false;
    private ImageView ivLabel;
    private ImageView ivPosterTag;
    private LinearLayout llHPosterContainer;
    private Context mContext;
    private PosterInfo mPosterInfo;
    private int playType;
    private HPreVideoView posterHPreVideoView;
    private ImageView posterView;
    private String preVideoUrl;
    private TextView tvGood;
    private TextView tvPlayNum;
    private TextView tvPosterSubTitle;
    private TextView tvPosterTitle;
    private TextView tvVideoDuration;
    private int videoId;

    public void bindOnlyLargeADMovie(String str) {
    }

    public PosterViewHelper(Context context) {
        this.mContext = context;
    }

    public void setCommonView(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.llHPosterContainer = linearLayout;
        this.ivPosterTag = imageView;
        this.tvPosterSubTitle = textView2;
        this.tvPosterTitle = textView;
    }

    public void bindPoster(PosterInfo posterInfo) {
        this.mPosterInfo = posterInfo;
        String title = posterInfo.getTitle();
        int isIsFree = posterInfo.isIsFree();
        String posterUrl = posterInfo.getPosterUrl();
        posterInfo.getId();
        posterInfo.getPreviewGif();
        posterInfo.getDuration();
        String filmTimeOrDoubanScoreOrTvNum = posterInfo.getFilmTimeOrDoubanScoreOrTvNum();
        posterInfo.getSubTitle(ChannelInfoMgr.getShowPlayNum());
        String goods = posterInfo.getGoods();
        HPreVideoView hPreVideoView = this.posterHPreVideoView;
        if (hPreVideoView != null) {
            hPreVideoView.loadImage(posterUrl, 4);
        }
        setRightIcon(isIsFree);
        this.tvVideoDuration.setText(filmTimeOrDoubanScoreOrTvNum);
        this.tvPosterTitle.setMaxLines(2);
        this.tvPosterTitle.setText(title);
        this.tvPosterSubTitle.setVisibility(8);
        TextView textView = this.tvGood;
        if (textView != null) {
            textView.setText(goods);
        }
    }

    public void bindVerticalPoster(String str, int i, int i2, String str2, boolean z, boolean z2, String str3, String str4, PosterInfo posterInfo, int i3) {
        this.filmTitle = str4;
        this.videoId = i;
        this.mPosterInfo = posterInfo;
        this.preVideoUrl = posterInfo.getPreviewGif();
        this.playType = i3;
        this.posterHPreVideoView.loadImage(str, 4);
        setRightIcon(i2);
        if (z2) {
            setPaoMianData(z, str2, str3, str4, true, posterInfo.getType() == 25);
        } else {
            setHLWData(str2, str4, posterInfo.getGoods());
        }
        if (!TextUtils.isEmpty(posterInfo.getLobelUrl())) {
            this.ivLabel.setVisibility(0);
            new HImageConfig(this.mContext).loadImg(this.ivLabel, posterInfo.getLobelUrl());
        } else {
            this.ivLabel.setVisibility(8);
        }
        drawPreThumb();
        clickThumbHasPre();
    }

    public void bindVerticalPoster(String str, int i, int i2, String str2, boolean z, boolean z2, String str3, String str4, PosterInfo posterInfo, boolean z3, String str5) {
        this.filmTitle = str4;
        this.videoId = i;
        this.mPosterInfo = posterInfo;
        this.preVideoUrl = posterInfo.getPreviewGif();
        this.posterHPreVideoView.loadImage(str, 4);
        setRightIcon(i2);
        if (z2) {
            setPaoMianData(z, str2, str3, str4, z3);
        } else {
            setHLWData(str2, str4, str5);
        }
        if (!TextUtils.isEmpty(posterInfo.getLobelUrl())) {
            this.ivLabel.setVisibility(0);
            new HImageConfig(this.mContext).loadImg(this.ivLabel, posterInfo.getLobelUrl());
        } else {
            this.ivLabel.setVisibility(8);
        }
        drawPreThumb();
        clickThumbHasPre();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void record(PosterInfo posterInfo) {
        PosterGroupInfo posterGroupInfo;
        if (posterInfo != null && (posterGroupInfo = posterInfo.getPosterGroupInfo()) != null) {
            new CollectMovieModule(posterGroupInfo.getModuleId(), posterGroupInfo.getPlateId(), posterGroupInfo.getType()).record();
        }
    }

    private void drawPreThumb() {
        if (StringUtils.isNotEmpty(this.preVideoUrl)) {
            this.isPlayPreVideo = true;
        }
        this.posterHPreVideoView.uiToNormal();
    }

    private void clickThumbHasPre() {
        this.posterHPreVideoView.getThumbImageViewLayout().setOnLongClickListener(new View.OnLongClickListener() { // from class: com.seven.movie.common.hview.PosterViewHelper.1
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                PosterRecyclerViewScrollListener.getInstance().pressLongPreView();
                PosterViewHelper.this.playThumbVideo(PosterRecyclerViewScrollListener.getInstance().prePlayer);
                return true;
            }
        });
        this.posterHPreVideoView.getThumbImageViewLayout().setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.hview.PosterViewHelper.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PosterViewHelper posterViewHelper = PosterViewHelper.this;
                posterViewHelper.record(posterViewHelper.mPosterInfo);
                PosterViewHelper posterViewHelper2 = PosterViewHelper.this;
                posterViewHelper2.openVideoPlay(posterViewHelper2.videoId);
            }
        });
        this.llHPosterContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.hview.PosterViewHelper.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PosterViewHelper posterViewHelper = PosterViewHelper.this;
                posterViewHelper.record(posterViewHelper.mPosterInfo);
                PosterViewHelper posterViewHelper2 = PosterViewHelper.this;
                posterViewHelper2.openVideoPlay(posterViewHelper2.videoId);
            }
        });
    }

    public void bindHorizontalPoster(String str, String str2, int i, int i2, String str3, boolean z, boolean z2, String str4, String str5, PosterInfo posterInfo, int i3) {
        this.filmTitle = str5;
        this.videoId = i;
        this.mPosterInfo = posterInfo;
        this.preVideoUrl = str2;
        this.playType = i3;
        this.posterHPreVideoView.loadImage(str, 4);
        setRightIcon(i2);
        if (z2) {
            setPaoMianData(z, str3, str4, str5, false, posterInfo.getType() == 25);
        } else {
            setHLWData(str3, str5, posterInfo.getGoods(), posterInfo.getStringPlayNum());
        }
        if (!TextUtils.isEmpty(posterInfo.getLobelUrl())) {
            this.ivLabel.setVisibility(0);
            new HImageConfig(this.mContext).loadImg(this.ivLabel, posterInfo.getLobelUrl());
        } else {
            this.ivLabel.setVisibility(8);
        }
        drawPreThumb();
        clickThumbHasPre();
    }

    public void bindHorizontalPoster(String str, String str2, int i, int i2, String str3, boolean z, boolean z2, String str4, String str5, boolean z3, String str6, String str7, String str8) {
        this.filmTitle = str5;
        this.videoId = i;
        this.preVideoUrl = str2;
        this.posterHPreVideoView.loadImage(str, 4);
        setRightIcon(i2);
        if (z2) {
            setPaoMianData(z, str3, str4, str5, z3);
        } else {
            setHLWData(str3, str5, str6, str7);
        }
        if (!TextUtils.isEmpty(str8)) {
            this.ivLabel.setVisibility(0);
            new HImageConfig(this.mContext).loadImg(this.ivLabel, str8);
        } else {
            this.ivLabel.setVisibility(8);
        }
        drawPreThumb();
        clickThumbHasPre();
    }

    public void bindHorizontalPoster(String str, String str2, int i, int i2, String str3, boolean z, boolean z2, String str4, String str5, boolean z3, String str6, String str7, String str8, int i3) {
        this.playType = i3;
        bindHorizontalPoster(str, str2, i, i2, str3, z, z2, str4, str5, z3, str6, str7, str8);
    }

    public void bindHorizontalPoster(String str, String str2, String str3, final int i, String str4, String str5, String str6) {
        this.filmTitle = str3;
        this.videoId = i;
        this.posterHPreVideoView.loadImage(str, 4);
        this.tvVideoDuration.setText(str2);
        this.tvPosterTitle.setMaxLines(2);
        this.tvPosterTitle.setText(str3);
        this.tvPosterSubTitle.setVisibility(8);
        this.tvPlayNum.setVisibility(0);
        this.tvGood.setVisibility(0);
        this.ivPosterTag.setVisibility(8);
        this.tvPlayNum.setText(str4);
        this.tvGood.setText(str5);
        if (!TextUtils.isEmpty(str6)) {
            this.ivLabel.setVisibility(0);
            new HImageConfig(this.mContext).loadImg(this.ivLabel, str6);
        } else {
            this.ivLabel.setVisibility(8);
        }
        this.posterHPreVideoView.getThumbImageViewLayout().setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.hview.PosterViewHelper.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PosterViewHelper.this.openVideoPlay(i);
            }
        });
        this.llHPosterContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.hview.PosterViewHelper.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PosterViewHelper.this.openVideoPlay(i);
            }
        });
    }

    public void setPaoMianData(boolean z, String str, String str2, String str3, boolean z2) {
        if (z) {
            this.tvVideoDuration.setTextColor(ContextCompat.getColor(this.mContext, R.color.theme));
            if ("0.0".equals(str)) {
                this.tvVideoDuration.setText("");
            } else {
                TextStyleUtils.setDBScoreText(this.mContext, this.tvVideoDuration, str);
            }
        } else {
            this.tvVideoDuration.setTextColor(ContextCompat.getColor(this.mContext, R.color.public_white));
            this.tvVideoDuration.setTextSize(2, 12.0f);
            this.tvVideoDuration.setText(str);
        }
        if (z2) {
            this.tvPosterTitle.setMaxLines(2);
            this.tvPosterTitle.setText(str3);
            this.tvPosterSubTitle.setVisibility(8);
            return;
        }
        this.tvPosterSubTitle.setVisibility(0);
        this.tvPosterSubTitle.setText(StringUtils.emptyString(str2));
        this.tvPosterTitle.setMaxLines(1);
        this.tvPosterTitle.setText(str3);
    }

    public void setPaoMianData(boolean z, String str, String str2, String str3, boolean z2, boolean z3) {
        if (z) {
            this.tvVideoDuration.setTextColor(ContextCompat.getColor(this.mContext, R.color.theme));
            if ("0.0".equals(str)) {
                this.tvVideoDuration.setText("");
            } else {
                TextStyleUtils.setDBScoreText(this.mContext, this.tvVideoDuration, str);
            }
        } else {
            this.tvVideoDuration.setTextColor(ContextCompat.getColor(this.mContext, R.color.public_white));
            this.tvVideoDuration.setTextSize(2, 12.0f);
            this.tvVideoDuration.setText(str);
        }
        if (z2 && !z3) {
            this.tvPosterSubTitle.setVisibility(0);
            this.tvPosterSubTitle.setText(StringUtils.emptyString(str2));
            this.tvPosterTitle.setMaxLines(2);
            this.tvPosterTitle.setText(str3);
        } else if (z3) {
            this.tvPosterSubTitle.setVisibility(8);
            this.tvPosterTitle.setMaxLines(2);
            this.tvPosterTitle.setText(str3);
        } else {
            this.tvPosterSubTitle.setVisibility(0);
            this.tvPosterSubTitle.setText(StringUtils.emptyString(str2));
            this.tvPosterTitle.setMaxLines(1);
            this.tvPosterTitle.setText(str3);
        }
    }

    public void setHLWData(String str, String str2, String str3) {
        this.tvVideoDuration.setText(str);
        this.tvPosterTitle.setMaxLines(2);
        this.tvPosterTitle.setText(str2);
        this.tvPosterSubTitle.setVisibility(8);
        TextView textView = this.tvGood;
        if (textView != null) {
            textView.setText(str3);
        }
    }

    public void setHLWData(String str, String str2, String str3, String str4) {
        setHLWData(str, str2, str3);
        TextView textView = this.tvPlayNum;
        if (textView != null) {
            textView.setText(str4);
        }
    }

    public void bindOnlyLargeADTop(final PBootADs pBootADs) {
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerPlaceholderPosterVertical();
        hImageConfig.loadRounderImage(this.posterView, pBootADs != null ? pBootADs.getThumbnailUrl() : "", 4);
        this.llHPosterContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.hview.PosterViewHelper.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                EventBus.getDefault().post(pBootADs, EventBusHub.AD.CLICK_BOOT_ADS);
            }
        });
    }

    public void bindOnlyLargeADGroup(final PBootADs pBootADs) {
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerPlaceholderPosterVertical();
        hImageConfig.loadRounderImage(this.posterView, pBootADs != null ? pBootADs.getThumbnailUrl() : "", 4);
        this.llHPosterContainer.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.hview.PosterViewHelper.7
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                EventBus.getDefault().post(pBootADs, EventBusHub.AD.CLICK_BOOT_ADS);
            }
        });
    }

    public void setRightIcon(int i) {
        if (i == 0) {
            this.ivPosterTag.setVisibility(0);
            this.ivPosterTag.setImageResource(R.mipmap.home_cover_tag_free);
        } else if (i == 2) {
            this.ivPosterTag.setVisibility(0);
            this.ivPosterTag.setImageResource(R.mipmap.home_cover_tag_pay);
        } else {
            this.ivPosterTag.setVisibility(8);
        }
    }

    public void playThumbVideo(final IPrePlayer iPrePlayer) {
        if (!PosterRecyclerViewScrollListener.getInstance().isDisablePrePlay()) {
            if (!StringUtils.isEmpty(this.preVideoUrl)) {
                new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.common.hview.PosterViewHelper.8
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayerManager.getInstance().onRelease();
                        if (PosterViewHelper.this.posterHPreVideoView != null) {
                            String videoHost = SessionManager.getDefault().getVideoHost(PosterViewHelper.this.preVideoUrl);
                            new GSYVideoOptionBuilder().setVideoAllCallBack(new VideoAllCallBack() { // from class: com.seven.movie.common.hview.PosterViewHelper.8.1
                                boolean isStart = false;

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickBlankFullscreen(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickBlankFullscreen(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickResume(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickResume(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickResumeFullscreen(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickResumeFullscreen(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickSeekbar(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickSeekbar(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickSeekbarFullscreen(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickSeekbarFullscreen(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickStartError(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickStartError(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickStartIcon(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickStartIcon(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickStartThumb(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickStartThumb(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickStop(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickStop(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onClickStopFullscreen(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onClickStopFullscreen(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onComplete(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onComplete(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onEnterFullscreen(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onEnterFullscreen(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onEnterSmallWidget(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onEnterSmallWidget(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onQuitFullscreen(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onQuitFullscreen(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onQuitSmallWidget(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onQuitSmallWidget(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public void onStartPrepared(String str, Object... objArr) {
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onTouchScreenSeekLight(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onTouchScreenSeekLight(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onTouchScreenSeekPosition(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onTouchScreenSeekPosition(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public /* synthetic */ void onTouchScreenSeekVolume(String str, Object... objArr) {
                                    VideoAllCallBack.CC.$default$onTouchScreenSeekVolume(this, str, objArr);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public void onPrepared(String str, Object... objArr) {
                                    this.isStart = true;
                                    IPrePlayer iPrePlayer2 = iPrePlayer;
                                    if (iPrePlayer2 != null) {
                                        iPrePlayer2.onPlayStart();
                                    }
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public void onPlayError(String str, Object... objArr) {
                                    this.isStart = false;
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public void onClickBlank(String str, Object... objArr) {
                                    PosterViewHelper posterViewHelper = PosterViewHelper.this;
                                    posterViewHelper.openVideoPlay(posterViewHelper.videoId);
                                }

                                @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
                                public void onAutoComplete(String str, Object... objArr) {
                                    IPrePlayer iPrePlayer2 = iPrePlayer;
                                    if (iPrePlayer2 != null && this.isStart) {
                                        this.isStart = false;
                                        iPrePlayer2.onPlayComplete();
                                    }
                                }
                            }).setNeedShowWifiTip(false).build((StandardGSYVideoPlayer) PosterViewHelper.this.posterHPreVideoView);
                            PosterViewHelper.this.posterHPreVideoView.prepare("1", ProxyCacheDefaultManager.getInstance().getProxyUrl(AppManager.getAppManager().getApp(), videoHost), PosterViewHelper.this.videoId);
                            PosterViewHelper.this.posterHPreVideoView.start();
                        }
                    }
                }, 500L);
            } else if (PosterRecyclerViewScrollListener.getInstance().isLongPressPreView()) {
                ToastUtils.showShort("该影片没有预览图！");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openVideoPlay(int i) {
        if (this.playType == 9) {
            StartActivityUtils.playerActivity(i);
            return;
        }
        EventBus.getDefault().post(true, EventBusHub.SEARCH_RESULT);
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(this.playType);
        EventBus.getDefault().post(addressInfoq, EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
    }

    public void setTvVideoDuration(TextView textView) {
        this.tvVideoDuration = textView;
    }

    public void setGoodView(TextView textView) {
        this.tvGood = textView;
    }

    public void setPlayNum(TextView textView) {
        this.tvPlayNum = textView;
    }

    public boolean isPlayPreVideo() {
        return this.isPlayPreVideo;
    }

    public void setPlayPreVideo(boolean z) {
        this.isPlayPreVideo = z;
    }

    public void setPosterView(ImageView imageView) {
        this.posterView = imageView;
    }

    public void setIvLabel(ImageView imageView) {
        this.ivLabel = imageView;
    }

    public void setPosterHVidePlayer(HPreVideoView hPreVideoView) {
        this.posterHPreVideoView = hPreVideoView;
    }
}
