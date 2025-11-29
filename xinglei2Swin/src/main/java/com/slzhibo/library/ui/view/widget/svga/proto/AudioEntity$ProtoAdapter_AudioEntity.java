package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class AudioEntity$ProtoAdapter_AudioEntity extends ProtoAdapter<AudioEntity> {
    AudioEntity$ProtoAdapter_AudioEntity() {
        super(FieldEncoding.LENGTH_DELIMITED, AudioEntity.class);
    }

    public int encodedSize(AudioEntity audioEntity) {
        String str = audioEntity.audioKey;
        int i = 0;
        int encodedSizeWithTag = str != null ? ProtoAdapter.STRING.encodedSizeWithTag(1, str) : 0;
        Integer num = audioEntity.startFrame;
        encodedSizeWithTag += num != null ? ProtoAdapter.INT32.encodedSizeWithTag(2, num) : 0;
        num = audioEntity.endFrame;
        encodedSizeWithTag += num != null ? ProtoAdapter.INT32.encodedSizeWithTag(3, num) : 0;
        num = audioEntity.startTime;
        encodedSizeWithTag += num != null ? ProtoAdapter.INT32.encodedSizeWithTag(4, num) : 0;
        num = audioEntity.totalTime;
        if (num != null) {
            i = ProtoAdapter.INT32.encodedSizeWithTag(5, num);
        }
        return (encodedSizeWithTag + i) + audioEntity.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, AudioEntity audioEntity) throws IOException {
        String str = audioEntity.audioKey;
        if (str != null) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
        }
        Integer num = audioEntity.startFrame;
        if (num != null) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num);
        }
        num = audioEntity.endFrame;
        if (num != null) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num);
        }
        num = audioEntity.startTime;
        if (num != null) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, num);
        }
        num = audioEntity.totalTime;
        if (num != null) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, num);
        }
        protoWriter.writeBytes(audioEntity.unknownFields());
    }

    public AudioEntity decode(ProtoReader protoReader) throws IOException {
        Message$Builder audioEntity$Builder = new AudioEntity$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return audioEntity$Builder.build();
            } else if (nextTag == 1) {
                audioEntity$Builder.audioKey((String) ProtoAdapter.STRING.decode(protoReader));
            } else if (nextTag == 2) {
                audioEntity$Builder.startFrame((Integer) ProtoAdapter.INT32.decode(protoReader));
            } else if (nextTag == 3) {
                audioEntity$Builder.endFrame((Integer) ProtoAdapter.INT32.decode(protoReader));
            } else if (nextTag == 4) {
                audioEntity$Builder.startTime((Integer) ProtoAdapter.INT32.decode(protoReader));
            } else if (nextTag != 5) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                audioEntity$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                audioEntity$Builder.totalTime((Integer) ProtoAdapter.INT32.decode(protoReader));
            }
        }
    }

    public AudioEntity redact(AudioEntity audioEntity) {
        audioEntity = audioEntity.newBuilder();
        audioEntity.clearUnknownFields();
        return audioEntity.build();
    }
}
