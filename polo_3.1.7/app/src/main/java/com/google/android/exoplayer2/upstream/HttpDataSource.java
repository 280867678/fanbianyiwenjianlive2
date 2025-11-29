package com.google.android.exoplayer2.upstream;

import android.support.annotation.Nullable;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface HttpDataSource extends j {

    /* loaded from: classes.dex */
    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String str, l lVar) {
            super("Invalid content type: " + str, lVar, 1);
            this.contentType = str;
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final int responseCode;
        @Nullable
        public final String responseMessage;

        @Deprecated
        public InvalidResponseCodeException(int i2, Map<String, List<String>> map, l lVar) {
            this(i2, null, map, lVar);
        }

        public InvalidResponseCodeException(int i2, @Nullable String str, Map<String, List<String>> map, l lVar) {
            super("Response code: " + i2, lVar, 1);
            this.responseCode = i2;
            this.responseMessage = str;
            this.headerFields = map;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a implements b {

        /* renamed from: a  reason: collision with root package name */
        public final c f2656a = new c();

        public abstract HttpDataSource a(c cVar);

        public final c b() {
            return this.f2656a;
        }

        @Override // e.j.a.a.v0.j.a
        public final HttpDataSource a() {
            return a(this.f2656a);
        }
    }

    /* loaded from: classes.dex */
    public interface b extends j.a {
    }

    static {
        e.j.a.a.v0.b bVar = e.j.a.a.v0.b.f10674a;
    }

    /* loaded from: classes.dex */
    public static class HttpDataSourceException extends IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final l dataSpec;
        public final int type;

        public HttpDataSourceException(l lVar, int i2) {
            this.dataSpec = lVar;
            this.type = i2;
        }

        public HttpDataSourceException(String str, l lVar, int i2) {
            super(str);
            this.dataSpec = lVar;
            this.type = i2;
        }

        public HttpDataSourceException(IOException iOException, l lVar, int i2) {
            super(iOException);
            this.dataSpec = lVar;
            this.type = i2;
        }

        public HttpDataSourceException(String str, IOException iOException, l lVar, int i2) {
            super(str, iOException);
            this.dataSpec = lVar;
            this.type = i2;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final Map<String, String> f2657a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        public Map<String, String> f2658b;

        public synchronized void a(String str, String str2) {
            this.f2658b = null;
            this.f2657a.put(str, str2);
        }

        public synchronized Map<String, String> a() {
            if (this.f2658b == null) {
                this.f2658b = Collections.unmodifiableMap(new HashMap(this.f2657a));
            }
            return this.f2658b;
        }
    }
}
