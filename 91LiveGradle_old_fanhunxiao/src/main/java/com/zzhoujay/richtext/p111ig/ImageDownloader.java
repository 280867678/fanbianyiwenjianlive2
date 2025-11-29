package com.zzhoujay.richtext.p111ig;

import com.zzhoujay.richtext.callback.BitmapStream;
import java.io.IOException;

/* renamed from: com.zzhoujay.richtext.ig.ImageDownloader */
public interface ImageDownloader {
    BitmapStream download(String str) throws IOException;
}
