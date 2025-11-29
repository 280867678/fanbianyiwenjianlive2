package org.seamless.http;

import java.io.Serializable;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;

/* loaded from: classes.dex */
public class Representation<E> implements Serializable {
    private C21445a cacheControl;
    private Integer contentLength;
    private String contentType;
    private E entity;
    private String entityTag;
    private Long lastModified;
    private URL url;

    public Representation(C21445a aVar, Integer num, String str, Long l, String str2, E e) {
        this(null, aVar, num, str, l, str2, e);
    }

    public Representation(URL url, C21445a aVar, Integer num, String str, Long l, String str2, E e) {
        this.url = url;
        this.cacheControl = aVar;
        this.contentLength = num;
        this.contentType = str;
        this.lastModified = l;
        this.entityTag = str2;
        this.entity = e;
    }

    public Representation(URLConnection uRLConnection, E e) {
        this(uRLConnection.getURL(), C21445a.m1503a(uRLConnection.getHeaderField("Cache-Control")), Integer.valueOf(uRLConnection.getContentLength()), uRLConnection.getContentType(), Long.valueOf(uRLConnection.getLastModified()), uRLConnection.getHeaderField("Etag"), e);
    }

    public URL getUrl() {
        return this.url;
    }

    public C21445a getCacheControl() {
        return this.cacheControl;
    }

    public Integer getContentLength() {
        Integer num = this.contentLength;
        if (num == null || num.intValue() == -1) {
            return null;
        }
        return this.contentLength;
    }

    public String getContentType() {
        return this.contentType;
    }

    public Long getLastModified() {
        if (this.lastModified.longValue() == 0) {
            return null;
        }
        return this.lastModified;
    }

    public String getEntityTag() {
        return this.entityTag;
    }

    public E getEntity() {
        return this.entity;
    }

    public Long getMaxAgeOrNull() {
        if (getCacheControl() == null || getCacheControl().m1505a() == -1 || getCacheControl().m1505a() == 0) {
            return null;
        }
        return Long.valueOf(getCacheControl().m1505a());
    }

    public boolean isExpired(long j, long j2) {
        return j + (j2 * 1000) < new Date().getTime();
    }

    public boolean isExpired(long j) {
        return getMaxAgeOrNull() == null || isExpired(j, getMaxAgeOrNull().longValue());
    }

    public boolean isNoStore() {
        return getCacheControl() != null && getCacheControl().m1486g();
    }

    public boolean isNoCache() {
        return getCacheControl() != null && getCacheControl().m1494c();
    }

    public boolean mustRevalidate() {
        return getCacheControl() != null && getCacheControl().m1483j();
    }

    public boolean hasEntityTagChanged(String str) {
        return getEntityTag() != null && !getEntityTag().equals(str);
    }

    public boolean hasBeenModified(long j) {
        return getLastModified() == null || getLastModified().longValue() < j;
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") CT: " + getContentType();
    }
}
