package com.wasai.apk.activity;

import android.content.Context;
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
import com.cjt2325.cameralibrary.p263c.ScreenUtils;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.bean.AudioUserBean;
import com.wasai.apk.dialog.VipDialog;
import com.wasai.apk.p429d.AutoCallManager;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.SoundRing;
import com.wasai.apk.p436j.ToastUtil;
import java.util.Random;

/* loaded from: classes2.dex */
public class AutoAudioChatActivity extends AudioChatActivity {
    View animView;
    View autoFl;
    ImageView head2Iv;
    ImageView otherIv;
    private boolean resCalling = false;

    @Override // com.wasai.apk.activity.AudioChatActivity
    protected void otherBroken() {
    }

    public static void startCall(boolean z) {
        Intent intent = new Intent(AppManager.m4489h(), AutoAudioChatActivity.class);
        intent.putExtra("state", 0);
        intent.putExtra("isUser", z);
        intent.putExtra("isAutoCall", true);
        intent.addFlags(268435456);
        AppManager.m4489h().startActivity(intent);
    }

    public static void start(Context context, int i, int i2, boolean z) {
        Intent intent = new Intent(context, AutoAudioChatActivity.class);
        intent.putExtra("state", 0);
        intent.putExtra("roomId", i2);
        intent.putExtra("actorId", i);
        intent.putExtra("isUser", z);
        intent.putExtra("isAutoCall", true);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.activity.AudioChatActivity, com.wasai.apk.base.BaseActivity
    public void onContentAdded() {
        super.onContentAdded();
        View inflate = inflate(R.layout.activity_audio_chat_auto, this.mBaseContent);
        this.autoFl = inflate.findViewById(R.id.auto_fl);
        this.animView = inflate.findViewById(R.id.anim_view);
        this.head2Iv = (ImageView) inflate.findViewById(R.id.head2_iv);
        this.otherIv = (ImageView) inflate.findViewById(R.id.user_iv);
        findViewById(R.id.close_iv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.AutoAudioChatActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AutoAudioChatActivity.this.finish();
            }
        });
        this.otherIv.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.wasai.apk.activity.AutoAudioChatActivity.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                AutoAudioChatActivity.this.otherIv.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (AutoAudioChatActivity.this.mRoomId == 0) {
                    AutoAudioChatActivity.this.resCall();
                }
            }
        });
        ViewGroup viewGroup = (ViewGroup) this.animView.getParent();
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.height = (ScreenUtils.m10270a(this) / 2) * 3;
        viewGroup.setLayoutParams(layoutParams);
        this.animView.post(new Runnable() { // from class: com.wasai.apk.activity.AutoAudioChatActivity.3
            @Override // java.lang.Runnable
            public void run() {
                LinearInterpolator linearInterpolator = new LinearInterpolator();
                Animation loadAnimation = AnimationUtils.loadAnimation(AutoAudioChatActivity.this, R.anim.rotate);
                loadAnimation.setInterpolator(linearInterpolator);
                AutoAudioChatActivity.this.animView.startAnimation(loadAnimation);
            }
        });
        if (!TextUtils.isEmpty(AppManager.m4489h().m4491f().headUrl)) {
            ImageLoadHelper.m4391b(this, AppManager.m4489h().m4491f().headUrl, this.head2Iv, 100, 100);
        }
    }

    @Override // com.wasai.apk.activity.AudioChatActivity
    protected SoundRing getSoundRing() {
        return new SoundRing(R.raw.auto_call);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.activity.AudioChatActivity, com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.isStarted) {
            AutoCallManager.m4450e().m4448f();
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void brokenVIPLineRes(int i, int i2, int i3) {
        if (i == this.mRoomId) {
            ToastUtil.m3823a((int) R.string.other_refuse);
            hangUp(true);
            resCall();
        }
    }

    @Override // com.wasai.apk.activity.AudioChatActivity
    protected void timeFinish(boolean z) {
        resCall();
        ToastUtil.m3823a((int) R.string.no_response_next);
    }

    @Override // com.wasai.apk.activity.AudioChatActivity
    protected void updateUser(AudioUserBean audioUserBean) {
        loadImage(audioUserBean.t_handImg);
    }

    private float getRandom() {
        return ((new Random().nextInt(100) % 101) + 0) / 100;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void resCall() {
        if (!this.resCalling && !isFinishing()) {
            this.resCalling = true;
            C6047k.m3851a("resCall");
            stopTime();
            this.otherIv.setVisibility(8);
            this.nameTv.setText("正在匹配中...");
            this.headIv.setImageDrawable(null);
            AutoCallManager.m4450e().m4458a(new OnCommonListener<Integer>() { // from class: com.wasai.apk.activity.AutoAudioChatActivity.4
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(Integer num) {
                    AutoAudioChatActivity.this.resCalling = false;
                    if (!AutoAudioChatActivity.this.isFinishing() && num.intValue() != 1) {
                        if (num.intValue() == -4) {
                            ChargeHelper.m4438a(AutoAudioChatActivity.this);
                            AutoAudioChatActivity.this.finish();
                        } else if (num.intValue() == -7) {
                            VipDialog oVar = new VipDialog(AutoAudioChatActivity.this);
                            oVar.show();
                            oVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.AutoAudioChatActivity.4.1
                                @Override // android.content.DialogInterface.OnDismissListener
                                public void onDismiss(DialogInterface dialogInterface) {
                                    AutoAudioChatActivity.this.finish();
                                }
                            });
                        } else if (num.intValue() == -5) {
                            AutoAudioChatActivity.this.resCall();
                        } else {
                            AutoAudioChatActivity.this.finish();
                        }
                    }
                }
            });
        }
    }
}
