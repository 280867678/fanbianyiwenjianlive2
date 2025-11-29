package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.util.Arrays;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

@Beta
/* loaded from: classes2.dex */
public final class Hashing {

    /* renamed from: a */
    public static final int f25863a = (int) System.currentTimeMillis();

    /* loaded from: classes2.dex */
    enum ChecksumType implements ImmutableSupplier<Checksum> {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.base.Supplier
            public Checksum get() {
                return new CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.base.Supplier
            public Checksum get() {
                return new Adler32();
            }
        };
        

        /* renamed from: d */
        public final HashFunction f25867d;

        ChecksumType(String str) {
            this.f25867d = new ChecksumHashFunction(this, 32, str);
        }
    }

    /* loaded from: classes2.dex */
    private static final class LinearCongruentialGenerator {
    }

    /* loaded from: classes2.dex */
    private static class Md5Holder {

        /* renamed from: a */
        public static final HashFunction f25868a = new MessageDigestHashFunction("MD5", "Hashing.md5()");
    }

    /* loaded from: classes2.dex */
    private static class Sha1Holder {

        /* renamed from: a */
        public static final HashFunction f25869a = new MessageDigestHashFunction("SHA-1", "Hashing.sha1()");
    }

    /* loaded from: classes2.dex */
    private static class Sha256Holder {

        /* renamed from: a */
        public static final HashFunction f25870a = new MessageDigestHashFunction("SHA-256", "Hashing.sha256()");
    }

    /* loaded from: classes2.dex */
    private static class Sha384Holder {

        /* renamed from: a */
        public static final HashFunction f25871a = new MessageDigestHashFunction("SHA-384", "Hashing.sha384()");
    }

    /* loaded from: classes2.dex */
    private static class Sha512Holder {

        /* renamed from: a */
        public static final HashFunction f25872a = new MessageDigestHashFunction("SHA-512", "Hashing.sha512()");
    }

    /* renamed from: a */
    public static HashFunction m17354a() {
        return Murmur3_128HashFunction.f25898a;
    }

    /* loaded from: classes2.dex */
    private static final class ConcatenatedHashFunction extends AbstractCompositeHashFunction {
        @Override // com.google.common.hash.AbstractCompositeHashFunction
        /* renamed from: b */
        public HashCode mo17353b(Hasher[] hasherArr) {
            byte[] bArr = new byte[mo17309b() / 8];
            int i = 0;
            for (Hasher hasher : hasherArr) {
                HashCode a = hasher.mo17319a();
                i += a.m17365a(bArr, i, a.mo17357e() / 8);
            }
            return HashCode.m17366a(bArr);
        }

        public boolean equals(Object obj) {
            if (obj instanceof ConcatenatedHashFunction) {
                return Arrays.equals(this.f25826a, ((ConcatenatedHashFunction) obj).f25826a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f25826a);
        }

        @Override // com.google.common.hash.HashFunction
        /* renamed from: b */
        public int mo17309b() {
            int i = 0;
            for (HashFunction hashFunction : this.f25826a) {
                i += hashFunction.mo17309b();
            }
            return i;
        }
    }
}
