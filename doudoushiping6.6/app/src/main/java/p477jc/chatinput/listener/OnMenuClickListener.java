package p477jc.chatinput.listener;

import java.util.List;
import p477jc.chatinput.model.FileItem;

/* renamed from: jc.chatinput.listener.OnMenuClickListener */
/* loaded from: classes.dex */
public interface OnMenuClickListener {
    void onSendFiles(List<FileItem> list);

    boolean onSendTextMessage(CharSequence charSequence);

    boolean switchToCameraMode();

    boolean switchToEmojiMode();

    boolean switchToGalleryMode();

    boolean switchToMicrophoneMode();
}
