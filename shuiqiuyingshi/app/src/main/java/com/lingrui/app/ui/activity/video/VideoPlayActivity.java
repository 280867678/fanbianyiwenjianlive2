package com.lingrui.app.ui.activity.video;

import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.android.volley.AuthFailureError;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.jaeger.library.StatusBarUtil;
import com.lingrui.app.BuildConfig;
import com.lingrui.app.base.BaseActivity;
import com.lingrui.app.base.BaseApplication;
import com.lingrui.app.base.Constant;
import com.lingrui.app.entity.AdvertInfo;
import com.lingrui.app.entity.ClassifyVideo;
import com.lingrui.app.entity.CollectionVideo;
import com.lingrui.app.entity.CollectionVideoDao;
import com.lingrui.app.entity.DownLoadVideo;
import com.lingrui.app.entity.DownLoadVideoDao;
import com.lingrui.app.entity.FeedBack;
import com.lingrui.app.entity.HistoryPlayer;
import com.lingrui.app.entity.HistoryPlayerDao;
import com.lingrui.app.entity.Share;
import com.lingrui.app.entity.Version;
import com.lingrui.app.entity.VideoDetail;
import com.lingrui.app.net.ApiMethods;
import com.lingrui.app.net.RetrofitObserver;
import com.lingrui.app.net.interfaces.RequestDataListen;
import com.lingrui.app.ui.activity.video.VideoPlayActivity;
import com.lingrui.app.utils.ActivityManager;
import com.lingrui.app.utils.AppUtils;
import com.lingrui.app.utils.FastBlurUtil;
import com.lingrui.app.utils.GlideRoundTransform;
import com.lingrui.app.utils.GlideUtils;
import com.lingrui.app.utils.LogUtils;
import com.lingrui.app.utils.OrientationUtils;
import com.lingrui.app.utils.PreferencesUtil;
import com.lingrui.app.utils.QRCodeUtil;
import com.lingrui.app.utils.RSAEncrypt;
import com.lingrui.app.utils.ToastUtil;
import com.lingrui.app.view.DownLoadDialog;
import com.lingrui.app.view.FeedBackDialog;
import com.lingrui.app.view.SampleControlVideo;
import com.nesp.android.cling.Intents;
import com.nesp.android.cling.control.ClingPlayControl;
import com.nesp.android.cling.control.callback.ControlCallback;
import com.nesp.android.cling.entity.ClingDeviceList;
import com.nesp.android.cling.entity.IResponse;
import com.nesp.android.cling.listener.BrowseRegistryListener;
import com.nesp.android.cling.service.ClingUpnpService;
import com.nesp.android.cling.service.manager.ClingManager;
import com.nesp.android.cling.service.manager.DeviceManager;
import com.shuiqiuyingshi.pvod.R;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.listener.LockClickListener;
import com.shuyu.gsyvideoplayer.model.GSYVideoModel;
import com.shuyu.gsyvideoplayer.player.PlayerFactory;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.umeng.analytics.pro.am;
import com.zhy.adapter.recyclerview.CommonAdapter;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.io.File;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.greendao.query.WhereCondition;
import org.json.JSONObject;
import pro.dxys.ad.AdSdkDialog;
import pro.dxys.ad.AdSdkFeed;
import pro.dxys.ad.AdSdkReward;
import pro.dxys.ad.listener.OnAdSdkDialogListener;
import pro.dxys.ad.listener.OnAdSdkFeedListener;
import pro.dxys.ad.listener.OnAdSdkRewardListener;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public class VideoPlayActivity extends BaseActivity implements View.OnClickListener, RequestDataListen {
    public static final int ERROR_ACTION = 5;
    public static final int PAUSE_ACTION = 2;
    public static final int PLAY_ACTION = 1;
    public static final int STOP_ACTION = 3;
    public static final int TRANSITIONING_ACTION = 4;
    public static boolean isPlay;
    public static ClingPlayControl mClingPlayControl;
    public static SampleControlVideo sampleControlVideo;
    public static int selectionPosition;
    public static VideoDetail videoDetail;
    private CommonAdapter<GSYVideoModel> DownLoadPopAdapter;
    @BindView(R.id.adContainer)
    FrameLayout adContainer;
    private AdSdkDialog adSdkDialog;
    public AdvertInfo.DataBean advertInfo;
    int continuePosition;
    public int currentPosition;
    int currentPositionWhenPlaying;
    private DownLoadDialog downLoadDialog;
    private PopupWindow downloadPopupWindow;
    private FeedBackDialog feedBackDialog;
    private String friendlyName;
    int id;
    private int inspireAdvert;
    private long inspireTime;
    private PopupWindow introductionPopupWindow;
    public boolean isAllScreen;
    private boolean isDownLoadAd;
    public boolean isPause;
    public boolean isPlayEnd;
    public boolean isScreen;
    public boolean isSort;
    private boolean isUpdateSelectionPopupWindow;
    @BindView(R.id.iv_ad_back)
    ImageView ivAdBack;
    @BindView(R.id.iv_error_back)
    ImageView ivErrorBack;
    @BindView(R.id.iv_play_source_icon)
    public ImageView ivPlaySourceIcon;
    @BindView(R.id.iv_screen_back)
    ImageView ivScreenBack;
    @BindView(R.id.iv_video_error_back)
    ImageView ivVideoErrorBack;
    @BindView(R.id.like_recyclerView)
    RecyclerView likeRecyclerView;
    @BindView(R.id.ll_error)
    public LinearLayout llError;
    @BindView(R.id.ll_for_screen)
    public LinearLayout llForScreen;
    @BindView(R.id.ll_video_ad)
    LinearLayout llVideoAd;
    @BindView(R.id.ll_video_error)
    LinearLayout llVideoError;
    @BindView(R.id.ll_video_play_error)
    LinearLayout llVideoPlayError;
    @BindView(R.id.ll_video_player)
    public LinearLayout llVideoPlayer;
    public BroadcastReceiver mTransportStateBroadcastReceiver;
    @BindView(R.id.nested_scroll_view)
    NestedScrollView nestedScrollView;
    public OrientationUtils orientationUtils;
    private HashMap<String, String> playHeaderMap;
    private CommonAdapter<VideoDetail.VodInfoBean.VodUrlWithPlayerBean> playSourceAdapter;
    private PopupWindow playSourcePopupWindow;
    public CommonAdapter<String> selectionAdapter;
    private CommonAdapter<GSYVideoModel> selectionPopAdapter;
    @BindView(R.id.selection_recyclerView)
    RecyclerView selectionRecyclerView;
    private PopupWindow sharePopupWindow;
    private PopupWindow sharePosterPopupWindow;
    @BindView(R.id.tv_collection)
    TextView tvCollection;
    @BindView(R.id.tv_error)
    TextView tvError;
    @BindView(R.id.tv_exit_screen)
    TextView tvExitScreen;
    @BindView(R.id.tv_feedback)
    TextView tvFeedback;
    @BindView(R.id.tv_introduction)
    TextView tvIntroduction;
    @BindView(R.id.tv_look_ad)
    TextView tvLookAd;
    @BindView(R.id.tv_no_wifi)
    public TextView tvNoWifi;
    @BindView(R.id.tv_play_source)
    public TextView tvPlaySourceDetail;
    @BindView(R.id.tv_push_update)
    TextView tvPushUpdate;
    @BindView(R.id.tv_retry)
    TextView tvRetry;
    @BindView(R.id.tv_screen_device)
    TextView tvScreenDevice;
    @BindView(R.id.tv_shape)
    TextView tvShape;
    @BindView(R.id.tv_source)
    TextView tvSource;
    @BindView(R.id.tv_swap_device)
    TextView tvSwapDevice;
    @BindView(R.id.tv_update_selection)
    public TextView tvUpdateSelection;
    @BindView(R.id.tv_video_content)
    TextView tvVideoContent;
    @BindView(R.id.tv_video_error)
    TextView tvVideoError;
    @BindView(R.id.tv_video_error_tip)
    TextView tvVideoErrorTip;
    @BindView(R.id.tv_video_name)
    TextView tvVideoName;
    @BindView(R.id.tv_video_retry)
    TextView tvVideoRetry;
    @BindView(R.id.tv_video_type)
    TextView tvVideoType;
    int typeId;
    private PopupWindow updateSelectionPopupWindow;
    public int videoId;
    public static final List<String> blueList = new ArrayList();
    public static final List<GSYVideoModel> urlList = new ArrayList();
    public static int urlPosition = 0;
    public static Handler mHandler = new InnerHandler();
    public static BrowseRegistryListener mBrowseRegistryListener = new BrowseRegistryListener();
    public boolean isFirst = true;
    public boolean isAd = true;
    public String sourceStr = "https://www.evopdtlnm.com/vod/id_" + System.currentTimeMillis() + ".html";
    public final List<VideoDetail.VodInfoBean.VodUrlWithPlayerBean> playSourceList = new ArrayList();
    public float speed = 1.0f;
    public int parseIndex = 0;
    public Handler handler = new Handler(new Handler.Callback() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$IjuaPuirkzsMZs96oUZMxPglapU
        {
            VideoPlayActivity.this = this;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return VideoPlayActivity.this.lambda$new$0$VideoPlayActivity(message);
        }
    });
    public ServiceConnection mUpnpServiceConnection = new ServiceConnection() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.1
        {
            VideoPlayActivity.this = this;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ClingUpnpService service = ((ClingUpnpService.LocalBinder) iBinder).getService();
            ClingManager clingManager = ClingManager.getInstance();
            clingManager.setUpnpService(service);
            clingManager.setDeviceManager(new DeviceManager());
            clingManager.getRegistry().addListener(VideoPlayActivity.mBrowseRegistryListener);
            clingManager.searchDevices();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ClingManager.getInstance().setUpnpService(null);
        }
    };
    private List<FeedBack> feedBackList = new ArrayList();

    static /* synthetic */ int access$108(VideoPlayActivity videoPlayActivity) {
        int i = videoPlayActivity.inspireAdvert;
        videoPlayActivity.inspireAdvert = i + 1;
        return i;
    }

    public /* synthetic */ boolean lambda$new$0$VideoPlayActivity(Message message) {
        this.tvNoWifi.setVisibility(8);
        return false;
    }

    /* loaded from: classes6.dex */
    public class TransportStateBroadcastReceiver extends BroadcastReceiver {
        private TransportStateBroadcastReceiver() {
            VideoPlayActivity.this = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (Intents.ACTION_PLAYING.equals(action)) {
                VideoPlayActivity.mHandler.sendEmptyMessage(1);
            } else if (Intents.ACTION_PAUSED_PLAYBACK.equals(action)) {
                VideoPlayActivity.mHandler.sendEmptyMessage(2);
            } else if (Intents.ACTION_STOPPED.equals(action)) {
                VideoPlayActivity.mHandler.sendEmptyMessage(3);
            } else if (!Intents.ACTION_TRANSITIONING.equals(action)) {
            } else {
                VideoPlayActivity.mHandler.sendEmptyMessage(4);
            }
        }
    }

    /* loaded from: classes6.dex */
    private static final class InnerHandler extends Handler {
        private InnerHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                LogUtils.e("Execute PLAY_ACTION");
                VideoPlayActivity.mClingPlayControl.setCurrentState(1);
            } else if (i == 2) {
                LogUtils.e("Execute PAUSE_ACTION");
                VideoPlayActivity.mClingPlayControl.setCurrentState(2);
            } else if (i == 3) {
                LogUtils.e("Execute STOP_ACTION");
                VideoPlayActivity.mClingPlayControl.setCurrentState(3);
            } else if (i == 4) {
                LogUtils.e("Execute TRANSITIONING_ACTION");
            } else if (i != 5) {
            } else {
                LogUtils.e("Execute ERROR_ACTION");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lingrui.app.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_play);
        ButterKnife.bind(this);
        String string = PreferencesUtil.getString(am.aw);
        this.inspireAdvert = PreferencesUtil.getInt("inspireAdvert");
        this.inspireTime = PreferencesUtil.getLong("inspireTime");
        if (!TextUtils.isEmpty(string)) {
            AdvertInfo.DataBean dataBean = (AdvertInfo.DataBean) new Gson().fromJson(string, (Class<Object>) AdvertInfo.DataBean.class);
            this.advertInfo = dataBean;
            if (dataBean == null) {
                this.llVideoPlayer.setVisibility(0);
                this.llVideoAd.setVisibility(8);
                this.isAd = false;
                return;
            }
            if (dataBean.getPlay_screen_advert() == 1) {
                AdSdkDialog adSdkDialog = new AdSdkDialog(this, new OnAdSdkDialogListener() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.2
                    @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                    public void onAdClick() {
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                    public void onAdClose() {
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                    public void onError(String str) {
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                    public void onLoaded() {
                    }

                    {
                        VideoPlayActivity.this = this;
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
                    public void onAdShow() {
                        if (VideoPlayActivity.this.advertInfo.getInspire_advert() != 0) {
                            if (VideoPlayActivity.this.advertInfo.getInspire_advert() <= VideoPlayActivity.this.inspireAdvert) {
                                if (VideoPlayActivity.this.inspireTime == 0) {
                                    VideoPlayActivity.this.inspireAdvert();
                                    return;
                                } else if (!AppUtils.IsYesterday(new Date(VideoPlayActivity.this.inspireTime))) {
                                    return;
                                } else {
                                    PreferencesUtil.clearKey("inspireAdvert");
                                    PreferencesUtil.clearKey("inspireTime");
                                    VideoPlayActivity.this.inspireAdvert();
                                    return;
                                }
                            }
                            if (AppUtils.IsYesterday(new Date(VideoPlayActivity.this.inspireTime))) {
                                PreferencesUtil.clearKey("inspireAdvert");
                                PreferencesUtil.clearKey("inspireTime");
                            }
                            VideoPlayActivity.this.inspireAdvert();
                        }
                    }
                });
                this.adSdkDialog = adSdkDialog;
                adSdkDialog.show();
            } else if (this.advertInfo.getInspire_advert() != 0) {
                if (this.advertInfo.getInspire_advert() > this.inspireAdvert) {
                    if (AppUtils.IsYesterday(new Date(this.inspireTime))) {
                        PreferencesUtil.clearKey("inspireAdvert");
                        PreferencesUtil.clearKey("inspireTime");
                    }
                    inspireAdvert();
                } else if (this.inspireTime == 0) {
                    inspireAdvert();
                    return;
                } else if (AppUtils.IsYesterday(new Date(this.inspireTime))) {
                    PreferencesUtil.clearKey("inspireAdvert");
                    PreferencesUtil.clearKey("inspireTime");
                    inspireAdvert();
                }
            } else {
                this.isAd = false;
            }
            if (this.advertInfo.getBefore_play_advert() != 1) {
                if (this.advertInfo.getBefore_play_advert() == 0) {
                    this.isAd = false;
                }
                this.llVideoPlayer.setVisibility(0);
                this.llVideoAd.setVisibility(8);
                if (this.advertInfo.getInspire_advert() <= this.inspireAdvert) {
                    this.isAd = false;
                }
            } else {
                this.isAd = false;
            }
        } else {
            this.isAd = false;
        }
        initView();
        initEvent();
        bindServices();
        registerReceivers();
    }

    public void initPlaque() {
        AdSdkDialog adSdkDialog = new AdSdkDialog(this, new OnAdSdkDialogListener() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.3
            {
                VideoPlayActivity.this = this;
            }

            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
            public void onAdShow() {
                LogUtils.e("onAdShow");
            }

            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
            public void onAdClick() {
                LogUtils.e("onAdClick");
            }

            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
            public void onError(String str) {
                LogUtils.e("onError = " + str);
            }

            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
            public void onAdClose() {
                LogUtils.e("onAdClose");
            }

            @Override // pro.dxys.ad.listener.OnAdSdkDialogListener
            public void onLoaded() {
                LogUtils.e("onLoaded");
            }
        });
        this.adSdkDialog = adSdkDialog;
        adSdkDialog.show();
    }

    public void dismissAdSdkDialog() {
        AdSdkDialog adSdkDialog = this.adSdkDialog;
        if (adSdkDialog != null) {
            adSdkDialog.dismiss();
        }
    }

    private void registerReceivers() {
        this.mTransportStateBroadcastReceiver = new TransportStateBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(Intents.ACTION_PLAYING);
        intentFilter.addAction(Intents.ACTION_PAUSED_PLAYBACK);
        intentFilter.addAction(Intents.ACTION_STOPPED);
        intentFilter.addAction(Intents.ACTION_TRANSITIONING);
        registerReceiver(this.mTransportStateBroadcastReceiver, intentFilter);
    }

    private void bindServices() {
        bindService(new Intent(this, ClingUpnpService.class), this.mUpnpServiceConnection, 1);
    }

    public void initView() {
        OrientationUtils orientationUtils = new OrientationUtils(this, sampleControlVideo);
        this.orientationUtils = orientationUtils;
        orientationUtils.setEnable(false);
        mClingPlayControl = new ClingPlayControl();
        sampleControlVideo = (SampleControlVideo) findViewById(R.id.video_player);
        this.videoId = this.id;
        selectionPosition = this.continuePosition;
        this.currentPosition = this.currentPositionWhenPlaying;
        List<HistoryPlayer> list = BaseApplication.getDaoSession().getHistoryPlayerDao().queryBuilder().where(HistoryPlayerDao.Properties.VodId.eq(Integer.valueOf(this.videoId)), new WhereCondition[0]).list();
        List<CollectionVideo> list2 = BaseApplication.getDaoSession().getCollectionVideoDao().queryBuilder().where(CollectionVideoDao.Properties.VodId.eq(Integer.valueOf(this.videoId)), new WhereCondition[0]).list();
        if (list != null && list.size() > 0) {
            HistoryPlayer historyPlayer = list.get(0);
            urlPosition = historyPlayer.getPlaySourcePosition();
            this.currentPosition = historyPlayer.getVodCurrentTime();
            selectionPosition = historyPlayer.getCurrentPosition();
        } else if (list2 != null && list2.size() > 0) {
            CollectionVideo collectionVideo = list2.get(0);
            urlPosition = collectionVideo.getPlaySourcePosition();
            this.currentPosition = collectionVideo.getVodCurrentTime();
            selectionPosition = collectionVideo.getCurrentPosition();
        }
        if (list2 == null || list2.size() == 0) {
            Drawable drawable = getResources().getDrawable(R.mipmap.icon_collection);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.tvCollection.setCompoundDrawables(null, drawable, null, null);
            this.tvCollection.setText("收藏");
        } else {
            Drawable drawable2 = getResources().getDrawable(R.mipmap.icon_select_collection);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            this.tvCollection.setCompoundDrawables(null, drawable2, null, null);
            this.tvCollection.setText("已收藏");
        }
        String string = PreferencesUtil.getString(am.aw);
        if (!TextUtils.isEmpty(string)) {
            AdvertInfo.DataBean dataBean = (AdvertInfo.DataBean) new Gson().fromJson(string, (Class<Object>) AdvertInfo.DataBean.class);
            this.advertInfo = dataBean;
            if (dataBean.getVideo_detail_advert() == 1) {
                AdSdkFeed.showOne(this, this.adContainer, new OnAdSdkFeedListener() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.4
                    @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                    public void onAdClick() {
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                    public void onAdClose() {
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                    public void onAdShow() {
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                    public void onError(String str) {
                    }

                    @Override // pro.dxys.ad.listener.OnAdSdkFeedListener
                    public void onRender() {
                    }

                    {
                        VideoPlayActivity.this = this;
                    }
                });
            } else {
                this.isAd = false;
            }
        } else {
            this.isAd = false;
        }
        getData();
        this.feedBackList.add(new FeedBack("播放卡顿", true));
        this.feedBackList.add(new FeedBack("片源错误", false));
        this.feedBackList.add(new FeedBack("字幕有问题", false));
        this.feedBackList.add(new FeedBack("画音不同步", false));
        this.feedBackList.add(new FeedBack("进度条拖动失败", false));
        this.feedBackList.add(new FeedBack("无法播放", false));
    }

    public void inspireAdvert() {
        if (this.advertInfo != null) {
            new AdSdkReward(this, new OnAdSdkRewardListener() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.5
                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onAdClick() {
                }

                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onAdLoad() {
                }

                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onAdShow() {
                }

                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onError(String str) {
                }

                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onReward() {
                }

                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onVideoCached() {
                }

                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onVideoComplete() {
                }

                {
                    VideoPlayActivity.this = this;
                }

                @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
                public void onAdClose(boolean z) {
                    LogUtils.e("onAdClose = " + z);
                    VideoPlayActivity.access$108(VideoPlayActivity.this);
                    PreferencesUtil.clearKey("inspireAdvert");
                    PreferencesUtil.putInt("inspireAdvert", VideoPlayActivity.this.inspireAdvert);
                    PreferencesUtil.clearKey("inspireTime");
                    PreferencesUtil.putLong("inspireTime", System.currentTimeMillis());
                }
            }).show();
        }
    }

    private void getData() {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("time", String.valueOf(System.currentTimeMillis() / 1000));
        String str2 = null;
        try {
            str = RSAEncrypt.encryptByPublicKey(URLEncoder.encode(new Gson().toJson(hashMap)), RSAEncrypt.REQUEST_PUBLIC_KEY);
        } catch (Exception e) {
            e = e;
            str = null;
        }
        try {
            str2 = RSAEncrypt.encryptByPublicKey(URLEncoder.encode(String.valueOf(System.currentTimeMillis() / 1000)), RSAEncrypt.REQUEST_PUBLIC_KEY);
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            if (TextUtils.isEmpty(str)) {
            }
            ApiMethods.videoDetail(this.videoId, str, str2, new RetrofitObserver(this, 100));
            ApiMethods.videoPrefer(this.typeId, this.videoId, str2, new RetrofitObserver(this, 101));
            return;
        }
        if (TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
            ApiMethods.videoDetail(this.videoId, str, str2, new RetrofitObserver(this, 100));
            ApiMethods.videoPrefer(this.typeId, this.videoId, str2, new RetrofitObserver(this, 101));
            return;
        }
        ToastUtil.show(getString(R.string.parameters_encryption_failure));
    }

    private void initEvent() {
        this.ivScreenBack.setOnClickListener(this);
        this.tvSwapDevice.setOnClickListener(this);
        this.tvScreenDevice.setOnClickListener(this);
        this.tvExitScreen.setOnClickListener(this);
        this.ivErrorBack.setOnClickListener(this);
        this.tvError.setOnClickListener(this);
        this.tvSource.setOnClickListener(this);
        this.tvRetry.setOnClickListener(this);
        this.tvIntroduction.setOnClickListener(this);
        this.tvPushUpdate.setOnClickListener(this);
        this.tvCollection.setOnClickListener(this);
        this.tvShape.setOnClickListener(this);
        this.tvFeedback.setOnClickListener(this);
        this.tvUpdateSelection.setOnClickListener(this);
        this.ivVideoErrorBack.setOnClickListener(this);
        this.tvVideoError.setOnClickListener(this);
        this.tvVideoRetry.setOnClickListener(this);
        this.ivAdBack.setOnClickListener(this);
        this.tvLookAd.setOnClickListener(this);
        this.tvPlaySourceDetail.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = "";
        String str2 = null;
        switch (view.getId()) {
            case R.id.iv_ad_back /* 2131362118 */:
                selectionPosition = 0;
                ActivityManager.getAppManager().finishActivity();
                return;
            case R.id.iv_error_back /* 2131362126 */:
            case R.id.iv_screen_back /* 2131362136 */:
            case R.id.iv_video_error_back /* 2131362141 */:
                selectionPosition = 0;
                saveCurrentPositionWhenPlaying();
                ActivityManager.getAppManager().finishActivity();
                return;
            case R.id.iv_full_screen /* 2131362127 */:
                this.orientationUtils.resolveByClick();
                sampleControlVideo.getCurrentPlayer().startWindowFullscreen(this, true, true);
                return;
            case R.id.tv_collection /* 2131363022 */:
                if (this.tvCollection.getText().toString().trim().equals("收藏")) {
                    CollectionVideo collectionVideo = new CollectionVideo();
                    collectionVideo.setVodId(videoDetail.getVod_info().getVod_id());
                    collectionVideo.setVodName(videoDetail.getVod_info().getVod_name());
                    collectionVideo.setVodPic(videoDetail.getVod_info().getVod_pic());
                    collectionVideo.setVodScore(videoDetail.getVod_info().getVod_score());
                    collectionVideo.setTypeId(videoDetail.getVod_info().getType_id());
                    collectionVideo.setVodTimeAdd(videoDetail.getVod_info().getVod_time_add());
                    collectionVideo.setVodRemarks(videoDetail.getVod_info().getVod_remarks());
                    collectionVideo.setVodTotalTime(sampleControlVideo.getCurrentPlayer().getDuration());
                    collectionVideo.setCurrentPosition(selectionPosition);
                    BaseApplication.getDaoSession().getCollectionVideoDao().save(collectionVideo);
                    Drawable drawable = getResources().getDrawable(R.mipmap.icon_select_collection);
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    this.tvCollection.setCompoundDrawables(null, drawable, null, null);
                    this.tvCollection.setText("已收藏");
                    return;
                } else if (!this.tvCollection.getText().toString().trim().equals("已收藏")) {
                    return;
                } else {
                    CollectionVideo unique = BaseApplication.getDaoSession().getCollectionVideoDao().queryBuilder().where(CollectionVideoDao.Properties.VodId.eq(Integer.valueOf(this.videoId)), new WhereCondition[0]).unique();
                    if (unique != null) {
                        BaseApplication.getDaoSession().getCollectionVideoDao().deleteByKey(unique.getId());
                    }
                    Drawable drawable2 = getResources().getDrawable(R.mipmap.icon_collection);
                    drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                    this.tvCollection.setCompoundDrawables(null, drawable2, null, null);
                    this.tvCollection.setText("收藏");
                    return;
                }
            case R.id.tv_error /* 2131363034 */:
            case R.id.tv_video_error /* 2131363095 */:
                if (videoDetail.getVod_info() == null) {
                    return;
                }
                String encode = URLEncoder.encode("视频编号：" + videoDetail.getVod_info().getVod_id() + "\n视频名称：" + videoDetail.getVod_info().getVod_name() + "\n选集名称：" + blueList.get(selectionPosition) + "\n播放器编码：" + videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getCode() + "\n视频问题：无法播放");
                try {
                    str2 = RSAEncrypt.encryptByPublicKey(URLEncoder.encode(String.valueOf(System.currentTimeMillis() / 1000)), RSAEncrypt.REQUEST_PUBLIC_KEY);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (!TextUtils.isEmpty(str2)) {
                    String string = PreferencesUtil.getString("outIp");
                    if (!TextUtils.isEmpty(string)) {
                        str = string;
                    }
                    ApiMethods.saveLeaveMsg(encode, str, str2, new RetrofitObserver(this, 103));
                    return;
                }
                ToastUtil.show(getString(R.string.parameters_encryption_failure));
                return;
            case R.id.tv_exit_screen /* 2131363035 */:
                sampleControlVideo.setVisibility(0);
                this.llForScreen.setVisibility(8);
                sampleControlVideo.onVideoResume();
                this.isPause = false;
                this.isScreen = false;
                mClingPlayControl.stop(new ControlCallback() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.6
                    {
                        VideoPlayActivity.this = this;
                    }

                    @Override // com.nesp.android.cling.control.callback.ControlCallback
                    public void success(IResponse iResponse) {
                        LogUtils.e("success = " + iResponse.getResponse().toString());
                    }

                    @Override // com.nesp.android.cling.control.callback.ControlCallback
                    public void fail(IResponse iResponse) {
                        LogUtils.e("fail = " + iResponse.toString());
                    }
                });
                return;
            case R.id.tv_feedback /* 2131363036 */:
                VideoDetail videoDetail2 = videoDetail;
                if (videoDetail2 == null || videoDetail2.getVod_info() == null) {
                    return;
                }
                showFeedbackPopupWindow();
                return;
            case R.id.tv_introduction /* 2131363043 */:
                VideoDetail videoDetail3 = videoDetail;
                if (videoDetail3 == null || videoDetail3.getVod_info() == null) {
                    return;
                }
                showIntroductionPopupWindow();
                return;
            case R.id.tv_look_ad /* 2131363048 */:
                HashMap<String, String> hashMap = this.playHeaderMap;
                if (hashMap != null) {
                    initInspire(hashMap);
                    return;
                } else {
                    initInspire(new HashMap<>());
                    return;
                }
            case R.id.tv_play_source /* 2131363057 */:
            case R.id.tv_source /* 2131363072 */:
                VideoDetail videoDetail4 = videoDetail;
                if (videoDetail4 == null || videoDetail4.getVod_info() == null) {
                    return;
                }
                this.currentPosition = sampleControlVideo.getCurrentPlayer().getCurrentPositionWhenPlaying();
                showPlaySourcePopupWindow();
                return;
            case R.id.tv_push_update /* 2131363058 */:
                AdvertInfo.DataBean dataBean = this.advertInfo;
                if (dataBean != null) {
                    if (dataBean.getPush_update() == 1) {
                        DownLoadDialog downLoadDialog = new DownLoadDialog(this);
                        this.downLoadDialog = downLoadDialog;
                        downLoadDialog.setOnConfirmClickListener(new DownLoadDialog.onConfirmClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$Nl8mg01nvxlFyNkpT_3AVjIhi7o
                            {
                                VideoPlayActivity.this = this;
                            }

                            @Override // com.lingrui.app.view.DownLoadDialog.onConfirmClickListener
                            public final void onClickListener() {
                                VideoPlayActivity.this.lambda$onClick$1$VideoPlayActivity();
                            }
                        });
                        this.downLoadDialog.show();
                        return;
                    } else if (videoDetail.getVod_info() == null) {
                        return;
                    } else {
                        String encode2 = URLEncoder.encode("视频编号：" + videoDetail.getVod_info().getVod_id() + "\n视频名称：" + videoDetail.getVod_info().getVod_name() + "\n播放器编码：" + videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getCode() + "\n催更新");
                        try {
                            str2 = RSAEncrypt.encryptByPublicKey(URLEncoder.encode(String.valueOf(System.currentTimeMillis() / 1000)), RSAEncrypt.REQUEST_PUBLIC_KEY);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            String string2 = PreferencesUtil.getString("outIp");
                            if (!TextUtils.isEmpty(string2)) {
                                str = string2;
                            }
                            ApiMethods.saveLeaveMsg(encode2, str, str2, new RetrofitObserver(this, 102));
                            return;
                        }
                        ToastUtil.show(getString(R.string.parameters_encryption_failure));
                        return;
                    }
                } else if (videoDetail.getVod_info() == null) {
                    return;
                } else {
                    String encode3 = URLEncoder.encode("视频编号：" + videoDetail.getVod_info().getVod_id() + "\n视频名称：" + videoDetail.getVod_info().getVod_name() + "\n播放器编码：" + videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getCode() + "\n催更新");
                    try {
                        str2 = RSAEncrypt.encryptByPublicKey(URLEncoder.encode(String.valueOf(System.currentTimeMillis() / 1000)), RSAEncrypt.REQUEST_PUBLIC_KEY);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String string3 = PreferencesUtil.getString("outIp");
                        if (!TextUtils.isEmpty(string3)) {
                            str = string3;
                        }
                        ApiMethods.saveLeaveMsg(encode3, str, str2, new RetrofitObserver(this, 102));
                        return;
                    }
                    ToastUtil.show(getString(R.string.parameters_encryption_failure));
                    return;
                }
            case R.id.tv_retry /* 2131363062 */:
                this.parseIndex = 0;
                this.llError.setVisibility(8);
                this.llForScreen.setVisibility(8);
                sampleControlVideo.setVisibility(8);
                this.llVideoPlayer.setVisibility(0);
                judgeParsing(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getUrl(), videoDetail.getVod_info().getVod_url_with_player().get(urlPosition));
                return;
            case R.id.tv_shape /* 2131363070 */:
                VideoDetail videoDetail5 = videoDetail;
                if (videoDetail5 == null || videoDetail5.getVod_info() == null) {
                    return;
                }
                showSharePopupWindow();
                return;
            case R.id.tv_swap_device /* 2131363081 */:
            case R.id.video_screen /* 2131363119 */:
                this.llVideoPlayer.setVisibility(8);
                sampleControlVideo.setVisibility(8);
                this.llForScreen.setVisibility(0);
                this.llError.setVisibility(8);
                sampleControlVideo.onVideoPause();
                this.isPause = true;
                this.isScreen = true;
                Postcard build = ARouter.getInstance().build(Constant.ACTIVITY_URL_SCREEN);
                List<GSYVideoModel> list = urlList;
                build.withString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, list.get(selectionPosition).getUrl()).withString("name", list.get(selectionPosition).getTitle()).withInt("id", videoDetail.getVod_info().getVod_id()).navigation(this, 99);
                return;
            case R.id.tv_update_selection /* 2131363092 */:
                VideoDetail videoDetail6 = videoDetail;
                if (videoDetail6 == null || videoDetail6.getVod_info() == null) {
                    return;
                }
                showUpdateSelectionPopupWindow();
                return;
            case R.id.tv_video_retry /* 2131363098 */:
                initView();
                return;
            default:
                return;
        }
    }

    public /* synthetic */ void lambda$onClick$1$VideoPlayActivity() {
        if (isPlay) {
            sampleControlVideo.onVideoPause();
        }
        new AdSdkReward(this, new OnAdSdkRewardListener() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.7
            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdClick() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdLoad() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdShow() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onError(String str) {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onReward() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onVideoCached() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onVideoComplete() {
            }

            {
                VideoPlayActivity.this = this;
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdClose(boolean z) {
                if (!VideoPlayActivity.isPlay) {
                    VideoPlayActivity.sampleControlVideo.onVideoResume(false);
                }
                if (VideoPlayActivity.videoDetail.getVod_info() != null) {
                    VideoPlayActivity.this.downLoadDialog.dismiss();
                    String encode = URLEncoder.encode("视频编号：" + VideoPlayActivity.videoDetail.getVod_info().getVod_id() + "\n视频名称：" + VideoPlayActivity.videoDetail.getVod_info().getVod_name() + "\n播放器编码：" + VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getCode() + "\n催更新");
                    String str = null;
                    try {
                        str = RSAEncrypt.encryptByPublicKey(URLEncoder.encode(String.valueOf(System.currentTimeMillis() / 1000)), RSAEncrypt.REQUEST_PUBLIC_KEY);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(str)) {
                        String string = PreferencesUtil.getString("outIp");
                        if (TextUtils.isEmpty(string)) {
                            string = "";
                        }
                        ApiMethods.saveLeaveMsg(encode, string, str, new RetrofitObserver(VideoPlayActivity.this, 102));
                        return;
                    }
                    ToastUtil.show(VideoPlayActivity.this.getString(R.string.parameters_encryption_failure));
                }
            }
        }).show();
    }

    private void showIntroductionPopupWindow() {
        View inflate = LayoutInflater.from(this).inflate(R.layout.pop_introduction, (ViewGroup) null);
        this.introductionPopupWindow = new PopupWindow(inflate, -1, this.nestedScrollView.getHeight());
        ((TextView) inflate.findViewById(R.id.tv_name)).setText(videoDetail.getVod_info().getVod_name());
        ((TextView) inflate.findViewById(R.id.tv_director)).setText(getString(R.string.director) + videoDetail.getVod_info().getVod_director());
        ((TextView) inflate.findViewById(R.id.tv_starring)).setText(getString(R.string.actor) + videoDetail.getVod_info().getVod_actor());
        ((TextView) inflate.findViewById(R.id.tv_type)).setText(getString(R.string.video_type) + videoDetail.getVod_info().getVod_class());
        ((TextView) inflate.findViewById(R.id.tv_region)).setText(getString(R.string.video_area) + videoDetail.getVod_info().getVod_area());
        ((TextView) inflate.findViewById(R.id.tv_introduction)).setText(videoDetail.getVod_info().getVod_content());
        ((TextView) inflate.findViewById(R.id.tv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$mR148HXpQVEkgDno20r0_MEPKes
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$showIntroductionPopupWindow$2$VideoPlayActivity(view);
            }
        });
        this.introductionPopupWindow.setFocusable(true);
        this.introductionPopupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.introductionPopupWindow.setOutsideTouchable(true);
        this.introductionPopupWindow.setTouchable(true);
        this.introductionPopupWindow.showAtLocation(inflate, 80, 0, 0);
    }

    public /* synthetic */ void lambda$showIntroductionPopupWindow$2$VideoPlayActivity(View view) {
        this.introductionPopupWindow.dismiss();
    }

    private void downloadPopupWindow() {
        View inflate = LayoutInflater.from(this).inflate(R.layout.pop_download, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        ((TextView) inflate.findViewById(R.id.tv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$Wo47uGk2lvpJdo6vR3uLaia5iLI
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$downloadPopupWindow$3$VideoPlayActivity(view);
            }
        });
        this.DownLoadPopAdapter = new AnonymousClass8(this, R.layout.selection_item_two, urlList);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(this.DownLoadPopAdapter);
        recyclerView.scrollToPosition(selectionPosition);
        ((TextView) inflate.findViewById(R.id.tv_check_download_list)).setOnClickListener($$Lambda$VideoPlayActivity$iOER0rZlhkyW7R5WwDGsaSGGRk0.INSTANCE);
        PopupWindow popupWindow = new PopupWindow(inflate, -1, this.nestedScrollView.getHeight());
        this.downloadPopupWindow = popupWindow;
        popupWindow.setFocusable(true);
        this.downloadPopupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.downloadPopupWindow.setOutsideTouchable(true);
        this.downloadPopupWindow.setTouchable(true);
        this.downloadPopupWindow.showAtLocation(inflate, 80, 0, 0);
    }

    /* renamed from: com.lingrui.app.ui.activity.video.VideoPlayActivity$8 */
    /* loaded from: classes6.dex */
    public class AnonymousClass8 extends CommonAdapter<GSYVideoModel> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(Context context, int i, List list) {
            super(context, i, list);
            VideoPlayActivity.this = r1;
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, GSYVideoModel gSYVideoModel, final int i) {
            viewHolder.setIsRecyclable(false);
            TextView textView = (TextView) viewHolder.getView(R.id.tv_selection);
            ImageView imageView = (ImageView) viewHolder.getView(R.id.iv_playing);
            textView.setText(gSYVideoModel.getTitle());
            if (VideoPlayActivity.selectionPosition == i) {
                textView.setTextColor(VideoPlayActivity.this.getResources().getColor(R.color.movie_filter_select));
                imageView.setVisibility(0);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$8$iiHm7c4PcaV94oe4ai17szFhvlU
                {
                    VideoPlayActivity.AnonymousClass8.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayActivity.AnonymousClass8.this.lambda$convert$0$VideoPlayActivity$8(i, view);
                }
            });
        }

        public /* synthetic */ void lambda$convert$0$VideoPlayActivity$8(int i, View view) {
            DownLoadVideo unique = BaseApplication.getDaoSession().getDownLoadVideoDao().queryBuilder().where(DownLoadVideoDao.Properties.VodId.eq(Integer.valueOf(VideoPlayActivity.this.videoId)), DownLoadVideoDao.Properties.Position.eq(Integer.valueOf(VideoPlayActivity.selectionPosition)), DownLoadVideoDao.Properties.PlaySourcePosition.eq(Integer.valueOf(VideoPlayActivity.urlPosition))).unique();
            if (unique == null) {
                if (!VideoPlayActivity.this.isDownLoadAd) {
                    VideoPlayActivity.this.downLoadAd(i);
                    return;
                }
                DownLoadVideo downLoadVideo = new DownLoadVideo();
                downLoadVideo.setVodId(VideoPlayActivity.videoDetail.getVod_info().getVod_id());
                downLoadVideo.setVodName(VideoPlayActivity.videoDetail.getVod_info().getVod_name());
                downLoadVideo.setVodPic(VideoPlayActivity.videoDetail.getVod_info().getVod_pic());
                downLoadVideo.setTypeId(VideoPlayActivity.videoDetail.getVod_info().getType_id());
                downLoadVideo.setPosition(i);
                downLoadVideo.setPlaySourcePosition(VideoPlayActivity.urlPosition);
                downLoadVideo.setParsingAddress(VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getParse_api());
                downLoadVideo.setPlayAddress(VideoPlayActivity.urlList.get(VideoPlayActivity.selectionPosition).getUrl());
                downLoadVideo.setUserAgent(VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getUser_agent());
                BaseApplication.getDaoSession().getDownLoadVideoDao().save(downLoadVideo);
                return;
            }
            int downLoadStatus = unique.getDownLoadStatus();
            if (downLoadStatus == 2) {
                ToastUtil.show("正在下载");
            } else if (downLoadStatus != 3) {
            } else {
                ToastUtil.show("已完成");
            }
        }
    }

    public /* synthetic */ void lambda$downloadPopupWindow$3$VideoPlayActivity(View view) {
        this.updateSelectionPopupWindow.dismiss();
    }

    public void downLoadAd(final int i) {
        if (!this.isDownLoadAd) {
            DownLoadDialog downLoadDialog = new DownLoadDialog(this);
            this.downLoadDialog = downLoadDialog;
            downLoadDialog.setOnConfirmClickListener(new DownLoadDialog.onConfirmClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$wzLmvVHwN_Hn8PRjiKYu0O8pir4
                {
                    VideoPlayActivity.this = this;
                }

                @Override // com.lingrui.app.view.DownLoadDialog.onConfirmClickListener
                public final void onClickListener() {
                    VideoPlayActivity.this.lambda$downLoadAd$5$VideoPlayActivity(i);
                }
            });
            this.downLoadDialog.show();
        }
    }

    public /* synthetic */ void lambda$downLoadAd$5$VideoPlayActivity(final int i) {
        new AdSdkReward(this, new OnAdSdkRewardListener() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.9
            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdClick() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdLoad() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdShow() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onError(String str) {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onReward() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onVideoCached() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onVideoComplete() {
            }

            {
                VideoPlayActivity.this = this;
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdClose(boolean z) {
                DownLoadVideo downLoadVideo = new DownLoadVideo();
                downLoadVideo.setVodId(VideoPlayActivity.videoDetail.getVod_info().getVod_id());
                downLoadVideo.setVodName(VideoPlayActivity.videoDetail.getVod_info().getVod_name());
                downLoadVideo.setVodPic(VideoPlayActivity.videoDetail.getVod_info().getVod_pic());
                downLoadVideo.setTypeId(VideoPlayActivity.videoDetail.getVod_info().getType_id());
                downLoadVideo.setPosition(i);
                downLoadVideo.setPlaySourcePosition(VideoPlayActivity.urlPosition);
                downLoadVideo.setParsingAddress(VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getParse_api());
                downLoadVideo.setPlayAddress(VideoPlayActivity.urlList.get(VideoPlayActivity.selectionPosition).getUrl());
                downLoadVideo.setUserAgent(VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getUser_agent());
                BaseApplication.getDaoSession().getDownLoadVideoDao().save(downLoadVideo);
            }
        }).show();
    }

    private void showSharePopupWindow() {
        View inflate = LayoutInflater.from(this).inflate(R.layout.pop_share_detail, (ViewGroup) null);
        this.sharePopupWindow = new PopupWindow(inflate, -1, -2);
        ((TextView) inflate.findViewById(R.id.tv_copy_link)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$QTWN7dObA1EJ4lmVSXlsAWoRnVo
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$showSharePopupWindow$6$VideoPlayActivity(view);
            }
        });
        ((TextView) inflate.findViewById(R.id.tv_generate_poster)).setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$W8unAAoSU357gfq_IUpVhAIDFM4
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$showSharePopupWindow$7$VideoPlayActivity(view);
            }
        });
        this.sharePopupWindow.setFocusable(true);
        this.sharePopupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.sharePopupWindow.setOutsideTouchable(true);
        this.sharePopupWindow.setTouchable(true);
        AppUtils.applyDim(this);
        this.sharePopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$Q-GSp0N5Varv4mTgKjBNq0EUDA8
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                VideoPlayActivity.this.lambda$showSharePopupWindow$8$VideoPlayActivity();
            }
        });
        this.sharePopupWindow.showAtLocation(inflate, 80, 0, 0);
    }

    public /* synthetic */ void lambda$showSharePopupWindow$6$VideoPlayActivity(View view) {
        Share share;
        String string = PreferencesUtil.getString("share");
        if (TextUtils.isEmpty(string) || (share = (Share) new Gson().fromJson(string, (Class<Object>) Share.class)) == null) {
            return;
        }
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, share.getShare_config().getDownload_url()));
        this.sharePopupWindow.dismiss();
        ToastUtil.show("复制成功");
    }

    public /* synthetic */ void lambda$showSharePopupWindow$7$VideoPlayActivity(View view) {
        showSharePosterPopupWindow();
        this.sharePopupWindow.dismiss();
    }

    public /* synthetic */ void lambda$showSharePopupWindow$8$VideoPlayActivity() {
        AppUtils.clearDim(this);
    }

    public void showSharePosterPopupWindow() {
        Version.DataBean dataBean;
        View inflate = LayoutInflater.from(this).inflate(R.layout.pop_share_videeo_poster, (ViewGroup) null);
        this.sharePosterPopupWindow = new PopupWindow(inflate, -1, -1);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.ll_share_poster);
        final LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.ll_share_poster_two);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_share_close);
        final RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(R.id.rl_background);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_video_name);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.iv_app_icon);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_app_name);
        ImageView imageView3 = (ImageView) inflate.findViewById(R.id.iv_qr_code);
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_save_local);
        if (BuildConfig.APPLICATION_ID.equals(Constant.SHIPINVOD_PACKAGE)) {
            GlideUtils.showCirBgImageTwo(this, imageView2, (int) R.mipmap.app_shipinvod_logo);
            textView2.setText(getString(R.string.app_shipinvod_name));
        } else if (BuildConfig.APPLICATION_ID.equals(Constant.SHIPIN293_PACKAGE)) {
            GlideUtils.showCirBgImageTwo(this, imageView2, (int) R.mipmap.app_shipin293_logo);
            textView2.setText(getString(R.string.app_shipin293_name));
        } else if (BuildConfig.APPLICATION_ID.equals(Constant.JIABAOGE_PACKAGE)) {
            GlideUtils.showCirBgImageTwo(this, imageView2, (int) R.mipmap.icon_jibaoge_logo);
            textView2.setText(getString(R.string.app_jibaoge_name));
        } else if (BuildConfig.APPLICATION_ID.equals(Constant.BIHU_PACKAGE)) {
            GlideUtils.showCirBgImageTwo(this, imageView2, (int) R.mipmap.app_bihu_logo);
            textView2.setText(getString(R.string.app_bihu_name));
        } else if (BuildConfig.APPLICATION_ID.equals(Constant.WATER_POLO_PACKAGE)) {
            GlideUtils.showCirBgImageTwo(this, imageView2, (int) R.mipmap.app_water_polo_logo);
            textView2.setText(getString(R.string.app_water_polo_name));
        }
        linearLayout.setBackground(new BitmapDrawable(FastBlurUtil.getBlurBackgroundDrawer(this)));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$lGSGpUiV9bqlTuw0poh9WIehl8I
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$showSharePosterPopupWindow$9$VideoPlayActivity(view);
            }
        });
        Glide.with((FragmentActivity) this).mo210load(videoDetail.getVod_info().getVod_pic()).fitCenter().mo193apply((BaseRequestOptions<?>) new RequestOptions().transform(new CenterCrop(), new GlideRoundTransform(2))).into((RequestBuilder) new SimpleTarget<Drawable>() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.10
            {
                VideoPlayActivity.this = this;
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(Drawable drawable, Transition<? super Drawable> transition) {
                relativeLayout.setBackground(drawable);
            }
        });
        textView.setText(videoDetail.getVod_info().getVod_name());
        String string = PreferencesUtil.getString("version");
        if (!TextUtils.isEmpty(string) && (dataBean = (Version.DataBean) new Gson().fromJson(string, (Class<Object>) Version.DataBean.class)) != null) {
            imageView3.setImageBitmap(QRCodeUtil.createQRCodeBitmap(dataBean.getDownload_url(), 200, 200));
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$PeWzeI9WZQT9exz0VJ80eN0jTOg
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$showSharePosterPopupWindow$10$VideoPlayActivity(linearLayout2, view);
            }
        });
        this.sharePosterPopupWindow.setFocusable(true);
        this.sharePosterPopupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.sharePosterPopupWindow.setOutsideTouchable(false);
        this.sharePosterPopupWindow.setTouchable(true);
        this.sharePosterPopupWindow.showAtLocation(inflate, 80, 0, 0);
    }

    public /* synthetic */ void lambda$showSharePosterPopupWindow$9$VideoPlayActivity(View view) {
        this.sharePosterPopupWindow.dismiss();
    }

    public /* synthetic */ void lambda$showSharePosterPopupWindow$10$VideoPlayActivity(LinearLayout linearLayout, View view) {
        if (AppUtils.saveImageToGallery(AppUtils.getViewBitmap(linearLayout)) == 2) {
            ToastUtil.show("保存成功");
        } else {
            ToastUtil.show("保存失败");
        }
        this.sharePosterPopupWindow.dismiss();
    }

    private void showUpdateSelectionPopupWindow() {
        View inflate = LayoutInflater.from(this).inflate(R.layout.pop_update_selection, (ViewGroup) null);
        this.isUpdateSelectionPopupWindow = true;
        this.updateSelectionPopupWindow = new PopupWindow(inflate, -1, this.nestedScrollView.getHeight());
        final TextView textView = (TextView) inflate.findViewById(R.id.tv_sort);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_close);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        if (this.isSort) {
            Collections.reverse(urlList);
            this.isSort = false;
        }
        Drawable drawable = getResources().getDrawable(R.mipmap.icon_dao_xu_grey);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
        textView.setText("倒序");
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$9N1JkbUOMrx9x1998m8qEdMpO5U
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$showUpdateSelectionPopupWindow$11$VideoPlayActivity(textView, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$FHb6VJEkgARmhUjR450IovBqK8o
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$showUpdateSelectionPopupWindow$12$VideoPlayActivity(view);
            }
        });
        this.selectionPopAdapter = new AnonymousClass11(this, R.layout.selection_item_two, urlList);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(this.selectionPopAdapter);
        recyclerView.scrollToPosition(selectionPosition);
        this.updateSelectionPopupWindow.setFocusable(true);
        this.updateSelectionPopupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.updateSelectionPopupWindow.setOutsideTouchable(true);
        this.updateSelectionPopupWindow.setTouchable(true);
        this.updateSelectionPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$nTTbdD053VuD-LVYgvkz4npXyNg
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                VideoPlayActivity.this.lambda$showUpdateSelectionPopupWindow$13$VideoPlayActivity();
            }
        });
        this.updateSelectionPopupWindow.showAtLocation(inflate, 80, 0, 0);
    }

    public /* synthetic */ void lambda$showUpdateSelectionPopupWindow$11$VideoPlayActivity(TextView textView, View view) {
        List<String> list = blueList;
        if (list == null || list.size() == 0) {
            return;
        }
        if (!this.isSort) {
            this.isSort = true;
            List<GSYVideoModel> list2 = urlList;
            Collections.reverse(list2);
            selectionPosition = (list2.size() - 1) - selectionPosition;
            Drawable drawable = getResources().getDrawable(R.mipmap.icon_zheng_xu_grey);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView.setCompoundDrawables(drawable, null, null, null);
            textView.setText("正序");
        } else {
            this.isSort = false;
            List<GSYVideoModel> list3 = urlList;
            Collections.reverse(list3);
            selectionPosition = (list3.size() - 1) - selectionPosition;
            Drawable drawable2 = getResources().getDrawable(R.mipmap.icon_dao_xu_grey);
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            textView.setCompoundDrawables(drawable2, null, null, null);
            textView.setText("倒序");
        }
        this.selectionPopAdapter.notifyDataSetChanged();
    }

    public /* synthetic */ void lambda$showUpdateSelectionPopupWindow$12$VideoPlayActivity(View view) {
        this.isUpdateSelectionPopupWindow = false;
        this.updateSelectionPopupWindow.dismiss();
    }

    /* renamed from: com.lingrui.app.ui.activity.video.VideoPlayActivity$11 */
    /* loaded from: classes6.dex */
    public class AnonymousClass11 extends CommonAdapter<GSYVideoModel> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(Context context, int i, List list) {
            super(context, i, list);
            VideoPlayActivity.this = r1;
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, GSYVideoModel gSYVideoModel, final int i) {
            viewHolder.setIsRecyclable(false);
            final TextView textView = (TextView) viewHolder.getView(R.id.tv_selection);
            final ImageView imageView = (ImageView) viewHolder.getView(R.id.iv_playing);
            textView.setText(gSYVideoModel.getTitle());
            if (VideoPlayActivity.selectionPosition == i) {
                textView.setTextColor(VideoPlayActivity.this.getResources().getColor(R.color.movie_filter_select));
                imageView.setVisibility(0);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$11$Wil7I6_uYHzRV7dHUhHFWLs61eg
                {
                    VideoPlayActivity.AnonymousClass11.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayActivity.AnonymousClass11.this.lambda$convert$0$VideoPlayActivity$11(imageView, i, textView, view);
                }
            });
        }

        public /* synthetic */ void lambda$convert$0$VideoPlayActivity$11(ImageView imageView, int i, TextView textView, View view) {
            if (imageView.getVisibility() == 8) {
                VideoPlayActivity.selectionPosition = i;
                if (!VideoPlayActivity.this.isAd) {
                    VideoPlayActivity.this.isAd = false;
                }
                textView.setTextColor(VideoPlayActivity.this.getResources().getColor(R.color.movie_filter_select));
                imageView.setVisibility(0);
                VideoPlayActivity.this.currentPosition = 0;
                notifyDataSetChanged();
                VideoPlayActivity.this.judgeParsing(VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getUrl(), VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition));
            }
        }
    }

    public /* synthetic */ void lambda$showUpdateSelectionPopupWindow$13$VideoPlayActivity() {
        this.isUpdateSelectionPopupWindow = false;
    }

    private void showPlaySourcePopupWindow() {
        View inflate = LayoutInflater.from(this).inflate(R.layout.pop_play_source_detail, (ViewGroup) null);
        this.playSourcePopupWindow = new PopupWindow(inflate, -1, -2);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        this.playSourceAdapter = new AnonymousClass12(this, R.layout.pop_play_source_item_detail, this.playSourceList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.playSourceAdapter);
        this.playSourcePopupWindow.setFocusable(true);
        this.playSourcePopupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.playSourcePopupWindow.setOutsideTouchable(true);
        this.playSourcePopupWindow.setTouchable(true);
        AppUtils.applyDim(this);
        this.playSourcePopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$PVYnRrgOp2S_IwgiL6KjKV3tId4
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                VideoPlayActivity.this.lambda$showPlaySourcePopupWindow$14$VideoPlayActivity();
            }
        });
        this.playSourcePopupWindow.showAtLocation(inflate, 80, 0, 0);
    }

    /* renamed from: com.lingrui.app.ui.activity.video.VideoPlayActivity$12 */
    /* loaded from: classes6.dex */
    public class AnonymousClass12 extends CommonAdapter<VideoDetail.VodInfoBean.VodUrlWithPlayerBean> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass12(Context context, int i, List list) {
            super(context, i, list);
            VideoPlayActivity.this = r1;
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, final VideoDetail.VodInfoBean.VodUrlWithPlayerBean vodUrlWithPlayerBean, final int i) {
            viewHolder.setIsRecyclable(false);
            TextView textView = (TextView) viewHolder.getView(R.id.tv_play_source);
            textView.setText(vodUrlWithPlayerBean.getName());
            if (VideoPlayActivity.urlPosition == i) {
                textView.setTextColor(VideoPlayActivity.this.getResources().getColor(R.color.movie_filter_select));
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$12$9fc9HFO837HRHLsR1ennGGqs0i4
                {
                    VideoPlayActivity.AnonymousClass12.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayActivity.AnonymousClass12.this.lambda$convert$0$VideoPlayActivity$12(i, vodUrlWithPlayerBean, view);
                }
            });
        }

        public /* synthetic */ void lambda$convert$0$VideoPlayActivity$12(int i, VideoDetail.VodInfoBean.VodUrlWithPlayerBean vodUrlWithPlayerBean, View view) {
            if (VideoPlayActivity.urlPosition != i) {
                VideoPlayActivity.urlPosition = i;
                VideoPlayActivity.this.parseIndex = 0;
                if (!VideoPlayActivity.this.isAd) {
                    VideoPlayActivity.this.isAd = false;
                }
                VideoPlayActivity.this.playSourcePopupWindow.dismiss();
                VideoPlayActivity.this.tvPlaySourceDetail.setText(vodUrlWithPlayerBean.getName());
                String url = vodUrlWithPlayerBean.getUrl();
                VideoPlayActivity.this.llVideoPlayer.setVisibility(0);
                VideoPlayActivity.this.llError.setVisibility(8);
                GlideUtils.showImage(BaseApplication.context, VideoPlayActivity.this.ivPlaySourceIcon, VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getPlayer_icon());
                VideoPlayActivity.this.tvPlaySourceDetail.setText(VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getName());
                VideoPlayActivity.this.judgeParsing(url, vodUrlWithPlayerBean);
            }
        }
    }

    public /* synthetic */ void lambda$showPlaySourcePopupWindow$14$VideoPlayActivity() {
        AppUtils.clearDim(this);
    }

    private void showFeedbackPopupWindow() {
        FeedBackDialog feedBackDialog = new FeedBackDialog(this, this.feedBackList);
        this.feedBackDialog = feedBackDialog;
        feedBackDialog.setView(new EditText(this));
        this.feedBackDialog.setOnConfirmClickListener(new FeedBackDialog.onConfirmClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$6E83AQGy76EEHLxz1AkMsAdnRXM
            {
                VideoPlayActivity.this = this;
            }

            @Override // com.lingrui.app.view.FeedBackDialog.onConfirmClickListener
            public final void onClickListener(String str) {
                VideoPlayActivity.this.lambda$showFeedbackPopupWindow$15$VideoPlayActivity(str);
            }
        });
        this.feedBackDialog.show();
    }

    public /* synthetic */ void lambda$showFeedbackPopupWindow$15$VideoPlayActivity(String str) {
        String str2;
        String str3;
        try {
            str2 = RSAEncrypt.encryptByPublicKey(URLEncoder.encode(String.valueOf(System.currentTimeMillis() / 1000)), RSAEncrypt.REQUEST_PUBLIC_KEY);
        } catch (Exception e) {
            e.printStackTrace();
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            String str4 = "";
            showProgressDialog(str4);
            if (videoDetail.getVod_info().getType_id() == 2 || videoDetail.getVod_info().getType_id() == 4 || videoDetail.getVod_info().getType_id() == 15 || videoDetail.getVod_info().getType_id() == 16) {
                str3 = "第" + blueList.get(selectionPosition) + "集";
            } else {
                str3 = blueList.get(selectionPosition);
            }
            String str5 = "反馈：视频名称：" + videoDetail.getVod_info().getVod_name() + ",\n视频集数：" + str3 + ",\n播放器编码：" + videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getCode() + ",\n" + str;
            String string = PreferencesUtil.getString("outIp");
            if (!TextUtils.isEmpty(string)) {
                str4 = string;
            }
            ApiMethods.saveLeaveMsg(str5, str4, str2, new RetrofitObserver(this, 104));
            this.feedBackDialog.dismiss();
            return;
        }
        ToastUtil.show(getString(R.string.parameters_encryption_failure));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lingrui.app.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        sampleControlVideo.onVideoPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lingrui.app.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        sampleControlVideo.onVideoResume();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lingrui.app.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isPlay) {
            sampleControlVideo.getCurrentPlayer().release();
        }
        OrientationUtils orientationUtils = this.orientationUtils;
        if (orientationUtils != null) {
            orientationUtils.releaseListener();
        }
        saveCurrentPositionWhenPlaying();
        GSYVideoManager.releaseAllVideos();
        mHandler.removeCallbacksAndMessages(null);
        unbindService(this.mUpnpServiceConnection);
        unregisterReceiver(this.mTransportStateBroadcastReceiver);
        ClingManager.getInstance().destroy();
        ClingDeviceList.getInstance().destroy();
        urlPosition = 0;
        selectionPosition = 0;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.orientationUtils;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (GSYVideoManager.backFromWindowFull(this)) {
            return;
        }
        sampleControlVideo.setVideoAllCallBack(null);
        saveCurrentPositionWhenPlaying();
        super.onBackPressed();
    }

    @Override // com.lingrui.app.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 25 || i == 24 || keyEvent.getAction() == 25 || keyEvent.getAction() == 24) {
            return false;
        }
        OrientationUtils orientationUtils = this.orientationUtils;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (GSYVideoManager.backFromWindowFull(this)) {
            return false;
        }
        sampleControlVideo.setVideoAllCallBack(null);
        saveCurrentPositionWhenPlaying();
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 99 && i2 == -1) {
            if (intent != null) {
                this.friendlyName = intent.getStringExtra("friendlyName");
                LogUtils.e("friendlyName = " + this.friendlyName);
                this.tvScreenDevice.setText(this.friendlyName);
                return;
            }
            this.llVideoPlayer.setVisibility(8);
            sampleControlVideo.setVisibility(0);
            this.llForScreen.setVisibility(8);
            this.llError.setVisibility(8);
            sampleControlVideo.onVideoResume(false);
            this.isPause = false;
            this.isScreen = false;
        }
    }

    public void saveCurrentPositionWhenPlaying() {
        if (isPlay) {
            int i = 0;
            while (true) {
                List<GSYVideoModel> list = urlList;
                if (i >= list.size()) {
                    break;
                } else if (sampleControlVideo.getCurrentPlayer().getTitleTextView().getText().toString().equals(list.get(i).getTitle())) {
                    selectionPosition = i;
                    break;
                } else {
                    i++;
                }
            }
            int currentPositionWhenPlaying = sampleControlVideo.getCurrentPlayer().getCurrentPositionWhenPlaying();
            HistoryPlayer unique = BaseApplication.getDaoSession().getHistoryPlayerDao().queryBuilder().where(HistoryPlayerDao.Properties.VodId.eq(Integer.valueOf(this.videoId)), new WhereCondition[0]).unique();
            if (unique == null) {
                return;
            }
            unique.setVodCurrentTime(currentPositionWhenPlaying);
            unique.setVodRemainTime(sampleControlVideo.getCurrentPlayer().getDuration() - currentPositionWhenPlaying);
            BaseApplication.getDaoSession().getHistoryPlayerDao().update(unique);
            EventBus.getDefault().post("currentPositionWhenPlaying");
        }
    }

    @Override // com.lingrui.app.net.interfaces.RequestDataListen
    public void onSuccess(String str, int i) {
        dismissProgressDialog();
        Gson gson = new Gson();
        if (i != 100) {
            if (i == 101) {
                AnonymousClass14 anonymousClass14 = new AnonymousClass14(this, R.layout.select_item, (List) gson.fromJson(str, new TypeToken<List<ClassifyVideo>>() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.13
                    {
                        VideoPlayActivity.this = this;
                    }
                }.getType()));
                this.likeRecyclerView.setLayoutManager(new GridLayoutManager(this, 3));
                this.likeRecyclerView.setAdapter(anonymousClass14);
                return;
            } else if (i == 102) {
                ToastUtil.show("催更成功");
                return;
            } else if (i == 103) {
                ToastUtil.show("反馈成功");
                return;
            } else if (i != 104) {
                return;
            } else {
                ToastUtil.show("反馈成功");
                return;
            }
        }
        VideoDetail videoDetail2 = (VideoDetail) gson.fromJson(str, (Class<Object>) VideoDetail.class);
        videoDetail = videoDetail2;
        if (videoDetail2 != null) {
            List<VideoDetail.VodInfoBean.VodUrlWithPlayerBean> vod_url_with_player = videoDetail2.getVod_info().getVod_url_with_player();
            this.tvVideoName.setText(videoDetail.getVod_info().getVod_name());
            if (vod_url_with_player != null && vod_url_with_player.size() > 0) {
                sampleControlVideo.setVisibility(0);
                this.llVideoPlayer.setVisibility(0);
                this.nestedScrollView.setVisibility(0);
                this.llVideoPlayError.setVisibility(8);
                this.llVideoError.setVisibility(8);
                this.playSourceList.clear();
                this.playSourceList.addAll(videoDetail.getVod_info().getVod_url_with_player());
                TextView textView = this.tvVideoType;
                textView.setText(videoDetail.getVod_info().getVod_year() + "/" + videoDetail.getVod_info().getVod_area() + "/" + videoDetail.getVod_info().getVod_class());
                if (urlPosition >= vod_url_with_player.size()) {
                    urlPosition = vod_url_with_player.size() - 1;
                }
                GlideUtils.showImage(BaseApplication.context, this.ivPlaySourceIcon, vod_url_with_player.get(urlPosition).getPlayer_icon());
                this.tvPlaySourceDetail.setText(vod_url_with_player.get(urlPosition).getName());
                TextView textView2 = this.tvUpdateSelection;
                textView2.setText(videoDetail.getVod_info().getVod_remarks() + " >");
                judgeParsing(vod_url_with_player.get(urlPosition).getUrl(), vod_url_with_player.get(urlPosition));
                return;
            }
            this.llVideoPlayer.setVisibility(8);
            sampleControlVideo.setVisibility(8);
            this.nestedScrollView.setVisibility(8);
            this.llVideoPlayError.setVisibility(0);
            this.llVideoError.setVisibility(0);
            this.tvVideoContent.setText("暂无播放源");
            this.tvVideoErrorTip.setText("暂无播放源");
            return;
        }
        this.llVideoPlayer.setVisibility(8);
        sampleControlVideo.setVisibility(8);
        this.nestedScrollView.setVisibility(8);
        this.llVideoPlayError.setVisibility(0);
        this.llVideoError.setVisibility(0);
        this.tvVideoContent.setText("暂无视频详情");
        this.tvVideoErrorTip.setText("暂无视频详情");
    }

    /* renamed from: com.lingrui.app.ui.activity.video.VideoPlayActivity$14 */
    /* loaded from: classes6.dex */
    public class AnonymousClass14 extends CommonAdapter<ClassifyVideo> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass14(Context context, int i, List list) {
            super(context, i, list);
            VideoPlayActivity.this = r1;
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, final ClassifyVideo classifyVideo, int i) {
            GlideUtils.showCirBgImageFour(VideoPlayActivity.this, (ImageView) viewHolder.getView(R.id.iv_image), classifyVideo.getVod_pic());
            viewHolder.setText(R.id.tv_name, classifyVideo.getVod_name());
            viewHolder.setText(R.id.tv_video_type, classifyVideo.getVod_remarks());
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$14$8GqT4bwjdyKoSPT0JTOGPTCMCPU
                {
                    VideoPlayActivity.AnonymousClass14.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayActivity.AnonymousClass14.this.lambda$convert$0$VideoPlayActivity$14(classifyVideo, view);
                }
            });
        }

        public /* synthetic */ void lambda$convert$0$VideoPlayActivity$14(ClassifyVideo classifyVideo, View view) {
            VideoPlayActivity.this.saveCurrentPositionWhenPlaying();
            VideoPlayActivity.this.id = classifyVideo.getVod_id();
            VideoPlayActivity.this.typeId = classifyVideo.getType_id();
            VideoPlayActivity.this.continuePosition = 0;
            VideoPlayActivity.urlPosition = 0;
            VideoPlayActivity.this.currentPositionWhenPlaying = 0;
            VideoPlayActivity.this.isAd = true;
            VideoPlayActivity.this.isSort = false;
            VideoPlayActivity.this.initView();
        }
    }

    public void judgeParsing(String str, VideoDetail.VodInfoBean.VodUrlWithPlayerBean vodUrlWithPlayerBean) {
        if (sampleControlVideo.getCurrentPlayer().getCurrentState() == 2 || sampleControlVideo.getCurrentPlayer().getCurrentState() == 5) {
            sampleControlVideo.onVideoReset();
        }
        List<String> list = blueList;
        list.clear();
        List<GSYVideoModel> list2 = urlList;
        list2.clear();
        int i = 16;
        int i2 = 15;
        if (str.contains("#")) {
            int autocompleteSets = ((videoDetail.getVod_info().getType_id() == 2 || videoDetail.getVod_info().getType_id() == 4 || videoDetail.getVod_info().getType_id() == 15 || videoDetail.getVod_info().getType_id() == 16) && videoDetail.getVod_info().getVod_url_with_player().size() > 1) ? autocompleteSets() : 0;
            String[] split = str.split("#");
            if (autocompleteSets == 0) {
                int i3 = 0;
                while (i3 < split.length) {
                    if (!split[i3].equals("$") && !TextUtils.isEmpty(split[i3])) {
                        String[] split2 = split[i3].split("\\$");
                        if (videoDetail.getVod_info().getType_id() == 2 || videoDetail.getVod_info().getType_id() == 4 || videoDetail.getVod_info().getType_id() == 15 || videoDetail.getVod_info().getType_id() == i) {
                            blueList.add(String.valueOf(i3 + 1));
                        } else {
                            blueList.add(split2[0]);
                        }
                        if (split2.length == 1) {
                            urlList.add(new GSYVideoModel("", split2[0]));
                        } else {
                            urlList.add(new GSYVideoModel(split2[1], split2[0]));
                        }
                    }
                    i3++;
                    i = 16;
                }
            } else if (autocompleteSets == split.length) {
                for (int i4 = 0; i4 < split.length; i4++) {
                    if (!split[i4].equals("$") && !TextUtils.isEmpty(split[i4])) {
                        String[] split3 = split[i4].split("\\$");
                        if (videoDetail.getVod_info().getType_id() == 2 || videoDetail.getVod_info().getType_id() == 4 || videoDetail.getVod_info().getType_id() == 15 || videoDetail.getVod_info().getType_id() == 16) {
                            blueList.add(String.valueOf(i4 + 1));
                        } else {
                            blueList.add(split3[0]);
                        }
                        if (split3.length == 1) {
                            urlList.add(new GSYVideoModel("", split3[0]));
                        } else {
                            urlList.add(new GSYVideoModel(split3[1], split3[0]));
                        }
                    }
                }
            } else {
                int i5 = 0;
                while (i5 < split.length) {
                    if (!split[i5].equals("$") && !TextUtils.isEmpty(split[i5])) {
                        String[] split4 = split[i5].split("\\$");
                        if (videoDetail.getVod_info().getType_id() == 2 || videoDetail.getVod_info().getType_id() == 4 || videoDetail.getVod_info().getType_id() == i2 || videoDetail.getVod_info().getType_id() == 16) {
                            blueList.add(String.valueOf(i5 + 1));
                        } else {
                            blueList.add(split4[0]);
                        }
                        if (split4.length == 1) {
                            urlList.add(new GSYVideoModel("", split4[0]));
                        } else {
                            urlList.add(new GSYVideoModel(split4[1], split4[0]));
                        }
                    }
                    i5++;
                    i2 = 15;
                }
                int length = autocompleteSets - split.length;
                for (int i6 = 0; i6 < length; i6++) {
                    if (videoDetail.getVod_info().getType_id() == 2 || videoDetail.getVod_info().getType_id() == 4 || videoDetail.getVod_info().getType_id() == 15 || videoDetail.getVod_info().getType_id() == 16) {
                        blueList.add(String.valueOf(split.length + i6 + 1));
                    }
                    List<GSYVideoModel> list3 = urlList;
                    list3.add(new GSYVideoModel("", "第" + (split.length + i6 + 1) + "集"));
                }
            }
        } else {
            String[] split5 = str.split("\\$");
            if (videoDetail.getVod_info().getType_id() == 2 || videoDetail.getVod_info().getType_id() == 4 || videoDetail.getVod_info().getType_id() == 15 || videoDetail.getVod_info().getType_id() == 16) {
                list.add(String.valueOf(1));
            } else {
                list.add(split5[0]);
            }
            if (split5.length == 1) {
                list2.add(new GSYVideoModel("", split5[0]));
            } else {
                list2.add(new GSYVideoModel(split5[1], split5[0]));
            }
        }
        if (this.isUpdateSelectionPopupWindow && this.isSort) {
            Collections.reverse(urlList);
        }
        boolean whetherNeedParse = whetherNeedParse(str, vodUrlWithPlayerBean);
        selectionView();
        if (whetherNeedParse) {
            parsingVideo(vodUrlWithPlayerBean, urlList.get(selectionPosition).getUrl());
        } else if (!this.isAd) {
            this.llVideoPlayer.setVisibility(8);
            this.llVideoAd.setVisibility(8);
            sampleControlVideo.setVisibility(0);
            initVideo(true, new HashMap<>());
        }
    }

    private int autocompleteSets() {
        for (VideoDetail.VodInfoBean.VodUrlWithPlayerBean vodUrlWithPlayerBean : videoDetail.getVod_info().getVod_url_with_player()) {
            if (vodUrlWithPlayerBean.getUrl().contains("#")) {
                String[] split = vodUrlWithPlayerBean.getUrl().split("#");
                vodUrlWithPlayerBean.setUrlList(new ArrayList(Arrays.asList(split)));
                vodUrlWithPlayerBean.setUrlSize(split.length);
            }
        }
        int size = videoDetail.getVod_info().getVod_url_with_player().size();
        for (VideoDetail.VodInfoBean.VodUrlWithPlayerBean vodUrlWithPlayerBean2 : videoDetail.getVod_info().getVod_url_with_player()) {
            if (vodUrlWithPlayerBean2.getUrlSize() > size) {
                size = vodUrlWithPlayerBean2.getUrlSize();
            }
        }
        return size;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x002a, code lost:
        if (r8.contains(r9.getUn_link_features()) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean whetherNeedParse(String str, VideoDetail.VodInfoBean.VodUrlWithPlayerBean vodUrlWithPlayerBean) {
        boolean z;
        String un_link_features = vodUrlWithPlayerBean.getUn_link_features();
        if (un_link_features.contains(",")) {
            for (String str2 : un_link_features.split(",")) {
                if (str.contains(str2)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (!z) {
            String[] split = vodUrlWithPlayerBean.getLink_features().split(",");
            for (GSYVideoModel gSYVideoModel : urlList) {
                int length = split.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (!gSYVideoModel.getUrl().contains(split[i])) {
                            z = true;
                            break;
                        }
                        i++;
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    public void parsingVideo(final VideoDetail.VodInfoBean.VodUrlWithPlayerBean vodUrlWithPlayerBean, String str) {
        final List<String> parse_api = vodUrlWithPlayerBean.getParse_api();
        if (parse_api == null || parse_api.size() == 0) {
            ToastUtil.show("暂无解析");
        } else if (this.parseIndex >= parse_api.size()) {
            if (urlPosition + 1 == videoDetail.getVod_info().getVod_url_with_player().size()) {
                this.llError.setVisibility(0);
                this.llForScreen.setVisibility(8);
                this.llVideoPlayer.setVisibility(8);
                sampleControlVideo.setVisibility(8);
            } else if (urlPosition == videoDetail.getVod_info().getVod_url_with_player().size() - 1) {
            } else {
                urlPosition++;
                this.parseIndex = 0;
                GlideUtils.showImage(BaseApplication.context, this.ivPlaySourceIcon, videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getPlayer_icon());
                this.tvPlaySourceDetail.setText(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getName());
                judgeParsing(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getUrl(), videoDetail.getVod_info().getVod_url_with_player().get(urlPosition));
            }
        } else {
            LogUtils.e("parseApiList = " + parse_api.get(this.parseIndex));
            String str2 = parse_api.get(this.parseIndex) + URLDecoder.decode(str);
            LogUtils.e("url = " + str2);
            Volley.newRequestQueue(this).add(new StringRequest(0, str2, new Response.Listener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$bCF6mExGB2ISr9swIY7U6AWk68M
                {
                    VideoPlayActivity.this = this;
                }

                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    VideoPlayActivity.this.lambda$parsingVideo$16$VideoPlayActivity(parse_api, (String) obj);
                }
            }, new Response.ErrorListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$W77s3wuj5ck5ZP7zAOtDY8IV3ss
                {
                    VideoPlayActivity.this = this;
                }

                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    VideoPlayActivity.this.lambda$parsingVideo$17$VideoPlayActivity(volleyError);
                }
            }) { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.15
                {
                    VideoPlayActivity.this = this;
                }

                @Override // com.android.volley.Request
                public Map<String, String> getHeaders() throws AuthFailureError {
                    if (!TextUtils.isEmpty(vodUrlWithPlayerBean.getUser_agent())) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("User-Agent", vodUrlWithPlayerBean.getUser_agent());
                        return hashMap;
                    }
                    return super.getHeaders();
                }
            });
        }
    }

    public /* synthetic */ void lambda$parsingVideo$16$VideoPlayActivity(List list, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int intValue = ((Integer) jSONObject.get("encryption")).intValue();
            int intValue2 = ((Integer) jSONObject.get(PluginConstants.KEY_ERROR_CODE)).intValue();
            if (intValue2 != 1 && intValue2 != 200) {
                this.parseIndex++;
                judgeParsing(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getUrl(), videoDetail.getVod_info().getVod_url_with_player().get(urlPosition));
                return;
            }
            JSONObject jSONObject2 = null;
            if (intValue == 1) {
                String decryptByPrivateKey = RSAEncrypt.decryptByPrivateKey(String.valueOf(jSONObject.get("data")), RSAEncrypt.RESPONSE_PRIVATE_KEY);
                LogUtils.e("result = " + decryptByPrivateKey);
                if (!TextUtils.isEmpty(decryptByPrivateKey) && decryptByPrivateKey != null) {
                    jSONObject2 = new JSONObject(decryptByPrivateKey);
                }
            } else {
                jSONObject2 = (JSONObject) jSONObject.get("data");
            }
            if (jSONObject2 == null) {
                this.llError.setVisibility(0);
                this.llForScreen.setVisibility(8);
                this.llVideoPlayer.setVisibility(8);
                sampleControlVideo.setVisibility(8);
                return;
            }
            String str2 = "";
            if (!jSONObject2.get(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL).toString().equals("null")) {
                str2 = (String) jSONObject2.get(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            }
            LogUtils.e("playUrl = " + str2);
            if (!TextUtils.isEmpty(str2)) {
                if (this.isSort) {
                    selectionPosition = (urlList.size() - 1) - selectionPosition;
                }
                List<GSYVideoModel> list2 = urlList;
                int i = selectionPosition;
                list2.set(i, new GSYVideoModel(str2, list2.get(i).getTitle()));
                this.playHeaderMap = (HashMap) new Gson().fromJson(((JSONObject) jSONObject2.get("header")).toString(), new TypeToken<HashMap<String, String>>() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.16
                    {
                        VideoPlayActivity.this = this;
                    }
                }.getType());
                if (this.isAd) {
                    return;
                }
                this.llVideoPlayer.setVisibility(8);
                this.llVideoAd.setVisibility(8);
                sampleControlVideo.setVisibility(0);
                initVideo(true, this.playHeaderMap);
            } else if (this.parseIndex == list.size()) {
                if (urlPosition + 1 == videoDetail.getVod_info().getVod_url_with_player().size()) {
                    this.llError.setVisibility(0);
                    this.llForScreen.setVisibility(8);
                    this.llVideoPlayer.setVisibility(8);
                    sampleControlVideo.setVisibility(8);
                } else if (urlPosition == videoDetail.getVod_info().getVod_url_with_player().size() - 1) {
                } else {
                    urlPosition++;
                    this.parseIndex = 0;
                    GlideUtils.showImage(BaseApplication.context, this.ivPlaySourceIcon, videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getPlayer_icon());
                    this.tvPlaySourceDetail.setText(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getName());
                    judgeParsing(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getUrl(), videoDetail.getVod_info().getVod_url_with_player().get(urlPosition));
                }
            } else {
                this.parseIndex++;
                judgeParsing(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getUrl(), videoDetail.getVod_info().getVod_url_with_player().get(urlPosition));
            }
        } catch (Exception e) {
            if ("No value for encryption".equals(e.getMessage())) {
                this.llError.setVisibility(0);
                this.llForScreen.setVisibility(8);
                this.llVideoPlayer.setVisibility(8);
                sampleControlVideo.setVisibility(8);
                return;
            }
            this.parseIndex++;
            judgeParsing(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getUrl(), videoDetail.getVod_info().getVod_url_with_player().get(urlPosition));
            e.printStackTrace();
        }
    }

    public /* synthetic */ void lambda$parsingVideo$17$VideoPlayActivity(VolleyError volleyError) {
        this.parseIndex++;
        judgeParsing(videoDetail.getVod_info().getVod_url_with_player().get(urlPosition).getUrl(), videoDetail.getVod_info().getVod_url_with_player().get(urlPosition));
    }

    @Override // com.lingrui.app.net.interfaces.RequestDataListen
    public void errorMessage(String str) {
        dismissProgressDialog();
        this.llVideoPlayer.setVisibility(8);
        this.nestedScrollView.setVisibility(8);
        sampleControlVideo.setVisibility(8);
        this.llVideoPlayError.setVisibility(0);
        this.llVideoError.setVisibility(0);
        this.tvVideoContent.setText(str);
        this.tvVideoErrorTip.setText(str);
    }

    @Override // com.lingrui.app.net.interfaces.RequestDataListen
    public void error(Throwable th) {
        dismissProgressDialog();
    }

    private void initInspire(final HashMap<String, String> hashMap) {
        new AdSdkReward(this, new OnAdSdkRewardListener() { // from class: com.lingrui.app.ui.activity.video.VideoPlayActivity.17
            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdClick() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdLoad() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdShow() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onError(String str) {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onReward() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onVideoCached() {
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onVideoComplete() {
            }

            {
                VideoPlayActivity.this = this;
            }

            @Override // pro.dxys.ad.listener.OnAdSdkRewardListener
            public void onAdClose(boolean z) {
                VideoPlayActivity.this.isAd = false;
                VideoPlayActivity.this.llVideoPlayer.setVisibility(8);
                VideoPlayActivity.this.llVideoAd.setVisibility(8);
                VideoPlayActivity.sampleControlVideo.setVisibility(0);
                VideoPlayActivity.this.initVideo(true, hashMap);
            }
        }).show();
    }

    public void initVideo(boolean z, HashMap<String, String> hashMap) {
        GSYVideoType.setRenderType(2);
        OrientationUtils orientationUtils = new OrientationUtils(this, sampleControlVideo);
        this.orientationUtils = orientationUtils;
        orientationUtils.setEnable(false);
        if (!z) {
            sampleControlVideo.setUp(urlList, false, selectionPosition);
        } else {
            sampleControlVideo.setUp(urlList, false, selectionPosition, (File) null, (Map<String, String>) hashMap);
        }
        sampleControlVideo.getTitleTextView().setVisibility(8);
        sampleControlVideo.getTvName().setVisibility(8);
        sampleControlVideo.getBackButton().setVisibility(0);
        sampleControlVideo.getPlay().setVisibility(0);
        sampleControlVideo.getIvFullScreen().setVisibility(0);
        sampleControlVideo.getLlScreen().setVisibility(8);
        sampleControlVideo.getSource().setVisibility(0);
        TextView source = sampleControlVideo.getSource();
        source.setText("播放来源:" + this.sourceStr);
        sampleControlVideo.getSource().setTextSize(16.0f);
        sampleControlVideo.getIvFullScreen().setOnClickListener(this);
        sampleControlVideo.getVideoScreen().setOnClickListener(this);
        sampleControlVideo.getCrossAllScreen().setVisibility(8);
        sampleControlVideo.getShare().setVisibility(8);
        sampleControlVideo.setDismissControlTime(8000);
        sampleControlVideo.setIsTouchWiget(true);
        sampleControlVideo.setRotateViewAuto(true);
        sampleControlVideo.setShowFullAnimation(false);
        sampleControlVideo.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$MLCRpf28NTBId3F5IXQ0YzVyoUs
            {
                VideoPlayActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayActivity.this.lambda$initVideo$18$VideoPlayActivity(view);
            }
        });
        sampleControlVideo.setLockClickListener(new LockClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$Lmlt5utuofdO9GzapRk6Ac01eiY
            {
                VideoPlayActivity.this = this;
            }

            @Override // com.shuyu.gsyvideoplayer.listener.LockClickListener
            public final void onClick(View view, boolean z2) {
                VideoPlayActivity.this.lambda$initVideo$19$VideoPlayActivity(view, z2);
            }
        });
        sampleControlVideo.setShowPauseCover(true);
        sampleControlVideo.setRotateViewAuto(false);
        sampleControlVideo.setSeekRatio(10.0f);
        PlayerFactory.setPlayManager(Exo2PlayerManager.class);
        sampleControlVideo.setNeedLockFull(true);
        int i = this.currentPosition;
        if (i != 0) {
            sampleControlVideo.setSeekOnStart(i);
        }
        sampleControlVideo.startPlayLogic();
    }

    public /* synthetic */ void lambda$initVideo$18$VideoPlayActivity(View view) {
        onBackPressed();
    }

    public /* synthetic */ void lambda$initVideo$19$VideoPlayActivity(View view, boolean z) {
        OrientationUtils orientationUtils = this.orientationUtils;
        if (orientationUtils != null) {
            orientationUtils.setEnable(!z);
        }
    }

    public void selectionView() {
        CommonAdapter<String> commonAdapter = this.selectionAdapter;
        if (commonAdapter != null) {
            commonAdapter.notifyDataSetChanged();
            this.selectionRecyclerView.scrollToPosition(selectionPosition);
            return;
        }
        this.selectionAdapter = new AnonymousClass18(this, R.layout.selection_item, blueList);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.selectionRecyclerView.setLayoutManager(linearLayoutManager);
        this.selectionRecyclerView.setAdapter(this.selectionAdapter);
        this.selectionRecyclerView.scrollToPosition(selectionPosition);
    }

    /* renamed from: com.lingrui.app.ui.activity.video.VideoPlayActivity$18 */
    /* loaded from: classes6.dex */
    public class AnonymousClass18 extends CommonAdapter<String> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass18(Context context, int i, List list) {
            super(context, i, list);
            VideoPlayActivity.this = r1;
        }

        @Override // com.zhy.adapter.recyclerview.CommonAdapter
        public void convert(ViewHolder viewHolder, String str, final int i) {
            viewHolder.setIsRecyclable(false);
            final TextView textView = (TextView) viewHolder.getView(R.id.tv_selection);
            final ImageView imageView = (ImageView) viewHolder.getView(R.id.iv_playing);
            textView.setText(str);
            if (VideoPlayActivity.selectionPosition == i) {
                textView.setTextColor(VideoPlayActivity.this.getResources().getColor(R.color.movie_filter_select));
                imageView.setVisibility(0);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.lingrui.app.ui.activity.video.-$$Lambda$VideoPlayActivity$18$WLH1zjs8do2ddoi6slAd9KiVYGQ
                {
                    VideoPlayActivity.AnonymousClass18.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayActivity.AnonymousClass18.this.lambda$convert$0$VideoPlayActivity$18(imageView, i, textView, view);
                }
            });
        }

        public /* synthetic */ void lambda$convert$0$VideoPlayActivity$18(ImageView imageView, int i, TextView textView, View view) {
            if (imageView.getVisibility() == 8) {
                VideoPlayActivity.this.parseIndex = 0;
                VideoPlayActivity.selectionPosition = i;
                if (!VideoPlayActivity.this.isAd) {
                    VideoPlayActivity.this.isAd = false;
                }
                textView.setTextColor(VideoPlayActivity.this.getResources().getColor(R.color.movie_filter_select));
                imageView.setVisibility(0);
                notifyDataSetChanged();
                VideoPlayActivity.this.currentPosition = 0;
                VideoPlayActivity.this.llVideoPlayer.setVisibility(0);
                VideoPlayActivity.this.llError.setVisibility(8);
                VideoPlayActivity.this.judgeParsing(VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition).getUrl(), VideoPlayActivity.videoDetail.getVod_info().getVod_url_with_player().get(VideoPlayActivity.urlPosition));
                VideoPlayActivity.this.selectionRecyclerView.scrollToPosition(VideoPlayActivity.selectionPosition);
            }
            if (VideoPlayActivity.this.isScreen) {
                VideoPlayActivity.sampleControlVideo.setVisibility(0);
                VideoPlayActivity.this.llForScreen.setVisibility(8);
                VideoPlayActivity.sampleControlVideo.onVideoResume();
                VideoPlayActivity.this.isPause = false;
                VideoPlayActivity.this.isScreen = false;
            }
        }
    }

    @Override // com.lingrui.app.base.BaseActivity
    protected void setStatusBar() {
        StatusBarUtil.setColor(this, getResources().getColor(R.color.black), 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PopupWindow popupWindow = this.introductionPopupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        PopupWindow popupWindow2 = this.sharePopupWindow;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
        }
        PopupWindow popupWindow3 = this.sharePosterPopupWindow;
        if (popupWindow3 != null) {
            popupWindow3.dismiss();
        }
        PopupWindow popupWindow4 = this.playSourcePopupWindow;
        if (popupWindow4 != null) {
            popupWindow4.dismiss();
        }
        PopupWindow popupWindow5 = this.updateSelectionPopupWindow;
        if (popupWindow5 != null) {
            popupWindow5.dismiss();
        }
        PopupWindow popupWindow6 = this.updateSelectionPopupWindow;
        if (popupWindow6 != null) {
            popupWindow6.dismiss();
        }
        FeedBackDialog feedBackDialog = this.feedBackDialog;
        if (feedBackDialog != null) {
            feedBackDialog.dismiss();
        }
        DownLoadDialog downLoadDialog = this.downLoadDialog;
        if (downLoadDialog != null) {
            downLoadDialog.dismiss();
        }
        if (isPlay) {
            this.orientationUtils.setIsPause(false);
            if (configuration.orientation == 2) {
                if (sampleControlVideo.isIfCurrentIsFullscreen()) {
                    return;
                }
                sampleControlVideo.startWindowFullscreen(this, true, true);
                return;
            }
            if (sampleControlVideo.isIfCurrentIsFullscreen() && !sampleControlVideo.isVerticalFullByVideoSize()) {
                sampleControlVideo.dismissDialog();
                GSYVideoManager.backFromWindowFull(this);
            }
            OrientationUtils orientationUtils = this.orientationUtils;
            if (orientationUtils == null) {
                return;
            }
            orientationUtils.setEnable(true);
            return;
        }
        this.orientationUtils.setIsPause(true);
    }
}
