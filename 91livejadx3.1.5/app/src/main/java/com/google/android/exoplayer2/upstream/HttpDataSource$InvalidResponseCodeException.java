package com.google.android.exoplayer2.upstream;

import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final int responseCode;

    public HttpDataSource$InvalidResponseCodeException(int i, Map<String, List<String>> map, DataSpec dataSpec) {
        super("Response code: " + i, dataSpec, 1);
        this.responseCode = i;
        this.headerFields = map;
    }
}
