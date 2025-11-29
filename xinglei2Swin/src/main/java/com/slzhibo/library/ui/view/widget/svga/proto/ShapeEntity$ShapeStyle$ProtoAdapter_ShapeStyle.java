package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeStyle;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeStyle.RGBAColor;
import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle extends ProtoAdapter<ShapeStyle> {
    ShapeEntity$ShapeStyle$ProtoAdapter_ShapeStyle() {
        super(FieldEncoding.LENGTH_DELIMITED, ShapeStyle.class);
    }

    public int encodedSize(ShapeStyle shapeStyle) {
        RGBAColor rGBAColor = shapeStyle.fill;
        int i = 0;
        int encodedSizeWithTag = rGBAColor != null ? RGBAColor.ADAPTER.encodedSizeWithTag(1, rGBAColor) : 0;
        RGBAColor rGBAColor2 = shapeStyle.stroke;
        encodedSizeWithTag += rGBAColor2 != null ? RGBAColor.ADAPTER.encodedSizeWithTag(2, rGBAColor2) : 0;
        Float f = shapeStyle.strokeWidth;
        encodedSizeWithTag += f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f) : 0;
        ShapeEntity$ShapeStyle$LineCap shapeEntity$ShapeStyle$LineCap = shapeStyle.lineCap;
        encodedSizeWithTag += shapeEntity$ShapeStyle$LineCap != null ? ShapeEntity$ShapeStyle$LineCap.ADAPTER.encodedSizeWithTag(4, shapeEntity$ShapeStyle$LineCap) : 0;
        ShapeEntity$ShapeStyle$LineJoin shapeEntity$ShapeStyle$LineJoin = shapeStyle.lineJoin;
        encodedSizeWithTag += shapeEntity$ShapeStyle$LineJoin != null ? ShapeEntity$ShapeStyle$LineJoin.ADAPTER.encodedSizeWithTag(5, shapeEntity$ShapeStyle$LineJoin) : 0;
        f = shapeStyle.miterLimit;
        encodedSizeWithTag += f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(6, f) : 0;
        f = shapeStyle.lineDashI;
        encodedSizeWithTag += f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(7, f) : 0;
        f = shapeStyle.lineDashII;
        encodedSizeWithTag += f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(8, f) : 0;
        f = shapeStyle.lineDashIII;
        if (f != null) {
            i = ProtoAdapter.FLOAT.encodedSizeWithTag(9, f);
        }
        return (encodedSizeWithTag + i) + shapeStyle.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, ShapeStyle shapeStyle) throws IOException {
        RGBAColor rGBAColor = shapeStyle.fill;
        if (rGBAColor != null) {
            RGBAColor.ADAPTER.encodeWithTag(protoWriter, 1, rGBAColor);
        }
        rGBAColor = shapeStyle.stroke;
        if (rGBAColor != null) {
            RGBAColor.ADAPTER.encodeWithTag(protoWriter, 2, rGBAColor);
        }
        Float f = shapeStyle.strokeWidth;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f);
        }
        ShapeEntity$ShapeStyle$LineCap shapeEntity$ShapeStyle$LineCap = shapeStyle.lineCap;
        if (shapeEntity$ShapeStyle$LineCap != null) {
            ShapeEntity$ShapeStyle$LineCap.ADAPTER.encodeWithTag(protoWriter, 4, shapeEntity$ShapeStyle$LineCap);
        }
        ShapeEntity$ShapeStyle$LineJoin shapeEntity$ShapeStyle$LineJoin = shapeStyle.lineJoin;
        if (shapeEntity$ShapeStyle$LineJoin != null) {
            ShapeEntity$ShapeStyle$LineJoin.ADAPTER.encodeWithTag(protoWriter, 5, shapeEntity$ShapeStyle$LineJoin);
        }
        f = shapeStyle.miterLimit;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, f);
        }
        f = shapeStyle.lineDashI;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 7, f);
        }
        f = shapeStyle.lineDashII;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, f);
        }
        f = shapeStyle.lineDashIII;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 9, f);
        }
        protoWriter.writeBytes(shapeStyle.unknownFields());
    }

    public ShapeStyle decode(ProtoReader protoReader) throws IOException {
        Message$Builder shapeEntity$ShapeStyle$Builder = new ShapeEntity$ShapeStyle$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag != -1) {
                switch (nextTag) {
                    case 1:
                        shapeEntity$ShapeStyle$Builder.fill((RGBAColor) RGBAColor.ADAPTER.decode(protoReader));
                        break;
                    case 2:
                        shapeEntity$ShapeStyle$Builder.stroke((RGBAColor) RGBAColor.ADAPTER.decode(protoReader));
                        break;
                    case 3:
                        shapeEntity$ShapeStyle$Builder.strokeWidth((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 4:
                        try {
                            shapeEntity$ShapeStyle$Builder.lineCap((ShapeEntity$ShapeStyle$LineCap) ShapeEntity$ShapeStyle$LineCap.ADAPTER.decode(protoReader));
                            break;
                        } catch (EnumConstantNotFoundException e) {
                            shapeEntity$ShapeStyle$Builder.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf((long) e.value));
                            break;
                        }
                    case 5:
                        try {
                            shapeEntity$ShapeStyle$Builder.lineJoin((ShapeEntity$ShapeStyle$LineJoin) ShapeEntity$ShapeStyle$LineJoin.ADAPTER.decode(protoReader));
                            break;
                        } catch (EnumConstantNotFoundException e2) {
                            shapeEntity$ShapeStyle$Builder.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf((long) e2.value));
                            break;
                        }
                    case 6:
                        shapeEntity$ShapeStyle$Builder.miterLimit((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 7:
                        shapeEntity$ShapeStyle$Builder.lineDashI((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 8:
                        shapeEntity$ShapeStyle$Builder.lineDashII((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 9:
                        shapeEntity$ShapeStyle$Builder.lineDashIII((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    default:
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        shapeEntity$ShapeStyle$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        break;
                }
            }
            protoReader.endMessage(beginMessage);
            return shapeEntity$ShapeStyle$Builder.build();
        }
    }

    public ShapeStyle redact(ShapeStyle shapeStyle) {
        shapeStyle = shapeStyle.newBuilder();
        RGBAColor rGBAColor = shapeStyle.fill;
        if (rGBAColor != null) {
            shapeStyle.fill = (RGBAColor) RGBAColor.ADAPTER.redact(rGBAColor);
        }
        rGBAColor = shapeStyle.stroke;
        if (rGBAColor != null) {
            shapeStyle.stroke = (RGBAColor) RGBAColor.ADAPTER.redact(rGBAColor);
        }
        shapeStyle.clearUnknownFields();
        return shapeStyle.build();
    }
}
