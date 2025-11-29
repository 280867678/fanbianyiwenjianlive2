package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.zip.Checksum;

/* loaded from: classes2.dex */
public final class ChecksumHashFunction extends AbstractHashFunction implements Serializable {

    /* renamed from: a */
    public final ImmutableSupplier<? extends Checksum> f25840a;

    /* renamed from: b */
    public final int f25841b;

    /* renamed from: c */
    public final String f25842c;

    /* loaded from: classes2.dex */
    private final class ChecksumHasher extends AbstractByteHasher {

        /* renamed from: b */
        public final Checksum f25843b;

        @Override // com.google.common.hash.Hasher
        /* renamed from: a */
        public HashCode mo17319a() {
            long value = this.f25843b.getValue();
            if (ChecksumHashFunction.this.f25841b == 32) {
                return HashCode.m17368a((int) value);
            }
            return HashCode.m17367a(value);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* renamed from: b */
        public void mo17339b(byte b) {
            this.f25843b.update(b);
        }

        public ChecksumHasher(Checksum checksum) {
            Preconditions.m19035a(checksum);
            this.f25843b = checksum;
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* renamed from: b */
        public void mo17338b(byte[] bArr, int i, int i2) {
            this.f25843b.update(bArr, i, i2);
        }
    }

    public ChecksumHashFunction(ImmutableSupplier<? extends Checksum> immutableSupplier, int i, String str) {
        Preconditions.m19035a(immutableSupplier);
        this.f25840a = immutableSupplier;
        Preconditions.m19029a(i == 32 || i == 64, "bits (%s) must be either 32 or 64", i);
        this.f25841b = i;
        Preconditions.m19035a(str);
        this.f25842c = str;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: b */
    public int mo17309b() {
        return this.f25841b;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        return new ChecksumHasher(this.f25840a.get());
    }

    public String toString() {
        return this.f25842c;
    }
}
