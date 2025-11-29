package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;

final class SpriteEntity$ProtoAdapter_SpriteEntity extends ProtoAdapter<SpriteEntity> {
    SpriteEntity$ProtoAdapter_SpriteEntity() {
        super(FieldEncoding.LENGTH_DELIMITED, SpriteEntity.class);
    }

    public int encodedSize(SpriteEntity spriteEntity) {
        String str = spriteEntity.imageKey;
        int i = 0;
        int encodedSizeWithTag = (str != null ? ProtoAdapter.STRING.encodedSizeWithTag(1, str) : 0) + FrameEntity.ADAPTER.asRepeated().encodedSizeWithTag(2, spriteEntity.frames);
        String str2 = spriteEntity.matteKey;
        if (str2 != null) {
            i = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
        }
        return (encodedSizeWithTag + i) + spriteEntity.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, SpriteEntity spriteEntity) throws IOException {
        String str = spriteEntity.imageKey;
        if (str != null) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
        }
        FrameEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, spriteEntity.frames);
        str = spriteEntity.matteKey;
        if (str != null) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str);
        }
        protoWriter.writeBytes(spriteEntity.unknownFields());
    }

    public SpriteEntity decode(ProtoReader protoReader) throws IOException {
        Message$Builder spriteEntity$Builder = new SpriteEntity$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return spriteEntity$Builder.build();
            } else if (nextTag == 1) {
                spriteEntity$Builder.imageKey((String) ProtoAdapter.STRING.decode(protoReader));
            } else if (nextTag == 2) {
                spriteEntity$Builder.frames.add(FrameEntity.ADAPTER.decode(protoReader));
            } else if (nextTag != 3) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                spriteEntity$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                spriteEntity$Builder.matteKey((String) ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    public SpriteEntity redact(SpriteEntity spriteEntity) {
        spriteEntity = spriteEntity.newBuilder();
        Internal.redactElements(spriteEntity.frames, FrameEntity.ADAPTER);
        spriteEntity.clearUnknownFields();
        return spriteEntity.build();
    }
}
