package p477jc.imui.messages;

import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import java.io.FileInputStream;
import java.io.IOException;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.messages.ViewHolderController;
import p477jc.imui.view.RoundImageView;
import p477jc.imui.view.RoundTextView;

/* renamed from: jc.imui.messages.VoiceViewHolder */
/* loaded from: classes.dex */
public class VoiceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder, ViewHolderController.ReplayVoiceListener {
    private RoundImageView mAvatarIv;
    private ViewHolderController mController;
    private RoundTextView mDateTv;
    private TextView mDisplayNameTv;
    private FileInputStream mFIS;
    private boolean mIsSender;
    private TextView mLengthTv;
    private TextView mMsgTv;
    private int mPlayReceiveAnim;
    private int mPlaySendAnim;
    private int mReceiveDrawable;
    private ImageButton mResendIb;
    private int mSendDrawable;
    private ProgressBar mSendingPb;
    private boolean mSetData = false;
    private ImageView mUnreadStatusIv;
    private AnimationDrawable mVoiceAnimation;
    private ImageView mVoiceIv;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((VoiceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public VoiceViewHolder(View view, boolean z) {
        super(view);
        this.mIsSender = z;
        this.mMsgTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_message);
        this.mDateTv = (RoundTextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_date);
        this.mAvatarIv = (RoundImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_avatar);
        this.mVoiceIv = (ImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_voice_anim);
        this.mLengthTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_voice_length);
        if (!z) {
            this.mUnreadStatusIv = (ImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_read_status);
            this.mDisplayNameTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_receiver_display_name);
        } else {
            this.mSendingPb = (ProgressBar) view.findViewById(C1908R.C1911id.aurora_pb_msgitem_sending);
            this.mDisplayNameTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_sender_display_name);
        }
        this.mResendIb = (ImageButton) view.findViewById(C1908R.C1911id.aurora_ib_msgitem_resend);
        this.mController = ViewHolderController.getInstance();
        this.mController.setReplayVoiceListener(this);
    }

    public void onBind(final MESSAGE message, int i) {
        this.mMediaPlayer.setAudioStreamType(2);
        this.mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: jc.imui.messages.VoiceViewHolder.1
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
                return false;
            }
        });
        String timeString = message.getTimeString();
        this.mDateTv.setVisibility(0);
        if (timeString == null || TextUtils.isEmpty(timeString)) {
            this.mDateTv.setVisibility(8);
        } else {
            this.mDateTv.setText(timeString);
        }
        if ((message.getFromUser().getAvatarFilePath() != null && !message.getFromUser().getAvatarFilePath().isEmpty()) && this.mImageLoader != null) {
            this.mImageLoader.loadAvatarImage(this.mAvatarIv, message.getFromUser().getAvatarFilePath());
        }
        long duration = message.getDuration();
        String str = duration + this.mContext.getString(C1908R.string.jccore_aurora_symbol_second);
        double d = duration;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        this.mMsgTv.setWidth((int) (((int) (((-0.04d) * d * d) + (d * 4.526d) + 75.214d)) * this.mDensity));
        this.mLengthTv.setText(str);
        if (this.mDisplayNameTv.getVisibility() == 0) {
            this.mDisplayNameTv.setText(message.getFromUser().getDisplayName());
        }
        if (this.mIsSender) {
            int i2 = C189559.$SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[message.getMessageStatus().ordinal()];
            if (i2 == 1) {
                this.mSendingPb.setVisibility(0);
                this.mResendIb.setVisibility(8);
            } else if (i2 == 2) {
                this.mSendingPb.setVisibility(8);
                this.mResendIb.setVisibility(0);
                this.mResendIb.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.VoiceViewHolder.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (VoiceViewHolder.this.mMsgStatusViewClickListener != null) {
                            VoiceViewHolder.this.mMsgStatusViewClickListener.onStatusViewClick(message);
                        }
                    }
                });
            } else if (i2 == 3) {
                this.mSendingPb.setVisibility(8);
                this.mResendIb.setVisibility(8);
            }
        } else {
            int i3 = C189559.$SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[message.getMessageStatus().ordinal()];
            if (i3 == 4) {
                this.mResendIb.setVisibility(0);
                this.mResendIb.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.VoiceViewHolder.3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (VoiceViewHolder.this.mMsgStatusViewClickListener != null) {
                            VoiceViewHolder.this.mMsgStatusViewClickListener.onStatusViewClick(message);
                        }
                    }
                });
            } else if (i3 == 5) {
                this.mResendIb.setVisibility(8);
            }
        }
        this.mMsgTv.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.VoiceViewHolder.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VoiceViewHolder.this.mMsgClickListener != null) {
                    VoiceViewHolder.this.mMsgClickListener.onMessageClick(message);
                }
                VoiceViewHolder.this.mController.notifyAnimStop();
                VoiceViewHolder.this.mController.setMessage(message);
                if (VoiceViewHolder.this.mIsSender) {
                    VoiceViewHolder.this.mVoiceIv.setImageResource(VoiceViewHolder.this.mPlaySendAnim);
                } else {
                    VoiceViewHolder.this.mVoiceIv.setImageResource(VoiceViewHolder.this.mPlayReceiveAnim);
                }
                VoiceViewHolder voiceViewHolder = VoiceViewHolder.this;
                voiceViewHolder.mVoiceAnimation = (AnimationDrawable) voiceViewHolder.mVoiceIv.getDrawable();
                VoiceViewHolder.this.mController.addView(VoiceViewHolder.this.getAdapterPosition(), VoiceViewHolder.this.mVoiceIv);
                Log.e("VoiceViewHolder", "MediaPlayer playing " + VoiceViewHolder.this.mMediaPlayer.isPlaying() + "now position " + VoiceViewHolder.this.getAdapterPosition());
                if (VoiceViewHolder.this.mController.getLastPlayPosition() != VoiceViewHolder.this.getAdapterPosition()) {
                    VoiceViewHolder voiceViewHolder2 = VoiceViewHolder.this;
                    voiceViewHolder2.playVoice(voiceViewHolder2.getAdapterPosition(), message);
                } else if (VoiceViewHolder.this.mMediaPlayer.isPlaying()) {
                    VoiceViewHolder.this.pauseVoice();
                    VoiceViewHolder.this.mVoiceAnimation.stop();
                    if (VoiceViewHolder.this.mIsSender) {
                        VoiceViewHolder.this.mVoiceIv.setImageResource(VoiceViewHolder.this.mSendDrawable);
                    } else {
                        VoiceViewHolder.this.mVoiceIv.setImageResource(VoiceViewHolder.this.mReceiveDrawable);
                    }
                } else if (VoiceViewHolder.this.mSetData) {
                    VoiceViewHolder.this.mMediaPlayer.start();
                    VoiceViewHolder.this.mVoiceAnimation.start();
                } else {
                    VoiceViewHolder voiceViewHolder3 = VoiceViewHolder.this;
                    voiceViewHolder3.playVoice(voiceViewHolder3.getAdapterPosition(), message);
                }
            }
        });
        this.mMsgTv.setOnLongClickListener(new View.OnLongClickListener() { // from class: jc.imui.messages.VoiceViewHolder.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (VoiceViewHolder.this.mMsgLongClickListener == null) {
                    return true;
                }
                VoiceViewHolder.this.mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        this.mAvatarIv.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.VoiceViewHolder.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VoiceViewHolder.this.mAvatarClickListener != null) {
                    VoiceViewHolder.this.mAvatarClickListener.onAvatarClick(message);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: jc.imui.messages.VoiceViewHolder$9 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C189559 {
        static final /* synthetic */ int[] $SwitchMap$jc$imui$commons$models$IMessage$MessageStatus = new int[IMessage.MessageStatus.values().length];

        static {
            try {
                $SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[IMessage.MessageStatus.SEND_GOING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[IMessage.MessageStatus.SEND_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[IMessage.MessageStatus.SEND_SUCCEED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[IMessage.MessageStatus.RECEIVE_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[IMessage.MessageStatus.RECEIVE_SUCCEED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public void playVoice(int i, MESSAGE message) {
        this.mController.setLastPlayPosition(i, this.mIsSender);
        try {
            try {
                try {
                    this.mMediaPlayer.reset();
                    this.mFIS = new FileInputStream(message.getMediaFilePath());
                    this.mMediaPlayer.setDataSource(this.mFIS.getFD());
                    this.mMediaPlayer.setAudioStreamType(0);
                    this.mMediaPlayer.prepare();
                    this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: jc.imui.messages.VoiceViewHolder.7
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            VoiceViewHolder.this.mVoiceAnimation.start();
                            mediaPlayer.start();
                        }
                    });
                    this.mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: jc.imui.messages.VoiceViewHolder.8
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public void onCompletion(MediaPlayer mediaPlayer) {
                            VoiceViewHolder.this.mVoiceAnimation.stop();
                            mediaPlayer.reset();
                            VoiceViewHolder.this.mSetData = false;
                            if (VoiceViewHolder.this.mIsSender) {
                                VoiceViewHolder.this.mVoiceIv.setImageResource(VoiceViewHolder.this.mSendDrawable);
                            } else {
                                VoiceViewHolder.this.mVoiceIv.setImageResource(VoiceViewHolder.this.mReceiveDrawable);
                            }
                        }
                    });
                    if (this.mFIS != null) {
                        this.mFIS.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    if (this.mFIS != null) {
                        this.mFIS.close();
                    }
                }
            } catch (Throwable th) {
                try {
                    if (this.mFIS != null) {
                        this.mFIS.close();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseVoice() {
        this.mMediaPlayer.pause();
        this.mSetData = true;
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
        this.mDateTv.setTextSize(messageListStyle.getDateTextSize());
        this.mDateTv.setTextColor(messageListStyle.getDateTextColor());
        this.mDateTv.setPadding(messageListStyle.getDatePaddingLeft(), messageListStyle.getDatePaddingTop(), messageListStyle.getDatePaddingRight(), messageListStyle.getDatePaddingBottom());
        this.mDateTv.setBgCornerRadius(messageListStyle.getDateBgCornerRadius());
        this.mDateTv.setBgColor(messageListStyle.getDateBgColor());
        this.mSendDrawable = messageListStyle.getSendVoiceDrawable();
        this.mReceiveDrawable = messageListStyle.getReceiveVoiceDrawable();
        this.mController.setDrawable(this.mSendDrawable, this.mReceiveDrawable);
        this.mPlaySendAnim = messageListStyle.getPlaySendVoiceAnim();
        this.mPlayReceiveAnim = messageListStyle.getPlayReceiveVoiceAnim();
        if (this.mIsSender) {
            this.mVoiceIv.setImageResource(this.mSendDrawable);
            this.mMsgTv.setBackground(messageListStyle.getSendBubbleDrawable());
            if (messageListStyle.getSendingProgressDrawable() != null) {
                this.mSendingPb.setProgressDrawable(messageListStyle.getSendingProgressDrawable());
            }
            if (messageListStyle.getSendingIndeterminateDrawable() != null) {
                this.mSendingPb.setIndeterminateDrawable(messageListStyle.getSendingIndeterminateDrawable());
            }
            if (messageListStyle.getShowSenderDisplayName()) {
                this.mDisplayNameTv.setVisibility(0);
            } else {
                this.mDisplayNameTv.setVisibility(8);
            }
        } else {
            this.mVoiceIv.setImageResource(this.mReceiveDrawable);
            this.mMsgTv.setBackground(messageListStyle.getReceiveBubbleDrawable());
            if (messageListStyle.getShowReceiverDisplayName()) {
                this.mDisplayNameTv.setVisibility(0);
            } else {
                this.mDisplayNameTv.setVisibility(8);
            }
        }
        this.mDisplayNameTv.setTextSize(messageListStyle.getDisplayNameTextSize());
        this.mDisplayNameTv.setTextColor(messageListStyle.getDisplayNameTextColor());
        this.mDisplayNameTv.setPadding(messageListStyle.getDisplayNamePaddingLeft(), messageListStyle.getDisplayNamePaddingTop(), messageListStyle.getDisplayNamePaddingRight(), messageListStyle.getDisplayNamePaddingBottom());
        this.mDisplayNameTv.setEms(messageListStyle.getDisplayNameEmsNumber());
        ViewGroup.LayoutParams layoutParams = this.mAvatarIv.getLayoutParams();
        layoutParams.width = messageListStyle.getAvatarWidth();
        layoutParams.height = messageListStyle.getAvatarHeight();
        this.mAvatarIv.setLayoutParams(layoutParams);
        this.mAvatarIv.setBorderRadius(messageListStyle.getAvatarRadius());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.messages.ViewHolderController.ReplayVoiceListener
    public void replayVoice() {
        pauseVoice();
        this.mController.notifyAnimStop();
        if (this.mIsSender) {
            this.mVoiceIv.setImageResource(this.mPlaySendAnim);
        } else {
            this.mVoiceIv.setImageResource(this.mPlayReceiveAnim);
        }
        this.mVoiceAnimation = (AnimationDrawable) this.mVoiceIv.getBackground();
        playVoice(this.mController.getLastPlayPosition(), this.mController.getMessage());
    }
}
