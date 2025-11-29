package p477jc.imui.commons.models;

import java.util.HashMap;

/* renamed from: jc.imui.commons.models.IMessage */
/* loaded from: classes3.dex */
public interface IMessage {

    /* renamed from: jc.imui.commons.models.IMessage$MessageStatus */
    /* loaded from: classes.dex */
    public enum MessageStatus {
        CREATED,
        SEND_GOING,
        SEND_SUCCEED,
        SEND_FAILED,
        SEND_DRAFT,
        RECEIVE_GOING,
        RECEIVE_SUCCEED,
        RECEIVE_FAILED,
        SEND_READ
    }

    /* renamed from: jc.imui.commons.models.IMessage$MessageType */
    /* loaded from: classes.dex */
    public enum MessageType {
        EVENT,
        SEND_TEXT,
        RECEIVE_TEXT,
        SEND_IMAGE,
        RECEIVE_IMAGE,
        SEND_VOICE,
        RECEIVE_VOICE,
        SEND_VIDEO,
        RECEIVE_VIDEO,
        SEND_LOCATION,
        RECEIVE_LOCATION,
        SEND_FILE,
        RECEIVE_FILE,
        SEND_CUSTOM,
        RECEIVE_CUSTOM
    }

    long getDuration();

    HashMap<String, String> getExtras();

    IUser getFromUser();

    String getMediaFilePath();

    MessageStatus getMessageStatus();

    String getMsgId();

    String getProgress();

    String getText();

    String getTimeString();

    int getType();
}
