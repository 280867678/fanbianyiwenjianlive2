package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import java.io.IOException;

final class MovieParams$ProtoAdapter_MovieParams extends ProtoAdapter<MovieParams> {
    MovieParams$ProtoAdapter_MovieParams() {
        super(FieldEncoding.LENGTH_DELIMITED, MovieParams.class);
    }

    public int encodedSize(MovieParams movieParams) {
        Float f = movieParams.viewBoxWidth;
        int i = 0;
        int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
        Float f2 = movieParams.viewBoxHeight;
        encodedSizeWithTag += f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0;
        Integer num = movieParams.fps;
        encodedSizeWithTag += num != null ? ProtoAdapter.INT32.encodedSizeWithTag(3, num) : 0;
        num = movieParams.frames;
        if (num != null) {
            i = ProtoAdapter.INT32.encodedSizeWithTag(4, num);
        }
        return (encodedSizeWithTag + i) + movieParams.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, MovieParams movieParams) throws IOException {
        Float f = movieParams.viewBoxWidth;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
        }
        f = movieParams.viewBoxHeight;
        if (f != null) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f);
        }
        Integer num = movieParams.fps;
        if (num != null) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num);
        }
        num = movieParams.frames;
        if (num != null) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, num);
        }
        protoWriter.writeBytes(movieParams.unknownFields());
    }

    public MovieParams decode(ProtoReader protoReader) throws IOException {
        Message$Builder movieParams$Builder = new MovieParams$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return movieParams$Builder.build();
            } else if (nextTag == 1) {
                movieParams$Builder.viewBoxWidth((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 2) {
                movieParams$Builder.viewBoxHeight((Float) ProtoAdapter.FLOAT.decode(protoReader));
            } else if (nextTag == 3) {
                movieParams$Builder.fps((Integer) ProtoAdapter.INT32.decode(protoReader));
            } else if (nextTag != 4) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                movieParams$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                movieParams$Builder.frames((Integer) ProtoAdapter.INT32.decode(protoReader));
            }
        }
    }

    public MovieParams redact(MovieParams movieParams) {
        movieParams = movieParams.newBuilder();
        movieParams.clearUnknownFields();
        return movieParams.build();
    }
}
