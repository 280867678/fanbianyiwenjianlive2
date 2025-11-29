package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* loaded from: classes2.dex */
public final class MacHashFunction extends AbstractHashFunction {

    /* renamed from: a */
    public final Mac f25884a;

    /* renamed from: b */
    public final Key f25885b;

    /* renamed from: c */
    public final String f25886c;

    /* renamed from: d */
    public final int f25887d;

    /* renamed from: e */
    public final boolean f25888e;

    /* loaded from: classes2.dex */
    private static final class MacHasher extends AbstractByteHasher {

        /* renamed from: b */
        public final Mac f25889b;

        /* renamed from: c */
        public boolean f25890c;

        @Override // com.google.common.hash.Hasher
        /* renamed from: a */
        public HashCode mo17319a() {
            m17344b();
            this.f25890c = true;
            return HashCode.m17366a(this.f25889b.doFinal());
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* renamed from: b */
        public void mo17339b(byte b) {
            m17344b();
            this.f25889b.update(b);
        }

        public MacHasher(Mac mac) {
            this.f25889b = mac;
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* renamed from: b */
        public void mo17343b(byte[] bArr) {
            m17344b();
            this.f25889b.update(bArr);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* renamed from: b */
        public void mo17338b(byte[] bArr, int i, int i2) {
            m17344b();
            this.f25889b.update(bArr, i, i2);
        }

        /* renamed from: b */
        public final void m17344b() {
            Preconditions.m19018b(!this.f25890c, "Cannot re-use a Hasher after calling hash() on it");
        }
    }

    /* renamed from: a */
    public static Mac m17345a(String str, Key key) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: b */
    public int mo17309b() {
        return this.f25887d;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        if (this.f25888e) {
            try {
                return new MacHasher((Mac) this.f25884a.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MacHasher(m17345a(this.f25884a.getAlgorithm(), this.f25885b));
    }

    public String toString() {
        return this.f25886c;
    }
}
