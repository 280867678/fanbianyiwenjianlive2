package com.squareup.okhttp;

import com.squareup.okhttp.internal.http.HeaderParser;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;

/* loaded from: classes12.dex */
public final class CacheControl {
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, int i3, int i4, boolean z5) {
        this.noCache = z;
        this.noStore = z2;
        this.maxAgeSeconds = i;
        this.sMaxAgeSeconds = i2;
        this.isPublic = z3;
        this.mustRevalidate = z4;
        this.maxStaleSeconds = i3;
        this.minFreshSeconds = i4;
        this.onlyIfCached = z5;
    }

    public boolean noCache() {
        return this.noCache;
    }

    public boolean noStore() {
        return this.noStore;
    }

    public int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public boolean isPublic() {
        return this.isPublic;
    }

    public boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public static CacheControl parse(Headers headers) {
        String str;
        boolean z = false;
        boolean z2 = false;
        int i = -1;
        int i2 = -1;
        boolean z3 = false;
        boolean z4 = false;
        int i3 = -1;
        int i4 = -1;
        boolean z5 = false;
        for (int i5 = 0; i5 < headers.size(); i5++) {
            if (headers.name(i5).equalsIgnoreCase("Cache-Control") || headers.name(i5).equalsIgnoreCase(HttpHeaders.PRAGMA)) {
                String value = headers.value(i5);
                boolean z6 = z5;
                int i6 = i4;
                int i7 = i3;
                boolean z7 = z4;
                boolean z8 = z3;
                int i8 = i2;
                int i9 = i;
                boolean z9 = z2;
                boolean z10 = z;
                int i10 = 0;
                while (i10 < value.length()) {
                    int skipUntil = HeaderParser.skipUntil(value, i10, "=,;");
                    String trim = value.substring(i10, skipUntil).trim();
                    if (skipUntil == value.length() || value.charAt(skipUntil) == ',' || value.charAt(skipUntil) == ';') {
                        i10 = skipUntil + 1;
                        str = null;
                    } else {
                        int skipWhitespace = HeaderParser.skipWhitespace(value, skipUntil + 1);
                        if (skipWhitespace >= value.length() || value.charAt(skipWhitespace) != '\"') {
                            i10 = HeaderParser.skipUntil(value, skipWhitespace, ",;");
                            str = value.substring(skipWhitespace, i10).trim();
                        } else {
                            int i11 = skipWhitespace + 1;
                            int skipUntil2 = HeaderParser.skipUntil(value, i11, "\"");
                            str = value.substring(i11, skipUntil2);
                            i10 = skipUntil2 + 1;
                        }
                    }
                    if (HttpHeaderValues.NO_CACHE.equalsIgnoreCase(trim)) {
                        z10 = true;
                    } else if ("no-store".equalsIgnoreCase(trim)) {
                        z9 = true;
                    } else if ("max-age".equalsIgnoreCase(trim)) {
                        i9 = HeaderParser.parseSeconds(str);
                    } else if ("s-maxage".equalsIgnoreCase(trim)) {
                        i8 = HeaderParser.parseSeconds(str);
                    } else if ("public".equalsIgnoreCase(trim)) {
                        z8 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(trim)) {
                        z7 = true;
                    } else if ("max-stale".equalsIgnoreCase(trim)) {
                        i7 = HeaderParser.parseSeconds(str);
                    } else if ("min-fresh".equalsIgnoreCase(trim)) {
                        i6 = HeaderParser.parseSeconds(str);
                    } else if ("only-if-cached".equalsIgnoreCase(trim)) {
                        z6 = true;
                    }
                }
                z = z10;
                z2 = z9;
                i = i9;
                i2 = i8;
                z3 = z8;
                z4 = z7;
                i3 = i7;
                i4 = i6;
                z5 = z6;
            }
        }
        return new CacheControl(z, z2, i, i2, z3, z4, i3, i4, z5);
    }
}
