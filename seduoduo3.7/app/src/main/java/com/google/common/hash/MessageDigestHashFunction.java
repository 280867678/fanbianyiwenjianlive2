package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class MessageDigestHashFunction extends AbstractHashFunction implements Serializable {

    /* renamed from: a */
    public final MessageDigest f25891a;

    /* renamed from: b */
    public final int f25892b;

    /* renamed from: c */
    public final boolean f25893c;

    /* renamed from: d */
    public final String f25894d;

    /* loaded from: classes2.dex */
    private static final class MessageDigestHasher extends AbstractByteHasher {

        /* renamed from: b */
        public final MessageDigest f25895b;

        /* renamed from: c */
        public final int f25896c;

        /* renamed from: d */
        public boolean f25897d;

        @Override // com.google.common.hash.Hasher
        /* renamed from: a */
        public HashCode mo17319a() {
            m17340b();
            this.f25897d = true;
            if (this.f25896c == this.f25895b.getDigestLength()) {
                return HashCode.m17366a(this.f25895b.digest());
            }
            return HashCode.m17366a(Arrays.copyOf(this.f25895b.digest(), this.f25896c));
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* renamed from: b */
        public void mo17339b(byte b) {
            m17340b();
            this.f25895b.update(b);
        }

        public MessageDigestHasher(MessageDigest messageDigest, int i) {
            this.f25895b = messageDigest;
            this.f25896c = i;
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* renamed from: b */
        public void mo17338b(byte[] bArr, int i, int i2) {
            m17340b();
            this.f25895b.update(bArr, i, i2);
        }

        /* renamed from: b */
        public final void m17340b() {
            Preconditions.m19018b(!this.f25897d, "Cannot re-use a Hasher after calling hash() on it");
        }
    }

    /* loaded from: classes2.dex */
    private static final class SerializedForm implements Serializable {
    }

    public MessageDigestHashFunction(String str, String str2) {
        this.f25891a = m17342a(str);
        this.f25892b = this.f25891a.getDigestLength();
        Preconditions.m19035a(str2);
        this.f25894d = str2;
        this.f25893c = m17341a(this.f25891a);
    }

    /* renamed from: a */
    public static boolean m17341a(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: b */
    public int mo17309b() {
        return this.f25892b * 8;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        if (this.f25893c) {
            try {
                return new MessageDigestHasher((MessageDigest) this.f25891a.clone(), this.f25892b);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MessageDigestHasher(m17342a(this.f25891a.getAlgorithm()), this.f25892b);
    }

    public String toString() {
        return this.f25894d;
    }

    /* renamed from: a */
    public static MessageDigest m17342a(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }
}
