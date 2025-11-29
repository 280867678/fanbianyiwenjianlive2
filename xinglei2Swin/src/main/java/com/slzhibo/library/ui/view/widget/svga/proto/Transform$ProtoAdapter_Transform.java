package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class Transform$ProtoAdapter_Transform extends ProtoAdapter<Transform> {
    Transform$ProtoAdapter_Transform() {
        super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
    }

    public int encodedSize(Transform transform) {
        Float f = transform.a;
        int i = 0;
        int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
        Float f2 = transform.b;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0;
        f2 = transform.c;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f2) : 0;
        f2 = transform.d;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, f2) : 0;
        f2 = transform.tx;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, f2) : 0;
        f2 = transform.ty;
        if (f2 != null) {
            i = ProtoAdapter.FLOAT.encodedSizeWithTag(6, f2);
        }
        return (encodedSizeWithTag + i) + transform.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, Transform transform) throws IOException {
        Float f = transform.a;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
        }
        f = transform.b;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f);
        }
        f = transform.c;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f);
        }
        f = transform.d;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f);
        }
        f = transform.tx;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, f);
        }
        f = transform.ty;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, f);
        }
        protoWriter.writeBytes(transform.unknownFields());
    }

    public Transform decode(ProtoReader protoReader) throws IOException {
        Message$Builder transform$Builder = new Transform$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag != -1) {
                switch (nextTag) {
                    case 1:
                        transform$Builder.a((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 2:
                        transform$Builder.b((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 3:
                        transform$Builder.c((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 4:
                        transform$Builder.d((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 5:
                        transform$Builder.tx((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    case 6:
                        transform$Builder.ty((Float) ProtoAdapter.FLOAT.decode(protoReader));
                        break;
                    default:
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        transform$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        break;
                }
            }
            protoReader.endMessage(beginMessage);
            return transform$Builder.build();
        }
    }

    public Transform redact(Transform transform) {
        transform = transform.newBuilder();
        transform.clearUnknownFields();
        return transform.build();
    }
}
