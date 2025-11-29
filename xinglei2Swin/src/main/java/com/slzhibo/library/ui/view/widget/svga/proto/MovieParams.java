package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import okio.ByteString;

public final class MovieParams extends Message<MovieParams, MovieParams$Builder> {
    public static final ProtoAdapter<MovieParams> ADAPTER = new MovieParams$ProtoAdapter_MovieParams();
    public static final Integer DEFAULT_FPS;
    public static final Integer DEFAULT_FRAMES;
    public static final Float DEFAULT_VIEWBOXHEIGHT;
    public static final Float DEFAULT_VIEWBOXWIDTH;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer fps;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer frames;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float viewBoxHeight;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float viewBoxWidth;

    static {
        Float valueOf = Float.valueOf(0.0f);
        DEFAULT_VIEWBOXWIDTH = valueOf;
        DEFAULT_VIEWBOXHEIGHT = valueOf;
        Integer valueOf2 = Integer.valueOf(0);
        DEFAULT_FPS = valueOf2;
        DEFAULT_FRAMES = valueOf2;
    }

    public MovieParams(Float f, Float f2, Integer num, Integer num2) {
        this(f, f2, num, num2, ByteString.EMPTY);
    }

    public MovieParams(Float f, Float f2, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.viewBoxWidth = f;
        this.viewBoxHeight = f2;
        this.fps = num;
        this.frames = num2;
    }

    public MovieParams$Builder newBuilder() {
        Message$Builder movieParams$Builder = new MovieParams$Builder();
        movieParams$Builder.viewBoxWidth = this.viewBoxWidth;
        movieParams$Builder.viewBoxHeight = this.viewBoxHeight;
        movieParams$Builder.fps = this.fps;
        movieParams$Builder.frames = this.frames;
        movieParams$Builder.addUnknownFields(unknownFields());
        return movieParams$Builder;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieParams)) {
            return false;
        }
        MovieParams movieParams = (MovieParams) obj;
        if (!unknownFields().equals(movieParams.unknownFields()) || !Internal.equals(this.viewBoxWidth, movieParams.viewBoxWidth) || !Internal.equals(this.viewBoxHeight, movieParams.viewBoxHeight) || !Internal.equals(this.fps, movieParams.fps) || Internal.equals(this.frames, movieParams.frames) == null) {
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
        Float f = this.viewBoxWidth;
        int i2 = 0;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        f = this.viewBoxHeight;
        i = (i + (f != null ? f.hashCode() : 0)) * 37;
        Integer num = this.fps;
        i = (i + (num != null ? num.hashCode() : 0)) * 37;
        num = this.frames;
        if (num != null) {
            i2 = num.hashCode();
        }
        i += i2;
        this.hashCode = i;
        return i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.viewBoxWidth != null) {
            stringBuilder.append(", viewBoxWidth=");
            stringBuilder.append(this.viewBoxWidth);
        }
        if (this.viewBoxHeight != null) {
            stringBuilder.append(", viewBoxHeight=");
            stringBuilder.append(this.viewBoxHeight);
        }
        if (this.fps != null) {
            stringBuilder.append(", fps=");
            stringBuilder.append(this.fps);
        }
        if (this.frames != null) {
            stringBuilder.append(", frames=");
            stringBuilder.append(this.frames);
        }
        stringBuilder = stringBuilder.replace(0, 2, "MovieParams{");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
