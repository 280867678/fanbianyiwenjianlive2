package com.facebook.soloader;

import android.content.Context;
import java.io.IOException;

public final class ExoSoSource extends UnpackingSoSource {
    public ExoSoSource(Context context, String str) {
        super(context, str);
    }

    protected UnpackingSoSource$Unpacker makeUnpacker() throws IOException {
        return new ExoSoSource$ExoUnpacker(this, this);
    }
}
