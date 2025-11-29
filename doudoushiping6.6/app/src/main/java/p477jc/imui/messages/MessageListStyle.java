package p477jc.imui.messages;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.util.AttributeSet;
import android.view.WindowManager;
import co.tinode.tinodesdk.C1908R;
import p477jc.imui.commons.Style;

/* renamed from: jc.imui.messages.MessageListStyle */
/* loaded from: classes.dex */
public class MessageListStyle extends Style {
    private int avatarHeight;
    private int avatarRadius;
    private int avatarWidth;
    private float bubbleMaxWidth;
    private int dateBgColor;
    private int dateBgCornerRadius;
    private String dateFormat;
    private int datePaddingBottom;
    private int datePaddingLeft;
    private int datePaddingRight;
    private int datePaddingTop;
    private int dateTextColor;
    private float dateTextSize;
    private int displayNameEmsNumber;
    private int displayNamePaddingBottom;
    private int displayNamePaddingLeft;
    private int displayNamePaddingRight;
    private int displayNamePaddingTop;
    private int displayNameTextColor;
    private float displayNameTextSize;
    private int eventBgColor;
    private int eventBgCornerRadius;
    private int eventLineSpacingExtra;
    private int eventPaddingBottom;
    private int eventPaddingLeft;
    private int eventPaddingRight;
    private int eventPaddingTop;
    private int eventTextColor;
    private float eventTextSize;
    private int lineSpacingExtra;
    private float lineSpacingMultiplier;
    private int photoMessageRadius;
    private int playReceiveVoiceAnim;
    private int playSendVoiceAnim;
    private int receiveBubbleColor;
    private int receiveBubbleDrawable;
    private int receiveBubblePaddingBottom;
    private int receiveBubblePaddingLeft;
    private int receiveBubblePaddingRight;
    private int receiveBubblePaddingTop;
    private int receiveBubblePressedColor;
    private int receiveBubbleSelectedColor;
    private int receiveBubbleTextColor;
    private float receiveBubbleTextSize;
    private Drawable receivePhotoMsgBg;
    private int receiveVoiceDrawable;
    private int sendBubbleColor;
    private int sendBubbleDrawable;
    private int sendBubblePaddingBottom;
    private int sendBubblePaddingLeft;
    private int sendBubblePaddingRight;
    private int sendBubblePaddingTop;
    private int sendBubblePressedColor;
    private int sendBubbleSelectedColor;
    private int sendBubbleTextColor;
    private float sendBubbleTextSize;
    private Drawable sendPhotoMsgBg;
    private int sendVoiceDrawable;
    private Drawable sendingIndeterminateDrawable;
    private Drawable sendingProgressDrawable;
    private int shortDateBackgroundColor;
    private int shortDateTextColor;
    private boolean showReceiverDisplayName;
    private boolean showSenderDisplayName;
    private int videoDurationTextColor;
    private float videoDurationTextSize;
    private int videoMessageRadius;
    private int windowWidth;

