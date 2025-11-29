package com.amazonaws.services.p092s3.iterable;

import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.ListObjectsRequest;
import com.amazonaws.services.p092s3.model.ObjectListing;
import com.amazonaws.services.p092s3.model.S3ObjectSummary;
import java.util.Iterator;

/* renamed from: com.amazonaws.services.s3.iterable.S3Objects */
/* loaded from: classes2.dex */
public final class S3Objects implements Iterable<S3ObjectSummary> {

    /* renamed from: a */
    private AmazonS3 f8570a;

    /* renamed from: c */
    private String f8572c;

    /* renamed from: b */
    private String f8571b = null;

    /* renamed from: d */
    private Integer f8573d = null;

    private S3Objects(AmazonS3 amazonS3, String str) {
        this.f8570a = amazonS3;
        this.f8572c = str;
    }

    /* renamed from: a */
    public static S3Objects m62986a(AmazonS3 amazonS3, String str) {
        return new S3Objects(amazonS3, str);
    }

    /* renamed from: a */
    public static S3Objects m62985a(AmazonS3 amazonS3, String str, String str2) {
        S3Objects s3Objects = new S3Objects(amazonS3, str);
        s3Objects.f8571b = str2;
        return s3Objects;
    }

    /* renamed from: a */
    public S3Objects m62987a(int i) {
        this.f8573d = Integer.valueOf(i);
        return this;
    }

    /* renamed from: a */
    public Integer m62988a() {
        return this.f8573d;
    }

    /* renamed from: b */
    public String m62984b() {
        return this.f8571b;
    }

    /* renamed from: c */
    public String m62983c() {
        return this.f8572c;
    }

    /* renamed from: d */
    public AmazonS3 m62982d() {
        return this.f8570a;
    }

    /* renamed from: com.amazonaws.services.s3.iterable.S3Objects$S3ObjectIterator */
    /* loaded from: classes2.dex */
    private class S3ObjectIterator implements Iterator<S3ObjectSummary> {

        /* renamed from: b */
        private ObjectListing f8575b;

        /* renamed from: c */
        private Iterator<S3ObjectSummary> f8576c;

        private S3ObjectIterator() {
            this.f8575b = null;
            this.f8576c = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m62980b();
            return this.f8576c.hasNext();
        }

        /* renamed from: a */
        public S3ObjectSummary next() {
            m62980b();
            return this.f8576c.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        private void m62980b() {
            while (true) {
                if (this.f8575b == null || (!this.f8576c.hasNext() && this.f8575b.isTruncated())) {
                    if (this.f8575b == null) {
                        ListObjectsRequest listObjectsRequest = new ListObjectsRequest();
                        listObjectsRequest.m62846a(S3Objects.this.m62983c());
                        listObjectsRequest.m62839c(S3Objects.this.m62984b());
                        listObjectsRequest.m62847a(S3Objects.this.m62988a());
                        this.f8575b = S3Objects.this.m62982d().mo63535a(listObjectsRequest);
                    } else {
                        this.f8575b = S3Objects.this.m62982d().mo63531a(this.f8575b);
                    }
                    this.f8576c = this.f8575b.getObjectSummaries().iterator();
                } else {
                    return;
                }
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<S3ObjectSummary> iterator() {
        return new S3ObjectIterator();
    }
}
