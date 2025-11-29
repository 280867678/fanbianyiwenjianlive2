package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Util;
import java.io.Closeable;
import java.io.IOException;

public final class ParsingLoadable<T> implements Loader$Loadable {
    private volatile long bytesLoaded;
    private final DataSource dataSource;
    public final DataSpec dataSpec;
    private final ParsingLoadable$Parser<? extends T> parser;
    private volatile T result;
    public final int type;

    public final void cancelLoad() {
    }

    public static <T> T load(DataSource dataSource, ParsingLoadable$Parser<? extends T> parsingLoadable$Parser, Uri uri) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(dataSource, uri, 0, (ParsingLoadable$Parser) parsingLoadable$Parser);
        parsingLoadable.load();
        return parsingLoadable.getResult();
    }

    public ParsingLoadable(DataSource dataSource, Uri uri, int i, ParsingLoadable$Parser<? extends T> parsingLoadable$Parser) {
        this(dataSource, new DataSpec(uri, 3), i, (ParsingLoadable$Parser) parsingLoadable$Parser);
    }

    public ParsingLoadable(DataSource dataSource, DataSpec dataSpec, int i, ParsingLoadable$Parser<? extends T> parsingLoadable$Parser) {
        this.dataSource = dataSource;
        this.dataSpec = dataSpec;
        this.type = i;
        this.parser = parsingLoadable$Parser;
    }

    public final T getResult() {
        return this.result;
    }

    public long bytesLoaded() {
        return this.bytesLoaded;
    }

    public final void load() throws IOException {
        Closeable dataSourceInputStream = new DataSourceInputStream(this.dataSource, this.dataSpec);
        try {
            dataSourceInputStream.open();
            this.result = this.parser.parse(this.dataSource.getUri(), dataSourceInputStream);
        } finally {
            this.bytesLoaded = dataSourceInputStream.bytesRead();
            Util.closeQuietly(dataSourceInputStream);
        }
    }
}
