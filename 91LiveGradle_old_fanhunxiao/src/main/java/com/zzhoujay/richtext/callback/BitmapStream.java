package com.zzhoujay.richtext.callback;

import java.io.IOException;
import java.io.InputStream;

public interface BitmapStream extends Closeable {
    InputStream getInputStream() throws IOException;
}
