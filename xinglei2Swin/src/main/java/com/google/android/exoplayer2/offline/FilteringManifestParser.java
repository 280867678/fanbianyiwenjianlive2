package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class FilteringManifestParser<T extends FilterableManifest<T, K>, K> implements ParsingLoadable$Parser<T> {
    private final ParsingLoadable$Parser<T> parser;
    private final List<K> trackKeys;

    public FilteringManifestParser(ParsingLoadable$Parser<T> parsingLoadable$Parser, List<K> list) {
        this.parser = parsingLoadable$Parser;
        this.trackKeys = list;
    }

    public T parse(Uri uri, InputStream inputStream) throws IOException {
        FilterableManifest filterableManifest = (FilterableManifest) this.parser.parse(uri, inputStream);
        inputStream = this.trackKeys;
        if (inputStream != null) {
            return inputStream.isEmpty() != null ? filterableManifest : (FilterableManifest) filterableManifest.copy(this.trackKeys);
        } else {
            return filterableManifest;
        }
    }
}
