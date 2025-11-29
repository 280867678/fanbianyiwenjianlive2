package com.crashlytics.android.core;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.crashlytics.android.core.e */
/* loaded from: classes2.dex */
final class C4227e {

    /* renamed from: a */
    public static final C4227e f12363a = new C4227e(new byte[0]);

    /* renamed from: b */
    private final byte[] f12364b;

    /* renamed from: c */
    private volatile int f12365c;

    private C4227e(byte[] bArr) {
        this.f12365c = 0;
        this.f12364b = bArr;
    }

    /* renamed from: a */
    public byte m56487a(int i) {
        return this.f12364b[i];
    }

    /* renamed from: a */
    public int m56488a() {
        return this.f12364b.length;
    }

    /* renamed from: b */
    public boolean m56477b() {
        return this.f12364b.length == 0;
    }

    /* renamed from: a */
    public static C4227e m56479a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C4227e(bArr2);
    }

    /* renamed from: a */
    public static C4227e m56481a(byte[] bArr) {
        return m56479a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static C4227e m56483a(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new C4227e(bArr);
    }

    /* renamed from: a */
    public static C4227e m56484a(ByteBuffer byteBuffer) {
        return m56483a(byteBuffer, byteBuffer.remaining());
    }

    /* renamed from: a */
    public static C4227e m56485a(String str, String str2) throws UnsupportedEncodingException {
        return new C4227e(str.getBytes(str2));
    }

    /* renamed from: a */
    public static C4227e m56486a(String str) {
        try {
            return new C4227e(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported.", e);
        }
    }

    /* renamed from: a */
    public static C4227e m56482a(List<C4227e> list) {
        if (list.size() == 0) {
            return f12363a;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        int i = 0;
        for (C4227e eVar : list) {
            i += eVar.m56488a();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (C4227e eVar2 : list) {
            System.arraycopy(eVar2.f12364b, 0, bArr, i2, eVar2.m56488a());
            i2 += eVar2.m56488a();
        }
        return new C4227e(bArr);
    }

    /* renamed from: a */
    public void m56480a(byte[] bArr, int i) {
        byte[] bArr2 = this.f12364b;
        System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
    }

    /* renamed from: a */
    public void m56478a(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.f12364b, i, bArr, i2, i3);
    }

    /* renamed from: b */
    public void m56474b(ByteBuffer byteBuffer) {
        byte[] bArr = this.f12364b;
        byteBuffer.put(bArr, 0, bArr.length);
    }

    /* renamed from: c */
    public byte[] m56473c() {
        byte[] bArr = this.f12364b;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    /* renamed from: d */
    public ByteBuffer m56471d() {
        return ByteBuffer.wrap(this.f12364b).asReadOnlyBuffer();
    }

    /* renamed from: b */
    public String m56475b(String str) throws UnsupportedEncodingException {
        return new String(this.f12364b, str);
    }

    /* renamed from: e */
    public String m56470e() {
        try {
            return new String(this.f12364b, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4227e)) {
            return false;
        }
        byte[] bArr = this.f12364b;
        int length = bArr.length;
        byte[] bArr2 = ((C4227e) obj).f12364b;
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
        int i = this.f12365c;
        if (i == 0) {
            byte[] bArr = this.f12364b;
            int length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            i = length == 0 ? 1 : length;
            this.f12365c = i;
        }
        return i;
    }

    /* renamed from: f */
    public InputStream m56469f() {
        return new ByteArrayInputStream(this.f12364b);
    }

    /* renamed from: b */
    public static C4230b m56476b(int i) {
        return new C4230b(new ByteArrayOutputStream(i));
    }

    /* renamed from: g */
    public static C4230b m56468g() {
        return m56476b(32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.e$b */
    /* loaded from: classes2.dex */
    public static final class C4230b extends FilterOutputStream {

        /* renamed from: a */
        private final ByteArrayOutputStream f12368a;

        private C4230b(ByteArrayOutputStream byteArrayOutputStream) {
            super(byteArrayOutputStream);
            this.f12368a = byteArrayOutputStream;
        }

        /* renamed from: a */
        public C4227e m56465a() {
            return new C4227e(this.f12368a.toByteArray());
        }
    }

    /* renamed from: c */
    static C4229a m56472c(int i) {
        return new C4229a(i);
    }

    /* renamed from: com.crashlytics.android.core.e$a */
    /* loaded from: classes2.dex */
    static final class C4229a {

        /* renamed from: a */
        private final CodedOutputStream f12366a;

        /* renamed from: b */
        private final byte[] f12367b;

        private C4229a(int i) {
            this.f12367b = new byte[i];
            this.f12366a = CodedOutputStream.m56671a(this.f12367b);
        }

        /* renamed from: a */
        public C4227e m56467a() {
            this.f12366a.m56669b();
            return new C4227e(this.f12367b);
        }

        /* renamed from: b */
        public CodedOutputStream m56466b() {
            return this.f12366a;
        }
    }
}
