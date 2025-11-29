package p477jc.chatinput.listener;

import java.io.File;

/* renamed from: jc.chatinput.listener.RecordVoiceListener */
/* loaded from: classes.dex */
public interface RecordVoiceListener {
    void onCancelRecord();

    void onFinishRecord(File file, int i);

    void onPreviewCancel();

    void onPreviewSend();

    void onStartRecord();
}
