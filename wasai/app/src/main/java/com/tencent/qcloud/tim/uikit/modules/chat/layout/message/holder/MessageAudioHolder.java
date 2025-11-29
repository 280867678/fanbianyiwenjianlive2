package com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder;

import android.graphics.drawable.AnimationDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMSoundElem;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.component.AudioPlayer;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.io.File;

/* loaded from: classes.dex */
public class MessageAudioHolder extends MessageContentHolder {
    private static final int READ = 1;
    private static final int UNREAD = 0;
    private LinearLayout audioContentView;
    private ImageView audioPlayImage;
    private TextView audioTimeText;
    private static final int AUDIO_MIN_WIDTH = ScreenUtil.getPxByDp(60.0f);
    private static final int AUDIO_MAX_WIDTH = ScreenUtil.getPxByDp(220.0f);

    public MessageAudioHolder(View view) {
        super(view);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public int getVariableLayout() {
        return C4267R.C4270layout.message_adapter_content_audio;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public void initVariableViews() {
        this.audioTimeText = (TextView) this.rootView.findViewById(C4267R.C4269id.audio_time_tv);
        this.audioPlayImage = (ImageView) this.rootView.findViewById(C4267R.C4269id.audio_play_iv);
        this.audioContentView = (LinearLayout) this.rootView.findViewById(C4267R.C4269id.audio_content_ll);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageContentHolder
    public void layoutVariableViews(MessageInfo messageInfo, int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        int i2 = 0;
        if (messageInfo.isSelf()) {
            layoutParams.addRule(11);
            layoutParams.rightMargin = 24;
            this.audioPlayImage.setImageResource(C4267R.C4268drawable.voice_msg_other3);
            this.audioContentView.removeView(this.audioPlayImage);
            this.audioContentView.addView(this.audioPlayImage);
            this.unreadAudioText.setVisibility(8);
            this.audioTimeText.setTextColor(-120505);
        } else {
            this.audioTimeText.setTextColor(-13421773);
            layoutParams.addRule(9);
            layoutParams.leftMargin = 24;
            this.audioPlayImage.setImageResource(C4267R.C4268drawable.voice_msg_playing_3);
            this.audioContentView.removeView(this.audioPlayImage);
            this.audioContentView.addView(this.audioPlayImage, 0);
            if (messageInfo.getCustomInt() == 0) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.isReadText.getLayoutParams();
                layoutParams2.gravity = 16;
                layoutParams2.leftMargin = 10;
                this.unreadAudioText.setVisibility(0);
                this.unreadAudioText.setLayoutParams(layoutParams2);
            } else {
                this.unreadAudioText.setVisibility(8);
            }
        }
        this.audioContentView.setLayoutParams(layoutParams);
        TIMElem element = messageInfo.getElement();
        if ((element instanceof TIMSoundElem) || (element instanceof TIMCustomElem)) {
            if (element instanceof TIMCustomElem) {
                this.unreadAudioText.setVisibility(8);
                ImCustomMessage imCustomMessage = (ImCustomMessage) messageInfo.getExtra();
                try {
                    i2 = Integer.parseInt(imCustomMessage.duration);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                messageInfo.setDataPath(imCustomMessage.fileUrl);
            } else {
                TIMSoundElem tIMSoundElem = (TIMSoundElem) element;
                int duration = (int) tIMSoundElem.getDuration();
                i2 = duration == 0 ? 1 : duration;
                if (TextUtils.isEmpty(messageInfo.getDataPath())) {
                    getSound(messageInfo, tIMSoundElem);
                }
            }
            ViewGroup.LayoutParams layoutParams3 = this.msgContentFrame.getLayoutParams();
            layoutParams3.width = AUDIO_MIN_WIDTH + ScreenUtil.getPxByDp(i2 * 6);
            int i3 = layoutParams3.width;
            int i4 = AUDIO_MAX_WIDTH;
            if (i3 > i4) {
                layoutParams3.width = i4;
            }
            this.msgContentFrame.setLayoutParams(layoutParams3);
            TextView textView = this.audioTimeText;
            textView.setText(i2 + "''");
            this.msgContentFrame.setOnClickListener(new View$OnClickListenerC44241(messageInfo));
        }
    }

    /* renamed from: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageAudioHolder$1 */
    /* loaded from: classes.dex */
    class View$OnClickListenerC44241 implements View.OnClickListener {
        final /* synthetic */ MessageInfo val$msg;

        View$OnClickListenerC44241(MessageInfo messageInfo) {
            this.val$msg = messageInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AudioPlayer.getInstance().isPlaying()) {
                AudioPlayer.getInstance().stopPlay();
            } else if (TextUtils.isEmpty(this.val$msg.getDataPath())) {
                ToastUtil.toastLongMessage("语音文件还未下载完成");
            } else {
                MessageAudioHolder.this.audioPlayImage.setImageResource(this.val$msg.isSelf() ? C4267R.C4268drawable.play_voice_message_other : C4267R.C4268drawable.play_voice_message);
                final AnimationDrawable animationDrawable = (AnimationDrawable) MessageAudioHolder.this.audioPlayImage.getDrawable();
                animationDrawable.start();
                this.val$msg.setCustomInt(1);
                MessageAudioHolder.this.unreadAudioText.setVisibility(8);
                AudioPlayer.getInstance().startPlay(this.val$msg.getDataPath(), new AudioPlayer.Callback() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageAudioHolder.1.1
                    @Override // com.tencent.qcloud.tim.uikit.component.AudioPlayer.Callback
                    public void onCompletion(Boolean bool) {
                        MessageAudioHolder.this.audioPlayImage.post(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageAudioHolder.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                animationDrawable.stop();
                                MessageAudioHolder.this.audioPlayImage.setImageResource(View$OnClickListenerC44241.this.val$msg.isSelf() ? C4267R.C4268drawable.voice_msg_other3 : C4267R.C4268drawable.voice_msg_playing_3);
                            }
                        });
                    }
                });
            }
        }
    }

    private void getSound(final MessageInfo messageInfo, TIMSoundElem tIMSoundElem) {
        final String str = TUIKitConstants.RECORD_DOWNLOAD_DIR + tIMSoundElem.getUuid();
        if (!new File(str).exists()) {
            tIMSoundElem.getSoundToFile(str, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageAudioHolder.2
                @Override // com.tencent.imsdk.TIMCallBack
                public void onError(int i, String str2) {
                    TUIKitLog.m5413e("getSoundToFile failed code = ", i + ", info = " + str2);
                }

                @Override // com.tencent.imsdk.TIMCallBack
                public void onSuccess() {
                    messageInfo.setDataPath(str);
                }
            });
        } else {
            messageInfo.setDataPath(str);
        }
    }
}
