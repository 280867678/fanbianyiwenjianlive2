package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public class HttpDataSource$HttpDataSourceException extends IOException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final DataSpec dataSpec;
    public final int type;

    public HttpDataSource$HttpDataSourceException(DataSpec dataSpec2, int i) {
        this.dataSpec = dataSpec2;
        this.type = i;
    }

    public HttpDataSource$HttpDataSourceException(String str, DataSpec dataSpec2, int i) {
        super(str);
        this.dataSpec = dataSpec2;
        this.type = i;
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, DataSpec dataSpec2, int i) {
        super(iOException);
        this.dataSpec = dataSpec2;
        this.type = i;
    }

    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, DataSpec dataSpec2, int i) {
        super(str, iOException);
        this.dataSpec = dataSpec2;
        this.type = i;
    }
}
