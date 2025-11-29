package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import okio.ByteString;

public final class AudioEntity extends Message<AudioEntity, AudioEntity$Builder> {
    public static final ProtoAdapter<AudioEntity> ADAPTER = new AudioEntity$ProtoAdapter_AudioEntity();
    public static final String DEFAULT_AUDIOKEY = "";
    public static final Integer DEFAULT_ENDFRAME;
    public static final Integer DEFAULT_STARTFRAME;
    public static final Integer DEFAULT_STARTTIME;
    public static final Integer DEFAULT_TOTALTIME;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 1)
    public final String audioKey;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer endFrame;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer startFrame;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer startTime;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer totalTime;

    static {
        Integer valueOf = Integer.valueOf(0);
        DEFAULT_STARTFRAME = valueOf;
        DEFAULT_ENDFRAME = valueOf;
        DEFAULT_STARTTIME = valueOf;
        DEFAULT_TOTALTIME = valueOf;
    }

    public AudioEntity(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this(str, num, num2, num3, num4, ByteString.EMPTY);
    }

    public AudioEntity(String str, Integer num, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.audioKey = str;
        this.startFrame = num;
        this.endFrame = num2;
        this.startTime = num3;
        this.totalTime = num4;
    }

    public AudioEntity$Builder newBuilder() {
        Message$Builder audioEntity$Builder = new AudioEntity$Builder();
        audioEntity$Builder.audioKey = this.audioKey;
        audioEntity$Builder.startFrame = this.startFrame;
        audioEntity$Builder.endFrame = this.endFrame;
        audioEntity$Builder.startTime = this.startTime;
        audioEntity$Builder.totalTime = this.totalTime;
        audioEntity$Builder.addUnknownFields(unknownFields());
        return audioEntity$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioEntity)) {
            return false;
        }
        AudioEntity audioEntity = (AudioEntity) obj;
        if (!unknownFields().equals(audioEntity.unknownFields()) || !Internal.equals(this.audioKey, audioEntity.audioKey) || !Internal.equals(this.startFrame, audioEntity.startFrame) || !Internal.equals(this.endFrame, audioEntity.endFrame) || !Internal.equals(this.startTime, audioEntity.startTime) || Internal.equals(this.totalTime, audioEntity.totalTime) == null) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        i = unknownFields().hashCode() * 37;
        String str = this.audioKey;
        int i2 = 0;
        i = (i + (str != null ? str.hashCode() : 0)) * 37;
        Integer num = this.startFrame;
        i = (i + (num != null ? num.hashCode() : 0)) * 37;
        num = this.endFrame;
        i = (i + (num != null ? num.hashCode() : 0)) * 37;
        num = this.startTime;
        i = (i + (num != null ? num.hashCode() : 0)) * 37;
        num = this.totalTime;
        if (num != null) {
            i2 = num.hashCode();
        }
        i += i2;
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.audioKey != null) {
            stringBuilder.append(", audioKey=");
            stringBuilder.append(this.audioKey);
        }
        if (this.startFrame != null) {
            stringBuilder.append(", startFrame=");
            stringBuilder.append(this.startFrame);
        }
        if (this.endFrame != null) {
            stringBuilder.append(", endFrame=");
            stringBuilder.append(this.endFrame);
        }
        if (this.startTime != null) {
            stringBuilder.append(", startTime=");
            stringBuilder.append(this.startTime);
        }
        if (this.totalTime != null) {
            stringBuilder.append(", totalTime=");
            stringBuilder.append(this.totalTime);
        }
        stringBuilder = stringBuilder.replace(0, 2, "AudioEntity{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
