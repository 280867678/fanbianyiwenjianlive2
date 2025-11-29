package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeStyle.RGBAColor;
import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor extends ProtoAdapter<RGBAColor> {
    ShapeEntity$ShapeStyle$RGBAColor$ProtoAdapter_RGBAColor() {
        super(FieldEncoding.LENGTH_DELIMITED, RGBAColor.class);
    }

    public int encodedSize(RGBAColor rGBAColor) {
        Float f = rGBAColor.r;
        int i = 0;
        int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
        Float f2 = rGBAColor.g;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0;
        f2 = rGBAColor.b;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f2) : 0;
        f2 = rGBAColor.a;
        if (f2 != null) {
            i = ProtoAdapter.FLOAT.encodedSizeWithTag(4, f2);
        }
        return (encodedSizeWithTag + i) + rGBAColor.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, RGBAColor rGBAColor) throws IOException {
        Float f = rGBAColor.r;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
        }
        f = rGBAColor.g;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f);
        }
        f = rGBAColor.b;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f);
        }
        f = rGBAColor.a;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f);
        }
        protoWriter.writeBytes(rGBAColor.unknownFields());
    }

    public RGBAColor decode(ProtoReader protoReader) throws IOException {
        Message$Builder shapeEntity$ShapeStyle$RGBAColor$Builder = new ShapeEntity$ShapeStyle$RGBAColor$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return shapeEntity$ShapeStyle$RGBAColor$Builder.build();
            } else if (nextTag == 1) {
                shapeEntity$ShapeStyle$RGBAColor$Builder.r((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 2) {
                shapeEntity$ShapeStyle$RGBAColor$Builder.g((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 3) {
                shapeEntity$ShapeStyle$RGBAColor$Builder.b((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag != 4) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                shapeEntity$ShapeStyle$RGBAColor$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                shapeEntity$ShapeStyle$RGBAColor$Builder.a((Float) ProtoAdapter.FLOAT.decode(protoReader));
            }
        }
    }

    public RGBAColor redact(RGBAColor rGBAColor) {
        rGBAColor = rGBAColor.newBuilder();
        rGBAColor.clearUnknownFields();
        return rGBAColor.build();
    }
}
