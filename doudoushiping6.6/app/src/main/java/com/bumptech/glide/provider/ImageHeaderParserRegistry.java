package com.bumptech.glide.provider;

import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class ImageHeaderParserRegistry {
    private final List<ImageHeaderParser> parsers = new ArrayList();

    @AbstractC0208af
    public synchronized List<ImageHeaderParser> getParsers() {
        return this.parsers;
    }

    public synchronized void add(@AbstractC0208af ImageHeaderParser imageHeaderParser) {
        this.parsers.add(imageHeaderParser);
    }
}
