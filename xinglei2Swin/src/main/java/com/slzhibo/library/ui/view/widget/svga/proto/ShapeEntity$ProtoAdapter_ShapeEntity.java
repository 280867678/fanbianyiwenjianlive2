package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.EllipseArgs;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.RectArgs;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeArgs;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity.ShapeStyle;
import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class ShapeEntity$ProtoAdapter_ShapeEntity extends ProtoAdapter<ShapeEntity> {
    ShapeEntity$ProtoAdapter_ShapeEntity() {
        super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity.class);
    }

    public int encodedSize(ShapeEntity shapeEntity) {
        ShapeEntity$ShapeType shapeEntity$ShapeType = shapeEntity.type;
        int i = 0;
        int encodedSizeWithTag = shapeEntity$ShapeType != null ? ShapeEntity$ShapeType.ADAPTER.encodedSizeWithTag(1, shapeEntity$ShapeType) : 0;
        ShapeStyle shapeStyle = shapeEntity.styles;
        encodedSizeWithTag += shapeStyle != null ? ShapeStyle.ADAPTER.encodedSizeWithTag(10, shapeStyle) : 0;
        Transform transform = shapeEntity.transform;
        encodedSizeWithTag += transform != null ? Transform.ADAPTER.encodedSizeWithTag(11, transform) : 0;
        ShapeArgs shapeArgs = shapeEntity.shape;
        encodedSizeWithTag += shapeArgs != null ? ShapeArgs.ADAPTER.encodedSizeWithTag(2, shapeArgs) : 0;
        RectArgs rectArgs = shapeEntity.rect;
        encodedSizeWithTag += rectArgs != null ? RectArgs.ADAPTER.encodedSizeWithTag(3, rectArgs) : 0;
        EllipseArgs ellipseArgs = shapeEntity.ellipse;
        if (ellipseArgs != null) {
            i = EllipseArgs.ADAPTER.encodedSizeWithTag(4, ellipseArgs);
        }
        return (encodedSizeWithTag + i) + shapeEntity.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, ShapeEntity shapeEntity) throws IOException {
        ShapeEntity$ShapeType shapeEntity$ShapeType = shapeEntity.type;
        if (shapeEntity$ShapeType != null) {
            ShapeEntity$ShapeType.ADAPTER.encodeWithTag(protoWriter, 1, shapeEntity$ShapeType);
        }
        ShapeStyle shapeStyle = shapeEntity.styles;
        if (shapeStyle != null) {
            ShapeStyle.ADAPTER.encodeWithTag(protoWriter, 10, shapeStyle);
        }
        Transform transform = shapeEntity.transform;
        if (transform != null) {
            Transform.ADAPTER.encodeWithTag(protoWriter, 11, transform);
        }
        ShapeArgs shapeArgs = shapeEntity.shape;
        if (shapeArgs != null) {
            ShapeArgs.ADAPTER.encodeWithTag(protoWriter, 2, shapeArgs);
        }
        RectArgs rectArgs = shapeEntity.rect;
        if (rectArgs != null) {
            RectArgs.ADAPTER.encodeWithTag(protoWriter, 3, rectArgs);
        }
        EllipseArgs ellipseArgs = shapeEntity.ellipse;
        if (ellipseArgs != null) {
            EllipseArgs.ADAPTER.encodeWithTag(protoWriter, 4, ellipseArgs);
        }
        protoWriter.writeBytes(shapeEntity.unknownFields());
    }

    public ShapeEntity decode(ProtoReader protoReader) throws IOException {
        Message$Builder shapeEntity$Builder = new ShapeEntity$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return shapeEntity$Builder.build();
            } else if (nextTag == 1) {
                try {
                    shapeEntity$Builder.type((ShapeEntity$ShapeType) ShapeEntity$ShapeType.ADAPTER.decode(protoReader));
                } catch (EnumConstantNotFoundException e) {
                    shapeEntity$Builder.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf((long) e.value));
                }
            } else if (nextTag == 2) {
                shapeEntity$Builder.shape((ShapeArgs) ShapeArgs.ADAPTER.decode(protoReader));
            } else if (nextTag == 3) {
                shapeEntity$Builder.rect((RectArgs) RectArgs.ADAPTER.decode(protoReader));
            } else if (nextTag == 4) {
                shapeEntity$Builder.ellipse((EllipseArgs) EllipseArgs.ADAPTER.decode(protoReader));
            } else if (nextTag == 10) {
                shapeEntity$Builder.styles((ShapeStyle) ShapeStyle.ADAPTER.decode(protoReader));
            } else if (nextTag != 11) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                shapeEntity$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                shapeEntity$Builder.transform((Transform) Transform.ADAPTER.decode(protoReader));
            }
        }
    }

    public ShapeEntity redact(ShapeEntity shapeEntity) {
        shapeEntity = shapeEntity.newBuilder();
        ShapeStyle shapeStyle = shapeEntity.styles;
        if (shapeStyle != null) {
            shapeEntity.styles = (ShapeStyle) ShapeStyle.ADAPTER.redact(shapeStyle);
        }
        Transform transform = shapeEntity.transform;
        if (transform != null) {
            shapeEntity.transform = (Transform) Transform.ADAPTER.redact(transform);
        }
        ShapeArgs shapeArgs = shapeEntity.shape;
        if (shapeArgs != null) {
            shapeEntity.shape = (ShapeArgs) ShapeArgs.ADAPTER.redact(shapeArgs);
        }
        RectArgs rectArgs = shapeEntity.rect;
        if (rectArgs != null) {
            shapeEntity.rect = (RectArgs) RectArgs.ADAPTER.redact(rectArgs);
        }
        EllipseArgs ellipseArgs = shapeEntity.ellipse;
        if (ellipseArgs != null) {
            shapeEntity.ellipse = (EllipseArgs) EllipseArgs.ADAPTER.redact(ellipseArgs);
        }
        shapeEntity.clearUnknownFields();
        return shapeEntity.build();
    }
}
