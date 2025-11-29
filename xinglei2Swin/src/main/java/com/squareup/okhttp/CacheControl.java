package com.squareup.okhttp;

import com.squareup.okhttp.internal.http.HeaderParser;
import kotlin.text.Typography;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;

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
        Headers headers2 = headers;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        boolean z3 = false;
        boolean z4 = false;
        int i4 = -1;
        int i5 = -1;
        boolean z5 = false;
        while (i < headers.size()) {
            if (headers2.name(i).equalsIgnoreCase("Cache-Control") || headers2.name(i).equalsIgnoreCase(HttpHeaders.PRAGMA)) {
                String value = headers2.value(i);
                boolean z6 = z5;
                int i6 = i5;
                i5 = i4;
                boolean z7 = z4;
                z4 = z3;
                int i7 = i3;
                i3 = i2;
                boolean z8 = z2;
                z2 = z;
                int skipUntil;
                for (int i8 = 0; i8 < value.length(); i8 = skipUntil) {
                    String trim;
                    skipUntil = HeaderParser.skipUntil(value, i8, "=,;");
                    String trim2 = value.substring(i8, skipUntil).trim();
                    if (!(skipUntil == value.length() || value.charAt(skipUntil) == ',')) {
                        if (value.charAt(skipUntil) != ';') {
                            int skipWhitespace = HeaderParser.skipWhitespace(value, skipUntil + 1);
                            if (skipWhitespace >= value.length() || value.charAt(skipWhitespace) != Typography.quote) {
                                skipUntil = HeaderParser.skipUntil(value, skipWhitespace, ",;");
                                trim = value.substring(skipWhitespace, skipUntil).trim();
                            } else {
                                skipWhitespace++;
                                skipUntil = HeaderParser.skipUntil(value, skipWhitespace, "\"");
                                trim = value.substring(skipWhitespace, skipUntil);
                                skipUntil++;
                            }
                            if (HttpHeaderValues.NO_CACHE.equalsIgnoreCase(trim2)) {
                                z2 = true;
                            } else if ("no-store".equalsIgnoreCase(trim2)) {
                                z8 = true;
                            } else if ("max-age".equalsIgnoreCase(trim2)) {
                                i3 = HeaderParser.parseSeconds(trim);
                            } else if ("s-maxage".equalsIgnoreCase(trim2)) {
                                i7 = HeaderParser.parseSeconds(trim);
                            } else if ("public".equalsIgnoreCase(trim2)) {
                                z4 = true;
                            } else if ("must-revalidate".equalsIgnoreCase(trim2)) {
                                z7 = true;
                            } else if ("max-stale".equalsIgnoreCase(trim2)) {
                                i5 = HeaderParser.parseSeconds(trim);
                            } else if ("min-fresh".equalsIgnoreCase(trim2)) {
                                i6 = HeaderParser.parseSeconds(trim);
                            } else if ("only-if-cached".equalsIgnoreCase(trim2)) {
                                z6 = true;
                            }
                        }
                    }
                    skipUntil++;
                    trim = null;
                    if (HttpHeaderValues.NO_CACHE.equalsIgnoreCase(trim2)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(trim2)) {
                        z8 = true;
                    } else if ("max-age".equalsIgnoreCase(trim2)) {
                        i3 = HeaderParser.parseSeconds(trim);
                    } else if ("s-maxage".equalsIgnoreCase(trim2)) {
                        i7 = HeaderParser.parseSeconds(trim);
                    } else if ("public".equalsIgnoreCase(trim2)) {
                        z4 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(trim2)) {
                        z7 = true;
                    } else if ("max-stale".equalsIgnoreCase(trim2)) {
                        i5 = HeaderParser.parseSeconds(trim);
                    } else if ("min-fresh".equalsIgnoreCase(trim2)) {
                        i6 = HeaderParser.parseSeconds(trim);
                    } else if ("only-if-cached".equalsIgnoreCase(trim2)) {
                        z6 = true;
                    }
                }
                z = z2;
                z2 = z8;
                i2 = i3;
                i3 = i7;
                z3 = z4;
                z4 = z7;
                i4 = i5;
                i5 = i6;
                z5 = z6;
            }
            i++;
        }
        return new CacheControl(z, z2, i2, i3, z3, z4, i4, i5, z5);
    }
}
