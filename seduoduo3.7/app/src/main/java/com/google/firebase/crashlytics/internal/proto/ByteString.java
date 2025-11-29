package com.google.firebase.crashlytics.internal.proto;

import java.io.ByteArrayInputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes2.dex */
public final class ByteString {

    /* renamed from: a */
    public static final ByteString f27329a = new ByteString(new byte[0]);

    /* renamed from: b */
    public final byte[] f27330b;

    /* renamed from: c */
    public volatile int f27331c = 0;

    /* loaded from: classes2.dex */
    static final class CodedBuilder {
    }

    /* loaded from: classes2.dex */
    static final class Output extends FilterOutputStream {
    }

    public ByteString(byte[] bArr) {
        this.f27330b = bArr;
    }

    /* renamed from: a */
    public static ByteString m15818a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new ByteString(bArr2);
    }

    /* renamed from: b */
    public int m15816b() {
        return this.f27330b.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        byte[] bArr = this.f27330b;
        int length = bArr.length;
        byte[] bArr2 = ((ByteString) obj).f27330b;
        if (length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = this.f27331c;
        if (i == 0) {
            byte[] bArr = this.f27330b;
            int length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            i = length == 0 ? 1 : length;
            this.f27331c = i;
        }
        return i;
    }

    /* renamed from: a */
    public static ByteString m15819a(byte[] bArr) {
        return m15818a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static ByteString m15820a(String str) {
        try {
            return new ByteString(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported.", e);
        }
    }

    /* renamed from: a */
    public void m15817a(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.f27330b, i, bArr, i2, i3);
    }

    /* renamed from: a */
    public InputStream m15821a() {
        return new ByteArrayInputStream(this.f27330b);
    }
}
