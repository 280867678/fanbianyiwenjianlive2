package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeArgs;
import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs extends ProtoAdapter<ShapeArgs> {
    ShapeEntity$ShapeArgs$ProtoAdapter_ShapeArgs() {
        super(FieldEncoding.LENGTH_DELIMITED, ShapeArgs.class);
    }

    public int encodedSize(ShapeArgs shapeArgs) {
        String str = shapeArgs.d;
        return (str != null ? ProtoAdapter.STRING.encodedSizeWithTag(1, str) : 0) + shapeArgs.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, ShapeArgs shapeArgs) throws IOException {
        String str = shapeArgs.d;
        if (str != null) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
        }
        protoWriter.writeBytes(shapeArgs.unknownFields());
    }

    public ShapeArgs decode(ProtoReader protoReader) throws IOException {
        Message$Builder shapeEntity$ShapeArgs$Builder = new ShapeEntity$ShapeArgs$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return shapeEntity$ShapeArgs$Builder.build();
            } else if (nextTag != 1) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                shapeEntity$ShapeArgs$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                shapeEntity$ShapeArgs$Builder.d((String) ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    public ShapeArgs redact(ShapeArgs shapeArgs) {
        shapeArgs = shapeArgs.newBuilder();
        shapeArgs.clearUnknownFields();
        return shapeArgs.build();
    }
}
