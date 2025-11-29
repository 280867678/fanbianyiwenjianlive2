package p477jc.chatinput.record;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import co.tinode.tinodesdk.C1908R;
import p477jc.chatinput.Style;

/* renamed from: jc.chatinput.record.RecordVoiceBtnStyle */
/* loaded from: classes.dex */
public class RecordVoiceBtnStyle extends Style {
    private Drawable cancelRecord;
    private Drawable mic_1;
    private Drawable mic_2;
    private Drawable mic_3;
    private Drawable mic_4;
    private Drawable mic_5;
    private String tapDownText;
    private Drawable voiceBtnBg;
    private String voiceBtnText;

    public static RecordVoiceBtnStyle parse(Context context, AttributeSet attributeSet) {
        RecordVoiceBtnStyle recordVoiceBtnStyle = new RecordVoiceBtnStyle(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_RecordVoiceButton);
        recordVoiceBtnStyle.voiceBtnText = obtainStyledAttributes.getString(C1908R.styleable.jccore_RecordVoiceButton_voiceBtnText);
        recordVoiceBtnStyle.tapDownText = obtainStyledAttributes.getString(C1908R.styleable.jccore_RecordVoiceButton_tapDownText);
        recordVoiceBtnStyle.voiceBtnBg = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_RecordVoiceButton_recordVoiceBtnBg);
        recordVoiceBtnStyle.mic_1 = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_RecordVoiceButton_mic_1);
        recordVoiceBtnStyle.mic_2 = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_RecordVoiceButton_mic_2);
        recordVoiceBtnStyle.mic_3 = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_RecordVoiceButton_mic_3);
        recordVoiceBtnStyle.mic_4 = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_RecordVoiceButton_mic_4);
        recordVoiceBtnStyle.mic_5 = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_RecordVoiceButton_mic_5);
        recordVoiceBtnStyle.cancelRecord = obtainStyledAttributes.getDrawable(C1908R.styleable.jccore_RecordVoiceButton_cancelRecord);
        obtainStyledAttributes.recycle();
        return recordVoiceBtnStyle;
    }

    private RecordVoiceBtnStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public String getVoiceBtnText() {
        return this.voiceBtnText;
    }

    public String getTapDownText() {
        return this.tapDownText;
    }

    public Drawable getVoiceBtnBg() {
        return this.voiceBtnBg;
    }

    public Drawable getMic_1() {
        return this.mic_1;
    }

    public Drawable getMic_2() {
        return this.mic_2;
    }

    public Drawable getMic_3() {
        return this.mic_3;
    }

    public Drawable getMic_4() {
        return this.mic_4;
    }

    public Drawable getMic_5() {
        return this.mic_5;
    }

    public Drawable getCancelRecord() {
        return this.cancelRecord;
    }
}
