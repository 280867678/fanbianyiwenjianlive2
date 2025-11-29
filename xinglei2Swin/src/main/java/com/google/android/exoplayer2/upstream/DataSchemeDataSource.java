package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.net.URLDecoder;

public final class DataSchemeDataSource implements DataSource {
    public static final String SCHEME_DATA = "data";
    private int bytesRead;
    private byte[] data;
    private DataSpec dataSpec;

    public long open(DataSpec dataSpec) throws IOException {
        this.dataSpec = dataSpec;
        dataSpec = dataSpec.uri;
        String scheme = dataSpec.getScheme();
        if ("data".equals(scheme)) {
            String[] split = Util.split(dataSpec.getSchemeSpecificPart(), ",");
            if (split.length == 2) {
                dataSpec = split[1];
                if (split[0].contains(";base64")) {
                    try {
                        this.data = Base64.decode(dataSpec, 0);
                    } catch (Throwable e) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Error while parsing Base64 encoded string: ");
                        stringBuilder.append(dataSpec);
                        throw new ParserException(stringBuilder.toString(), e);
                    }
                }
                this.data = URLDecoder.decode(dataSpec, "US-ASCII").getBytes();
                return (long) this.data.length;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Unexpected URI format: ");
            stringBuilder2.append(dataSpec);
            throw new ParserException(stringBuilder2.toString());
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Unsupported scheme: ");
        stringBuilder2.append(scheme);
        throw new ParserException(stringBuilder2.toString());
    }

    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return null;
        }
        int length = this.data.length - this.bytesRead;
        if (length == 0) {
            return -1;
        }
        i2 = Math.min(i2, length);
        System.arraycopy(this.data, this.bytesRead, bArr, i, i2);
        this.bytesRead += i2;
        return i2;
    }

    public Uri getUri() {
        DataSpec dataSpec = this.dataSpec;
        return dataSpec != null ? dataSpec.uri : null;
    }

    public void close() throws IOException {
        this.dataSpec = null;
        this.data = null;
    }
}
