package p477jc.imui.messages;

import android.media.ThumbnailUtils;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.utils.BitmapCache;
import p477jc.imui.view.RoundImageView;
import p477jc.imui.view.RoundTextView;

/* renamed from: jc.imui.messages.VideoViewHolder */
/* loaded from: classes.dex */
public class VideoViewHolder<Message extends IMessage> extends BaseMessageViewHolder<Message> implements MsgListAdapter.DefaultMessageViewHolder {
    private final RoundTextView mDateTv;
    private TextView mDisplayNameTv;
    private final RoundImageView mImageAvatar;
    private final ImageView mImageCover;
    private final ImageView mImagePlay;
    private boolean mIsSender;
    private ImageButton mResendIb;
    private ProgressBar mSendingPb;
    private final TextView mTvDuration;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((VideoViewHolder<Message>) ((IMessage) obj), i);
    }

    public VideoViewHolder(View view, boolean z) {
        super(view);
        this.mIsSender = z;
        this.mDateTv = (RoundTextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_date);
        this.mImageAvatar = (RoundImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_avatar);
        this.mImageCover = (ImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_cover);
        this.mImagePlay = (ImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_play);
        this.mTvDuration = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_duration);
        if (z) {
            this.mSendingPb = (ProgressBar) view.findViewById(C1908R.C1911id.aurora_pb_msgitem_sending);
            this.mResendIb = (ImageButton) view.findViewById(C1908R.C1911id.aurora_ib_msgitem_resend);
            this.mDisplayNameTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_sender_display_name);
            return;
        }
        this.mDisplayNameTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_receiver_display_name);
    }

    public void onBind(final Message message, int i) {
        String timeString = message.getTimeString();
        this.mDateTv.setVisibility(0);
        if (timeString == null || TextUtils.isEmpty(timeString)) {
            this.mDateTv.setVisibility(8);
        } else {
            this.mDateTv.setText(timeString);
        }
        boolean z = message.getFromUser().getAvatarFilePath() != null && !message.getFromUser().getAvatarFilePath().isEmpty();
        if (this.mImageLoader != null) {
            this.mImageLoader.loadVideo(this.mImageCover, message.getMediaFilePath());
        } else {
            if (BitmapCache.getInstance().getBitmapFromMemCache(message.getMediaFilePath()) == null) {
                BitmapCache.getInstance().setBitmapCache(message.getMediaFilePath(), ThumbnailUtils.createVideoThumbnail(message.getMediaFilePath(), 1));
            }
            this.mImageCover.setImageBitmap(BitmapCache.getInstance().getBitmapFromMemCache(message.getMediaFilePath()));
        }
        this.mImageCover.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.VideoViewHolder.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoViewHolder.this.mMsgClickListener.onMessageClick(message);
            }
        });
        this.mImageCover.setOnLongClickListener(new View.OnLongClickListener() { // from class: jc.imui.messages.VideoViewHolder.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                VideoViewHolder.this.mMsgLongClickListener.onMessageLongClick(view, message);
                return false;
            }
        });
        String format = String.format(Locale.CHINA, "%02d:%02d", Long.valueOf(TimeUnit.SECONDS.toMinutes(message.getDuration())), Long.valueOf(TimeUnit.SECONDS.toSeconds(message.getDuration())));
        Log.d("VideoViewHolder", "duration: " + message.getDuration() + " durationStr " + format);
        this.mTvDuration.setText(format);
        if (this.mDisplayNameTv.getVisibility() == 0) {
            this.mDisplayNameTv.setText(message.getFromUser().getDisplayName());
        }
        if (this.mIsSender) {
            int i2 = C189465.$SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[message.getMessageStatus().ordinal()];
            if (i2 == 1) {
                this.mSendingPb.setVisibility(0);
                this.mResendIb.setVisibility(8);
            } else if (i2 == 2) {
                this.mSendingPb.setVisibility(8);
                this.mResendIb.setVisibility(0);
                this.mResendIb.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.VideoViewHolder.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (VideoViewHolder.this.mMsgStatusViewClickListener != null) {
                            VideoViewHolder.this.mMsgStatusViewClickListener.onStatusViewClick(message);
                        }
                    }
                });
            } else if (i2 == 3) {
                this.mSendingPb.setVisibility(8);
                this.mResendIb.setVisibility(8);
            }
        }
        if (this.mImageLoader != null && z) {
            this.mImageLoader.loadAvatarImage(this.mImageAvatar, message.getFromUser().getAvatarFilePath());
        }
        this.mImageAvatar.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.VideoViewHolder.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoViewHolder.this.mAvatarClickListener != null) {
                    VideoViewHolder.this.mAvatarClickListener.onAvatarClick(message);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: jc.imui.messages.VideoViewHolder$5 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C189465 {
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
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
        this.mDateTv.setTextSize(messageListStyle.getDateTextSize());
        this.mDateTv.setTextColor(messageListStyle.getDateTextColor());
        this.mDateTv.setPadding(messageListStyle.getDatePaddingLeft(), messageListStyle.getDatePaddingTop(), messageListStyle.getDatePaddingRight(), messageListStyle.getDatePaddingBottom());
        this.mDateTv.setBgCornerRadius(messageListStyle.getDateBgCornerRadius());
        this.mDateTv.setBgColor(messageListStyle.getDateBgColor());
        if (this.mIsSender) {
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
        } else if (messageListStyle.getShowReceiverDisplayName()) {
            this.mDisplayNameTv.setVisibility(0);
        } else {
            this.mDisplayNameTv.setVisibility(8);
        }
        this.mTvDuration.setTextColor(messageListStyle.getVideoDurationTextColor());
        this.mTvDuration.setTextSize(messageListStyle.getVideoDurationTextSize());
        this.mDisplayNameTv.setTextSize(messageListStyle.getDisplayNameTextSize());
        this.mDisplayNameTv.setTextColor(messageListStyle.getDisplayNameTextColor());
        this.mDisplayNameTv.setPadding(messageListStyle.getDisplayNamePaddingLeft(), messageListStyle.getDisplayNamePaddingTop(), messageListStyle.getDisplayNamePaddingRight(), messageListStyle.getDisplayNamePaddingBottom());
        this.mDisplayNameTv.setEms(messageListStyle.getDisplayNameEmsNumber());
        ViewGroup.LayoutParams layoutParams = this.mImageAvatar.getLayoutParams();
        layoutParams.width = messageListStyle.getAvatarWidth();
        layoutParams.height = messageListStyle.getAvatarHeight();
        this.mImageAvatar.setLayoutParams(layoutParams);
        this.mImageAvatar.setBorderRadius(messageListStyle.getAvatarRadius());
    }
}