    public static MessageListStyle parse(Context context, AttributeSet attributeSet) {
        MessageListStyle messageListStyle = new MessageListStyle(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_MessageList);
        messageListStyle.shortDateBackgroundColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_shortDateBackgroundColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_date_msg_bg_color));
        messageListStyle.shortDateTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_shortDateTextColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_shortdate_text_color));
        messageListStyle.dateTextSize = getSPTextSize(context, obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_dateTextSize, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_size_date_text)));
        messageListStyle.dateTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_dateTextColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_date_text_color));
        messageListStyle.datePaddingLeft = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_datePaddingLeft, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_left_date_text));
        messageListStyle.datePaddingTop = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_datePaddingTop, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_top_date_text));
        messageListStyle.datePaddingRight = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_datePaddingRight, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_right_date_text));
        messageListStyle.datePaddingBottom = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_datePaddingBottom, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_bottom_date_text));
        messageListStyle.dateBgColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_dateBackgroundColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_date_bg_color));
        messageListStyle.dateBgCornerRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_dateCornerRadius, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_size_date_bg_radius));
        messageListStyle.eventTextSize = getSPTextSize(context, obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_eventTextSize, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_size_event_text)));
        messageListStyle.eventPaddingLeft = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_eventPaddingLeft, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_event_text));
        messageListStyle.eventPaddingTop = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_eventPaddingTop, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_event_text));
        messageListStyle.eventPaddingRight = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_eventPaddingRight, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_event_text));
        messageListStyle.eventPaddingBottom = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_eventPaddingBottom, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_event_text));
        messageListStyle.eventTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_eventTextColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_event_text_color));
        messageListStyle.eventBgCornerRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_eventCornerRadius, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_event_bg_corner_radius));
        messageListStyle.eventBgColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_eventBackgroundColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_event_msg_bg_color));
        messageListStyle.dateFormat = obtainStyledAttributes.getString(C1908R.styleable.jccore_MessageList_dateFormat);
        messageListStyle.avatarWidth = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_avatarWidth, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_width_msg_avatar));
        messageListStyle.avatarHeight = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_avatarHeight, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_height_msg_avatar));
        messageListStyle.avatarRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_avatarRadius, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_radius_avatar_default));
        messageListStyle.showSenderDisplayName = obtainStyledAttributes.getBoolean(C1908R.styleable.jccore_MessageList_showSenderDisplayName, false);
        messageListStyle.showReceiverDisplayName = obtainStyledAttributes.getBoolean(C1908R.styleable.jccore_MessageList_showReceiverDisplayName, false);
        messageListStyle.displayNameTextSize = getSPTextSize(context, obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_displayNameTextSize, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_size_display_name_text)));
        messageListStyle.displayNameTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_displayNameTextColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_display_name_text_color));
        messageListStyle.receiveBubbleDrawable = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_MessageList_receiveBubbleDrawable, -1);
        messageListStyle.receiveBubbleColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_receiveBubbleColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_receive_bubble_default_color));
        messageListStyle.receiveBubblePressedColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_receiveBubblePressedColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_receive_bubble_pressed_color));
        messageListStyle.receiveBubbleSelectedColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_receiveBubbleSelectedColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_receive_bubble_selected_color));
        messageListStyle.receiveBubbleTextSize = getSPTextSize(context, obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_receiveTextSize, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_size_receive_text)));
        messageListStyle.receiveBubbleTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_receiveTextColor, ContextCompat.getColor(context, C1908R.color.jcore_aurora_msg_receive_text_color));
        messageListStyle.receiveBubblePaddingLeft = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_receiveBubblePaddingLeft, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_receive_text_left));
        messageListStyle.receiveBubblePaddingTop = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_receiveBubblePaddingTop, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_receive_text_top));
        messageListStyle.receiveBubblePaddingRight = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_receiveBubblePaddingRight, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_receive_text_right));
        messageListStyle.receiveBubblePaddingBottom = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_receiveBubblePaddingBottom, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_receive_text_bottom));
        messageListStyle.sendBubbleDrawable = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_MessageList_sendBubbleDrawable, -1);
        messageListStyle.sendBubbleColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_sendBubbleColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_send_bubble_default_color));
        messageListStyle.sendBubblePressedColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_sendBubblePressedColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_send_bubble_pressed_color));
        messageListStyle.sendBubbleSelectedColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_sendBubbleSelectedColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_send_bubble_selected_color));
        messageListStyle.sendBubbleTextSize = getSPTextSize(context, obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_sendTextSize, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_size_send_text)));
        messageListStyle.sendBubbleTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_sendTextColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_msg_send_text_color));
        messageListStyle.sendBubblePaddingLeft = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_sendBubblePaddingLeft, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_send_text_left));
        messageListStyle.sendBubblePaddingTop = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_sendBubblePaddingTop, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_send_text_top));
        messageListStyle.sendBubblePaddingRight = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_sendBubblePaddingRight, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_send_text_right));
        messageListStyle.sendBubblePaddingBottom = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_sendBubblePaddingBottom, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_padding_send_text_bottom));
        messageListStyle.lineSpacingExtra = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_lineSpacingExtra, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_line_spacing_extra_default));
        messageListStyle.lineSpacingMultiplier = obtainStyledAttributes.getFloat(C1908R.styleable.jccore_MessageList_lineSpacingMultiplier, 1.0f);
        messageListStyle.sendVoiceDrawable = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_MessageList_sendVoiceDrawable, C1908R.C1910drawable.jccore_aurora_sendvoice_send_3);
        messageListStyle.receiveVoiceDrawable = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_MessageList_receiveVoiceDrawable, C1908R.C1910drawable.jccore_aurora_receivevoice_receive_3);
        messageListStyle.playSendVoiceAnim = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_MessageList_playSendVoiceAnim, C1908R.C1910drawable.jccore_aurora_anim_send_voice);
        messageListStyle.playReceiveVoiceAnim = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_MessageList_playReceiveVoiceAnim, C1908R.C1910drawable.jccore_aurora_anim_receive_voice);
        messageListStyle.bubbleMaxWidth = obtainStyledAttributes.getFloat(C1908R.styleable.jccore_MessageList_bubbleMaxWidth, 0.8f);
        messageListStyle.windowWidth = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
        messageListStyle.sendPhotoMsgBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MessageList_sendPhotoMsgBg);
        messageListStyle.receivePhotoMsgBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MessageList_receivePhotoMsgBg);
        messageListStyle.videoDurationTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_MessageList_videoDurationTextColor, ContextCompat.getColor(context, C1908R.color.jccore_aurora_video_message_duration_text_color));
        messageListStyle.videoDurationTextSize = getSPTextSize(context, obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_videoDurationTextSize, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_size_video_message_duration_text)));
        messageListStyle.photoMessageRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_photoMessageRadius, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_radius_photo_message));
        messageListStyle.videoMessageRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_videoMessageRadius, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_radius_video_message));
        messageListStyle.sendingProgressDrawable = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MessageList_sendingProgressDrawable);
        messageListStyle.sendingIndeterminateDrawable = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_MessageList_sendingIndeterminateDrawable);
        obtainStyledAttributes.recycle();
        return messageListStyle;
    }

    public static float getSPTextSize(Context context, int i) {
        return i / context.getResources().getDisplayMetrics().scaledDensity;
    }

    protected MessageListStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Drawable getMessageSelector(@AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0237k int i3, @AbstractC0242p int i4) {
        Drawable wrap = DrawableCompat.wrap(getVectorDrawable(i4));
        DrawableCompat.setTintList(wrap, new ColorStateList(new int[][]{new int[]{16842913}, new int[]{16842919}, new int[]{-16842919, -16842913}}, new int[]{i2, i3, i}));
        return wrap;
    }

    public float getDateTextSize() {
        return this.dateTextSize;
    }

    public int getDateTextColor() {
        return this.dateTextColor;
    }

    public String getDateFormat() {
        return this.dateFormat;
    }

    public int getAvatarWidth() {
        return this.avatarWidth;
    }

    public int getAvatarHeight() {
        return this.avatarHeight;
    }

    public int getAvatarRadius() {
        return this.avatarRadius;
    }

    public void setAvatarRadius(int i) {
        this.avatarRadius = i;
    }

    public boolean getShowSenderDisplayName() {
        return this.showSenderDisplayName;
    }

    public boolean getShowReceiverDisplayName() {
        return this.showReceiverDisplayName;
    }

    public int getShortDateTextColor() {
        return this.shortDateTextColor;
    }

    public void setShortDateTextColor(int i) {
        this.shortDateTextColor = i;
    }

    public void setReceiveBubbleDrawable(int i) {
        if (ContextCompat.getDrawable(this.mContext, i) != null) {
            this.receiveBubbleDrawable = i;
        }
    }

    public Drawable getReceiveBubbleDrawable() {
        if (this.receiveBubbleDrawable == -1) {
            return getMessageSelector(this.receiveBubbleColor, this.receiveBubbleSelectedColor, this.receiveBubblePressedColor, C1908R.C1910drawable.jccore_aurora_receivetxt_bubble);
        }
        return ContextCompat.getDrawable(this.mContext, this.receiveBubbleDrawable);
    }

    public int getReceiveBubbleColor() {
        return this.receiveBubbleColor;
    }

    public int getReceiveBubblePressedColor() {
        return this.receiveBubblePressedColor;
    }

    public int getReceiveBubbleSelectedColor() {
        return this.receiveBubbleSelectedColor;
    }

    public void setDateTextSize(float f) {
        this.dateTextSize = f;
    }

    public void setDateTextColor(int i) {
        this.dateTextColor = i;
    }

    public void setEventTextColor(int i) {
        this.eventTextColor = i;
    }

    public int getEventTextColor() {
        return this.eventTextColor;
    }

    public void setEventTextSize(float f) {
        this.eventTextSize = f;
    }

    public float getEventTextSize() {
        return this.eventTextSize;
    }

    public void setDateFormat(String str) {
        this.dateFormat = str;
    }

    public void setAvatarWidth(int i) {
        this.avatarWidth = i;
    }

    public void setAvatarHeight(int i) {
        this.avatarHeight = i;
    }

    public void setShowSenderDisplayName(boolean z) {
        this.showSenderDisplayName = z;
    }

    public void setShowReceiverDisplayName(boolean z) {
        this.showReceiverDisplayName = z;
    }

    public void setDisplayNameTextSize(float f) {
        this.displayNameTextSize = f;
    }

    public float getDisplayNameTextSize() {
        return this.displayNameTextSize;
    }

    public void setDisplayNameTextColor(int i) {
        this.displayNameTextColor = i;
    }

    public int getDisplayNameTextColor() {
        return this.displayNameTextColor;
    }

    public void setDisplayNamePadding(int i, int i2, int i3, int i4) {
        this.displayNamePaddingLeft = i;
        this.displayNamePaddingTop = i2;
        this.displayNamePaddingRight = i3;
        this.displayNamePaddingBottom = i4;
    }

    public int getDisplayNamePaddingLeft() {
        return this.displayNamePaddingLeft;
    }

    public int getDisplayNamePaddingTop() {
        return this.displayNamePaddingTop;
    }

    public int getDisplayNamePaddingRight() {
        return this.displayNamePaddingRight;
    }

    public int getDisplayNamePaddingBottom() {
        return this.displayNamePaddingBottom;
    }

    public int setDisplayNameEmsNumber(int i) {
        this.displayNameEmsNumber = i;
        return i;
    }

    public int getDisplayNameEmsNumber() {
        int i = this.displayNameEmsNumber;
        if (i <= 0) {
            return 5;
        }
        return i;
    }

    public void setReceiveBubbleColor(int i) {
        this.receiveBubbleColor = i;
    }

    public void setReceiveBubblePressedColor(int i) {
        this.receiveBubblePressedColor = i;
    }

    public void setReceiveBubbleSelectedColor(int i) {
        this.receiveBubbleSelectedColor = i;
    }

    public void setReceiveBubbleTextSize(float f) {
        this.receiveBubbleTextSize = f;
    }

    public void setReceiveBubbleTextColor(int i) {
        this.receiveBubbleTextColor = i;
    }

    public void setReceiveBubblePadding(int i, int i2, int i3, int i4) {
        this.receiveBubblePaddingLeft = i;
        this.receiveBubblePaddingTop = i2;
        this.receiveBubblePaddingRight = i3;
        this.receiveBubblePaddingBottom = i4;
    }

    public void setSendBubbleColor(int i) {
        this.sendBubbleColor = i;
    }

    public void setSendBubblePressedColor(int i) {
        this.sendBubblePressedColor = i;
    }

    public void setSendBubbleSelectedColor(int i) {
        this.sendBubbleSelectedColor = i;
    }

    public void setSendBubbleTextSize(float f) {
        this.sendBubbleTextSize = f;
    }

    public void setSendBubbleTextColor(int i) {
        this.sendBubbleTextColor = i;
    }

    public void setSendVoiceDrawable(int i) {
        if (ContextCompat.getDrawable(this.mContext, i) != null) {
            this.sendVoiceDrawable = i;
        }
    }

    public void setReceiveVoiceDrawable(int i) {
        if (ContextCompat.getDrawable(this.mContext, i) != null) {
            this.receiveVoiceDrawable = i;
        }
    }

    public void setPlaySendVoiceAnim(int i) {
        this.playSendVoiceAnim = i;
    }

    public void setPlayReceiveVoiceAnim(int i) {
        this.playReceiveVoiceAnim = i;
    }

    public void setBubbleMaxWidth(float f) {
        this.bubbleMaxWidth = f;
    }

    public void setSendingProgressDrawable(Drawable drawable) {
        this.sendingProgressDrawable = drawable;
    }

    public void setSendingIndeterminateDrawable(Drawable drawable) {
        this.sendingIndeterminateDrawable = drawable;
    }

    public float getReceiveBubbleTextSize() {
        return this.receiveBubbleTextSize;
    }

    public int getReceiveBubbleTextColor() {
        return this.receiveBubbleTextColor;
    }

    public int getReceiveBubblePaddingLeft() {
        return this.receiveBubblePaddingLeft;
    }

    public int getReceiveBubblePaddingTop() {
        return this.receiveBubblePaddingTop;
    }

    public int getReceiveBubblePaddingRight() {
        return this.receiveBubblePaddingRight;
    }

    public int getReceiveBubblePaddingBottom() {
        return this.receiveBubblePaddingBottom;
    }

    public void setSendBubbleDrawable(int i) {
        if (ContextCompat.getDrawable(this.mContext, i) != null) {
            this.sendBubbleDrawable = i;
        }
    }

    public Drawable getSendBubbleDrawable() {
        if (this.sendBubbleDrawable == -1) {
            return getMessageSelector(this.sendBubbleColor, this.sendBubbleSelectedColor, this.sendBubblePressedColor, C1908R.C1910drawable.jccore_aurora_sendtxt_bubble);
        }
        return ContextCompat.getDrawable(this.mContext, this.sendBubbleDrawable);
    }

    public int getSendBubbleColor() {
        return this.sendBubbleColor;
    }

    public int getSendBubblePressedColor() {
        return this.sendBubblePressedColor;
    }

    public int getSendBubbleSelectedColor() {
        return this.sendBubbleSelectedColor;
    }

    public float getSendBubbleTextSize() {
        return this.sendBubbleTextSize;
    }

    public int getSendBubbleTextColor() {
        return this.sendBubbleTextColor;
    }

    public int getSendBubblePaddingLeft() {
        return this.sendBubblePaddingLeft;
    }

    public int getSendBubblePaddingTop() {
        return this.sendBubblePaddingTop;
    }

    public int getSendBubblePaddingRight() {
        return this.sendBubblePaddingRight;
    }

    public int getSendBubblePaddingBottom() {
        return this.sendBubblePaddingBottom;
    }

    public int getSendVoiceDrawable() {
        return this.sendVoiceDrawable;
    }

    public int getReceiveVoiceDrawable() {
        return this.receiveVoiceDrawable;
    }

    public int getPlaySendVoiceAnim() {
        return this.playSendVoiceAnim;
    }

    public int getPlayReceiveVoiceAnim() {
        return this.playReceiveVoiceAnim;
    }

    public int getWindowWidth() {
        return this.windowWidth;
    }

    public float getBubbleMaxWidth() {
        return this.bubbleMaxWidth;
    }

    public Drawable getSendPhotoMsgBg() {
        return this.sendPhotoMsgBg;
    }

    public Drawable getReceivePhotoMsgBg() {
        return this.receivePhotoMsgBg;
    }

    public Drawable getSendingIndeterminateDrawable() {
        return this.sendingIndeterminateDrawable;
    }

    public Drawable getSendingProgressDrawable() {
        return this.sendingProgressDrawable;
    }

    public void setLineSpacingExtra(int i) {
        this.lineSpacingExtra = i;
    }

    public int getLineSpacingExtra() {
        return this.lineSpacingExtra;
    }

    public void setLineSpacingMultiplier(float f) {
        this.lineSpacingMultiplier = f;
    }

    public float getLineSpacingMultiplier() {
        return this.lineSpacingMultiplier;
    }

    public int getEventBgColor() {
        return this.eventBgColor;
    }

    public void setEventBgColor(int i) {
        this.eventBgColor = i;
    }

    public int getEventLineSpacingExtra() {
        return this.eventLineSpacingExtra;
    }

    public void setEventLineSpacingExtra(int i) {
        this.eventLineSpacingExtra = i;
    }

    public void setEventBgCornerRadius(int i) {
        this.eventBgCornerRadius = i;
    }

    public int getEventBgCornerRadius() {
        return this.eventBgCornerRadius;
    }

    public int getDatePaddingLeft() {
        return this.datePaddingLeft;
    }

    public void setDatePadding(int i, int i2, int i3, int i4) {
        this.datePaddingLeft = i;
        this.datePaddingTop = i2;
        this.datePaddingRight = i3;
        this.datePaddingBottom = i4;
    }

    public int getDatePaddingTop() {
        return this.datePaddingTop;
    }

    public int getDatePaddingRight() {
        return this.datePaddingRight;
    }

    public int getDatePaddingBottom() {
        return this.datePaddingBottom;
    }

    public int getDateBgCornerRadius() {
        return this.dateBgCornerRadius;
    }

    public void setDateBgCornerRadius(int i) {
        this.dateBgCornerRadius = i;
    }

    public int getDateBgColor() {
        return this.dateBgColor;
    }

    public int getShortDateBackgroundColor() {
        return this.shortDateBackgroundColor;
    }

    public void setShortDateBackgroundColor(int i) {
        this.shortDateBackgroundColor = i;
    }

    public void setDateBgColor(int i) {
        this.dateBgColor = i;
    }

    public void setEventTextPadding(int i, int i2, int i3, int i4) {
        this.eventPaddingLeft = i;
        this.eventPaddingTop = i2;
        this.eventPaddingRight = i3;
        this.eventPaddingBottom = i4;
    }

    public int getEventPaddingLeft() {
        return this.eventPaddingLeft;
    }

    public int getEventPaddingTop() {
        return this.eventPaddingTop;
    }

    public int getEventPaddingRight() {
        return this.eventPaddingRight;
    }

    public int getEventPaddingBottom() {
        return this.eventPaddingBottom;
    }

    public void setVideoDurationTextColor(int i) {
        this.videoDurationTextColor = i;
    }

    public int getVideoDurationTextColor() {
        return this.videoDurationTextColor;
    }

    public void setVideoDurationTextSize(float f) {
        this.videoDurationTextSize = f;
    }

    public float getVideoDurationTextSize() {
        return this.videoDurationTextSize;
    }

    public void setVideoMessageRadius(int i) {
        this.videoMessageRadius = i;
    }

    public int getVideoMessageRadius() {
        return this.videoMessageRadius;
    }

    public void setPhotoMessageRadius(int i) {
        this.photoMessageRadius = i;
    }

    public int getPhotoMessageRadius() {
        return this.photoMessageRadius;
    }

    public void setSendBubblePadding(int i, int i2, int i3, int i4) {
        this.sendBubblePaddingLeft = i;
        this.sendBubblePaddingTop = i2;
        this.sendBubblePaddingRight = i3;
        this.sendBubblePaddingBottom = i4;
    }
}
