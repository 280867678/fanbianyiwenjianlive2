package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.AmazonClientException;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.MultipartUploadCryptoContext */
/* loaded from: classes2.dex */
class MultipartUploadCryptoContext extends MultipartUploadContext {

    /* renamed from: a */
    private final ContentCryptoMaterial f8539a;

    /* renamed from: b */
    private int f8540b;

    /* renamed from: c */
    private volatile boolean f8541c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultipartUploadCryptoContext(String str, String str2, ContentCryptoMaterial contentCryptoMaterial) {
        super(str, str2);
        this.f8539a = contentCryptoMaterial;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public CipherLite m63071b() {
        return this.f8539a.m63177d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ContentCryptoMaterial m63070c() {
        return this.f8539a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m63072a(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("part number must be at least 1");
        } else if (!this.f8541c) {
            synchronized (this) {
                if (i - this.f8540b <= 1) {
                    this.f8540b = i;
                    this.f8541c = true;
                } else {
                    throw new AmazonClientException("Parts are required to be uploaded in series (partNumber=" + this.f8540b + ", nextPartNumber=" + i + ")");
                }
            }
        } else {
            throw new AmazonClientException("Parts are required to be uploaded in series");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m63069h() {
        this.f8541c = false;
    }
}
