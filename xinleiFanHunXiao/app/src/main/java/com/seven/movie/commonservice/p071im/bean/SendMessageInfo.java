package com.seven.movie.commonservice.p071im.bean;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonsdk.core.EventBusHub;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0005\n\u0002\b\t\u0018\u0000 .*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001.B\u0005¢\u0006\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018¨\u0006/"}, m231d2 = {"Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", TtmlNode.TAG_BODY, "getBody", "()Ljava/lang/Object;", "setBody", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "clientVer", "", "getClientVer", "()S", "setClientVer", "(S)V", "cmd", "getCmd", "setCmd", "lastSendTime", "", "getLastSendTime", "()J", "setLastSendTime", "(J)V", "msgId", "", "getMsgId", "()I", "setMsgId", "(I)V", "seq", "getSeq", "setSeq", "toUid", "getToUid", "setToUid", "type", "", "getType", "()B", "setType", "(B)V", "uid", "getUid", "setUid", "Companion", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.im.bean.SendMessageInfo */
/* loaded from: classes10.dex */
public final class SendMessageInfo<T> {
    public static final Companion Companion = new Companion(null);
    public static final short feedback_message = 11001;
    public static final short login = 10002;
    public static final short message = 11000;
    public static final short pong = 10001;
    @Nullable
    private T body;
    private short clientVer;
    private short cmd;
    private long lastSendTime;
    private int msgId;
    private int seq;
    private long toUid;
    private byte type;
    private long uid;

    @Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m231d2 = {"Lcom/seven/movie/commonservice/im/bean/SendMessageInfo$Companion;", "", "()V", "feedback_message", "", "login", EventBusHub.RED.MESSAGE, "pong", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.commonservice.im.bean.SendMessageInfo$Companion */
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final byte getType() {
        return this.type;
    }

    public final void setType(byte b) {
        this.type = b;
    }

    public final short getClientVer() {
        return this.clientVer;
    }

    public final void setClientVer(short s) {
        this.clientVer = s;
    }

    public final short getCmd() {
        return this.cmd;
    }

    public final void setCmd(short s) {
        this.cmd = s;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final void setSeq(int i) {
        this.seq = i;
    }

    @Nullable
    public final T getBody() {
        return this.body;
    }

    public final void setBody(@Nullable T t) {
        this.body = t;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final long getToUid() {
        return this.toUid;
    }

    public final void setToUid(long j) {
        this.toUid = j;
    }

    public final long getLastSendTime() {
        return this.lastSendTime;
    }

    public final void setLastSendTime(long j) {
        this.lastSendTime = j;
    }

    public final int getMsgId() {
        return this.msgId;
    }

    public final void setMsgId(int i) {
        this.msgId = i;
    }
}
