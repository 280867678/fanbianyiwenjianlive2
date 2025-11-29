package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;
import java.util.Map;
import okio.ByteString;

final class MovieEntity$ProtoAdapter_MovieEntity extends ProtoAdapter<MovieEntity> {
    private final ProtoAdapter<Map<String, ByteString>> images = ProtoAdapter.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BYTES);

    MovieEntity$ProtoAdapter_MovieEntity() {
        super(FieldEncoding.LENGTH_DELIMITED, MovieEntity.class);
    }

    public int encodedSize(MovieEntity movieEntity) {
        String str = movieEntity.version;
        int i = 0;
        int encodedSizeWithTag = str != null ? ProtoAdapter.STRING.encodedSizeWithTag(1, str) : 0;
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            i = MovieParams.ADAPTER.encodedSizeWithTag(2, movieParams);
        }
        return ((((encodedSizeWithTag + i) + this.images.encodedSizeWithTag(3, movieEntity.images)) + SpriteEntity.ADAPTER.asRepeated().encodedSizeWithTag(4, movieEntity.sprites)) + AudioEntity.ADAPTER.asRepeated().encodedSizeWithTag(5, movieEntity.audios)) + movieEntity.unknownFields().size();
    }

    public void encode(ProtoWriter protoWriter, MovieEntity movieEntity) throws IOException {
        String str = movieEntity.version;
        if (str != null) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
        }
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            MovieParams.ADAPTER.encodeWithTag(protoWriter, 2, movieParams);
        }
        this.images.encodeWithTag(protoWriter, 3, movieEntity.images);
        SpriteEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, movieEntity.sprites);
        AudioEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, movieEntity.audios);
        protoWriter.writeBytes(movieEntity.unknownFields());
    }

    public MovieEntity decode(ProtoReader protoReader) throws IOException {
        Message$Builder movieEntity$Builder = new MovieEntity$Builder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag == -1) {
                protoReader.endMessage(beginMessage);
                return movieEntity$Builder.build();
            } else if (nextTag == 1) {
                movieEntity$Builder.version((String) ProtoAdapter.STRING.decode(protoReader));
            } else if (nextTag == 2) {
                movieEntity$Builder.params((MovieParams) MovieParams.ADAPTER.decode(protoReader));
            } else if (nextTag == 3) {
                movieEntity$Builder.images.putAll((Map) this.images.decode(protoReader));
            } else if (nextTag == 4) {
                movieEntity$Builder.sprites.add(SpriteEntity.ADAPTER.decode(protoReader));
            } else if (nextTag != 5) {
                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                movieEntity$Builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
            } else {
                movieEntity$Builder.audios.add(AudioEntity.ADAPTER.decode(protoReader));
            }
        }
    }

    public MovieEntity redact(MovieEntity movieEntity) {
        movieEntity = movieEntity.newBuilder();
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            movieEntity.params = (MovieParams) MovieParams.ADAPTER.redact(movieParams);
        }
        Internal.redactElements(movieEntity.sprites, SpriteEntity.ADAPTER);
        Internal.redactElements(movieEntity.audios, AudioEntity.ADAPTER);
        movieEntity.clearUnknownFields();
        return movieEntity.build();
    }
}
