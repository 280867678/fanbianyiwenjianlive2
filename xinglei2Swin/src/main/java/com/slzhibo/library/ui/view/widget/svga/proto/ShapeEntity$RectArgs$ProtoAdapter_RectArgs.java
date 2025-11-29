package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.RectArgs;
import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class ShapeEntity$RectArgs$ProtoAdapter_RectArgs extends ProtoAdapter<RectArgs> {
    ShapeEntity$RectArgs$ProtoAdapter_RectArgs() {
        super(FieldEncoding.LENGTH_DELIMITED, RectArgs.class);
    }

    public int encodedSize(RectArgs rectArgs) {
        Float f = rectArgs.x;
        int i = 0;
        int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
        Float f2 = rectArgs.y;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0;
        f2 = rectArgs.width;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f2) : 0;
        f2 = rectArgs.height;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, f2) : 0;
        f2 = rectArgs.cornerRadius;
        if (f2 != null) {
            i = ProtoAdapter.FLOAT.encodedSizeWithTag(5, f2);
        }
        return (encodedSizeWithTag + i) + rectArgs.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, RectArgs rectArgs) throws IOException {
        Float f = rectArgs.x;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
        }
        f = rectArgs.y;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f);
        }
        f = rectArgs.width;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f);
        }
        f = rectArgs.height;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f);
        }
        f = rectArgs.cornerRadius;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, f);
        }
        protoWriter.writeBytes(rectArgs.unknownFields());
    }

    public RectArgs decode(ProtoReader protoReader) throws IOException {
        Message$Builder shapeEntity$RectArgs$Builder = new ShapeEntity$RectArgs$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return shapeEntity$RectArgs$Builder.build();
            } else if (nextTag == 1) {
                shapeEntity$RectArgs$Builder.x((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 2) {
                shapeEntity$RectArgs$Builder.y((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 3) {
                shapeEntity$RectArgs$Builder.width((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 4) {
                shapeEntity$RectArgs$Builder.height((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag != 5) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                shapeEntity$RectArgs$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                shapeEntity$RectArgs$Builder.cornerRadius((Float) ProtoAdapter.FLOAT.decode(protoReader));
            }
        }
    }

    public RectArgs redact(RectArgs rectArgs) {
        rectArgs = rectArgs.newBuilder();
        rectArgs.clearUnknownFields();
        return rectArgs.build();
    }
}
