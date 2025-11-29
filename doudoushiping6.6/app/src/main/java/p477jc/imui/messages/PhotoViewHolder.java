package p477jc.imui.messages;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.view.RoundImageView;
import p477jc.imui.view.RoundTextView;
import p477jc.imui.view.ShapeImageView;

/* renamed from: jc.imui.messages.PhotoViewHolder */
/* loaded from: classes.dex */
public class PhotoViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    LinearLayout layout_content;
    private RoundImageView mAvatarIv;
    private RoundTextView mDateTv;
    private TextView mDisplayNameTv;
    private boolean mIsSender;
    private ShapeImageView mPhotoIv;
    private ImageButton mResendIb;
    private ProgressBar mSendingPb;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((PhotoViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public PhotoViewHolder(View view, boolean z) {
        super(view);
        this.mIsSender = z;
        this.layout_content = (LinearLayout) view.findViewById(C1908R.C1911id.layout_content);
        this.mDateTv = (RoundTextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_date);
        this.mPhotoIv = (ShapeImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_photo);
        this.mAvatarIv = (RoundImageView) view.findViewById(C1908R.C1911id.aurora_iv_msgitem_avatar);
        if (this.mIsSender) {
            this.mSendingPb = (ProgressBar) view.findViewById(C1908R.C1911id.aurora_pb_msgitem_sending);
            this.mResendIb = (ImageButton) view.findViewById(C1908R.C1911id.aurora_ib_msgitem_resend);
            this.mDisplayNameTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_sender_display_name);
            return;
        }
        this.mDisplayNameTv = (TextView) view.findViewById(C1908R.C1911id.aurora_tv_msgitem_receiver_display_name);
    }

    public void onBind(final MESSAGE message, int i) {
        String timeString = message.getTimeString();
        this.mDateTv.setVisibility(0);
        if (timeString == null || TextUtils.isEmpty(timeString)) {
            this.mDateTv.setVisibility(8);
        } else {
            this.mDateTv.setText(timeString);
        }
        boolean z = message.getFromUser().getAvatarFilePath() != null && !message.getFromUser().getAvatarFilePath().isEmpty();
        if (z && this.mImageLoader != null) {
            this.mImageLoader.loadAvatarImage(this.mAvatarIv, message.getFromUser().getAvatarFilePath());
        }
        if (this.mScroll) {
            this.mPhotoIv.setImageResource(C1908R.C1910drawable.jccore_aurora_picture_not_found);
        } else if (!JCCoreHttpInterface.isNull(message.getMediaFilePath()) || !(message instanceof StoredMessage)) {
            this.mImageLoader.loadImage(this.mPhotoIv, message.getMediaFilePath());
        } else {
            this.mImageLoader.loadImageBase64(this.mPhotoIv, (StoredMessage) message);
        }
        this.mAvatarIv.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.PhotoViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PhotoViewHolder.this.mAvatarClickListener != null) {
                    PhotoViewHolder.this.mAvatarClickListener.onAvatarClick(message);
                }
            }
        });
        this.mPhotoIv.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.PhotoViewHolder.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PhotoViewHolder.this.mMsgClickListener != null) {
                    PhotoViewHolder.this.mMsgClickListener.onMessageClick(message);
                }
            }
        });
        this.mPhotoIv.setOnLongClickListener(new View.OnLongClickListener() { // from class: jc.imui.messages.PhotoViewHolder.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (PhotoViewHolder.this.mMsgLongClickListener == null) {
                    return true;
                }
                PhotoViewHolder.this.mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        if (this.mDisplayNameTv.getVisibility() == 0) {
            this.mDisplayNameTv.setText(message.getFromUser().getDisplayName());
        }
        if (this.mIsSender) {
            int i2 = C189345.$SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[message.getMessageStatus().ordinal()];
            if (i2 == 1) {
                Log.i("PhotoViewHolder", "sending image, progress: " + message.getProgress());
                this.mSendingPb.setVisibility(0);
                this.mResendIb.setVisibility(8);
            } else if (i2 == 2) {
                this.mResendIb.setVisibility(0);
                this.mSendingPb.setVisibility(8);
                this.mResendIb.setOnClickListener(new View.OnClickListener() { // from class: jc.imui.messages.PhotoViewHolder.4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (PhotoViewHolder.this.mMsgStatusViewClickListener != null) {
                            PhotoViewHolder.this.mMsgStatusViewClickListener.onStatusViewClick(message);
                        }
                    }
                });
                Log.i("PhotoViewHolder", "send image failed");
            } else if (i2 == 3) {
                this.mSendingPb.setVisibility(8);
                this.mSendingPb.setVisibility(8);
                this.mResendIb.setVisibility(0);
                this.mResendIb.setBackgroundResource(C1908R.C1910drawable.jccore_chat_icon_sendsuccess);
                Log.i("PhotoViewHolder", "send image succeed");
            } else if (i2 == 4) {
                this.mSendingPb.setVisibility(8);
                this.mResendIb.setVisibility(0);
                this.mResendIb.setBackgroundResource(C1908R.C1910drawable.jccore_chat_icon_readed);
            }
            if (z) {
                this.mAvatarIv.setVisibility(0);
            } else {
                this.mAvatarIv.setVisibility(8);
            }
        } else {
            this.mAvatarIv.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: jc.imui.messages.PhotoViewHolder$5 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C189345 {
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
                $SwitchMap$jc$imui$commons$models$IMessage$MessageStatus[IMessage.MessageStatus.SEND_READ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
        this.mDateTv.setTextSize(messageListStyle.getDateTextSize());
        this.mDateTv.setTextColor(messageListStyle.getShortDateTextColor());
        this.mDateTv.setPadding(messageListStyle.getDatePaddingLeft(), messageListStyle.getDatePaddingTop(), messageListStyle.getDatePaddingRight(), messageListStyle.getDatePaddingBottom());
        this.mDateTv.setBgCornerRadius(messageListStyle.getDateBgCornerRadius());
        this.mDateTv.setBgColor(messageListStyle.getShortDateBackgroundColor());
        if (this.mIsSender) {
            this.layout_content.setBackground(messageListStyle.getSendBubbleDrawable());
            this.mPhotoIv.setBackground(messageListStyle.getSendPhotoMsgBg());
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
            this.layout_content.setBackground(messageListStyle.getReceiveBubbleDrawable());
            if (messageListStyle.getShowReceiverDisplayName()) {
                this.mDisplayNameTv.setVisibility(0);
            } else {
                this.mDisplayNameTv.setVisibility(8);
            }
            this.mPhotoIv.setBackground(messageListStyle.getReceivePhotoMsgBg());
        }
        this.mPhotoIv.setBorderRadius(messageListStyle.getPhotoMessageRadius());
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
}
