package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.AbstractC2862s;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface HttpDataSource extends DataSource {

    /* renamed from: c */
    public static final AbstractC2862s<String> f20040c = new AbstractC2862s<String>() { // from class: com.google.android.exoplayer2.upstream.HttpDataSource.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo22736a(String str) {
            String d = C2855ab.m22914d(str);
            return !TextUtils.isEmpty(d) && (!d.contains("text") || d.contains(MimeTypes.f20429O)) && !d.contains("html") && !d.contains("xml");
        }
    };

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$b */
    /* loaded from: classes.dex */
    public interface AbstractC2834b extends DataSource.AbstractC2848a {
        @Deprecated
        /* renamed from: a */
        void mo23243a(String str);

        @Deprecated
        /* renamed from: a */
        void mo23242a(String str, String str2);

        /* renamed from: b */
        HttpDataSource mo23241b();

        /* renamed from: c */
        C2835c mo23240c();

        @Deprecated
        /* renamed from: d */
        void mo23239d();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    int mo11331a(byte[] bArr, int i, int i2) throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    long mo11334a(DataSpec dataSpec) throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    void mo11335a() throws HttpDataSourceException;

    /* renamed from: a */
    void mo11333a(String str);

    /* renamed from: a */
    void mo11332a(String str, String str2);

    /* renamed from: c */
    Map<String, List<String>> mo11327c();

    /* renamed from: d */
    void mo11326d();

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$c */
    /* loaded from: classes.dex */
    public static final class C2835c {

        /* renamed from: a */
        private final Map<String, String> f20042a = new HashMap();

        /* renamed from: b */
        private Map<String, String> f20043b;

        /* renamed from: a */
        public synchronized void m23236a(String str, String str2) {
            this.f20043b = null;
            this.f20042a.put(str, str2);
        }

        /* renamed from: a */
        public synchronized void m23235a(Map<String, String> map) {
            this.f20043b = null;
            this.f20042a.putAll(map);
        }

        /* renamed from: b */
        public synchronized void m23233b(Map<String, String> map) {
            this.f20043b = null;
            this.f20042a.clear();
            this.f20042a.putAll(map);
        }

        /* renamed from: a */
        public synchronized void m23237a(String str) {
            this.f20043b = null;
            this.f20042a.remove(str);
        }

        /* renamed from: a */
        public synchronized void m23238a() {
            this.f20043b = null;
            this.f20042a.clear();
        }

        /* renamed from: b */
        public synchronized Map<String, String> m23234b() {
            if (this.f20043b == null) {
                this.f20043b = Collections.unmodifiableMap(new HashMap(this.f20042a));
            }
            return this.f20043b;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2833a implements AbstractC2834b {

        /* renamed from: a */
        private final C2835c f20041a = new C2835c();

        /* renamed from: b */
        protected abstract HttpDataSource mo11319b(C2835c cVar);

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2834b
        /* renamed from: b */
        public final HttpDataSource mo23015a() {
            return mo11319b(this.f20041a);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2834b
        /* renamed from: c */
        public final C2835c mo23240c() {
            return this.f20041a;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2834b
        @Deprecated
        /* renamed from: a */
        public final void mo23242a(String str, String str2) {
            this.f20041a.m23236a(str, str2);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2834b
        @Deprecated
        /* renamed from: a */
        public final void mo23243a(String str) {
            this.f20041a.m23237a(str);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2834b
        @Deprecated
        /* renamed from: d */
        public final void mo23239d() {
            this.f20041a.m23238a();
        }
    }

    /* loaded from: classes.dex */
    public static class HttpDataSourceException extends IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final DataSpec dataSpec;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Type {
        }

        public HttpDataSourceException(DataSpec dataSpec, int i) {
            this.dataSpec = dataSpec;
            this.type = i;
        }

        public HttpDataSourceException(String str, DataSpec dataSpec, int i) {
            super(str);
            this.dataSpec = dataSpec;
            this.type = i;
        }

        public HttpDataSourceException(IOException iOException, DataSpec dataSpec, int i) {
            super(iOException);
            this.dataSpec = dataSpec;
            this.type = i;
        }

        public HttpDataSourceException(String str, IOException iOException, DataSpec dataSpec, int i) {
            super(str, iOException);
            this.dataSpec = dataSpec;
            this.type = i;
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String str, DataSpec dataSpec) {
            super("Invalid content type: " + str, dataSpec, 1);
            this.contentType = str;
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final int responseCode;

        public InvalidResponseCodeException(int i, Map<String, List<String>> map, DataSpec dataSpec) {
            super("Response code: " + i, dataSpec, 1);
            this.responseCode = i;
            this.headerFields = map;
        }
    }
}
