package com.slzhibo.library.ui.activity.ml;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ActivityUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.MLIMEntity;
import com.slzhibo.library.model.MLInviteInfoEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.MLCallAnchorEvent;
import com.slzhibo.library.model.event.MLCallSocketCallbackEvent;
import com.slzhibo.library.model.event.MLCallSocketEvent;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.HomeSortFragment;
import com.slzhibo.library.ui.fragment.ml.MLFriendsFragment;
import com.slzhibo.library.ui.presenter.MLTypeTagPresenter;
import com.slzhibo.library.ui.view.iview.IMLTypeTagView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.abs.IPagerNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.OnPagerTitleChangeListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LiveEventBus;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.RxTimerUtils;
import com.slzhibo.library.websocket.WSFactory;
import com.slzhibo.library.websocket.WSFactory.Options;
import com.slzhibo.library.websocket.interfaces.BackgroundSocketCallBack;
import com.slzhibo.library.websocket.interfaces.OnWebSocketStatusListener;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import com.slzhibo.library.websocket.nvwebsocket.WsManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MLTypeTagActivity extends BaseActivity<MLTypeTagPresenter> implements IMLTypeTagView, BackgroundSocketCallBack, OnWebSocketStatusListener {
    private final String VIDEO_CALL_TAG = "videoCall";
    private int currentIndex = 0;
    private String currentVideoCallNo;
    private boolean isChannelAppType = false;
    private boolean isEnableWebSocket = false;
    private ImageView ivBack;
    private ArrayList<LabelEntity> labelList;
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private TextView tvMLTitle;
    private String videoCallAnchorId = null;
    private WsManager webSocket;

    public void onBackThreadReceiveBigAnimMsg(GiftItemEntity giftItemEntity) {
    }

    public void onResultError(int i) {
    }

    public void reConnectCountOver() {
    }

    public void reConnecting() {
    }

    protected MLTypeTagPresenter createPresenter() {
        return new MLTypeTagPresenter(this.mContext, this);
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(true).init();
    }

    protected int getLayoutId() {
        return R.layout.fq_ml_activity_type_tag;
    }

    public void initView(Bundle bundle) {
        this.labelList = getIntent().getParcelableArrayListExtra(ConstantUtils.RESULT_ITEM);
        this.currentIndex = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        this.isChannelAppType = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG_VAR, false);
        this.ivBack = (ImageView) findViewById(R.id.ctv_back);
        this.magicIndicator = (MagicIndicator) findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) findViewById(R.id.view_pager);
        this.tvMLTitle = (TextView) findViewById(R.id.tv_ml_title);
        int i = 4;
        this.magicIndicator.setVisibility(this.isChannelAppType ? 4 : 0);
        bundle = this.tvMLTitle;
        if (this.isChannelAppType) {
            i = 0;
        }
        bundle.setVisibility(i);
        if (this.isChannelAppType != null) {
            this.currentIndex = 0;
            this.labelList = new ArrayList();
            bundle = new LabelEntity();
            bundle.url = "videoCall";
            this.labelList.add(bundle);
        }
        initMagicIndicator(this.mContext, getFragmentList(), getLabelList(), this.currentIndex);
        observeFragmentEvent();
        this.isEnableWebSocket = isEnableWebSocket();
        initSendWebSocketRequest();
    }

    public void onResume() {
        super.onResume();
        if (this.isEnableWebSocket) {
            WSFactory.changeCallback(this.webSocket, this, this);
        }
    }

    public void initListener() {
        super.initListener();
        this.ivBack.setOnClickListener(new -$$Lambda$MLTypeTagActivity$U-cbceq3Y0ymw5niwdZiyq6abDo());
    }

    public /* synthetic */ void lambda$initListener$0$MLTypeTagActivity(View view) {
        onBackPressed();
    }

    private List<BaseFragment> getFragmentList() {
        List<BaseFragment> arrayList = new ArrayList();
        Iterator it = this.labelList.iterator();
        while (it.hasNext()) {
            String str = ((LabelEntity) it.next()).url;
            int i = -1;
            switch (str.hashCode()) {
                case -1278425548:
                    if (str.equals("feeTag")) {
                        i = 2;
                        break;
                    }
                    break;
                case -1153015889:
                    if (str.equals("voiceBroadcast")) {
                        i = 3;
                        break;
                    }
                    break;
                case 1332432249:
                    if (str.equals("videoCall")) {
                        i = 0;
                        break;
                    }
                    break;
                case 1939329678:
                    if (str.equals("blueTooth")) {
                        i = 1;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i == 0) {
                arrayList.add(MLFriendsFragment.newInstance());
            } else if (i == 1) {
                arrayList.add(HomeSortFragment.newInstance(3));
            } else if (i == 2) {
                arrayList.add(HomeSortFragment.newInstance(2));
            } else if (i != 3) {
                arrayList.add(HomeSortFragment.newInstance(3));
            } else {
                arrayList.add(HomeSortFragment.newInstance(4));
            }
        }
        return arrayList;
    }

    private List<LabelEntity> getLabelList() {
        return this.labelList;
    }

    private boolean isEnableWebSocket() {
        ArrayList arrayList = this.labelList;
        if (!(arrayList == null || arrayList.isEmpty())) {
            Iterator it = this.labelList.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((LabelEntity) it.next()).url, "videoCall")) {
                    return true;
                }
            }
        }
        return false;
    }

    private void initMagicIndicator(Context context, final List<BaseFragment> list, final List<LabelEntity> list2, int i) {
        this.mViewPager.setAdapter(new HomeMenuTagAdapter(list, list2, getSupportFragmentManager()));
        IPagerNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() {
            public IPagerIndicator getIndicator(Context context) {
                return null;
            }

            public int getCount() {
                List list = list;
                return list == null ? 0 : list.size();
            }

            public IPagerTitleView getTitleView(Context context, final int i) {
                Object commonPagerTitleView = new CommonPagerTitleView(context);
                context = LayoutInflater.from(context).inflate(R.layout.fq_ml_layout_type_tag, null);
                final TextView textView = (TextView) context.findViewById(R.id.tv_tag_name);
                commonPagerTitleView.setContentView(context);
                textView.setText(((LabelEntity) list2.get(i)).name);
                commonPagerTitleView.setOnPagerTitleChangeListener(new OnPagerTitleChangeListener() {
                    public void onEnter(int i, int i2, float f, boolean z) {
                    }

                    public void onLeave(int i, int i2, float f, boolean z) {
                    }

                    public void onSelected(int i, int i2) {
                        textView.setSelected(1);
                        textView.setTextColor(ContextCompat.getColor(MLTypeTagActivity.this.mContext, R.color.fq_text_white_color));
                        textView.setTextSize(2, 13.0f);
                    }

                    public void onDeselected(int i, int i2) {
                        textView.setSelected(0);
                        textView.setTextColor(ContextCompat.getColor(MLTypeTagActivity.this.mContext, R.color.fq_ml_text_black_39));
                        textView.setTextSize(2, 12.0f);
                    }
                });
                commonPagerTitleView.setOnClickListener(new OnClickListener() {
                    public void onClick(View view) {
                        MLTypeTagActivity.this.mViewPager.setCurrentItem(i);
                    }
                });
                return commonPagerTitleView;
            }
        });
        this.magicIndicator.setNavigator(commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setOffscreenPageLimit(list.size());
        this.mViewPager.setCurrentItem(i, null);
    }

    public void onBackPressed() {
        super.onBackPressed();
        if (this.isEnableWebSocket) {
            WSFactory.destroyWebSocket(this.webSocket);
        }
    }

    public void onBackThreadReceiveMessage(SocketMessageEvent socketMessageEvent) {
        if (AppUtils.isSocketEventSuc(socketMessageEvent.code)) {
            ResultData resultData = socketMessageEvent.resultData;
            if (resultData != null) {
                if (!isFinishing()) {
                    socketMessageEvent = socketMessageEvent.messageType;
                    Object obj = -1;
                    int hashCode = socketMessageEvent.hashCode();
                    if (hashCode != -1727355613) {
                        if (hashCode == -934274304) {
                            if (socketMessageEvent.equals(ConnectSocketParams.MESSAGE_ML_CALL_INVITE_MESSAGE) != null) {
                                obj = null;
                            }
                        }
                    } else if (socketMessageEvent.equals(ConnectSocketParams.MESSAGE_CALL_TIME_OUT) != null) {
                        obj = 1;
                    }
                    if (obj != null) {
                        if (obj == 1) {
                            if (TextUtils.equals(this.currentVideoCallNo, resultData.videoCallNo) != null) {
                                showToast(R.string.fq_ml_video_call_cancel_tips_2);
                                ActivityUtils.finishActivity(MLVideoMainActivity.class);
                            } else {
                                return;
                            }
                        }
                    } else if (AppUtils.isEnableVideoCallUrl() != null) {
                        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).postValue(ConstantUtils.LIVE_EVENT_VALUE_WS_DISMISS_DIALOGS);
                        MLVideoMainActivity.startMLVideoMainActivity(this.mContext, 1, formatMLCallAnchorEntity(resultData));
                    } else {
                        return;
                    }
                }
            }
            return;
        }
        showToast(socketMessageEvent.message);
    }

    public void onOpen(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SocketMessageEvent onOpen>>> ");
        stringBuilder.append(z);
        LogManager.t(stringBuilder.toString());
        if (TextUtils.isEmpty(this.videoCallAnchorId)) {
            LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).postValue(ConstantUtils.LIVE_EVENT_VALUE_WS_CONNECTION_SUCCESS);
        } else {
            z = new MLAnchorEntity();
            z.anchorId = this.videoCallAnchorId;
            LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_SOCKET_RECONNECTION_KEY, MLAnchorEntity.class).postValue(z);
        }
        RxTimerUtils.getInstance().timer(this.mContext, 2, TimeUnit.SECONDS, new -$$Lambda$MLTypeTagActivity$3nYo89EDeuKD1oLEbTA_X6cCcus());
    }

    public /* synthetic */ void lambda$onOpen$1$MLTypeTagActivity(long j) {
        this.videoCallAnchorId = 0;
    }

    public void onClose() {
        this.videoCallAnchorId = null;
    }

    public void onError(boolean z, String str) {
        this.videoCallAnchorId = false;
        sendFragmentWSDisconnectEvent();
    }

    public void onChatKeySuccess(boolean z, MLIMEntity mLIMEntity) {
        mLIMEntity = AppUtils.formatMLVideoCallSocketUrl(mLIMEntity.address, mLIMEntity.k);
        if (z) {
            WSFactory.reconnectWithNewAddress(this.webSocket, mLIMEntity);
        } else {
            bindSocket(mLIMEntity);
        }
    }

    private void bindSocket(String str) {
        Options options = new Options();
        options.callBack = this;
        options.listener = this;
        options.url = str;
        options.heartTime = 30000;
        this.webSocket = WSFactory.createInstanceWebSocket(options, ConstantUtils.SOCKET_CONN_TYPE_TL_WS);
    }

    private void observeFragmentEvent() {
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).observe(this, new -$$Lambda$MLTypeTagActivity$GXIwJx0557A91QWZHtYA0fUTzOs());
    }

    public /* synthetic */ void lambda$observeFragmentEvent$2$MLTypeTagActivity(String str) {
        if (str.hashCode() == 528899246) {
            if (str.equals(ConstantUtils.LIVE_EVENT_VALUE_WS_CONNECTION) != null) {
                str = null;
                if (str != null) {
                    ((MLTypeTagPresenter) this.mPresenter).sendWebSocketRequest(true);
                }
            }
        }
        str = -1;
        if (str != null) {
            ((MLTypeTagPresenter) this.mPresenter).sendWebSocketRequest(true);
        }
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof MLCallAnchorEvent) {
            this.currentVideoCallNo = ((MLCallAnchorEvent) baseEvent).videoCallNo;
        }
        if (baseEvent instanceof MLCallSocketEvent) {
            MLCallSocketEvent mLCallSocketEvent = (MLCallSocketEvent) baseEvent;
            if (mLCallSocketEvent.isDisconnect) {
                this.videoCallAnchorId = mLCallSocketEvent.videoCallAnchorId;
                sendFragmentWSDisconnectEvent();
            }
            ((MLTypeTagPresenter) this.mPresenter).sendWebSocketRequest(true);
        }
        if ((baseEvent instanceof MLCallSocketCallbackEvent) && this.isEnableWebSocket) {
            WSFactory.changeCallback(this.webSocket, this, this);
        }
        if ((baseEvent instanceof LoginEvent) != null) {
            initSendWebSocketRequest();
        }
    }

    private MLCallAnchorEntity formatMLCallAnchorEntity(ResultData resultData) {
        MLInviteInfoEntity mLCallAnchorEntity = new MLCallAnchorEntity();
        mLCallAnchorEntity.videoCallNo = resultData.videoCallNo;
        mLCallAnchorEntity.inviterId = resultData.inviterId;
        mLCallAnchorEntity.inviteeId = resultData.inviteeId;
        mLCallAnchorEntity.inviteeAvatar = resultData.inviteeAvatar;
        mLCallAnchorEntity.inviterAvatar = resultData.inviterAvatar;
        mLCallAnchorEntity.inviteeNickname = resultData.inviteeNickname;
        mLCallAnchorEntity.inviterNickname = resultData.inviterNickname;
        mLCallAnchorEntity.videoCallUnitPrice = resultData.videoCallUnitPrice;
        mLCallAnchorEntity.callSign = resultData.callSign;
        mLCallAnchorEntity.isFollow = resultData.isFollow;
        mLCallAnchorEntity.videoId = resultData.videoId;
        mLCallAnchorEntity.nobilityGoldFrozenStatus = resultData.nobilityGoldFrozenStatus;
        mLCallAnchorEntity.nobilityPrice = resultData.nobilityPrice;
        mLCallAnchorEntity.price = resultData.price;
        mLCallAnchorEntity.score = resultData.score;
        return mLCallAnchorEntity;
    }

    private void sendFragmentWSDisconnectEvent() {
        LiveEventBus.get().with(ConstantUtils.LIVE_EVENT_BASE_KEY, String.class).postValue(ConstantUtils.LIVE_EVENT_VALUE_WS_DISCONNECT);
    }

    private void initSendWebSocketRequest() {
        if (this.isEnableWebSocket) {
            ((MLTypeTagPresenter) this.mPresenter).sendWebSocketRequest(false);
        }
    }
}
