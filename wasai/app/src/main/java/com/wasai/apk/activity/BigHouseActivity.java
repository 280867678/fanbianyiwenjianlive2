package com.wasai.apk.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.opensource.svgaplayer.C3696f;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.p168a.p169a.JSON;
import com.tencent.connect.common.Constants;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMElemType;
import com.tencent.imsdk.TIMGroupManager;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMTextElem;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.tencent.p409mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.p409mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.p409mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BalanceBean;
import com.wasai.apk.bean.BigRoomInfoBean;
import com.wasai.apk.bean.BigRoomTextBean;
import com.wasai.apk.bean.BigRoomUserBean;
import com.wasai.apk.bean.CoverBean;
import com.wasai.apk.bean.CustomMessageBean;
import com.wasai.apk.bean.ErWeiBean;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.bean.GoldBean;
import com.wasai.apk.bean.ShareLayoutBean;
import com.wasai.apk.bean.StartBean;
import com.wasai.apk.bean.UserCenterBean;
import com.wasai.apk.dialog.InputDialogFragment;
import com.wasai.apk.dialog.UserDialogFragment;
import com.wasai.apk.dialog.UserInfoDialogFragment;
import com.wasai.apk.gift.AnimMessage;
import com.wasai.apk.gift.LPAnimationManager;
import com.wasai.apk.layoutmanager.ViewPagerLayoutManager;
import com.wasai.apk.p426a.BigRoomChatTextRecyclerAdapter;
import com.wasai.apk.p426a.GiftViewPagerRecyclerAdapter;
import com.wasai.apk.p426a.GoldGridRecyclerAdapter;
import com.wasai.apk.p426a.ShareRecyclerAdapter;
import com.wasai.apk.p426a.TopUserRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.IMFilterHelper;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.ShareUrlHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p431f.OnViewPagerListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6041c;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.CodeUtil;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class BigHouseActivity extends BaseActivity implements TIMMessageListener {
    private String mActorHeadImg;
    private int mActorId;
    @BindView
    ImageView mCameraIv;
    private long mChatRoomId;
    @BindView
    ConstraintLayout mContentFl;
    private TIMConversation mConversation;
    private CoverBean mCoverBean;
    @BindView
    ImageView mCoverIv;
    @BindView
    TextView mFocusNumberTv;
    @BindView
    TextView mFocusTv;
    private int mFromType;
    @BindView
    ImageView mFurryCoverIv;
    @BindView
    SVGAImageView mGifSv;
    private List<GiftBean> mGiftBeans = new ArrayList();
    @BindView
    LinearLayout mGiftContainerLl;
    @BindView
    ImageView mHeadIv;
    @BindView
    TextView mLiveEndTv;
    @BindView
    FrameLayout mLivingLayoutFl;
    @BindView
    RecyclerView mMessageRv;
    private int mMyGoldNumber;
    @BindView
    TextView mNickTv;
    private long mRoomId;
    private String mSelfHeadUrl;
    private String mSelfNickName;
    private String mShareUrl;
    @BindView
    LinearLayout mStartBottomLl;
    @BindView
    FrameLayout mStartLiveFl;
    private Tencent mTencent;
    private BigRoomChatTextRecyclerAdapter mTextRecyclerAdapter;
    @BindView
    LinearLayout mTopInfoLl;
    private TopUserRecyclerAdapter mTopUserRecyclerAdapter;
    @BindView
    RecyclerView mTopUserRv;
    @BindView
    TextView mTotalNumberTv;
    private IWXAPI mWxApi;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_big_house_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        this.mFromType = getIntent().getIntExtra("from_type", 0);
        this.mRoomId = getIntent().getLongExtra("room_id", 0L);
        this.mActorId = getIntent().getIntExtra("actor_id", 0);
        initConfig();
        initView();
    }

    private void initConfig() {
        this.mTencent = Tencent.createInstance("1110707237", getApplicationContext());
        this.mWxApi = WXAPIFactory.createWXAPI(this, "wxa54709efb00a052d", true);
        this.mWxApi.registerApp("wxa54709efb00a052d");
        LPAnimationManager.m3996a(this);
        LPAnimationManager.m3995a(this.mGiftContainerLl);
        TIMManager.getInstance().addMessageListener(this);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initView() {
        if (this.mFromType == 1) {
            this.mStartLiveFl.setVisibility(0);
            this.mCameraIv.setVisibility(0);
            this.mStartLiveFl.setOnTouchListener(new View.OnTouchListener() { // from class: com.wasai.apk.activity.BigHouseActivity.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    view.performClick();
                    BigHouseActivity.this.mStartBottomLl.setVisibility(0);
                    return false;
                }
            });
            getUserCoverImg();
        } else {
            this.mLivingLayoutFl.setVisibility(0);
            this.mFurryCoverIv.setVisibility(0);
            this.mCameraIv.setVisibility(8);
            this.mChatRoomId = getIntent().getLongExtra("chat_room_id", 0L);
            joinChatRoom(String.valueOf(this.mChatRoomId));
            getActorInfo(getUserId(), String.valueOf(this.mActorId));
        }
        this.mTopUserRecyclerAdapter = new TopUserRecyclerAdapter(this);
        this.mTopUserRv.setAdapter(this.mTopUserRecyclerAdapter);
        this.mTopUserRv.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.mTopUserRecyclerAdapter.m4952a(new TopUserRecyclerAdapter.AbstractC4673b() { // from class: com.wasai.apk.activity.BigHouseActivity.12
            @Override // com.wasai.apk.p426a.TopUserRecyclerAdapter.AbstractC4673b
            /* renamed from: a */
            public void mo4763a(BigRoomUserBean bigRoomUserBean) {
                if (bigRoomUserBean.t_id > 0) {
                    BigHouseActivity.this.showUserInfoDialog(bigRoomUserBean.t_id);
                }
            }
        });
        this.mTextRecyclerAdapter = new BigRoomChatTextRecyclerAdapter(this);
        this.mMessageRv.setLayoutManager(new LinearLayoutManager(this));
        this.mMessageRv.setAdapter(this.mTextRecyclerAdapter);
        getGiftList();
        getSelfInfo();
        initShare();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void joinChatRoom(String str) {
        if (this.mFromType == 1) {
            TIMGroupManager.CreateGroupParam createGroupParam = new TIMGroupManager.CreateGroupParam("AVChatRoom", str);
            createGroupParam.setGroupId(str);
            TIMGroupManager.getInstance().createGroup(createGroupParam, new TIMValueCallBack<String>() { // from class: com.wasai.apk.activity.BigHouseActivity.21
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i, String str2) {
                    C6047k.m3851a("创建群失败. code: " + i + " errmsg: " + str2);
                }

                /* renamed from: a */
                public void onSuccess(String str2) {
                    C6047k.m3851a("创建群成功, 群ID: " + str2);
                }
            });
        } else {
            TIMGroupManager.getInstance().applyJoinGroup(str, "some reason", new TIMCallBack() { // from class: com.wasai.apk.activity.BigHouseActivity.22
                @Override // com.tencent.imsdk.TIMCallBack
                public void onError(int i, String str2) {
                    C6047k.m3851a("申请加入群失败 err code = " + i + ", desc = " + str2);
                }

                @Override // com.tencent.imsdk.TIMCallBack
                public void onSuccess() {
                    C6047k.m3851a("申请加入群成功 success");
                }
            });
        }
        this.mConversation = TIMManager.getInstance().getConversation(TIMConversationType.Group, str);
    }

    private void initShare() {
        String i = SharedPreferenceHelper.m4323i(getApplicationContext());
        if (!TextUtils.isEmpty(i)) {
            this.mShareUrl = i;
        }
        getShareUrl();
    }

    private void getUserCoverImg() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21911ca).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<CoverBean>>() { // from class: com.wasai.apk.activity.BigHouseActivity.23
            /* renamed from: a */
            public void onResponse(BaseResponse<CoverBean> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    BigHouseActivity.this.mCoverBean = baseResponse.m_object;
                    if (BigHouseActivity.this.mCoverBean != null && !TextUtils.isEmpty(BigHouseActivity.this.mCoverBean.t_cover_img)) {
                        BigHouseActivity bigHouseActivity = BigHouseActivity.this;
                        ImageLoadHelper.m4392b(bigHouseActivity, bigHouseActivity.mCoverBean.t_cover_img, BigHouseActivity.this.mCoverIv);
                    }
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.beauty_tv /* 2131296369 */:
                this.mStartBottomLl.setVisibility(8);
                return;
            case R.id.camera_iv /* 2131296431 */:
            case R.id.camera_tv /* 2131296433 */:
            default:
                return;
            case R.id.close_iv /* 2131296495 */:
                finish();
                return;
            case R.id.connect_tv /* 2131296522 */:
                CodeUtil.m3881a((Activity) this);
                return;
            case R.id.deal_one_tv /* 2131296573 */:
                startActivity(new Intent(getApplicationContext(), HelpCenterActivity.class));
                return;
            case R.id.focus_tv /* 2131296677 */:
                int i = this.mActorId;
                if (i > 0) {
                    saveFollow(i);
                    return;
                }
                return;
            case R.id.gift_iv /* 2131296700 */:
                showRewardDialog();
                return;
            case R.id.head_iv /* 2131296759 */:
                int i2 = this.mActorId;
                if (i2 > 0) {
                    showUserInfoDialog(i2);
                    return;
                }
                return;
            case R.id.input_tv /* 2131296828 */:
                showInputDialog();
                return;
            case R.id.live_close_iv /* 2131296884 */:
                if (this.mFromType == 1) {
                    actorCloseLive();
                    return;
                } else {
                    userExitRoom();
                    return;
                }
            case R.id.living_layout_fl /* 2131296891 */:
                if (this.mMessageRv.getVisibility() == 0) {
                    this.mMessageRv.setVisibility(4);
                    return;
                } else {
                    this.mMessageRv.setVisibility(0);
                    return;
                }
            case R.id.qq_iv /* 2131297080 */:
                shareUrlToQQ(false);
                return;
            case R.id.qzone_iv /* 2131297085 */:
                shareUrlToQZone(false);
                return;
            case R.id.share_iv /* 2131297199 */:
                showShareDialog();
                return;
            case R.id.start_live_tv /* 2131297242 */:
                showLoadingDialog();
                startLive();
                return;
            case R.id.total_number_tv /* 2131297368 */:
                showUserDialog();
                return;
            case R.id.we_chat_iv /* 2131297491 */:
                shareUrlToWeChat(false, false);
                return;
            case R.id.we_circle_iv /* 2131297496 */:
                shareUrlToWeChat(true, false);
                return;
        }
    }

    private void showInputDialog() {
        final InputDialogFragment inputDialogFragment = new InputDialogFragment();
        inputDialogFragment.m4306a(new InputDialogFragment.AbstractC5626a() { // from class: com.wasai.apk.activity.BigHouseActivity.24
            @Override // com.wasai.apk.dialog.InputDialogFragment.AbstractC5626a
            /* renamed from: a */
            public void mo4304a(String str) {
                if (!TextUtils.isEmpty(str)) {
                    C6047k.m3851a("发送文字: " + str);
                    String b = IMFilterHelper.m4432a().m4428b(BigHouseActivity.this.getApplicationContext(), str);
                    TIMTextElem tIMTextElem = new TIMTextElem();
                    tIMTextElem.setText(b);
                    BigHouseActivity.this.sendMessage(tIMTextElem);
                    inputDialogFragment.dismiss();
                    return;
                }
                ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.please_input_text_message);
            }
        });
        inputDialogFragment.show(getSupportFragmentManager(), "tag");
    }

    private void userExitRoom() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21918ch).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.BigHouseActivity.25
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    TIMGroupManager.getInstance().quitGroup(String.valueOf(BigHouseActivity.this.mChatRoomId), new TIMCallBack() { // from class: com.wasai.apk.activity.BigHouseActivity.25.1
                        @Override // com.tencent.imsdk.TIMCallBack
                        public void onError(int i2, String str) {
                            C6047k.m3851a("退出群失败: code " + i2 + " desc: " + str);
                        }

                        @Override // com.tencent.imsdk.TIMCallBack
                        public void onSuccess() {
                            C6047k.m3851a("退出群成功");
                        }
                    });
                    BigHouseActivity.this.finish();
                }
            }
        });
    }

    private void actorCloseLive() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21914cd).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.BigHouseActivity.26
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.have_finish_live);
                    BigHouseActivity.this.finish();
                }
            }
        });
    }

    private void startLive() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21912cb).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<StartBean>>() { // from class: com.wasai.apk.activity.BigHouseActivity.27
            /* renamed from: a */
            public void onResponse(BaseResponse<StartBean> baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.open_fail);
                    BigHouseActivity.this.dismissLoadingDialog();
                } else if (baseResponse.m_istatus == 1) {
                    StartBean startBean = baseResponse.m_object;
                    if (startBean.roomId <= 0 || startBean.chatRoomId <= 0) {
                        BigHouseActivity.this.dismissLoadingDialog();
                        return;
                    }
                    BigHouseActivity.this.mChatRoomId = startBean.chatRoomId;
                    BigHouseActivity bigHouseActivity = BigHouseActivity.this;
                    bigHouseActivity.joinChatRoom(String.valueOf(bigHouseActivity.mChatRoomId));
                    C6047k.m3851a("推流地址: " + ("rtmp://pili-publish.mqlive.net/chuanyuan/" + BigHouseActivity.this.getUserId() + "/" + startBean.roomId));
                    BigHouseActivity bigHouseActivity2 = BigHouseActivity.this;
                    bigHouseActivity2.getActorInfo(bigHouseActivity2.getUserId(), BigHouseActivity.this.getUserId());
                } else {
                    String str = baseResponse.m_strMessage;
                    if (!TextUtils.isEmpty(str)) {
                        ToastUtil.m3821a(BigHouseActivity.this.getApplicationContext(), str);
                    } else {
                        ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.open_fail);
                    }
                    BigHouseActivity.this.dismissLoadingDialog();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.open_fail);
                BigHouseActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getActorInfo(final String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", str);
        hashMap.put("anchorId", str2);
        OkHttpUtils.m387e().m380a(ChatApi.f21913cc).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BigRoomInfoBean<BigRoomUserBean>>>() { // from class: com.wasai.apk.activity.BigHouseActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<BigRoomInfoBean<BigRoomUserBean>> baseResponse, int i) {
                BigRoomInfoBean<BigRoomUserBean> bigRoomInfoBean;
                String str3;
                String str4;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (bigRoomInfoBean = baseResponse.m_object) != null) {
                    BigHouseActivity.this.mTopInfoLl.setVisibility(0);
                    BigHouseActivity.this.mActorHeadImg = bigRoomInfoBean.t_handImg;
                    if (!TextUtils.isEmpty(BigHouseActivity.this.mActorHeadImg)) {
                        BigHouseActivity bigHouseActivity = BigHouseActivity.this;
                        ImageLoadHelper.m4390c(bigHouseActivity, bigHouseActivity.mActorHeadImg, BigHouseActivity.this.mHeadIv);
                    } else {
                        BigHouseActivity.this.mHeadIv.setImageResource(R.drawable.default_head_img);
                    }
                    BigHouseActivity.this.mNickTv.setText(bigRoomInfoBean.t_nickName);
                    int i2 = bigRoomInfoBean.followNumber;
                    if (i2 > 0) {
                        if (i2 < 10000) {
                            str4 = String.valueOf(i2);
                        } else {
                            str4 = new BigDecimal(i2).divide(new BigDecimal(10000), 1, RoundingMode.UP) + BigHouseActivity.this.mContext.getString(R.string.number_ten_thousand);
                        }
                        BigHouseActivity.this.mFocusNumberTv.setText(str4);
                    }
                    if (bigRoomInfoBean.isFollow == 0) {
                        if ((AppManager.m4489h().m4491f().t_id + "").equals(str)) {
                            BigHouseActivity.this.mFocusTv.setVisibility(0);
                        }
                    }
                    int i3 = bigRoomInfoBean.viewer;
                    if (i3 < 10000) {
                        str3 = String.valueOf(i3);
                    } else {
                        str3 = new BigDecimal(i3).divide(new BigDecimal(10000), 1, RoundingMode.UP) + BigHouseActivity.this.mContext.getString(R.string.number_ten_thousand);
                    }
                    BigHouseActivity.this.mTotalNumberTv.setText(str3);
                    List<BigRoomUserBean> list = bigRoomInfoBean.devoteList;
                    if (list != null && list.size() > 0) {
                        BigHouseActivity.this.mTopUserRecyclerAdapter.m4950a(list);
                    }
                    String str5 = bigRoomInfoBean.warning;
                    if (!TextUtils.isEmpty(str5) && BigHouseActivity.this.mTextRecyclerAdapter != null) {
                        BigRoomTextBean bigRoomTextBean = new BigRoomTextBean();
                        bigRoomTextBean.content = str5;
                        bigRoomTextBean.type = 3;
                        BigHouseActivity.this.mTextRecyclerAdapter.m4875a(bigRoomTextBean);
                    }
                    if (bigRoomInfoBean.isDebut == 0) {
                        BigHouseActivity.this.mLiveEndTv.setText(BigHouseActivity.this.getString(R.string.live_not_start));
                        BigHouseActivity.this.mLiveEndTv.setVisibility(0);
                    }
                }
            }
        });
    }

    private void saveFollow(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverFollowUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21952q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.BigHouseActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(BigHouseActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(BigHouseActivity.this.getApplicationContext(), str);
                    BigHouseActivity.this.mFocusTv.setVisibility(8);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            TIMManager.getInstance().removeMessageListener(this);
            LPAnimationManager.m3998a();
            if (this.mGifSv != null) {
                this.mGifSv.m7007b();
                this.mGifSv = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showUserDialog() {
        Bundle bundle = new Bundle();
        bundle.putInt("actor_id", this.mActorId);
        UserDialogFragment userDialogFragment = new UserDialogFragment();
        userDialogFragment.setArguments(bundle);
        userDialogFragment.show(getSupportFragmentManager(), "tag");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserInfoDialog(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("actor_id", i);
        UserInfoDialogFragment userInfoDialogFragment = new UserInfoDialogFragment();
        userInfoDialogFragment.setArguments(bundle);
        userInfoDialogFragment.show(getSupportFragmentManager(), "tag");
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onBigRoomCountChange(int i, String str) {
        C6047k.m3851a("大房间人数变化: " + i);
        this.mTotalNumberTv.setText(String.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            BigRoomTextBean bigRoomTextBean = new BigRoomTextBean();
            bigRoomTextBean.nickName = str;
            bigRoomTextBean.type = 2;
            BigRoomChatTextRecyclerAdapter gVar = this.mTextRecyclerAdapter;
            if (gVar != null) {
                gVar.m4875a(bigRoomTextBean);
                RecyclerView recyclerView = this.mMessageRv;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(this.mTextRecyclerAdapter.m4876a());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareUrlToQQ(boolean z) {
        String str;
        String str2;
        String str3;
        if (this.mTencent == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mShareUrl)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_url_empty);
            return;
        }
        if (z) {
            str = getString(R.string.share_five) + this.mNickTv.getText().toString().trim() + getString(R.string.share_six);
            str3 = getString(R.string.share_four);
            str2 = this.mActorHeadImg;
        } else if (this.mCoverBean != null) {
            str = getString(R.string.hao_one) + this.mCoverBean.t_nickName + getString(R.string.share_one);
            str3 = getString(R.string.share_two) + getString(R.string.app_name) + getString(R.string.share_three);
            str2 = this.mCoverBean.t_cover_img;
        } else {
            str = getString(R.string.hao_one) + getString(R.string.share_one);
            str3 = getString(R.string.share_two) + getString(R.string.app_name) + getString(R.string.share_three);
            str2 = getString(R.string.empty_text);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putString("title", str);
        bundle.putString("summary", str3);
        bundle.putString("targetUrl", this.mShareUrl);
        bundle.putString("imageUrl", str2);
        this.mTencent.shareToQQ(this, bundle, new C4928a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareUrlToQZone(boolean z) {
        String str;
        String str2;
        String str3;
        if (this.mTencent == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mShareUrl)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_url_empty);
            return;
        }
        if (z) {
            str = getString(R.string.share_five) + this.mNickTv.getText().toString().trim() + getString(R.string.share_six);
            str3 = getString(R.string.share_four);
            str2 = this.mActorHeadImg;
        } else if (this.mCoverBean != null) {
            str = getString(R.string.hao_one) + this.mCoverBean.t_nickName + getString(R.string.share_one);
            str3 = getString(R.string.share_two) + getString(R.string.app_name) + getString(R.string.share_three);
            str2 = this.mCoverBean.t_cover_img;
        } else {
            str = getString(R.string.hao_one) + getString(R.string.share_one);
            str3 = getString(R.string.share_two) + getString(R.string.app_name) + getString(R.string.share_three);
            str2 = getString(R.string.empty_text);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putString("title", str);
        bundle.putString("summary", str3);
        bundle.putString("targetUrl", this.mShareUrl);
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str2);
        bundle.putStringArrayList("imageUrl", arrayList);
        this.mTencent.shareToQzone(this, bundle, new C4928a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.BigHouseActivity$a */
    /* loaded from: classes2.dex */
    public class C4928a implements IUiListener {
        C4928a() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.share_success);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.share_fail);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.share_cancel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Tencent.onActivityResultData(i, i2, intent, new C4928a());
        if (i != 10100) {
            return;
        }
        if (i2 == 10103 || i2 == 10104 || i2 == 11103) {
            Tencent.handleResultData(intent, new C4928a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareUrlToWeChat(boolean z, boolean z2) {
        String str;
        String str2;
        IWXAPI iwxapi = this.mWxApi;
        if (iwxapi == null || !iwxapi.isWXAppInstalled()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.not_install_we_chat);
        } else if (TextUtils.isEmpty(this.mShareUrl)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_url_empty);
        } else {
            if (z2) {
                str = getString(R.string.share_five) + this.mNickTv.getText().toString().trim() + getString(R.string.share_six);
                str2 = getString(R.string.share_four);
            } else if (this.mCoverBean != null) {
                str = getString(R.string.hao_one) + this.mCoverBean.t_nickName + getString(R.string.share_one);
                str2 = getString(R.string.share_two) + getString(R.string.app_name) + getString(R.string.share_three);
            } else {
                str = getString(R.string.hao_one) + getString(R.string.share_one);
                str2 = getString(R.string.share_two) + getString(R.string.app_name) + getString(R.string.share_three);
            }
            WXWebpageObject wXWebpageObject = new WXWebpageObject();
            wXWebpageObject.webpageUrl = this.mShareUrl;
            WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
            wXMediaMessage.title = str;
            wXMediaMessage.description = str2;
            wXMediaMessage.setThumbImage(C6041c.m3886b(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher)));
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.scene = z ? 1 : 0;
            req.message = wXMediaMessage;
            req.transaction = String.valueOf(System.currentTimeMillis());
            this.mWxApi.sendReq(req);
            if (this.mWxApi.sendReq(req)) {
                AppManager.m4489h().m4494c(false);
            }
        }
    }

    private void showShareDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_share_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new GridLayoutManager(getBaseContext(), 4));
        ShareRecyclerAdapter auVar = new ShareRecyclerAdapter(this);
        recyclerView.setAdapter(auVar);
        auVar.m4956a(new ShareRecyclerAdapter.AbstractC4669b() { // from class: com.wasai.apk.activity.BigHouseActivity.5
            @Override // com.wasai.apk.p426a.ShareRecyclerAdapter.AbstractC4669b
            /* renamed from: a */
            public void mo4625a(int i) {
                if (i == 0) {
                    BigHouseActivity.this.shareUrlToWeChat(false, true);
                } else if (i == 1) {
                    BigHouseActivity.this.shareUrlToWeChat(true, true);
                } else if (i == 2) {
                    BigHouseActivity.this.shareUrlToQQ(true);
                } else if (i == 3) {
                    BigHouseActivity.this.shareUrlToQZone(true);
                }
                dialog.dismiss();
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ShareLayoutBean("微信", R.drawable.share_wechat));
        arrayList.add(new ShareLayoutBean("朋友圈", R.drawable.share_wechatfriend));
        arrayList.add(new ShareLayoutBean(Constants.SOURCE_QQ, R.drawable.share_qq));
        arrayList.add(new ShareLayoutBean("QQ空间", R.drawable.share_qzone));
        auVar.m4954a(arrayList);
    }

    private void getGiftList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21808ad).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<GiftBean>>() { // from class: com.wasai.apk.activity.BigHouseActivity.6
            /* renamed from: a */
            public void onResponse(BaseListResponse<GiftBean> baseListResponse, int i) {
                List<GiftBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    BigHouseActivity.this.mGiftBeans = list;
                }
            }
        });
    }

    private void showRewardDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_gift_layout, (ViewGroup) null);
        setGiftDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setGiftDialogView(View view, final Dialog dialog) {
        TextView textView;
        final RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.gift_rv);
        final RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.red_rv);
        final LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.indicator_ll);
        final TextView textView2 = (TextView) view.findViewById(R.id.gift_tv);
        final TextView textView3 = (TextView) view.findViewById(R.id.red_tv);
        TextView textView4 = (TextView) view.findViewById(R.id.charge_tv);
        TextView textView5 = (TextView) view.findViewById(R.id.reward_tv);
        int i = 1;
        textView2.setSelected(true);
        int i2 = 0;
        textView3.setSelected(false);
        recyclerView.setVisibility(0);
        recyclerView2.setVisibility(8);
        linearLayout.setVisibility(0);
        getMyGold((TextView) view.findViewById(R.id.gold_tv));
        ArrayList arrayList = new ArrayList();
        List<GiftBean> list = this.mGiftBeans;
        if (list == null || list.size() <= 0) {
            textView = textView5;
        } else {
            int size = this.mGiftBeans.size() / 8;
            int size2 = this.mGiftBeans.size() % 8;
            if (size > 0) {
                while (i <= size) {
                    int i3 = i - 1;
                    arrayList.add(i3, this.mGiftBeans.subList(i3 * 8, i * 8));
                    i++;
                    textView5 = textView5;
                }
                textView = textView5;
                if (size2 != 0) {
                    List<GiftBean> list2 = this.mGiftBeans;
                    arrayList.add(size, list2.subList(size * 8, list2.size()));
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else {
                textView = textView5;
                i2 = 0;
                arrayList.add(0, this.mGiftBeans);
            }
        }
        final ArrayList arrayList2 = new ArrayList();
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(this, i2);
        recyclerView.setLayoutManager(viewPagerLayoutManager);
        final GiftViewPagerRecyclerAdapter sVar = new GiftViewPagerRecyclerAdapter(this);
        recyclerView.setAdapter(sVar);
        if (arrayList.size() > 0) {
            sVar.m4825a(arrayList);
            while (i2 < arrayList.size()) {
                ImageView imageView = new ImageView(getApplicationContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DevicesUtil.m3873a(getApplicationContext(), 6.0f), DevicesUtil.m3873a(getApplicationContext(), 6.0f));
                layoutParams.leftMargin = 10;
                imageView.setLayoutParams(layoutParams);
                if (i2 == 0) {
                    imageView.setImageResource(R.drawable.shape_gift_indicator_white_back);
                } else {
                    imageView.setImageResource(R.drawable.shape_gift_indicator_gray_back);
                }
                arrayList2.add(imageView);
                linearLayout.addView(imageView);
                i2++;
                arrayList = arrayList;
            }
        }
        viewPagerLayoutManager.m3686a(new OnViewPagerListener() { // from class: com.wasai.apk.activity.BigHouseActivity.7
            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4111a() {
            }

            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4109a(boolean z, int i4) {
            }

            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4110a(int i4, boolean z) {
                if (arrayList2.size() > 0) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (i5 == i4) {
                            ((ImageView) arrayList2.get(i5)).setImageResource(R.drawable.shape_gift_indicator_white_back);
                        } else {
                            ((ImageView) arrayList2.get(i5)).setImageResource(R.drawable.shape_gift_indicator_gray_back);
                        }
                    }
                }
            }
        });
        recyclerView2.setLayoutManager(new GridLayoutManager(getApplicationContext(), 3));
        final GoldGridRecyclerAdapter tVar = new GoldGridRecyclerAdapter(this);
        recyclerView2.setAdapter(tVar);
        tVar.m4821a(getLocalRedList());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!textView2.isSelected()) {
                    textView2.setSelected(true);
                    textView3.setSelected(false);
                    recyclerView.setVisibility(0);
                    recyclerView2.setVisibility(8);
                    linearLayout.setVisibility(0);
                }
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!textView3.isSelected()) {
                    textView3.setSelected(true);
                    textView2.setSelected(false);
                    recyclerView2.setVisibility(0);
                    recyclerView.setVisibility(8);
                    linearLayout.setVisibility(4);
                }
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BigHouseActivity.this.startActivity(new Intent(BigHouseActivity.this.getApplicationContext(), ChargeActivity.class));
                dialog.dismiss();
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.BigHouseActivity.11
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (BigHouseActivity.this.mGiftBeans != null && BigHouseActivity.this.mGiftBeans.size() > 0) {
                    for (GiftBean giftBean : BigHouseActivity.this.mGiftBeans) {
                        giftBean.isSelected = false;
                    }
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.BigHouseActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (textView2.isSelected()) {
                    GiftBean a = sVar.m4827a();
                    if (a == null) {
                        ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.please_select_gift);
                        return;
                    } else if (a.t_gift_gold > BigHouseActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        BigHouseActivity.this.reWardGift(a);
                    }
                } else {
                    GoldBean a2 = tVar.m4823a();
                    if (a2 == null) {
                        ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.please_select_gold);
                        return;
                    } else if (a2.goldNumber > BigHouseActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        BigHouseActivity.this.reWardGold(a2.goldNumber);
                    }
                }
                dialog.dismiss();
            }
        });
    }

    private List<GoldBean> getLocalRedList() {
        ArrayList arrayList = new ArrayList();
        GoldBean goldBean = new GoldBean();
        goldBean.resourceId = R.drawable.reward_gold_one;
        goldBean.goldNumber = 99;
        GoldBean goldBean2 = new GoldBean();
        goldBean2.resourceId = R.drawable.reward_gold_two;
        goldBean2.goldNumber = 188;
        GoldBean goldBean3 = new GoldBean();
        goldBean3.resourceId = R.drawable.reward_gold_three;
        goldBean3.goldNumber = im_common.BU_FRIEND;
        GoldBean goldBean4 = new GoldBean();
        goldBean4.resourceId = R.drawable.reward_gold_four;
        goldBean4.goldNumber = GLMapStaticValue.MAPRENDER_CAN_STOP_AND_FULLSCREEN_RENDEROVER;
        GoldBean goldBean5 = new GoldBean();
        goldBean5.resourceId = R.drawable.reward_gold_five;
        goldBean5.goldNumber = 1314;
        GoldBean goldBean6 = new GoldBean();
        goldBean6.resourceId = R.drawable.reward_gold_six;
        goldBean6.goldNumber = 8888;
        arrayList.add(0, goldBean);
        arrayList.add(1, goldBean2);
        arrayList.add(2, goldBean3);
        arrayList.add(3, goldBean4);
        arrayList.add(4, goldBean5);
        arrayList.add(5, goldBean6);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reWardGift(final GiftBean giftBean) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverConsumeUserId", String.valueOf(this.mActorId));
        hashMap.put("giftId", String.valueOf(giftBean.t_gift_id));
        hashMap.put("giftNum", "1");
        OkHttpUtils.m387e().m380a(ChatApi.f21809ae).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.BigHouseActivity.14
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "1";
                    customMessageBean.gift_id = giftBean.t_gift_id;
                    customMessageBean.gift_name = giftBean.t_gift_name;
                    customMessageBean.gift_still_url = giftBean.t_gift_still_url;
                    customMessageBean.gift_gif_url = giftBean.t_gift_gif_url;
                    customMessageBean.gold_number = giftBean.t_gift_gold;
                    customMessageBean.nickName = BigHouseActivity.this.mSelfNickName;
                    customMessageBean.headUrl = BigHouseActivity.this.mSelfHeadUrl;
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        tIMCustomElem.setDesc(BigHouseActivity.this.getString(R.string.get_a_gift));
                        BigHouseActivity.this.sendMessage(tIMCustomElem);
                    }
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                }
            }
        });
    }

    private void getMyGold(final TextView textView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.activity.BigHouseActivity.15
            /* renamed from: a */
            public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                BalanceBean balanceBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (balanceBean = baseResponse.m_object) != null) {
                    BigHouseActivity.this.mMyGoldNumber = balanceBean.amount;
                    textView.setText(BigHouseActivity.this.getResources().getString(R.string.can_use_gold) + BigHouseActivity.this.mMyGoldNumber);
                    textView.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reWardGold(final int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverConsumeUserId", String.valueOf(this.mActorId));
        hashMap.put("gold", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21807ac).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.BigHouseActivity.16
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "0";
                    customMessageBean.gold_number = i;
                    customMessageBean.gift_name = BigHouseActivity.this.getResources().getString(R.string.gold);
                    customMessageBean.nickName = BigHouseActivity.this.mSelfNickName;
                    customMessageBean.headUrl = BigHouseActivity.this.mSelfHeadUrl;
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        tIMCustomElem.setDesc(BigHouseActivity.this.getString(R.string.get_a_gift));
                        BigHouseActivity.this.sendMessage(tIMCustomElem);
                    }
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(BigHouseActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    private void showGiftAnim(CustomMessageBean customMessageBean) {
        AnimMessage animMessage = new AnimMessage();
        animMessage.userName = customMessageBean.nickName;
        animMessage.headUrl = customMessageBean.headUrl;
        animMessage.giftImgUrl = customMessageBean.gift_still_url;
        if (customMessageBean.type.equals("1")) {
            animMessage.giftNum = 1;
        } else {
            animMessage.giftNum = customMessageBean.gold_number;
        }
        animMessage.giftName = customMessageBean.gift_name;
        animMessage.giftType = customMessageBean.type;
        LPAnimationManager.m3994a(animMessage);
    }

    private void getSelfInfo() {
        String str = SharedPreferenceHelper.m4355a(this.mContext).headUrl;
        String str2 = SharedPreferenceHelper.m4355a(this.mContext).nickName;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            OkHttpUtils.m387e().m380a(ChatApi.f21943h).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UserCenterBean>>() { // from class: com.wasai.apk.activity.BigHouseActivity.17
                /* renamed from: a */
                public void onResponse(BaseResponse<UserCenterBean> baseResponse, int i) {
                    UserCenterBean userCenterBean;
                    if (baseResponse != null && baseResponse.m_istatus == 1 && (userCenterBean = baseResponse.m_object) != null) {
                        BigHouseActivity.this.mSelfHeadUrl = userCenterBean.handImg;
                        BigHouseActivity.this.mSelfNickName = userCenterBean.nickName;
                    }
                }
            });
            return;
        }
        this.mSelfHeadUrl = str;
        this.mSelfNickName = str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity
    public void beenShutDown() {
        super.beenShutDown();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return i == 4 || super.onKeyDown(i, keyEvent);
    }

    private void getShareUrl() {
        ShareUrlHelper.m4360a(new OnCommonListener<ErWeiBean>() { // from class: com.wasai.apk.activity.BigHouseActivity.18
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(ErWeiBean erWeiBean) {
                if (!BigHouseActivity.this.isFinishing() && erWeiBean != null) {
                    BigHouseActivity.this.mShareUrl = erWeiBean.shareUrl;
                }
            }
        });
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        C6047k.m3851a("大房间聊天页面新消息来了");
        for (TIMMessage tIMMessage : list) {
            TIMConversation conversation = tIMMessage.getConversation();
            if (conversation != null && conversation.getType() == TIMConversationType.Group) {
                addNewMessage(tIMMessage);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNewMessage(TIMMessage tIMMessage) {
        for (int i = 0; i < tIMMessage.getElementCount(); i++) {
            TIMElem element = tIMMessage.getElement(i);
            if (element.getType() == TIMElemType.Text) {
                BigRoomTextBean bigRoomTextBean = new BigRoomTextBean();
                bigRoomTextBean.content = ((TIMTextElem) element).getText();
                bigRoomTextBean.type = 1;
                bigRoomTextBean.nickName = tIMMessage.getSenderNickname();
                this.mTextRecyclerAdapter.m4875a(bigRoomTextBean);
                if (this.mMessageRv.getVisibility() != 0) {
                    this.mMessageRv.setVisibility(0);
                }
                this.mMessageRv.scrollToPosition(this.mTextRecyclerAdapter.getItemCount() - 1);
            } else if (element.getType() == TIMElemType.Custom) {
                parseCustomMessage(new String(((TIMCustomElem) element).getData()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(TIMElem tIMElem) {
        TIMMessage tIMMessage = new TIMMessage();
        if (tIMMessage.addElement(tIMElem) != 0) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.element_send_fail);
            return;
        }
        TIMConversation tIMConversation = this.mConversation;
        if (tIMConversation == null) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.tim_send_fail);
        } else if (tIMElem != null) {
            tIMConversation.sendMessage(tIMMessage, new TIMValueCallBack<TIMMessage>() { // from class: com.wasai.apk.activity.BigHouseActivity.19
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i, String str) {
                    C6047k.m3851a("TIM send message failed. code: " + i + " errmsg: " + str);
                    StringBuilder sb = new StringBuilder();
                    sb.append(BigHouseActivity.this.getString(R.string.send_fail));
                    sb.append(str);
                    ToastUtil.m3821a(BigHouseActivity.this.getApplicationContext(), sb.toString());
                    IMHelper.m4425a(i);
                }

                /* renamed from: a */
                public void onSuccess(TIMMessage tIMMessage2) {
                    C6047k.m3851a("TIM SendMsg bitmap");
                    BigHouseActivity.this.addNewMessage(tIMMessage2);
                }
            });
        } else {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.element_send_fail);
        }
    }

    private void parseCustomMessage(String str) {
        try {
            CustomMessageBean customMessageBean = (CustomMessageBean) JSON.m17440a(str, CustomMessageBean.class);
            if (customMessageBean != null) {
                if (customMessageBean.type.equals("0")) {
                    customMessageBean.gift_name = getResources().getString(R.string.gold);
                }
                startGif(customMessageBean.gift_gif_url);
                showGiftAnim(customMessageBean);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void startGif(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                new SVGAParser(this).m6861a(new URL(str), new SVGAParser.AbstractC3699b() { // from class: com.wasai.apk.activity.BigHouseActivity.20
                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4581a() {
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4580a(SVGAVideoEntity nVar) {
                        BigHouseActivity.this.mGifSv.setImageDrawable(new C3696f(nVar));
                        BigHouseActivity.this.mGifSv.m7011a();
                    }
                });
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }
}
