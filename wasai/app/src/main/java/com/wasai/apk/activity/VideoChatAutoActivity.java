package com.wasai.apk.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cjt2325.cameralibrary.p263c.ScreenUtils;
import com.tencent.imsdk.TIMMessageListener;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.PersonBean;
import com.wasai.apk.dialog.VipDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.AutoCallManager;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.SoundRing;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.Random;
import p054c.Call;

/* loaded from: classes2.dex */
public class VideoChatAutoActivity extends VideoChatOneActivity implements TIMMessageListener {
    View animView;
    View autoFl;
    TextView cameraTv;
    ImageView head2Iv;
    ImageView otherIv;
    private boolean resCalling = false;

    @Override // com.wasai.apk.activity.VideoChatOneActivity
    protected int getBreakParam() {
        return 7;
    }

    public static void start(boolean z) {
        Intent intent = new Intent(AppManager.m4489h(), VideoChatAutoActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("from_type", z ? 2 : 0);
        intent.putExtra("auto_call", true);
        AppManager.m4489h().startActivity(intent);
    }

    @Override // com.wasai.apk.activity.VideoChatOneActivity, com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        super.onContentAdded();
        View inflate = inflate(R.layout.activity_video_chat_auto, this.mBaseContent);
        this.autoFl = inflate.findViewById(R.id.auto_fl);
        this.animView = inflate.findViewById(R.id.anim_view);
        this.head2Iv = (ImageView) inflate.findViewById(R.id.head2_iv);
        this.otherIv = (ImageView) inflate.findViewById(R.id.user_iv);
        this.cameraTv = (TextView) inflate.findViewById(R.id.camera2_tv);
        initUI();
        playMusic();
        this.otherIv.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                VideoChatAutoActivity.this.otherIv.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (VideoChatAutoActivity.this.mRoomId == 0) {
                    VideoChatAutoActivity.this.resCall();
                }
            }
        });
    }

    @Override // com.wasai.apk.activity.VideoChatOneActivity
    protected SoundRing getSoundRing() {
        return new SoundRing(R.raw.auto_call);
    }

    private void initUI() {
        this.autoFl.setSelected(AppManager.m4489h().m4491f().t_role == 1);
        this.animView.post(new Runnable() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                LinearInterpolator linearInterpolator = new LinearInterpolator();
                Animation loadAnimation = AnimationUtils.loadAnimation(VideoChatAutoActivity.this, R.anim.rotate);
                loadAnimation.setInterpolator(linearInterpolator);
                VideoChatAutoActivity.this.animView.startAnimation(loadAnimation);
            }
        });
        ViewGroup viewGroup = (ViewGroup) this.animView.getParent();
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.height = (ScreenUtils.m10270a(this) / 2) * 3;
        viewGroup.setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(AppManager.m4489h().m4491f().headUrl)) {
            ImageLoadHelper.m4391b(this, AppManager.m4489h().m4491f().headUrl, this.head2Iv, 100, 100);
        }
        if (AppManager.m4489h().m4491f().t_role == 1) {
            this.cameraTv.setVisibility(8);
        }
        this.cameraTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoChatAutoActivity.this.switchCamera(!view.isSelected());
            }
        });
        findViewById(R.id.close_iv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoChatAutoActivity.this.finish();
            }
        });
    }

    @Override // com.wasai.apk.activity.VideoChatOneActivity
    protected void userJoined() {
        stopPlay();
        this.animView.clearAnimation();
        this.autoFl.setVisibility(8);
    }

    @Override // com.wasai.apk.activity.VideoChatOneActivity
    protected void hangUp(int i, int i2) {
        if (i != 102 && i != 30019 && i != 30020) {
            super.hangUp(i, i2);
        } else if (i == 102) {
            requestBreak(this.mOtherId, this.mRoomId, new Runnable() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    VideoChatAutoActivity.this.resCall();
                }
            });
        } else {
            resCall();
        }
    }

    protected void requestBreak(final int i, final int i2, final Runnable runnable) {
        if (i2 == 0 || i == 0) {
            runnable.run();
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("roomId", Integer.valueOf(i2));
        hashMap.put("breakType", Integer.valueOf(getBreakParam()));
        OkHttpUtils.m387e().m380a(ChatApi.f21768Q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.6
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i3) {
                if (!VideoChatAutoActivity.this.isFinishing()) {
                    runnable.run();
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        C6047k.m3851a("hangUp Auto Ok: roomId=" + i2 + " otherId=" + i);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i3) {
                if (!VideoChatAutoActivity.this.isFinishing()) {
                    runnable.run();
                }
            }
        });
    }

    @Override // com.wasai.apk.activity.VideoChatOneActivity
    protected void updateUser(PersonBean personBean) {
        super.updateUser(personBean);
        loadImage(personBean.t_handImg);
    }

    private void loadImage(String str) {
        if (TextUtils.isEmpty(str)) {
            this.otherIv.setImageResource(R.drawable.default_head_img);
        } else {
            ImageLoadHelper.m4391b(this.mContext, str, this.otherIv, 80, 80);
        }
        ViewGroup viewGroup = (ViewGroup) this.otherIv.getParent();
        int a = C6042e.m3875a(this, 10.0f);
        int a2 = (int) (C6042e.m3875a(this, 60.0f) * ((getRandom() * 0.3f) + 0.7d));
        int width = (int) (((viewGroup.getWidth() - a2) - a) * getRandom());
        int height = (int) ((((viewGroup.getHeight() - a) - a) - a2) * getRandom());
        int i = a / 2;
        int top = ((height + a2) + i) - this.head2Iv.getTop();
        int left = ((width + a2) + i) - this.head2Iv.getLeft();
        boolean z = true;
        if (top > 0 && top < this.head2Iv.getHeight() + a2) {
            if ((this.head2Iv.getTop() + (this.head2Iv.getHeight() / 2)) - ((a2 / 2) + height) >= 0) {
                z = false;
            }
            height = z ? height - top : height + ((this.head2Iv.getTop() + this.head2Iv.getHeight()) - height);
        } else if (left > 0 && left < this.head2Iv.getWidth() + a2) {
            if ((this.head2Iv.getLeft() + (this.head2Iv.getWidth() / 2)) - ((a2 / 2) + width) >= 0) {
                z = false;
            }
            width = z ? width - left : width + ((this.head2Iv.getLeft() + this.head2Iv.getWidth()) - width);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.otherIv.getLayoutParams();
        layoutParams.width = a2;
        layoutParams.height = a2;
        layoutParams.leftMargin = width;
        layoutParams.topMargin = height;
        this.otherIv.setVisibility(0);
        this.otherIv.clearAnimation();
        this.otherIv.setLayoutParams(layoutParams);
        this.otherIv.startAnimation(AnimationUtils.loadAnimation(this, R.anim.alpha_auto_call));
    }

    private float getRandom() {
        return ((new Random().nextInt(100) % 101) + 0) / 100;
    }

    @Override // com.wasai.apk.activity.VideoChatOneActivity
    protected void switchCamera(boolean z) {
        super.switchCamera(z);
        this.cameraTv.setSelected(z);
        this.cameraTv.setText(z ? "打开摄像头" : "关闭摄像头");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resCall() {
        if (!this.resCalling && !isFinishing()) {
            this.otherIv.setVisibility(8);
            this.resCalling = true;
            cancelAutoTimer();
            AutoCallManager.m4450e().m4458a(new OnCommonListener<Integer>() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.7
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(Integer num) {
                    VideoChatAutoActivity.this.resCalling = false;
                    if (!VideoChatAutoActivity.this.isFinishing() && num.intValue() != 1) {
                        if (num.intValue() == -4) {
                            ChargeHelper.m4438a(VideoChatAutoActivity.this);
                            VideoChatAutoActivity.this.finish();
                        } else if (num.intValue() == -7) {
                            VipDialog oVar = new VipDialog(VideoChatAutoActivity.this);
                            oVar.show();
                            oVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.VideoChatAutoActivity.7.1
                                @Override // android.content.DialogInterface.OnDismissListener
                                public void onDismiss(DialogInterface dialogInterface) {
                                    VideoChatAutoActivity.this.finish();
                                }
                            });
                        } else if (num.intValue() == -5) {
                            VideoChatAutoActivity.this.resCall();
                        } else {
                            VideoChatAutoActivity.this.finish();
                        }
                    }
                }
            });
        }
    }

    @Override // com.wasai.apk.activity.VideoChatOneActivity, com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (!this.mHaveUserJoin) {
            AutoCallManager.m4450e().m4448f();
        }
    }
}
