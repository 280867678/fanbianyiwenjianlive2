package com.wasai.apk.activity;

import android.content.Intent;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.pili.pldroid.player.widget.PLVideoView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.bean.PersonBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.AutoCallManager;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.SoundRing;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class WaitActorActivity extends BaseActivity {
    private static boolean isWait = false;
    private boolean isLinkUser;
    private CountDownTimer mAutoHangUpTimer;
    @BindView
    ImageView mCameraIv;
    @BindView
    LinearLayout mCameraLl;
    @BindView
    TextView mCameraTv;
    @BindView
    ImageView mContentIv;
    @BindView
    ImageView mHeadIv;
    @BindView
    TextView mNameTv;
    private int mPassUserId;
    private int mRoomId;
    @BindView
    PLVideoView mVideoView;
    private SoundRing soundRing;
    private String mNickName = "";
    private String mHandImg = "";
    private boolean mNeedPause = true;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean needDestroyBroadcastOnStop() {
        return false;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_wait_actor_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        if (VideoChatOneActivity2.isChatting || AudioChatActivity.isChatting || isWait) {
            finish();
            return;
        }
        isWait = true;
        this.soundRing = new SoundRing();
        this.mPassUserId = getIntent().getIntExtra("pass_user_id", 0);
        this.mRoomId = getIntent().getIntExtra("room_id", 0);
        this.isLinkUser = getIntent().getBooleanExtra("is_link_user", true);
        needHeader(false);
        initAutoCountTimer();
        playMusic();
        getPassUserInfo();
        AutoCallManager.m4450e().m4446g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mNeedPause = true;
    }

    private void initAutoCountTimer() {
        if (AppManager.m4489h().m4491f().isWomenActor()) {
            this.mCameraLl.setVisibility(0);
            if (SharedPreferenceHelper.m4332e(getApplicationContext())) {
                this.mCameraIv.setSelected(false);
                this.mCameraTv.setText(getResources().getString(R.string.off_camera));
            } else {
                this.mCameraIv.setSelected(true);
                this.mCameraTv.setText(getResources().getString(R.string.open_camera));
            }
        }
        if (this.mAutoHangUpTimer == null) {
            this.mAutoHangUpTimer = new CountDownTimer(35000L, 1000L) { // from class: com.wasai.apk.activity.WaitActorActivity.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    WaitActorActivity.this.hangUp();
                }
            };
            this.mAutoHangUpTimer.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelAutoTimer() {
        CountDownTimer countDownTimer = this.mAutoHangUpTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mAutoHangUpTimer = null;
        }
    }

    private void getPassUserInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(this.mPassUserId));
        OkHttpUtils.m387e().m380a(ChatApi.f21946k).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PersonBean<LabelBean, CoverUrlBean>>>() { // from class: com.wasai.apk.activity.WaitActorActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<PersonBean<LabelBean, CoverUrlBean>> baseResponse, int i) {
                PersonBean<LabelBean, CoverUrlBean> personBean;
                if (!WaitActorActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (personBean = baseResponse.m_object) != null) {
                    try {
                        WaitActorActivity.this.mNickName = personBean.t_nickName;
                        if (!TextUtils.isEmpty(WaitActorActivity.this.mNickName)) {
                            WaitActorActivity.this.mNameTv.setText(WaitActorActivity.this.mNickName);
                        } else {
                            String str = personBean.t_phone;
                            if (!TextUtils.isEmpty(str) && str.length() == 11) {
                                String substring = str.substring(7);
                                WaitActorActivity.this.mNameTv.setText(WaitActorActivity.this.mContext.getResources().getString(R.string.chat_user) + substring);
                            }
                        }
                        WaitActorActivity.this.mHandImg = personBean.t_handImg;
                        if (!TextUtils.isEmpty(WaitActorActivity.this.mHandImg)) {
                            ImageLoadHelper.m4394a(WaitActorActivity.this, WaitActorActivity.this.mHandImg, WaitActorActivity.this.mHeadIv, 5, DevicesUtil.m3873a(WaitActorActivity.this, 50.0f), DevicesUtil.m3873a(WaitActorActivity.this, 50.0f));
                        } else {
                            WaitActorActivity.this.mHeadIv.setImageResource(R.drawable.default_head_img);
                        }
                        String str2 = personBean.t_addres_url;
                        if (!TextUtils.isEmpty(str2)) {
                            String str3 = personBean.t_video_img;
                            if (!TextUtils.isEmpty(str3)) {
                                int a = DevicesUtil.m3874a(WaitActorActivity.this.mContext);
                                int b = DevicesUtil.m3872b(WaitActorActivity.this.mContext);
                                if (a > 800) {
                                    a = (int) (a * 0.7d);
                                    b = (int) (b * 0.7d);
                                }
                                ImageLoadHelper.m4395a(WaitActorActivity.this.mContext, str3, WaitActorActivity.this.mContentIv, a, b);
                            }
                            WaitActorActivity.this.playVideoWithUrl(str2);
                            return;
                        }
                        List<CoverUrlBean> list = personBean.coverList;
                        if (list != null && list.size() > 0) {
                            String str4 = list.get(0).t_img_url;
                            if (!TextUtils.isEmpty(str4)) {
                                int a2 = DevicesUtil.m3874a(WaitActorActivity.this.mContext);
                                int b2 = DevicesUtil.m3872b(WaitActorActivity.this.mContext);
                                if (a2 > 800) {
                                    a2 = (int) (a2 * 0.7d);
                                    b2 = (int) (b2 * 0.7d);
                                }
                                ImageLoadHelper.m4395a(WaitActorActivity.this.mContext, str4, WaitActorActivity.this.mContentIv, a2, b2);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playVideoWithUrl(String str) {
        if (this.mVideoView != null) {
            this.mContentIv.setVisibility(8);
            this.mVideoView.setDisplayAspectRatio(2);
            this.mVideoView.setVideoPath(str);
            this.mVideoView.setVolume(0.0f, 0.0f);
            this.mVideoView.setLooping(true);
            this.mVideoView.start();
        }
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.accept_tv) {
            jumpToVideoChatOne(this.isLinkUser);
        } else if (id != R.id.camera_ll) {
            if (id == R.id.hang_up_tv) {
                hangUp();
            }
        } else if (this.mCameraIv.isSelected()) {
            this.mCameraIv.setSelected(false);
            this.mCameraTv.setText(getResources().getString(R.string.off_camera));
            SharedPreferenceHelper.m4348a(getApplicationContext(), true);
        } else {
            this.mCameraIv.setSelected(true);
            this.mCameraTv.setText(getResources().getString(R.string.open_camera));
            SharedPreferenceHelper.m4348a(getApplicationContext(), false);
        }
    }

    private void jumpToVideoChatOne(boolean z) {
        if (z) {
            startCountTime();
            return;
        }
        Intent intent = new Intent(getApplicationContext(), VideoChatOneActivity2.class);
        intent.putExtra("from_type", 1);
        intent.putExtra("room_id", this.mRoomId);
        intent.putExtra("actor_id", this.mPassUserId);
        intent.putExtra("nick_name", this.mNickName);
        intent.putExtra("user_head_url", this.mHandImg);
        startActivity(intent);
        cancelAutoTimer();
        finish();
    }

    private void startCountTime() {
        showLoadingDialog();
        HashMap hashMap = new HashMap();
        hashMap.put("anthorId", String.valueOf(this.mPassUserId));
        hashMap.put("userId", getUserId());
        hashMap.put("chatType", 1);
        hashMap.put("roomId", String.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21776Y).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.WaitActorActivity.3
            /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onResponse(com.wasai.apk.base.BaseResponse r4, int r5) {
                /*
                    r3 = this;
                    r5 = 1
                    r0 = 0
                    if (r4 == 0) goto L_0x000a
                    int r1 = r4.m_istatus
                    if (r1 != r5) goto L_0x000a
                    r1 = 1
                    goto L_0x000b
                L_0x000a:
                    r1 = 0
                L_0x000b:
                    if (r1 != 0) goto L_0x0058
                    if (r4 == 0) goto L_0x003e
                    int r1 = r4.m_istatus
                    r2 = -7
                    if (r1 != r2) goto L_0x001f
                    com.wasai.apk.dialog.o r4 = new com.wasai.apk.dialog.o
                    com.wasai.apk.activity.WaitActorActivity r0 = com.wasai.apk.activity.WaitActorActivity.this
                    r4.<init>(r0)
                    r4.show()
                    goto L_0x004b
                L_0x001f:
                    int r5 = r4.m_istatus
                    r1 = -1
                    if (r5 != r1) goto L_0x002a
                    com.wasai.apk.activity.WaitActorActivity r4 = com.wasai.apk.activity.WaitActorActivity.this
                    com.wasai.apk.p429d.ChargeHelper.m4438a(r4)
                    goto L_0x004a
                L_0x002a:
                    java.lang.String r5 = r4.m_strMessage
                    boolean r5 = android.text.TextUtils.isEmpty(r5)
                    if (r5 != 0) goto L_0x004a
                    com.wasai.apk.activity.WaitActorActivity r5 = com.wasai.apk.activity.WaitActorActivity.this
                    android.content.Context r5 = r5.getApplicationContext()
                    java.lang.String r4 = r4.m_strMessage
                    com.wasai.apk.p436j.ToastUtil.m3821a(r5, r4)
                    goto L_0x004a
                L_0x003e:
                    com.wasai.apk.activity.WaitActorActivity r4 = com.wasai.apk.activity.WaitActorActivity.this
                    android.content.Context r4 = r4.getApplicationContext()
                    r5 = 2131821464(0x7f110398, float:1.9275672E38)
                    com.wasai.apk.p436j.ToastUtil.m3822a(r4, r5)
                L_0x004a:
                    r5 = 0
                L_0x004b:
                    if (r5 != 0) goto L_0x00a5
                    com.wasai.apk.activity.WaitActorActivity r4 = com.wasai.apk.activity.WaitActorActivity.this
                    com.wasai.apk.activity.WaitActorActivity.access$1100(r4)
                    com.wasai.apk.activity.WaitActorActivity r4 = com.wasai.apk.activity.WaitActorActivity.this
                    com.wasai.apk.activity.WaitActorActivity.access$000(r4)
                    goto L_0x00a5
                L_0x0058:
                    java.lang.String r4 = "开始计费成功"
                    com.wasai.apk.p436j.C6047k.m3851a(r4)
                    android.content.Intent r4 = new android.content.Intent
                    com.wasai.apk.activity.WaitActorActivity r5 = com.wasai.apk.activity.WaitActorActivity.this
                    android.content.Context r5 = r5.getApplicationContext()
                    java.lang.Class<com.wasai.apk.activity.VideoChatOneActivity2> r1 = com.wasai.apk.activity.VideoChatOneActivity2.class
                    r4.<init>(r5, r1)
                    java.lang.String r5 = "from_type"
                    r1 = 3
                    r4.putExtra(r5, r1)
                    java.lang.String r5 = "actor_id"
                    com.wasai.apk.activity.WaitActorActivity r1 = com.wasai.apk.activity.WaitActorActivity.this
                    int r1 = com.wasai.apk.activity.WaitActorActivity.access$1200(r1)
                    r4.putExtra(r5, r1)
                    java.lang.String r5 = "room_id"
                    com.wasai.apk.activity.WaitActorActivity r1 = com.wasai.apk.activity.WaitActorActivity.this
                    int r1 = com.wasai.apk.activity.WaitActorActivity.access$1300(r1)
                    r4.putExtra(r5, r1)
                    java.lang.String r5 = "user_head_url"
                    com.wasai.apk.activity.WaitActorActivity r1 = com.wasai.apk.activity.WaitActorActivity.this
                    java.lang.String r1 = com.wasai.apk.activity.WaitActorActivity.access$300(r1)
                    r4.putExtra(r5, r1)
                    java.lang.String r5 = "start_timer"
                    r4.putExtra(r5, r0)
                    com.wasai.apk.activity.WaitActorActivity r5 = com.wasai.apk.activity.WaitActorActivity.this
                    r5.startActivity(r4)
                    com.wasai.apk.activity.WaitActorActivity r4 = com.wasai.apk.activity.WaitActorActivity.this
                    com.wasai.apk.activity.WaitActorActivity.access$1100(r4)
                    com.wasai.apk.activity.WaitActorActivity r4 = com.wasai.apk.activity.WaitActorActivity.this
                    r4.finish()
                L_0x00a5:
                    com.wasai.apk.activity.WaitActorActivity r4 = com.wasai.apk.activity.WaitActorActivity.this
                    r4.dismissLoadingDialog()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.activity.WaitActorActivity.C55293.onResponse(com.wasai.apk.base.BaseResponse, int):void");
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                WaitActorActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hangUp() {
        cancelAutoTimer();
        finish();
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("roomId", String.valueOf(this.mRoomId));
        OkHttpUtils.m387e().m380a(ChatApi.f21768Q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.WaitActorActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
            }
        });
    }

    private void playMusic() {
        this.soundRing.m3832a();
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onHangUp(int i, int i2) {
        if (i == this.mRoomId) {
            try {
                if (!isFinishing()) {
                    ToastUtil.m3822a(getApplicationContext(), (int) R.string.have_hang_up);
                    finish();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        PLVideoView pLVideoView = this.mVideoView;
        if (pLVideoView != null && this.mNeedPause) {
            pLVideoView.stopPlayback();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SoundRing qVar = this.soundRing;
        if (qVar != null) {
            qVar.m3831b();
        }
        PLVideoView pLVideoView = this.mVideoView;
        if (pLVideoView != null) {
            pLVideoView.stopPlayback();
            this.mVideoView = null;
        }
        destroyBroadcast();
        cancelAutoTimer();
        isWait = false;
    }
}
