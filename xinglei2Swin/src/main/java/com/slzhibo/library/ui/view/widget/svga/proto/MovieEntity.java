package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField.Label;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

public final class MovieEntity extends Message<MovieEntity, MovieEntity$Builder> {
    public static final ProtoAdapter<MovieEntity> ADAPTER = new MovieEntity$ProtoAdapter_MovieEntity();
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity#ADAPTER", label = Label.REPEATED, tag = 5)
    public final List<AudioEntity> audios;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#BYTES", keyAdapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, ByteString> images;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.MovieParams#ADAPTER", tag = 2)
    public final MovieParams params;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity#ADAPTER", label = Label.REPEATED, tag = 4)
    public final List<SpriteEntity> sprites;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 1)
    public final String version;

    public MovieEntity(String str, MovieParams movieParams, Map<String, ByteString> map, List<SpriteEntity> list, List<AudioEntity> list2) {
        this(str, movieParams, map, list, list2, ByteString.EMPTY);
    }

    public MovieEntity(String str, MovieParams movieParams, Map<String, ByteString> map, List<SpriteEntity> list, List<AudioEntity> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = str;
        this.params = movieParams;
        this.images = Internal.immutableCopyOf("images", map);
        this.sprites = Internal.immutableCopyOf("sprites", list);
        this.audios = Internal.immutableCopyOf("audios", list2);
    }

    public MovieEntity$Builder newBuilder() {
        Message$Builder movieEntity$Builder = new MovieEntity$Builder();
        movieEntity$Builder.version = this.version;
        movieEntity$Builder.params = this.params;
        movieEntity$Builder.images = Internal.copyOf("images", this.images);
        movieEntity$Builder.sprites = Internal.copyOf("sprites", this.sprites);
        movieEntity$Builder.audios = Internal.copyOf("audios", this.audios);
        movieEntity$Builder.addUnknownFields(unknownFields());
        return movieEntity$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieEntity)) {
            return false;
        }
        MovieEntity movieEntity = (MovieEntity) obj;
        if (!unknownFields().equals(movieEntity.unknownFields()) || !Internal.equals(this.version, movieEntity.version) || !Internal.equals(this.params, movieEntity.params) || !this.images.equals(movieEntity.images) || !this.sprites.equals(movieEntity.sprites) || this.audios.equals(movieEntity.audios) == null) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        i = unknownFields().hashCode() * 37;
        String str = this.version;
        int i2 = 0;
        i = (i + (str != null ? str.hashCode() : 0)) * 37;
        MovieParams movieParams = this.params;
        if (movieParams != null) {
            i2 = movieParams.hashCode();
        }
        i = ((((((i + i2) * 37) + this.images.hashCode()) * 37) + this.sprites.hashCode()) * 37) + this.audios.hashCode();
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.version != null) {
            stringBuilder.append(", version=");
            stringBuilder.append(this.version);
        }
        if (this.params != null) {
            stringBuilder.append(", params=");
            stringBuilder.append(this.params);
        }
        if (!this.images.isEmpty()) {
            stringBuilder.append(", images=");
            stringBuilder.append(this.images);
        }
        if (!this.sprites.isEmpty()) {
            stringBuilder.append(", sprites=");
            stringBuilder.append(this.sprites);
        }
        if (!this.audios.isEmpty()) {
            stringBuilder.append(", audios=");
            stringBuilder.append(this.audios);
        }
        stringBuilder = stringBuilder.replace(0, 2, "MovieEntity{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
