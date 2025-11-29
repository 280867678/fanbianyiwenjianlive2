package com.squareup.okhttp.internal.http;

import com.slzhibo.library.utils.DateUtils;
import com.squareup.okhttp.CacheControl;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.Response.Builder;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.http.HttpHeaders;

public final class CacheStrategy {
    public final Response cacheResponse;
    public final Request networkRequest;

    public static class Factory {
        private int ageSeconds = -1;
        final Response cacheResponse;
        private String etag;
        private Date expires;
        private Date lastModified;
        private String lastModifiedString;
        final long nowMillis;
        private long receivedResponseMillis;
        final Request request;
        private long sentRequestMillis;
        private Date servedDate;
        private String servedDateString;

        public Factory(long j, Request request, Response response) {
            this.nowMillis = j;
            this.request = request;
            this.cacheResponse = response;
            if (response != null) {
                for (j = null; j < response.headers().size(); j++) {
                    String name = response.headers().name(j);
                    request = response.headers().value(j);
                    if ("Date".equalsIgnoreCase(name)) {
                        this.servedDate = HttpDate.parse(request);
                        this.servedDateString = request;
                    } else if ("Expires".equalsIgnoreCase(name)) {
                        this.expires = HttpDate.parse(request);
                    } else if ("Last-Modified".equalsIgnoreCase(name)) {
                        this.lastModified = HttpDate.parse(request);
                        this.lastModifiedString = request;
                    } else if ("ETag".equalsIgnoreCase(name)) {
                        this.etag = request;
                    } else if (HttpHeaders.AGE.equalsIgnoreCase(name)) {
                        this.ageSeconds = HeaderParser.parseSeconds(request);
                    } else if (OkHeaders.SENT_MILLIS.equalsIgnoreCase(name)) {
                        this.sentRequestMillis = Long.parseLong(request);
                    } else if (OkHeaders.RECEIVED_MILLIS.equalsIgnoreCase(name)) {
                        this.receivedResponseMillis = Long.parseLong(request);
                    }
                }
            }
        }

        public CacheStrategy get() {
            CacheStrategy candidate = getCandidate();
            return (candidate.networkRequest == null || !this.request.cacheControl().onlyIfCached()) ? candidate : new CacheStrategy(null, null);
        }

        private CacheStrategy getCandidate() {
            if (this.cacheResponse == null) {
                return new CacheStrategy(this.request, null);
            }
            if (this.request.isHttps() && this.cacheResponse.handshake() == null) {
                return new CacheStrategy(this.request, null);
            }
            if (!CacheStrategy.isCacheable(this.cacheResponse, this.request)) {
                return new CacheStrategy(this.request, null);
            }
            CacheControl cacheControl = this.request.cacheControl();
            if (!cacheControl.noCache()) {
                if (!hasConditions(this.request)) {
                    long cacheResponseAge = cacheResponseAge();
                    long computeFreshnessLifetime = computeFreshnessLifetime();
                    if (cacheControl.maxAgeSeconds() != -1) {
                        computeFreshnessLifetime = Math.min(computeFreshnessLifetime, TimeUnit.SECONDS.toMillis((long) cacheControl.maxAgeSeconds()));
                    }
                    long j = 0;
                    long toMillis = cacheControl.minFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis((long) cacheControl.minFreshSeconds()) : 0;
                    CacheControl cacheControl2 = this.cacheResponse.cacheControl();
                    if (!(cacheControl2.mustRevalidate() || cacheControl.maxStaleSeconds() == -1)) {
                        j = TimeUnit.SECONDS.toMillis((long) cacheControl.maxStaleSeconds());
                    }
                    if (!cacheControl2.noCache()) {
                        toMillis += cacheResponseAge;
                        if (toMillis < j + computeFreshnessLifetime) {
                            Builder newBuilder = this.cacheResponse.newBuilder();
                            String str = HttpHeaders.WARNING;
                            if (toMillis >= computeFreshnessLifetime) {
                                newBuilder.addHeader(str, "110 HttpURLConnection \"Response is stale\"");
                            }
                            if (cacheResponseAge > DateUtils.ONE_DAY_MILLIONS && isFreshnessLifetimeHeuristic()) {
                                newBuilder.addHeader(str, "113 HttpURLConnection \"Heuristic expiration\"");
                            }
                            return new CacheStrategy(null, newBuilder.build());
                        }
                    }
                    Request.Builder newBuilder2 = this.request.newBuilder();
                    String str2 = "If-Modified-Since";
                    if (this.lastModified != null) {
                        newBuilder2.header(str2, this.lastModifiedString);
                    } else if (this.servedDate != null) {
                        newBuilder2.header(str2, this.servedDateString);
                    }
                    String str3 = this.etag;
                    if (str3 != null) {
                        newBuilder2.header("If-None-Match", str3);
                    }
                    Request build = newBuilder2.build();
                    return hasConditions(build) ? new CacheStrategy(build, this.cacheResponse) : new CacheStrategy(build, null);
                }
            }
            return new CacheStrategy(this.request, null);
        }

        private long computeFreshnessLifetime() {
            CacheControl cacheControl = this.cacheResponse.cacheControl();
            if (cacheControl.maxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis((long) cacheControl.maxAgeSeconds());
            }
            long j = 0;
            long time;
            if (this.expires != null) {
                Date date = this.servedDate;
                time = this.expires.getTime() - (date != null ? date.getTime() : this.receivedResponseMillis);
                if (time > 0) {
                    j = time;
                }
                return j;
            }
            if (this.lastModified != null && this.cacheResponse.request().url().getQuery() == null) {
                date = this.servedDate;
                time = (date != null ? date.getTime() : this.sentRequestMillis) - this.lastModified.getTime();
                if (time > 0) {
                    j = time / 10;
                }
            }
            return j;
        }

        private long cacheResponseAge() {
            Date date = this.servedDate;
            long j = 0;
            if (date != null) {
                j = Math.max(0, this.receivedResponseMillis - date.getTime());
            }
            int i = this.ageSeconds;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis((long) i));
            }
            long j2 = this.receivedResponseMillis;
            return (j + (j2 - this.sentRequestMillis)) + (this.nowMillis - j2);
        }

        private boolean isFreshnessLifetimeHeuristic() {
            return this.cacheResponse.cacheControl().maxAgeSeconds() == -1 && this.expires == null;
        }

        private static boolean hasConditions(Request request) {
            if (request.header("If-Modified-Since") == null) {
                if (request.header("If-None-Match") == null) {
                    return null;
                }
            }
            return true;
        }
    }

    private CacheStrategy(Request request, Response response) {
        this.networkRequest = request;
        this.cacheResponse = response;
    }

    public static boolean isCacheable(Response response, Request request) {
        int code = response.code();
        if (code != 200 && code != 203 && code != 300 && code != 301 && code != 410) {
            return false;
        }
        response = response.cacheControl();
        if ((request.header("Authorization") == null || response.isPublic() != null || response.mustRevalidate() != null || response.sMaxAgeSeconds() != -1) && response.noStore() == null) {
            return true;
        }
        return false;
    }
}
