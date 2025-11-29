package com.wasai.apk.activity;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.pili.pldroid.player.PLMediaPlayer;
import com.pili.pldroid.player.PLOnInfoListener;
import com.pili.pldroid.player.PLOnPreparedListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.QuickAnchorBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class UserViewQuickActivity extends BaseActivity {
    @BindView
    TextView mAgeTv;
    private QuickAnchorBean mAnchorBean;
    @BindView
    FrameLayout mAnimFl;
    @BindView
    ImageView mChatIv;
    @BindView
    TextView mCityTv;
    @BindView
    ImageView mCoverIv;
    @BindView
    LinearLayout mDownInfoLl;
    @BindView
    TextView mFocusTv;
    @BindView
    ImageView mHeadIv;
    @BindView
    TextView mIdTv;
    @BindView
    RelativeLayout mInfoRl;
    @BindView
    View mLineV;
    private PLMediaPlayer mMediaPlayer;
    @BindView
    TextView mNickTv;
    @BindView
    TextView mNoAnchorTv;
    @BindView
    TextView mNoticeTv;
    @BindView
    TextView mSignTv;
    @BindView
    ImageView mSwitchIv;
    @BindView
    TextView mTimeTv;
    @BindView
    SurfaceView mVideoSv;
    private HandlerC5391a mTimeHandler = new HandlerC5391a(this);
    private final int NEXT_COUNT = 17;
    private final int REFRESH_ANCHOR = 18;
    private boolean mRmtpCanPlay = true;
    private final int RMTP_REFRESH_ANCHOR = 19;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_user_view_quick_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mTimeHandler.sendEmptyMessage(18);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getQuickAnchor() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21847bP).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<QuickAnchorBean>>() { // from class: com.wasai.apk.activity.UserViewQuickActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<QuickAnchorBean> baseResponse, int i) {
                if (!UserViewQuickActivity.this.isFinishing()) {
                    UserViewQuickActivity.this.mSwitchIv.setEnabled(true);
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        UserViewQuickActivity.this.mAnchorBean = null;
                        UserViewQuickActivity.this.mInfoRl.setVisibility(8);
                        UserViewQuickActivity.this.mAnimFl.setVisibility(8);
                        UserViewQuickActivity.this.mCityTv.setVisibility(8);
                        UserViewQuickActivity.this.mAgeTv.setVisibility(8);
                        UserViewQuickActivity.this.mSignTv.setVisibility(8);
                        UserViewQuickActivity.this.mNoAnchorTv.setVisibility(0);
                        UserViewQuickActivity.this.mCoverIv.setVisibility(0);
                        if (UserViewQuickActivity.this.mLineV != null) {
                            UserViewQuickActivity.this.mLineV.clearAnimation();
                            UserViewQuickActivity.this.mLineV.setVisibility(4);
                            return;
                        }
                        return;
                    }
                    QuickAnchorBean quickAnchorBean = baseResponse.m_object;
                    if (quickAnchorBean != null) {
                        UserViewQuickActivity.this.mRmtpCanPlay = false;
                        String str = quickAnchorBean.rtmp;
                        C6047k.m3851a("========流: " + str);
                        UserViewQuickActivity.this.mTimeHandler.removeCallbacksAndMessages(null);
                        UserViewQuickActivity.this.mTimeHandler.sendEmptyMessageDelayed(19, 3000L);
                        UserViewQuickActivity.this.startPlay(str, quickAnchorBean);
                        UserViewQuickActivity.this.mNoticeTv.setVisibility(8);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                UserViewQuickActivity.this.mSwitchIv.setEnabled(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPlay(String str, final QuickAnchorBean quickAnchorBean) {
        this.mMediaPlayer = new PLMediaPlayer(this);
        this.mMediaPlayer.setDisplay(this.mVideoSv.getHolder());
        try {
            this.mMediaPlayer.setDataSource(str);
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.mMediaPlayer.setOnPreparedListener(new PLOnPreparedListener() { // from class: com.wasai.apk.activity.UserViewQuickActivity.2
            @Override // com.pili.pldroid.player.PLOnPreparedListener
            public void onPrepared(int i) {
                UserViewQuickActivity.this.mMediaPlayer.start();
            }
        });
        this.mMediaPlayer.setOnInfoListener(new PLOnInfoListener() { // from class: com.wasai.apk.activity.UserViewQuickActivity.3
            @Override // com.pili.pldroid.player.PLOnInfoListener
            public void onInfo(int i, int i2) {
                if (i == 3) {
                    C6047k.m3851a("video 开始播放: ");
                    UserViewQuickActivity.this.mRmtpCanPlay = true;
                    UserViewQuickActivity.this.setAnchorInfo(quickAnchorBean);
                }
            }
        });
        this.mMediaPlayer.prepareAsync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnchorInfo(QuickAnchorBean quickAnchorBean) {
        this.mAnchorBean = quickAnchorBean;
        this.mInfoRl.setVisibility(0);
        this.mDownInfoLl.setVisibility(0);
        this.mCoverIv.setVisibility(8);
        this.mNoAnchorTv.setVisibility(8);
        String str = quickAnchorBean.t_handImg;
        if (!TextUtils.isEmpty(str)) {
            ImageLoadHelper.m4391b(this.mContext, str, this.mHeadIv, DevicesUtil.m3873a(this.mContext, 38.0f), DevicesUtil.m3873a(this.mContext, 38.0f));
        } else {
            this.mHeadIv.setImageResource(R.drawable.default_head_img);
        }
        String str2 = quickAnchorBean.t_nickName;
        if (!TextUtils.isEmpty(str2)) {
            this.mNickTv.setText(str2);
            this.mNickTv.setVisibility(0);
        } else {
            this.mNickTv.setVisibility(4);
        }
        int i = quickAnchorBean.t_idcard;
        if (i > 0) {
            this.mIdTv.setText(getResources().getString(R.string.chat_number_one) + i);
            this.mIdTv.setVisibility(0);
        } else {
            this.mIdTv.setVisibility(4);
        }
        if (quickAnchorBean.isFollow == 0) {
            this.mFocusTv.setVisibility(0);
        }
        String str3 = quickAnchorBean.t_city;
        if (!TextUtils.isEmpty(str3)) {
            this.mCityTv.setText(str3);
            this.mCityTv.setVisibility(0);
        } else {
            this.mCityTv.setVisibility(4);
        }
        int i2 = quickAnchorBean.t_age;
        if (i2 > 0) {
            this.mAgeTv.setText(i2 + getString(R.string.age));
            this.mAgeTv.setVisibility(0);
        } else {
            this.mAgeTv.setVisibility(4);
        }
        String str4 = quickAnchorBean.t_autograph;
        if (!TextUtils.isEmpty(str4)) {
            this.mSignTv.setText(str4);
            this.mSignTv.setVisibility(0);
        } else {
            this.mSignTv.setText(getString(R.string.lazy));
        }
        View view = this.mLineV;
        if (view != null) {
            view.clearAnimation();
            this.mLineV.setVisibility(4);
        }
        if (this.mAnimFl.getVisibility() != 0) {
            this.mAnimFl.setVisibility(0);
        }
        if (this.mTimeHandler != null) {
            this.mTimeTv.setText(getString(R.string.five_one));
            this.mTimeHandler.removeCallbacksAndMessages(null);
            this.mTimeHandler.sendEmptyMessageDelayed(17, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        PLMediaPlayer pLMediaPlayer = this.mMediaPlayer;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.release();
            this.mMediaPlayer = null;
        }
        HandlerC5391a aVar = this.mTimeHandler;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HandlerC5391a aVar = this.mTimeHandler;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
            this.mTimeHandler = null;
        }
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.chat_iv) {
            if (id == R.id.close_iv) {
                finish();
            } else if (id == R.id.focus_tv) {
                QuickAnchorBean quickAnchorBean = this.mAnchorBean;
                if (quickAnchorBean != null) {
                    saveFollow(quickAnchorBean.t_id);
                }
            } else if (id == R.id.switch_iv) {
                this.mSwitchIv.setEnabled(false);
                this.mAnchorBean = null;
                this.mCoverIv.setVisibility(0);
                this.mDownInfoLl.setVisibility(4);
                this.mSignTv.setVisibility(4);
                this.mInfoRl.setVisibility(4);
                this.mLineV.startAnimation(AnimationUtils.loadAnimation(this, R.anim.quick_scale));
                this.mLineV.setVisibility(0);
                this.mTimeHandler.removeCallbacksAndMessages(null);
                this.mTimeHandler.sendEmptyMessageDelayed(18, 1000L);
            }
        } else if (this.mAnchorBean != null) {
            this.mTimeHandler.removeCallbacksAndMessages(null);
            this.mChatIv.setEnabled(false);
            startCountTime();
        }
    }

    private void saveFollow(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverFollowUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21952q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.UserViewQuickActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(UserViewQuickActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(UserViewQuickActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(UserViewQuickActivity.this.getApplicationContext(), str);
                    UserViewQuickActivity.this.mFocusTv.setVisibility(8);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(UserViewQuickActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    private void startCountTime() {
        HashMap hashMap = new HashMap();
        hashMap.put("anthorId", String.valueOf(this.mAnchorBean.t_id));
        hashMap.put("userId", getUserId());
        hashMap.put("chatType", 1);
        hashMap.put("roomId", String.valueOf(this.mAnchorBean.roomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21776Y).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.UserViewQuickActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3821a(UserViewQuickActivity.this.getApplicationContext(), UserViewQuickActivity.this.getString(R.string.system_error));
                } else if (baseResponse.m_istatus == 1) {
                    C6047k.m3851a("开始计时成功");
                    Intent intent = new Intent(UserViewQuickActivity.this.getApplicationContext(), QuickVideoChatActivity.class);
                    intent.putExtra("room_id", UserViewQuickActivity.this.mAnchorBean.roomId);
                    intent.putExtra("quick_anchor_bean", UserViewQuickActivity.this.mAnchorBean);
                    intent.putExtra("from_type", 0);
                    UserViewQuickActivity.this.startActivity(intent);
                } else if (baseResponse.m_istatus == -4) {
                    UserViewQuickActivity.this.mNoticeTv.setVisibility(0);
                } else if (baseResponse.m_istatus == -5) {
                    UserViewQuickActivity.this.mNoticeTv.setVisibility(0);
                } else if (baseResponse.m_istatus == -1) {
                    ChargeHelper.m4438a(UserViewQuickActivity.this);
                } else {
                    String str = baseResponse.m_strMessage;
                    if (!TextUtils.isEmpty(str)) {
                        ToastUtil.m3821a(UserViewQuickActivity.this.getApplicationContext(), str);
                    } else {
                        ToastUtil.m3821a(UserViewQuickActivity.this.getApplicationContext(), UserViewQuickActivity.this.getString(R.string.system_error));
                    }
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i) {
                super.onAfter(i);
                UserViewQuickActivity.this.mChatIv.setEnabled(true);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                UserViewQuickActivity.this.mChatIv.setEnabled(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wasai.apk.activity.UserViewQuickActivity$a */
    /* loaded from: classes2.dex */
    public static class HandlerC5391a extends Handler {

        /* renamed from: a */
        private WeakReference<UserViewQuickActivity> f21378a;

        HandlerC5391a(UserViewQuickActivity userViewQuickActivity) {
            this.f21378a = new WeakReference<>(userViewQuickActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            UserViewQuickActivity userViewQuickActivity = this.f21378a.get();
            if (userViewQuickActivity != null && !userViewQuickActivity.isFinishing()) {
                if (message.what == 17) {
                    int parseInt = Integer.parseInt(userViewQuickActivity.mTimeTv.getText().toString().trim());
                    if (parseInt > 1) {
                        userViewQuickActivity.mTimeTv.setText(String.valueOf(parseInt - 1));
                        userViewQuickActivity.mTimeHandler.removeCallbacksAndMessages(null);
                        userViewQuickActivity.mTimeHandler.sendEmptyMessageDelayed(17, 1000L);
                        return;
                    }
                    userViewQuickActivity.mAnchorBean = null;
                    userViewQuickActivity.mCoverIv.setVisibility(0);
                    userViewQuickActivity.mDownInfoLl.setVisibility(4);
                    userViewQuickActivity.mSignTv.setVisibility(4);
                    userViewQuickActivity.mInfoRl.setVisibility(4);
                    if (userViewQuickActivity.mMediaPlayer != null) {
                        userViewQuickActivity.mMediaPlayer.release();
                        userViewQuickActivity.mMediaPlayer = null;
                    }
                    userViewQuickActivity.mLineV.startAnimation(AnimationUtils.loadAnimation(userViewQuickActivity, R.anim.quick_scale));
                    userViewQuickActivity.mLineV.setVisibility(0);
                    userViewQuickActivity.mTimeHandler.removeCallbacksAndMessages(null);
                    userViewQuickActivity.mTimeHandler.sendEmptyMessageDelayed(18, 1000L);
                } else if (message.what == 18) {
                    userViewQuickActivity.mAnchorBean = null;
                    userViewQuickActivity.mCoverIv.setVisibility(0);
                    userViewQuickActivity.mDownInfoLl.setVisibility(4);
                    userViewQuickActivity.mSignTv.setVisibility(4);
                    userViewQuickActivity.mInfoRl.setVisibility(4);
                    if (userViewQuickActivity.mMediaPlayer != null) {
                        userViewQuickActivity.mMediaPlayer.release();
                        userViewQuickActivity.mMediaPlayer = null;
                    }
                    userViewQuickActivity.mLineV.startAnimation(AnimationUtils.loadAnimation(userViewQuickActivity, R.anim.quick_scale));
                    userViewQuickActivity.mLineV.setVisibility(0);
                    userViewQuickActivity.getQuickAnchor();
                } else if (message.what == 19 && !userViewQuickActivity.mRmtpCanPlay) {
                    userViewQuickActivity.mAnchorBean = null;
                    userViewQuickActivity.mCoverIv.setVisibility(0);
                    userViewQuickActivity.mDownInfoLl.setVisibility(4);
                    userViewQuickActivity.mSignTv.setVisibility(4);
                    userViewQuickActivity.mInfoRl.setVisibility(4);
                    if (userViewQuickActivity.mMediaPlayer != null) {
                        userViewQuickActivity.mMediaPlayer.release();
                        userViewQuickActivity.mMediaPlayer = null;
                    }
                    userViewQuickActivity.mLineV.startAnimation(AnimationUtils.loadAnimation(userViewQuickActivity, R.anim.quick_scale));
                    userViewQuickActivity.mLineV.setVisibility(0);
                    userViewQuickActivity.getQuickAnchor();
                }
            }
        }
    }
}
