package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;

final class FrameEntity$ProtoAdapter_FrameEntity extends ProtoAdapter<FrameEntity> {
    FrameEntity$ProtoAdapter_FrameEntity() {
        super(FieldEncoding.LENGTH_DELIMITED, FrameEntity.class);
    }

    public int encodedSize(FrameEntity frameEntity) {
        Float f = frameEntity.alpha;
        int i = 0;
        int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
        Layout layout = frameEntity.layout;
        encodedSizeWithTag += layout != null ? Layout.ADAPTER.encodedSizeWithTag(2, layout) : 0;
        Transform transform = frameEntity.transform;
        encodedSizeWithTag += transform != null ? Transform.ADAPTER.encodedSizeWithTag(3, transform) : 0;
        String str = frameEntity.clipPath;
        if (str != null) {
            i = ProtoAdapter.STRING.encodedSizeWithTag(4, str);
        }
        return ((encodedSizeWithTag + i) + ShapeEntity.ADAPTER.asRepeated().encodedSizeWithTag(5, frameEntity.shapes)) + frameEntity.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, FrameEntity frameEntity) throws IOException {
        Float f = frameEntity.alpha;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
        }
        Layout layout = frameEntity.layout;
        if (layout != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, layout);
        }
        Transform transform = frameEntity.transform;
        if (transform != null) {
            Transform.ADAPTER.encodeWithTag(protoWriter, 3, transform);
        }
        String str = frameEntity.clipPath;
        if (str != null) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str);
        }
        ShapeEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, frameEntity.shapes);
        protoWriter.writeBytes(frameEntity.unknownFields());
    }

    public FrameEntity decode(ProtoReader protoReader) throws IOException {
        Message$Builder frameEntity$Builder = new FrameEntity$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return frameEntity$Builder.build();
            } else if (nextTag == 1) {
                frameEntity$Builder.alpha((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 2) {
                frameEntity$Builder.layout((Layout) Layout.ADAPTER.decode(protoReader));
            } else if (nextTag == 3) {
                frameEntity$Builder.transform((Transform) Transform.ADAPTER.decode(protoReader));
            } else if (nextTag == 4) {
                frameEntity$Builder.clipPath((String) ProtoAdapter.STRING.decode(protoReader));
            } else if (nextTag != 5) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                frameEntity$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                frameEntity$Builder.shapes.add(ShapeEntity.ADAPTER.decode(protoReader));
            }
        }
    }

    public FrameEntity redact(FrameEntity frameEntity) {
        frameEntity = frameEntity.newBuilder();
        Layout layout = frameEntity.layout;
        if (layout != null) {
            frameEntity.layout = (Layout) Layout.ADAPTER.redact(layout);
        }
        Transform transform = frameEntity.transform;
        if (transform != null) {
            frameEntity.transform = (Transform) Transform.ADAPTER.redact(transform);
        }
        Internal.redactElements(frameEntity.shapes, ShapeEntity.ADAPTER);
        frameEntity.clearUnknownFields();
        return frameEntity.build();
    }
}
