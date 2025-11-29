package com.wasai.apk.activity;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.AlarmManager;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.support.constraint.ConstraintLayout;
import android.support.p025v4.app.ActivityCompat;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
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
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMElemType;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMTextElem;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BalanceBean;
import com.wasai.apk.bean.ChatMessageBean;
import com.wasai.apk.bean.CustomMessageBean;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.bean.GoldBean;
import com.wasai.apk.bean.PersonBean;
import com.wasai.apk.bean.QuickAnchorBean;
import com.wasai.apk.bean.QuickTimeBean;
import com.wasai.apk.layoutmanager.ViewPagerLayoutManager;
import com.wasai.apk.p426a.GiftViewPagerRecyclerAdapter;
import com.wasai.apk.p426a.GoldGridRecyclerAdapter;
import com.wasai.apk.p426a.VideoChatTextRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.IMFilterHelper;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnViewPagerListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.TimeUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.lang.Thread;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class QuickVideoChatActivity extends BaseActivity implements TIMMessageListener {
    private int mActorId;
    @BindView
    TextView mAgeTv;
    @BindView
    View mBigCoverBlackV;
    @BindView
    ImageView mChangeCameraIv;
    @BindView
    TextView mCityTv;
    @BindView
    ImageView mCloseMicroIv;
    @BindView
    ImageView mCloseVideoIv;
    @BindView
    ConstraintLayout mContentFl;
    @BindView
    ImageView mFinishIv;
    @BindView
    TextView mFocusTv;
    private int mFromType;
    @BindView
    SVGAImageView mGifSv;
    @BindView
    TextView mGiftDesTv;
    @BindView
    ImageView mGiftHeadIv;
    @BindView
    ImageView mGiftIv;
    @BindView
    LinearLayout mGiftLl;
    @BindView
    TextView mGiftNumberTv;
    @BindView
    ImageView mGoldIv;
    @BindView
    TextView mHaveOffCameraTv;
    @BindView
    ImageView mHeadIv;
    @BindView
    TextView mHintTv;
    @BindView
    LinearLayout mInfoLl;
    @BindView
    EditText mInputEt;
    @BindView
    LinearLayout mInputLl;
    @BindView
    TextView mJobTv;
    @BindView
    TextView mLeftGoldTv;
    @BindView
    LinearLayout mLittleLl;
    private SurfaceView mLocalSurfaceView;
    @BindView
    ImageView mMicroIv;
    @BindView
    TextView mMonthTimeTv;
    private int mMyGoldNumber;
    @BindView
    TextView mNickTv;
    private MediaPlayer mPlayer;
    @BindView
    ConstraintLayout mRemoteFl;
    private SurfaceView mRemoteSurfaceView;
    private int mRoomId;
    @BindView
    View mSmallCoverBlackV;
    @BindView
    TextView mStartQuickTv;
    @BindView
    RecyclerView mTextListRv;
    private VideoChatTextRecyclerAdapter mTextRecyclerAdapter;
    @BindView
    LinearLayout mTimeLl;
    @BindView
    TextView mTimeTv;
    @BindView
    TextView mTodayTimeTv;
    @BindView
    ImageView mVerifyIv;
    private boolean mHaveSwitchBigToSmall = false;
    private List<GiftBean> mGiftBeans = new ArrayList();
    private int mSingleTimeSendGiftCount = 0;
    private Handler mHandler = new Handler();
    private boolean mUserSelfMute = false;
    private boolean mUserHaveMute = false;
    private boolean mHaveHangUp = false;
    private long mCurrentSecond = 0;
    private boolean mHaveEndQuick = false;
    private Runnable mTimeRunnable = new Runnable() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.27
        @Override // java.lang.Runnable
        public void run() {
            QuickVideoChatActivity.this.mCurrentSecond += 1000;
            QuickVideoChatActivity.this.mTimeTv.setText(TimeUtil.m3825b(QuickVideoChatActivity.this.mCurrentSecond));
            QuickVideoChatActivity.this.mHandler.postDelayed(this, 1000L);
        }
    };
    private Runnable mGiftRunnable = new Runnable() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.14
        @Override // java.lang.Runnable
        public void run() {
            QuickVideoChatActivity.this.mSingleTimeSendGiftCount = 0;
            QuickVideoChatActivity.this.startGiftOutAnim();
        }
    };

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_quick_video_chat_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        getWindow().addFlags(8192);
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        checkPermission();
        this.mFromType = getIntent().getIntExtra("from_type", 0);
        this.mRoomId = getIntent().getIntExtra("room_id", 0);
        initView();
        initTextChat();
        getGiftList();
        dealCrash();
    }

    private void initView() {
        if (this.mFromType == 1) {
            this.mStartQuickTv.setVisibility(0);
            getQuickTime();
            return;
        }
        QuickAnchorBean quickAnchorBean = (QuickAnchorBean) getIntent().getSerializableExtra("quick_anchor_bean");
        if (quickAnchorBean != null) {
            this.mActorId = quickAnchorBean.t_id;
            setAnchorInfo(quickAnchorBean);
        }
        this.mUserSelfMute = SharedPreferenceHelper.m4332e(getApplicationContext());
        if (this.mUserSelfMute) {
            this.mCloseVideoIv.setSelected(false);
        } else {
            this.mCloseVideoIv.setSelected(true);
        }
        this.mLittleLl.setVisibility(0);
    }

    private void initTextChat() {
        TIMManager.getInstance().addMessageListener(this);
        this.mTextRecyclerAdapter = new VideoChatTextRecyclerAdapter(this);
        this.mTextListRv.setLayoutManager(new LinearLayoutManager(this));
        this.mTextListRv.setAdapter(this.mTextRecyclerAdapter);
        this.mInputEt.setOnKeyListener(new View.OnKeyListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                QuickVideoChatActivity.this.sendTextMessage();
                return true;
            }
        });
        this.mCloseMicroIv.setSelected(false);
        if (this.mFromType == 0 && AppManager.m4489h() != null) {
            String str = AppManager.m4489h().f22024a;
            if (!TextUtils.isEmpty(str)) {
                this.mTextRecyclerAdapter.m4929a(str);
                RecyclerView recyclerView = this.mTextListRv;
                if (recyclerView != null) {
                    if (recyclerView.getVisibility() != 0) {
                        this.mTextListRv.setVisibility(0);
                    }
                    this.mTextListRv.scrollToPosition(this.mTextRecyclerAdapter.m4931a());
                }
                AppManager.m4489h().f22024a = "";
            }
        }
    }

    private void switchBigAndSmall(boolean z) {
        try {
            try {
                this.mContentFl.removeAllViews();
                this.mRemoteFl.removeAllViews();
                if (z) {
                    this.mHaveSwitchBigToSmall = true;
                    this.mRemoteFl.addView(this.mLocalSurfaceView);
                    this.mContentFl.addView(this.mRemoteSurfaceView);
                    this.mLocalSurfaceView.setZOrderMediaOverlay(true);
                    this.mLocalSurfaceView.setZOrderOnTop(true);
                    this.mRemoteSurfaceView.setZOrderMediaOverlay(false);
                    this.mRemoteSurfaceView.setZOrderOnTop(false);
                    if (this.mFromType == 0) {
                        if (this.mUserSelfMute) {
                            this.mLocalSurfaceView.setVisibility(4);
                            this.mSmallCoverBlackV.setVisibility(0);
                            this.mBigCoverBlackV.setVisibility(8);
                        }
                    } else if (this.mUserHaveMute) {
                        this.mBigCoverBlackV.setVisibility(0);
                        this.mSmallCoverBlackV.setVisibility(8);
                        this.mHaveOffCameraTv.setVisibility(0);
                    }
                } else {
                    this.mHaveSwitchBigToSmall = false;
                    this.mRemoteFl.addView(this.mRemoteSurfaceView);
                    this.mContentFl.addView(this.mLocalSurfaceView);
                    this.mLocalSurfaceView.setZOrderMediaOverlay(false);
                    this.mLocalSurfaceView.setZOrderOnTop(false);
                    this.mRemoteSurfaceView.setZOrderMediaOverlay(true);
                    this.mRemoteSurfaceView.setZOrderOnTop(true);
                    if (this.mFromType == 0) {
                        if (this.mUserSelfMute) {
                            this.mBigCoverBlackV.setVisibility(0);
                            this.mSmallCoverBlackV.setVisibility(8);
                        }
                    } else if (this.mUserHaveMute) {
                        this.mRemoteSurfaceView.setVisibility(4);
                        this.mSmallCoverBlackV.setVisibility(0);
                        this.mBigCoverBlackV.setVisibility(8);
                        this.mHaveOffCameraTv.setVisibility(8);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.mRemoteFl.setEnabled(true);
        }
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_send /* 2131296415 */:
                sendTextMessage();
                return;
            case R.id.change_camera_iv /* 2131296448 */:
            case R.id.change_iv /* 2131296449 */:
            default:
                return;
            case R.id.close_micro_iv /* 2131296496 */:
                changeMicroAfterConnect();
                return;
            case R.id.close_video_iv /* 2131296501 */:
                clickCamera();
                return;
            case R.id.content_fl /* 2131296541 */:
            case R.id.text_cover_v /* 2131297286 */:
                if (this.mStartQuickTv.getVisibility() != 0) {
                    if (this.mLittleLl.getVisibility() == 0) {
                        this.mLittleLl.setVisibility(4);
                        this.mTextListRv.setVisibility(8);
                        this.mInputLl.setVisibility(8);
                        return;
                    }
                    this.mLittleLl.setVisibility(0);
                    this.mTextListRv.setVisibility(0);
                    return;
                }
                return;
            case R.id.finish_iv /* 2131296668 */:
                if (this.mStartQuickTv.getText().toString().trim().equals(getResources().getString(R.string.start_quick))) {
                    this.mHaveEndQuick = true;
                    finish();
                    return;
                }
                endQuick(true);
                return;
            case R.id.focus_tv /* 2131296677 */:
                int i = this.mActorId;
                if (i > 0) {
                    saveFollow(i);
                    return;
                }
                return;
            case R.id.hang_up_iv /* 2131296752 */:
                hangUp();
                return;
            case R.id.message_iv /* 2131296931 */:
                if (this.mInputLl.getVisibility() != 0) {
                    this.mInputLl.setVisibility(0);
                    showSpan();
                    return;
                }
                this.mInputLl.setVisibility(8);
                return;
            case R.id.micro_iv /* 2131296937 */:
                changeMicro();
                return;
            case R.id.remote_fl /* 2131297113 */:
                if (this.mStartQuickTv.getVisibility() != 0) {
                    this.mRemoteFl.setEnabled(false);
                    switchBigAndSmall(!this.mHaveSwitchBigToSmall);
                    return;
                }
                return;
            case R.id.reward_iv /* 2131297120 */:
                showRewardDialog();
                return;
            case R.id.start_quick_tv /* 2131297243 */:
                if (this.mStartQuickTv.getText().toString().trim().equals(getResources().getString(R.string.start_quick))) {
                    showNoticeDialog();
                    return;
                } else {
                    endQuick(true);
                    return;
                }
        }
    }

    private void saveFollow(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverFollowUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21952q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.12
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(QuickVideoChatActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(QuickVideoChatActivity.this.getApplicationContext(), str);
                    QuickVideoChatActivity.this.mFocusTv.setVisibility(8);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    private void changeMicroAfterConnect() {
        if (this.mCloseMicroIv.isSelected()) {
            this.mCloseMicroIv.setSelected(false);
        } else {
            this.mCloseMicroIv.setSelected(true);
        }
    }

    private void changeMicro() {
        if (this.mMicroIv.isSelected()) {
            this.mMicroIv.setSelected(false);
        } else {
            this.mMicroIv.setSelected(true);
        }
    }

    private void clickCamera() {
        if (this.mCloseVideoIv.isSelected()) {
            this.mCloseVideoIv.setSelected(false);
            SharedPreferenceHelper.m4348a(getApplicationContext(), true);
            if (this.mHaveSwitchBigToSmall) {
                this.mLocalSurfaceView.setVisibility(4);
                this.mSmallCoverBlackV.setVisibility(0);
                this.mBigCoverBlackV.setVisibility(8);
                return;
            }
            this.mBigCoverBlackV.setVisibility(0);
            this.mSmallCoverBlackV.setVisibility(8);
            return;
        }
        this.mCloseVideoIv.setSelected(true);
        SharedPreferenceHelper.m4348a(getApplicationContext(), false);
        if (this.mHaveSwitchBigToSmall) {
            this.mBigCoverBlackV.setVisibility(8);
            this.mSmallCoverBlackV.setVisibility(8);
            this.mHaveOffCameraTv.setVisibility(8);
            this.mLocalSurfaceView.setVisibility(0);
            return;
        }
        this.mBigCoverBlackV.setVisibility(8);
        this.mSmallCoverBlackV.setVisibility(8);
        this.mHaveOffCameraTv.setVisibility(8);
        this.mLocalSurfaceView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hangUp() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("roomId", String.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21768Q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.22
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.have_hang_up_one);
                QuickVideoChatActivity.this.mHaveHangUp = true;
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    private void showNoticeDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_anchor_quick_notice_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getString(R.string.quick_notice_des));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.red_fe2947)), 26, 40, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.red_fe2947)), 49, 51, 33);
        ((TextView) view.findViewById(R.id.content_tv)).setText(spannableStringBuilder);
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.24
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                QuickVideoChatActivity.this.startQuick();
                dialog.dismiss();
            }
        });
    }

    private void endQuick(final boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21846bO).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.25
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                    if (z) {
                        QuickVideoChatActivity.this.finish();
                    }
                } else if (baseResponse.m_istatus == 1) {
                    QuickVideoChatActivity.this.mHaveEndQuick = true;
                    if (z) {
                        QuickVideoChatActivity.this.finish();
                    }
                } else {
                    String str = baseResponse.m_strMessage;
                    if (!TextUtils.isEmpty(str)) {
                        ToastUtil.m3821a(QuickVideoChatActivity.this.getApplicationContext(), str);
                    } else {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                    }
                    if (z) {
                        QuickVideoChatActivity.this.finish();
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                if (z) {
                    QuickVideoChatActivity.this.finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startQuick() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("roomId", String.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21845bN).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.26
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (!QuickVideoChatActivity.this.isFinishing()) {
                    if (baseResponse == null) {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.open_fail);
                    } else if (baseResponse.m_istatus == 1) {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.open_success);
                        QuickVideoChatActivity.this.mStartQuickTv.setText(QuickVideoChatActivity.this.getResources().getString(R.string.end_quick));
                        QuickVideoChatActivity.this.mHandler.postDelayed(QuickVideoChatActivity.this.mTimeRunnable, 1000L);
                    } else {
                        String str = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str)) {
                            ToastUtil.m3821a(QuickVideoChatActivity.this.getApplicationContext(), str);
                        } else {
                            ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.open_fail);
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                if (!QuickVideoChatActivity.this.isFinishing()) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.open_fail);
                }
            }
        });
    }

    protected void checkPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            ArrayList arrayList = new ArrayList();
            if (ActivityCompat.m24400b(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.CAMERA") != 0) {
                arrayList.add("android.permission.CAMERA");
            }
            if (ActivityCompat.m24400b(this, "android.permission.RECORD_AUDIO") != 0) {
                arrayList.add("android.permission.RECORD_AUDIO");
            }
            if (ActivityCompat.m24400b(this, "android.permission.READ_PHONE_STATE") != 0) {
                arrayList.add("android.permission.READ_PHONE_STATE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (arrayList.size() != 0) {
                ActivityCompat.m24857a(this, (String[]) arrayList.toArray(new String[0]), 100);
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return i == 4 || super.onKeyDown(i, keyEvent);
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
        viewPagerLayoutManager.m3686a(new OnViewPagerListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.28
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
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.2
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
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.3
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
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                QuickVideoChatActivity.this.startActivity(new Intent(QuickVideoChatActivity.this.getApplicationContext(), ChargeActivity.class));
                dialog.dismiss();
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.5
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (QuickVideoChatActivity.this.mGiftBeans != null && QuickVideoChatActivity.this.mGiftBeans.size() > 0) {
                    for (GiftBean giftBean : QuickVideoChatActivity.this.mGiftBeans) {
                        giftBean.isSelected = false;
                    }
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (textView2.isSelected()) {
                    GiftBean a = sVar.m4827a();
                    if (a == null) {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.please_select_gift);
                        return;
                    } else if (a.t_gift_gold > QuickVideoChatActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        QuickVideoChatActivity.this.reWardGift(a);
                    }
                } else {
                    GoldBean a2 = tVar.m4823a();
                    if (a2 == null) {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.please_select_gold);
                        return;
                    } else if (a2.goldNumber > QuickVideoChatActivity.this.mMyGoldNumber) {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                        return;
                    } else {
                        QuickVideoChatActivity.this.reWardGold(a2.goldNumber);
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
        OkHttpUtils.m387e().m380a(ChatApi.f21809ae).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.7
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "1";
                    customMessageBean.gift_id = giftBean.t_gift_id;
                    customMessageBean.gift_name = giftBean.t_gift_name;
                    customMessageBean.gift_still_url = giftBean.t_gift_still_url;
                    customMessageBean.gift_gif_url = giftBean.t_gift_gif_url;
                    customMessageBean.gold_number = giftBean.t_gift_gold;
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        tIMCustomElem.setDesc(QuickVideoChatActivity.this.getString(R.string.get_a_gift));
                        QuickVideoChatActivity.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    QuickVideoChatActivity.this.startGif(giftBean.t_gift_gif_url);
                    QuickVideoChatActivity.this.startGiftInAnim(customMessageBean, true, false);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                }
            }
        });
    }

    private void getMyGold(final TextView textView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.8
            /* renamed from: a */
            public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                BalanceBean balanceBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (balanceBean = baseResponse.m_object) != null) {
                    QuickVideoChatActivity.this.mMyGoldNumber = balanceBean.amount;
                    textView.setText(QuickVideoChatActivity.this.getResources().getString(R.string.can_use_gold) + QuickVideoChatActivity.this.mMyGoldNumber);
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
        OkHttpUtils.m387e().m380a(ChatApi.f21807ac).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.9
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.pay_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CustomMessageBean customMessageBean = new CustomMessageBean();
                    customMessageBean.type = "0";
                    customMessageBean.gold_number = i;
                    customMessageBean.gift_name = QuickVideoChatActivity.this.getResources().getString(R.string.gold);
                    String a = JSON.m17447a(customMessageBean);
                    if (!TextUtils.isEmpty(a)) {
                        TIMCustomElem tIMCustomElem = new TIMCustomElem();
                        tIMCustomElem.setData(a.getBytes());
                        tIMCustomElem.setDesc(QuickVideoChatActivity.this.getString(R.string.get_a_gift));
                        QuickVideoChatActivity.this.sendMessage(tIMCustomElem);
                    } else {
                        ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.element_custom_send_fail);
                    }
                    QuickVideoChatActivity.this.startGiftInAnim(customMessageBean, true, true);
                } else if (baseResponse.m_istatus == -1) {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.gold_not_enough);
                } else {
                    ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(QuickVideoChatActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    private void getGiftList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21808ad).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<GiftBean>>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.10
            /* renamed from: a */
            public void onResponse(BaseListResponse<GiftBean> baseListResponse, int i) {
                List<GiftBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    QuickVideoChatActivity.this.mGiftBeans = list;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGiftInAnim(CustomMessageBean customMessageBean, boolean z, boolean z2) {
        String str;
        String trim = this.mGiftDesTv.getText().toString().trim();
        if ((!TextUtils.isEmpty(trim) && !trim.contains(customMessageBean.gift_name)) || z2) {
            this.mSingleTimeSendGiftCount = 0;
        }
        this.mSingleTimeSendGiftCount++;
        if (this.mSingleTimeSendGiftCount == 1) {
            if (z) {
                str = getResources().getString(R.string.send_to) + customMessageBean.gift_name;
            } else {
                str = getResources().getString(R.string.send_you) + customMessageBean.gift_name;
            }
            this.mGiftDesTv.setText(str);
            if (z2) {
                this.mGiftIv.setImageResource(R.drawable.ic_gold);
                this.mGiftNumberTv.setText(getResources().getString(R.string.multi) + customMessageBean.gold_number);
            } else {
                ImageLoadHelper.m4396a(this, customMessageBean.gift_still_url, this.mGiftIv);
                this.mGiftNumberTv.setText(getResources().getString(R.string.multi) + this.mSingleTimeSendGiftCount);
            }
            this.mGiftLl.setVisibility(0);
            this.mGiftLl.clearAnimation();
            TranslateAnimation translateAnimation = (TranslateAnimation) AnimationUtils.loadAnimation(getApplicationContext(), R.anim.lp_gift_in);
            this.mGiftLl.setAnimation(translateAnimation);
            translateAnimation.start();
            this.mHandler.removeCallbacks(this.mGiftRunnable);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.11
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    QuickVideoChatActivity.this.mHandler.postDelayed(QuickVideoChatActivity.this.mGiftRunnable, 3000L);
                }
            });
        } else if (!z2) {
            this.mGiftNumberTv.setText(getResources().getString(R.string.multi) + this.mSingleTimeSendGiftCount);
            this.mHandler.removeCallbacks(this.mGiftRunnable);
            this.mHandler.postDelayed(this.mGiftRunnable, 3000L);
            startComboAnim(this.mGiftNumberTv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGiftOutAnim() {
        this.mGiftLl.clearAnimation();
        Animation loadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.lp_gift_out);
        this.mGiftLl.setAnimation(loadAnimation);
        loadAnimation.start();
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.13
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (QuickVideoChatActivity.this.mSingleTimeSendGiftCount != 1) {
                    QuickVideoChatActivity.this.mGiftLl.setVisibility(8);
                }
            }
        });
    }

    private void startComboAnim(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, "scaleX", 1.8f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, "scaleY", 1.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onHangUp(int i, int i2) {
        if (this.mRoomId == i) {
            try {
                if (!isFinishing()) {
                    C6047k.m3851a("连接已挂断 30005");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void playMusic() {
        try {
            if (this.mPlayer == null) {
                this.mPlayer = MediaPlayer.create(getApplicationContext(), (int) R.raw.pick_up);
                this.mPlayer.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getQuickTime() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21850bS).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<QuickTimeBean>>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.15
            /* renamed from: a */
            public void onResponse(BaseResponse<QuickTimeBean> baseResponse, int i) {
                QuickTimeBean quickTimeBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (quickTimeBean = baseResponse.m_object) != null) {
                    QuickVideoChatActivity.this.mTimeLl.setVisibility(0);
                    String str = QuickVideoChatActivity.this.getString(R.string.today_time) + quickTimeBean.dayTime;
                    QuickVideoChatActivity.this.mTodayTimeTv.setText(str);
                    QuickVideoChatActivity.this.mMonthTimeTv.setText(QuickVideoChatActivity.this.getString(R.string.month_time) + quickTimeBean.monthTime);
                }
            }
        });
    }

    private void getUserInfo(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(j));
        OkHttpUtils.m387e().m380a(ChatApi.f21946k).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PersonBean>>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.16
            /* renamed from: a */
            public void onResponse(BaseResponse<PersonBean> baseResponse, int i) {
                PersonBean personBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (personBean = baseResponse.m_object) != null) {
                    QuickVideoChatActivity.this.mInfoLl.setVisibility(0);
                    String str = personBean.t_handImg;
                    if (!TextUtils.isEmpty(str)) {
                        int a = DevicesUtil.m3873a(QuickVideoChatActivity.this, 38.0f);
                        int a2 = DevicesUtil.m3873a(QuickVideoChatActivity.this, 38.0f);
                        QuickVideoChatActivity quickVideoChatActivity = QuickVideoChatActivity.this;
                        ImageLoadHelper.m4391b(quickVideoChatActivity, str, quickVideoChatActivity.mHeadIv, a, a2);
                        QuickVideoChatActivity quickVideoChatActivity2 = QuickVideoChatActivity.this;
                        ImageLoadHelper.m4390c(quickVideoChatActivity2, str, quickVideoChatActivity2.mGiftHeadIv);
                    } else {
                        QuickVideoChatActivity.this.mHeadIv.setImageResource(R.drawable.default_head_img);
                        QuickVideoChatActivity.this.mGiftHeadIv.setImageResource(R.drawable.default_head_img);
                    }
                    QuickVideoChatActivity.this.mNickTv.setText(personBean.t_nickName);
                    int i2 = personBean.goldLevel;
                    if (i2 == 1) {
                        QuickVideoChatActivity.this.mGoldIv.setBackgroundResource(R.drawable.gold_one);
                    } else if (i2 == 2) {
                        QuickVideoChatActivity.this.mGoldIv.setBackgroundResource(R.drawable.gold_two);
                    } else if (i2 == 3) {
                        QuickVideoChatActivity.this.mGoldIv.setBackgroundResource(R.drawable.gold_three);
                    } else if (i2 == 4) {
                        QuickVideoChatActivity.this.mGoldIv.setBackgroundResource(R.drawable.gold_four);
                    } else if (i2 == 5) {
                        QuickVideoChatActivity.this.mGoldIv.setBackgroundResource(R.drawable.gold_five);
                    }
                    QuickVideoChatActivity.this.mGoldIv.setVisibility(0);
                    QuickVideoChatActivity.this.mCityTv.setText(personBean.t_city);
                    if (!TextUtils.isEmpty(personBean.balance)) {
                        QuickVideoChatActivity.this.mLeftGoldTv.setText(QuickVideoChatActivity.this.getString(R.string.left_gold_one) + personBean.balance);
                        QuickVideoChatActivity.this.mLeftGoldTv.setVisibility(0);
                    }
                }
            }
        });
    }

    private void setAnchorInfo(QuickAnchorBean quickAnchorBean) {
        this.mInfoLl.setVisibility(0);
        this.mNickTv.setText(quickAnchorBean.t_nickName);
        String str = quickAnchorBean.t_handImg;
        if (!TextUtils.isEmpty(str)) {
            ImageLoadHelper.m4391b(this, str, this.mHeadIv, DevicesUtil.m3873a(this, 38.0f), DevicesUtil.m3873a(this, 38.0f));
            ImageLoadHelper.m4390c(this, str, this.mGiftHeadIv);
        } else {
            this.mHeadIv.setImageResource(R.drawable.default_head_img);
            this.mGiftHeadIv.setImageResource(R.drawable.default_head_img);
        }
        if (quickAnchorBean.isFollow == 0) {
            this.mFocusTv.setText(getString(R.string.focus));
            this.mFocusTv.setVisibility(0);
        }
        this.mVerifyIv.setVisibility(0);
        if (quickAnchorBean.t_age > 0) {
            this.mAgeTv.setText(String.valueOf(quickAnchorBean.t_age));
            this.mAgeTv.setVisibility(0);
        }
        String str2 = quickAnchorBean.t_vocation;
        if (!TextUtils.isEmpty(str2)) {
            this.mJobTv.setText(str2);
            this.mJobTv.setVisibility(0);
        }
        this.mCityTv.setText(quickAnchorBean.t_city);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onUserLinkAnchor() {
        try {
            C6047k.m3851a("用户走原来流程发起视频了,结束速配");
            if (!this.mStartQuickTv.getText().toString().trim().equals(getResources().getString(R.string.start_quick))) {
                endQuick(false);
            }
            this.mHaveEndQuick = true;
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            if (this.mTimeRunnable != null) {
                this.mTimeRunnable = null;
            }
            if (this.mGifSv != null) {
                this.mGifSv.m7007b();
                this.mGifSv = null;
            }
            if (this.mHandler != null) {
                this.mHandler.removeCallbacksAndMessages(null);
                this.mHandler = null;
            }
            if (this.mPlayer != null) {
                this.mPlayer.release();
                this.mPlayer = null;
            }
            if (!this.mHaveEndQuick && this.mFromType == 1) {
                C6047k.m3851a("杀死页面调用结束速配");
                endQuick(false);
            }
            TIMManager.getInstance().removeMessageListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void dealCrash() {
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.17
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                C6047k.m3851a("检测到奔溃");
                if (QuickVideoChatActivity.this.mHandler != null) {
                    C6047k.m3851a("奔溃情况下,调用挂断");
                    QuickVideoChatActivity.this.hangUp();
                    return;
                }
                try {
                    PendingIntent activity = PendingIntent.getActivity(QuickVideoChatActivity.this.mContext, 0, new Intent(QuickVideoChatActivity.this.mContext, MainActivity.class), 268435456);
                    AlarmManager alarmManager = (AlarmManager) QuickVideoChatActivity.this.mContext.getSystemService("alarm");
                    if (alarmManager != null) {
                        alarmManager.set(1, System.currentTimeMillis() + 100, activity);
                    }
                    Process.killProcess(Process.myPid());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void closeSoft() {
        InputMethodManager inputMethodManager;
        try {
            if (this.mInputEt != null && this.mInputEt.hasFocus() && (inputMethodManager = (InputMethodManager) getApplicationContext().getSystemService("input_method")) != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(this.mInputEt.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showSpan() {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.18
            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager;
                if (QuickVideoChatActivity.this.mInputEt.requestFocus() && (inputMethodManager = (InputMethodManager) QuickVideoChatActivity.this.getApplicationContext().getSystemService("input_method")) != null) {
                    inputMethodManager.showSoftInput(QuickVideoChatActivity.this.mInputEt, 1);
                }
            }
        }, 200L);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onQuickStartSocketHintAnchor(String str) {
        if (this.mFromType == 1) {
            this.mHintTv.setText(str);
            this.mHintTv.setVisibility(0);
            this.mHandler.postDelayed(new Runnable() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.19
                @Override // java.lang.Runnable
                public void run() {
                    QuickVideoChatActivity.this.mHintTv.setVisibility(8);
                }
            }, 10000L);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onVideoStartSocketHint(String str) {
        if (this.mTextRecyclerAdapter != null && !TextUtils.isEmpty(str) && this.mFromType == 1) {
            this.mTextRecyclerAdapter.m4929a(str);
            RecyclerView recyclerView = this.mTextListRv;
            if (recyclerView != null) {
                if (recyclerView.getVisibility() != 0) {
                    this.mTextListRv.setVisibility(0);
                }
                this.mTextListRv.scrollToPosition(this.mTextRecyclerAdapter.m4931a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity
    public void beenShutDown() {
        super.beenShutDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGif(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                new SVGAParser(this).m6861a(new URL(str), new SVGAParser.AbstractC3699b() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.20
                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4581a() {
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4580a(SVGAVideoEntity nVar) {
                        QuickVideoChatActivity.this.mGifSv.setImageDrawable(new C3696f(nVar));
                        QuickVideoChatActivity.this.mGifSv.m7011a();
                    }
                });
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        C6047k.m3851a("速配聊天页面新消息来了");
        String valueOf = String.valueOf(this.mActorId);
        for (TIMMessage tIMMessage : list) {
            TIMConversation conversation = tIMMessage.getConversation();
            if (conversation != null && conversation.getType() == TIMConversationType.C2C && !TextUtils.isEmpty(conversation.getPeer()) && TextUtils.equals(conversation.getPeer(), valueOf)) {
                addNewMessage(tIMMessage, true);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTextMessage() {
        String trim = this.mInputEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_text_message);
            return;
        }
        String b = IMFilterHelper.m4432a().m4428b(getApplicationContext(), trim);
        TIMTextElem tIMTextElem = new TIMTextElem();
        tIMTextElem.setText(b);
        sendMessage(tIMTextElem);
        this.mInputEt.setText((CharSequence) null);
        closeSoft();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(TIMElem tIMElem) {
        TIMMessage tIMMessage = new TIMMessage();
        if (tIMMessage.addElement(tIMElem) != 0) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.element_send_fail);
            return;
        }
        int i = this.mActorId;
        if (i <= 0) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.actor_id_null);
            return;
        }
        TIMConversation conversation = TIMManager.getInstance().getConversation(TIMConversationType.C2C, String.valueOf(i));
        if (conversation == null) {
            IMHelper.m4411c();
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.tim_send_fail);
        } else if (tIMElem != null) {
            conversation.sendMessage(tIMMessage, new TIMValueCallBack<TIMMessage>() { // from class: com.wasai.apk.activity.QuickVideoChatActivity.21
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i2, String str) {
                    String str2 = "TIM send message failed. code: " + i2 + " errmsg: " + str;
                    C6047k.m3851a(str2);
                    ToastUtil.m3821a(QuickVideoChatActivity.this.getApplicationContext(), str2);
                    IMHelper.m4425a(i2);
                }

                /* renamed from: a */
                public void onSuccess(TIMMessage tIMMessage2) {
                    C6047k.m3851a("TIM SendMsg bitmap");
                    QuickVideoChatActivity.this.addNewMessage(tIMMessage2, false);
                }
            });
        } else {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.element_send_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNewMessage(TIMMessage tIMMessage, boolean z) {
        for (int i = 0; i < tIMMessage.getElementCount(); i++) {
            ChatMessageBean chatMessageBean = new ChatMessageBean();
            chatMessageBean.isSelf = tIMMessage.isSelf();
            chatMessageBean.time = tIMMessage.timestamp();
            TIMElem element = tIMMessage.getElement(i);
            if (element.getType() == TIMElemType.Text) {
                TIMTextElem tIMTextElem = (TIMTextElem) element;
                C6047k.m3851a("新文字消息: " + tIMTextElem.getText());
                chatMessageBean.type = 0;
                chatMessageBean.textContent = tIMTextElem.getText();
                this.mTextRecyclerAdapter.m4930a(chatMessageBean);
                if (this.mTextListRv.getVisibility() != 0) {
                    this.mTextListRv.setVisibility(0);
                }
                this.mTextListRv.scrollToPosition(this.mTextRecyclerAdapter.getItemCount() - 1);
            } else if (element.getType() == TIMElemType.Custom) {
                String str = new String(((TIMCustomElem) element).getData());
                C6047k.m3851a("新自定义消息: " + str);
                if (z) {
                    parseCustomMessage(str);
                }
            }
        }
    }

    private void parseCustomMessage(String str) {
        try {
            CustomMessageBean customMessageBean = (CustomMessageBean) JSON.m17440a(str, CustomMessageBean.class);
            if (customMessageBean != null) {
                if (customMessageBean.type.equals("1")) {
                    C6047k.m3851a("接收到的礼物: " + customMessageBean.gift_name);
                    startGif(customMessageBean.gift_gif_url);
                    startGiftInAnim(customMessageBean, false, false);
                } else if (customMessageBean.type.equals("0")) {
                    customMessageBean.gift_name = getResources().getString(R.string.gold);
                    C6047k.m3851a("接收到的礼物: " + customMessageBean.gift_name);
                    startGiftInAnim(customMessageBean, false, true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
