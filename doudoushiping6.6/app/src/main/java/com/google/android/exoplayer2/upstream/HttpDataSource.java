package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.util.AbstractC6838t;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.XMLConstants;

/* loaded from: classes4.dex */
public interface HttpDataSource extends AbstractC6782h {

    /* renamed from: c */
    public static final AbstractC6838t<String> f22154c = new AbstractC6838t<String>() { // from class: com.google.android.exoplayer2.upstream.HttpDataSource.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo47557a(String str) {
            String d = C6812ad.m47737d(str);
            return !TextUtils.isEmpty(d) && (!d.contains("text") || d.contains(C6828n.f22548O)) && !d.contains("html") && !d.contains(XMLConstants.XML_NS_PREFIX);
        }
    };

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6737b extends AbstractC6782h.AbstractC6783a {
        @Deprecated
        /* renamed from: a */
        void mo48089a(String str);

        @Deprecated
        /* renamed from: a */
        void mo48088a(String str, String str2);

        /* renamed from: b */
        HttpDataSource mo48087b();

        /* renamed from: c */
        C6738c mo48086c();

        @Deprecated
        /* renamed from: d */
        void mo48085d();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    int mo47848a(byte[] bArr, int i, int i2) throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    long mo47849a(C6785j jVar) throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    void mo47850a() throws HttpDataSourceException;

    /* renamed from: a */
    void mo47878a(String str);

    /* renamed from: a */
    void mo47877a(String str, String str2);

    /* renamed from: c */
    Map<String, List<String>> mo47870c();

    /* renamed from: d */
    void mo47869d();

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$c */
    /* loaded from: classes4.dex */
    public static final class C6738c {

        /* renamed from: a */
        private final Map<String, String> f22156a = new HashMap();

        /* renamed from: b */
        private Map<String, String> f22157b;

        /* renamed from: a */
        public synchronized void m48082a(String str, String str2) {
            this.f22157b = null;
            this.f22156a.put(str, str2);
        }

        /* renamed from: a */
        public synchronized void m48081a(Map<String, String> map) {
            this.f22157b = null;
            this.f22156a.putAll(map);
        }

        /* renamed from: b */
        public synchronized void m48079b(Map<String, String> map) {
            this.f22157b = null;
            this.f22156a.clear();
            this.f22156a.putAll(map);
        }

        /* renamed from: a */
        public synchronized void m48083a(String str) {
            this.f22157b = null;
            this.f22156a.remove(str);
        }

        /* renamed from: a */
        public synchronized void m48084a() {
            this.f22157b = null;
            this.f22156a.clear();
        }

        /* renamed from: b */
        public synchronized Map<String, String> m48080b() {
            if (this.f22157b == null) {
                this.f22157b = Collections.unmodifiableMap(new HashMap(this.f22156a));
            }
            return this.f22157b;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC6736a implements AbstractC6737b {

        /* renamed from: a */
        private final C6738c f22155a = new C6738c();

        /* renamed from: b */
        protected abstract HttpDataSource mo47861b(C6738c cVar);

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC6737b
        /* renamed from: b */
        public final HttpDataSource mo47852a() {
            return mo47861b(this.f22155a);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC6737b
        /* renamed from: c */
        public final C6738c mo48086c() {
            return this.f22155a;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC6737b
        @Deprecated
        /* renamed from: a */
        public final void mo48088a(String str, String str2) {
            this.f22155a.m48082a(str, str2);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC6737b
        @Deprecated
        /* renamed from: a */
        public final void mo48089a(String str) {
            this.f22155a.m48083a(str);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC6737b
        @Deprecated
        /* renamed from: d */
        public final void mo48085d() {
            this.f22155a.m48084a();
        }
    }

    /* loaded from: classes4.dex */
    public static class HttpDataSourceException extends IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final C6785j dataSpec;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC6735a {
        }

        public HttpDataSourceException(C6785j jVar, int i) {
            this.dataSpec = jVar;
            this.type = i;
        }

        public HttpDataSourceException(String str, C6785j jVar, int i) {
            super(str);
            this.dataSpec = jVar;
            this.type = i;
        }

        public HttpDataSourceException(IOException iOException, C6785j jVar, int i) {
            super(iOException);
            this.dataSpec = jVar;
            this.type = i;
        }

        public HttpDataSourceException(String str, IOException iOException, C6785j jVar, int i) {
            super(str, iOException);
            this.dataSpec = jVar;
            this.type = i;
        }
    }

    /* loaded from: classes4.dex */
    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String str, C6785j jVar) {
            super("Invalid content type: " + str, jVar, 1);
            this.contentType = str;
        }
    }

    /* loaded from: classes4.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final int responseCode;

        public InvalidResponseCodeException(int i, Map<String, List<String>> map, C6785j jVar) {
            super("Response code: " + i, jVar, 1);
            this.responseCode = i;
            this.headerFields = map;
        }
    }
}
