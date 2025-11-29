package p477jc.chatinput;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.chatinput.ChatInputStyle */
/* loaded from: classes.dex */
public class ChatInputStyle extends Style {
    private static final int DEFAULT_MAX_LINES = 4;
    private Drawable cameraBtnBg;
    private int cameraBtnIcon;
    private float cameraQuality;
    private int inputCursorDrawable;
    private int inputEditTextBg;
    private String inputHint;
    private int inputHintColor;
    private int inputMarginBottom;
    private int inputMarginLeft;
    private int inputMarginRight;
    private int inputMarginTop;
    private int inputMaxLines;
    private int inputPaddingBottom;
    private int inputPaddingLeft;
    private int inputPaddingRight;
    private int inputPaddingTop;
    private String inputText;
    private int inputTextColor;
    private int inputTextSize;
    private Drawable photoBtnBg;
    private int photoBtnIcon;
    private Drawable sendBtnBg;
    private int sendBtnIcon;
    private int sendBtnPressedIcon;
    private Drawable sendCountBg;
    private boolean showSelectAlbumBtn;
    private Drawable voiceBtnBg;
    private int voiceBtnIcon;

    public static ChatInputStyle parse(Context context, AttributeSet attributeSet) {
        ChatInputStyle chatInputStyle = new ChatInputStyle(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_ChatInputView);
        chatInputStyle.inputEditTextBg = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_ChatInputView_inputEditTextBg, C1908R.C1910drawable.jccore_aurora_edittext_bg);
        chatInputStyle.inputMarginLeft = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputMarginLeft, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_margin_input_left));
        chatInputStyle.inputMarginRight = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputMarginRight, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_margin_input_right));
        chatInputStyle.inputMarginBottom = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputMarginBottom, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_margin_input_bottom));
        chatInputStyle.inputMarginTop = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputMarginTop, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_margin_input_top));
        chatInputStyle.inputMaxLines = obtainStyledAttributes.getInt(C1908R.styleable.jccore_ChatInputView_inputMaxLines, 4);
        chatInputStyle.inputHint = obtainStyledAttributes.getString(C1908R.styleable.jccore_ChatInputView_inputHint);
        chatInputStyle.inputText = obtainStyledAttributes.getString(C1908R.styleable.jccore_ChatInputView_inputText);
        chatInputStyle.inputTextSize = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputTextSize, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_textsize_input));
        chatInputStyle.inputTextColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_ChatInputView_inputTextColor, chatInputStyle.getColor(C1908R.color.jccore_aurora_text_color_input));
        chatInputStyle.inputHintColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_ChatInputView_inputHintColor, chatInputStyle.getColor(C1908R.color.jccore_aurora_hint_color_input));
        chatInputStyle.inputCursorDrawable = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_ChatInputView_inputCursorDrawable, C1908R.C1910drawable.jccore_aurora_edittext_cursor_bg);
        chatInputStyle.voiceBtnBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_ChatInputView_voiceBtnBg);
        chatInputStyle.voiceBtnIcon = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_ChatInputView_voiceBtnIcon, C1908R.C1910drawable.jccore_aurora_menuitem_mic);
        chatInputStyle.photoBtnBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_ChatInputView_photoBtnBg);
        chatInputStyle.photoBtnIcon = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_ChatInputView_photoBtnIcon, C1908R.C1910drawable.jccore_inputtoolbar_photo);
        chatInputStyle.cameraBtnBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_ChatInputView_cameraBtnBg);
        chatInputStyle.cameraBtnIcon = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_ChatInputView_cameraBtnIcon, C1908R.C1910drawable.jccore_inputtoolbar_camera);
        chatInputStyle.sendBtnBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_ChatInputView_sendBtnBg);
        chatInputStyle.sendBtnIcon = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_ChatInputView_sendBtnIcon, C1908R.C1910drawable.jccore_aurora_menuitem_send);
        chatInputStyle.sendBtnPressedIcon = obtainStyledAttributes.getResourceId(C1908R.styleable.jccore_ChatInputView_sendBtnPressedIcon, C1908R.C1910drawable.jccore_aurora_menuitem_send_pres);
        chatInputStyle.sendCountBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_ChatInputView_sendCountBg);
        chatInputStyle.showSelectAlbumBtn = obtainStyledAttributes.getBoolean(C1908R.styleable.jccore_ChatInputView_showSelectAlbum, true);
        chatInputStyle.inputPaddingLeft = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputPaddingLeft, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_padding_input_left));
        chatInputStyle.inputPaddingTop = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputPaddingTop, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_padding_input_top));
        chatInputStyle.inputPaddingRight = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputPaddingRight, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_padding_input_right));
        chatInputStyle.inputPaddingBottom = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_ChatInputView_inputPaddingBottom, chatInputStyle.getDimension(C1908R.dimen.jccore_aurora_padding_input_bottom));
        chatInputStyle.cameraQuality = obtainStyledAttributes.getFloat(C1908R.styleable.jccore_ChatInputView_cameraQuality, 0.5f);
        obtainStyledAttributes.recycle();
        return chatInputStyle;
    }

    private ChatInputStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Drawable getVoiceBtnBg() {
        return this.voiceBtnBg;
    }

    public int getVoiceBtnIcon() {
        return this.voiceBtnIcon;
    }

    public int getInputEditTextBg() {
        return this.inputEditTextBg;
    }

    public int getInputMarginLeft() {
        return this.inputMarginLeft;
    }

    public int getInputMarginRight() {
        return this.inputMarginRight;
    }

    public int getInputMarginTop() {
        return this.inputMarginTop;
    }

    public int getInputMarginBottom() {
        return this.inputMarginBottom;
    }

    public int getInputMaxLines() {
        return this.inputMaxLines;
    }

    public String getInputHint() {
        return this.inputHint;
    }

    public String getInputText() {
        return this.inputText;
    }

    public int getInputTextSize() {
        return this.inputTextSize;
    }

    public int getInputTextColor() {
        return this.inputTextColor;
    }

    public int getInputHintColor() {
        return this.inputHintColor;
    }

    public int getInputCursorDrawable() {
        return this.inputCursorDrawable;
    }

    public Drawable getPhotoBtnBg() {
        return this.photoBtnBg;
    }

    public int getPhotoBtnIcon() {
        return this.photoBtnIcon;
    }

    public Drawable getCameraBtnBg() {
        return this.cameraBtnBg;
    }

    public int getCameraBtnIcon() {
        return this.cameraBtnIcon;
    }

    public int getSendBtnIcon() {
        return this.sendBtnIcon;
    }

    public int getSendBtnPressedIcon() {
        return this.sendBtnPressedIcon;
    }

    public void setSendBtnPressedIcon(int i) {
        this.sendBtnPressedIcon = i;
    }

    public Drawable getSendBtnBg() {
        return this.sendBtnBg;
    }

    public Drawable getSendCountBg() {
        Drawable drawable = this.sendCountBg;
        return drawable == null ? ContextCompat.getDrawable(this.mContext, C1908R.C1910drawable.jccore_aurora_menuitem_send_count_bg) : drawable;
    }

    public int getInputPaddingLeft() {
        return this.inputPaddingLeft;
    }

    public int getInputPaddingRight() {
        return this.inputPaddingRight;
    }

    public int getInputPaddingTop() {
        return this.inputPaddingTop;
    }

    public int getInputPaddingBottom() {
        return this.inputPaddingBottom;
    }

    public boolean getShowSelectAlbum() {
        return this.showSelectAlbumBtn;
    }

    public float getCameraQuality() {
        float f = this.cameraQuality;
        if (f <= 0.01f) {
            return 0.01f;
        }
        return f;
    }

    public void setCameraQuality(float f) {
        this.cameraQuality = f;
    }
}
