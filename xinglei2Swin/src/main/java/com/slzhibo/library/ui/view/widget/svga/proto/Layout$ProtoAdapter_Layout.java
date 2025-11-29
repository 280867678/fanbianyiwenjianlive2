package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class Layout$ProtoAdapter_Layout extends ProtoAdapter<Layout> {
    Layout$ProtoAdapter_Layout() {
        super(FieldEncoding.LENGTH_DELIMITED, Layout.class);
    }

    public int encodedSize(Layout layout) {
        Float f = layout.x;
        int i = 0;
        int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
        Float f2 = layout.y;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0;
        f2 = layout.width;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f2) : 0;
        f2 = layout.height;
        if (f2 != null) {
            i = ProtoAdapter.FLOAT.encodedSizeWithTag(4, f2);
        }
        return (encodedSizeWithTag + i) + layout.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, Layout layout) throws IOException {
        Float f = layout.x;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
        }
        f = layout.y;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f);
        }
        f = layout.width;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f);
        }
        f = layout.height;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f);
        }
        protoWriter.writeBytes(layout.unknownFields());
    }

    public Layout decode(ProtoReader protoReader) throws IOException {
        Message$Builder layout$Builder = new Layout$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return layout$Builder.build();
            } else if (nextTag == 1) {
                layout$Builder.x((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 2) {
                layout$Builder.y((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 3) {
                layout$Builder.width((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag != 4) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                layout$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                layout$Builder.height((Float) ProtoAdapter.FLOAT.decode(protoReader));
            }
        }
    }

    public Layout redact(Layout layout) {
        layout = layout.newBuilder();
        layout.clearUnknownFields();
        return layout.build();
    }
}
