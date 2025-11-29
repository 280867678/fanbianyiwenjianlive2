package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.EllipseArgs;
import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs extends ProtoAdapter<EllipseArgs> {
    ShapeEntity$EllipseArgs$ProtoAdapter_EllipseArgs() {
        super(FieldEncoding.LENGTH_DELIMITED, EllipseArgs.class);
    }

    public int encodedSize(EllipseArgs ellipseArgs) {
        Float f = ellipseArgs.x;
        int i = 0;
        int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
        Float f2 = ellipseArgs.y;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0;
        f2 = ellipseArgs.radiusX;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f2) : 0;
        f2 = ellipseArgs.radiusY;
        if (f2 != null) {
            i = ProtoAdapter.FLOAT.encodedSizeWithTag(4, f2);
        }
        return (encodedSizeWithTag + i) + ellipseArgs.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, EllipseArgs ellipseArgs) throws IOException {
        Float f = ellipseArgs.x;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
        }
        f = ellipseArgs.y;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f);
        }
        f = ellipseArgs.radiusX;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f);
        }
        f = ellipseArgs.radiusY;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f);
        }
        protoWriter.writeBytes(ellipseArgs.unknownFields());
    }

    public EllipseArgs decode(ProtoReader protoReader) throws IOException {
        Message$Builder shapeEntity$EllipseArgs$Builder = new ShapeEntity$EllipseArgs$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return shapeEntity$EllipseArgs$Builder.build();
            } else if (nextTag == 1) {
                shapeEntity$EllipseArgs$Builder.x((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 2) {
                shapeEntity$EllipseArgs$Builder.y((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 3) {
                shapeEntity$EllipseArgs$Builder.radiusX((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag != 4) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                shapeEntity$EllipseArgs$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                shapeEntity$EllipseArgs$Builder.radiusY((Float) ProtoAdapter.FLOAT.decode(protoReader));
            }
        }
    }

    public EllipseArgs redact(EllipseArgs ellipseArgs) {
        ellipseArgs = ellipseArgs.newBuilder();
        ellipseArgs.clearUnknownFields();
        return ellipseArgs.build();
    }
}
