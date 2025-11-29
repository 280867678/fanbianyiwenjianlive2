package com.amazonaws.services.p092s3.iterable;

import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.ListVersionsRequest;
import com.amazonaws.services.p092s3.model.S3VersionSummary;
import com.amazonaws.services.p092s3.model.VersionListing;
import java.util.Iterator;

/* renamed from: com.amazonaws.services.s3.iterable.S3Versions */
/* loaded from: classes2.dex */
public final class S3Versions implements Iterable<S3VersionSummary> {

    /* renamed from: a */
    private AmazonS3 f8577a;

    /* renamed from: b */
    private String f8578b;

    /* renamed from: c */
    private String f8579c;

    /* renamed from: d */
    private String f8580d;

    /* renamed from: e */
    private Integer f8581e;

    private S3Versions(AmazonS3 amazonS3, String str) {
        this.f8577a = amazonS3;
        this.f8578b = str;
    }

    /* renamed from: a */
    public static S3Versions m62977a(AmazonS3 amazonS3, String str) {
        return new S3Versions(amazonS3, str);
    }

    /* renamed from: a */
    public static S3Versions m62976a(AmazonS3 amazonS3, String str, String str2) {
        S3Versions s3Versions = new S3Versions(amazonS3, str);
        s3Versions.f8579c = str2;
        return s3Versions;
    }

    /* renamed from: b */
    public static S3Versions m62974b(AmazonS3 amazonS3, String str, String str2) {
        S3Versions s3Versions = new S3Versions(amazonS3, str);
        s3Versions.f8580d = str2;
        return s3Versions;
    }

    /* renamed from: a */
    public S3Versions m62978a(int i) {
        this.f8581e = Integer.valueOf(i);
        return this;
    }

    /* renamed from: a */
    public Integer m62979a() {
        return this.f8581e;
    }

    /* renamed from: b */
    public String m62975b() {
        return this.f8579c;
    }

    /* renamed from: c */
    public String m62973c() {
        return this.f8580d;
    }

    /* renamed from: d */
    public AmazonS3 m62972d() {
        return this.f8577a;
    }

    /* renamed from: e */
    public String m62971e() {
        return this.f8578b;
    }

    /* renamed from: com.amazonaws.services.s3.iterable.S3Versions$VersionIterator */
    /* loaded from: classes2.dex */
    private class VersionIterator implements Iterator<S3VersionSummary> {

        /* renamed from: b */
        private VersionListing f8583b;

        /* renamed from: c */
        private Iterator<S3VersionSummary> f8584c;

        /* renamed from: d */
        private S3VersionSummary f8585d;

        private VersionIterator() {
            this.f8583b = null;
            this.f8584c = null;
            this.f8585d = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m62968c();
            return m62969b() != null;
        }

        /* renamed from: a */
        public S3VersionSummary next() {
            m62968c();
            S3VersionSummary b = m62969b();
            this.f8585d = null;
            return b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        private S3VersionSummary m62969b() {
            S3VersionSummary s3VersionSummary;
            if (S3Versions.this.m62973c() == null || ((s3VersionSummary = this.f8585d) != null && s3VersionSummary.m62509b().equals(S3Versions.this.m62973c()))) {
                return this.f8585d;
            }
            return null;
        }

        /* renamed from: c */
        private void m62968c() {
            while (true) {
                if (this.f8583b == null || (!this.f8584c.hasNext() && this.f8583b.m62380k())) {
                    if (this.f8583b == null) {
                        ListVersionsRequest listVersionsRequest = new ListVersionsRequest();
                        listVersionsRequest.m62754a(S3Versions.this.m62971e());
                        if (S3Versions.this.m62973c() != null) {
                            listVersionsRequest.m62749c(S3Versions.this.m62973c());
                        } else {
                            listVersionsRequest.m62749c(S3Versions.this.m62975b());
                        }
                        listVersionsRequest.m62755a(S3Versions.this.m62979a());
                        this.f8583b = S3Versions.this.m62972d().mo63532a(listVersionsRequest);
                    } else {
                        this.f8583b = S3Versions.this.m62972d().mo63511a(this.f8583b);
                    }
                    this.f8584c = this.f8583b.m62402a().iterator();
                }
            }
            if (this.f8585d == null && this.f8584c.hasNext()) {
                this.f8585d = this.f8584c.next();
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<S3VersionSummary> iterator() {
        return new VersionIterator();
    }
}
