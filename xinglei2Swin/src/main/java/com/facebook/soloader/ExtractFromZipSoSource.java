package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.IOException;

public class ExtractFromZipSoSource extends UnpackingSoSource {
    protected final File mZipFileName;
    protected final String mZipSearchPattern;

    public ExtractFromZipSoSource(Context context, String str, File file, String str2) {
        super(context, str);
        this.mZipFileName = file;
        this.mZipSearchPattern = str2;
    }

    protected UnpackingSoSource$Unpacker makeUnpacker() throws IOException {
        return new ExtractFromZipSoSource$ZipUnpacker(this, this);
    }
}
