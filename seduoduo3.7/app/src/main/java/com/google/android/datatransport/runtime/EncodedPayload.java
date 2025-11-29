package com.google.android.datatransport.runtime;

import androidx.annotation.NonNull;
import com.google.android.datatransport.Encoding;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class EncodedPayload {

    /* renamed from: a */
    public final Encoding f13483a;

    /* renamed from: b */
    public final byte[] f13484b;

    public EncodedPayload(@NonNull Encoding encoding, @NonNull byte[] bArr) {
        if (encoding == null) {
            throw new NullPointerException("encoding is null");
        } else if (bArr != null) {
            this.f13483a = encoding;
            this.f13484b = bArr;
        } else {
            throw new NullPointerException("bytes is null");
        }
    }

    /* renamed from: a */
    public byte[] m31089a() {
        return this.f13484b;
    }

    /* renamed from: b */
    public Encoding m31088b() {
        return this.f13483a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncodedPayload)) {
            return false;
        }
        EncodedPayload encodedPayload = (EncodedPayload) obj;
        if (!this.f13483a.equals(encodedPayload.f13483a)) {
            return false;
        }
        return Arrays.equals(this.f13484b, encodedPayload.f13484b);
    }

    public int hashCode() {
        return ((this.f13483a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f13484b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f13483a + ", bytes=[...]}";
    }
}
