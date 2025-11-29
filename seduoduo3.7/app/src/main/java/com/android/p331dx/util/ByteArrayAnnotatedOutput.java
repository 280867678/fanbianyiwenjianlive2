package com.android.p331dx.util;

import com.android.dex.Leb128;
import com.android.dex.util.ByteOutput;
import com.android.dex.util.ExceptionWithContext;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.android.dx.util.ByteArrayAnnotatedOutput */
/* loaded from: classes.dex */
public final class ByteArrayAnnotatedOutput implements AnnotatedOutput, ByteOutput {

    /* renamed from: a */
    public final boolean f11119a;

    /* renamed from: b */
    public byte[] f11120b;

    /* renamed from: c */
    public int f11121c;

    /* renamed from: d */
    public boolean f11122d;

    /* renamed from: e */
    public ArrayList<Annotation> f11123e;

    /* renamed from: f */
    public int f11124f;

    /* renamed from: g */
    public int f11125g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.util.ByteArrayAnnotatedOutput$Annotation */
    /* loaded from: classes.dex */
    public static class Annotation {

        /* renamed from: a */
        public final int f11126a;

        /* renamed from: b */
        public int f11127b;

        /* renamed from: c */
        public final String f11128c;

        public Annotation(int i, int i2, String str) {
            this.f11126a = i;
            this.f11127b = i2;
            this.f11128c = str;
        }

        /* renamed from: a */
        public void m33326a(int i) {
            this.f11127b = i;
        }

        /* renamed from: b */
        public void m33324b(int i) {
            if (this.f11127b == Integer.MAX_VALUE) {
                this.f11127b = i;
            }
        }

        /* renamed from: c */
        public String m33323c() {
            return this.f11128c;
        }

        /* renamed from: a */
        public int m33327a() {
            return this.f11127b;
        }

        /* renamed from: b */
        public int m33325b() {
            return this.f11126a;
        }

        public Annotation(int i, String str) {
            this(i, Integer.MAX_VALUE, str);
        }
    }

    public ByteArrayAnnotatedOutput(byte[] bArr) {
        this(bArr, false);
    }

    /* renamed from: h */
    public static void m33329h() {
        throw new IndexOutOfBoundsException("attempt to write past the end");
    }

    @Override // com.android.p331dx.util.Output
    /* renamed from: a */
    public int mo33270a() {
        return this.f11121c;
    }

    @Override // com.android.p331dx.util.Output
    /* renamed from: b */
    public int mo33267b(int i) {
        if (this.f11119a) {
            m33333e(this.f11121c + 5);
        }
        int i2 = this.f11121c;
        Leb128.m35159b(this, i);
        return this.f11121c - i2;
    }

    @Override // com.android.p331dx.util.Output
    /* renamed from: c */
    public void mo33266c(int i) {
        if (this.f11121c != i) {
            throw new ExceptionWithContext("expected cursor " + i + "; actual value: " + this.f11121c);
        }
    }

    @Override // com.android.p331dx.util.Output
    /* renamed from: d */
    public void mo33265d(int i) {
        int i2 = i - 1;
        if (i < 0 || (i & i2) != 0) {
            throw new IllegalArgumentException("bogus alignment");
        }
        int i3 = (this.f11121c + i2) & (~i2);
        if (this.f11119a) {
            m33333e(i3);
        } else if (i3 > this.f11120b.length) {
            m33329h();
            throw null;
        }
        Arrays.fill(this.f11120b, this.f11121c, i3, (byte) 0);
        this.f11121c = i3;
    }

    @Override // com.android.p331dx.util.AnnotatedOutput
    /* renamed from: e */
    public boolean mo33334e() {
        return this.f11123e != null;
    }

    /* renamed from: f */
    public int m33331f(int i) {
        if (this.f11119a) {
            m33333e(this.f11121c + 5);
        }
        int i2 = this.f11121c;
        Leb128.m35160a(this, i);
        return this.f11121c - i2;
    }

    /* renamed from: g */
    public byte[] m33330g() {
        return this.f11120b;
    }

    /* renamed from: i */
    public byte[] m33328i() {
        int i = this.f11121c;
        byte[] bArr = new byte[i];
        System.arraycopy(this.f11120b, 0, bArr, 0, i);
        return bArr;
    }

    @Override // com.android.p331dx.util.Output
    public void write(byte[] bArr) {
        m33338a(bArr, 0, bArr.length);
    }

    @Override // com.android.p331dx.util.Output, com.android.dex.util.ByteOutput
    public void writeByte(int i) {
        int i2 = this.f11121c;
        int i3 = i2 + 1;
        if (this.f11119a) {
            m33333e(i3);
        } else if (i3 > this.f11120b.length) {
            m33329h();
            throw null;
        }
        this.f11120b[i2] = (byte) i;
        this.f11121c = i3;
    }

    @Override // com.android.p331dx.util.Output
    public void writeInt(int i) {
        int i2 = this.f11121c;
        int i3 = i2 + 4;
        if (this.f11119a) {
            m33333e(i3);
        } else if (i3 > this.f11120b.length) {
            m33329h();
            throw null;
        }
        byte[] bArr = this.f11120b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f11121c = i3;
    }

    @Override // com.android.p331dx.util.Output
    public void writeLong(long j) {
        int i = this.f11121c;
        int i2 = i + 8;
        if (this.f11119a) {
            m33333e(i2);
        } else if (i2 > this.f11120b.length) {
            m33329h();
            throw null;
        }
        int i3 = (int) j;
        byte[] bArr = this.f11120b;
        bArr[i] = (byte) i3;
        bArr[i + 1] = (byte) (i3 >> 8);
        bArr[i + 2] = (byte) (i3 >> 16);
        bArr[i + 3] = (byte) (i3 >> 24);
        int i4 = (int) (j >> 32);
        bArr[i + 4] = (byte) i4;
        bArr[i + 5] = (byte) (i4 >> 8);
        bArr[i + 6] = (byte) (i4 >> 16);
        bArr[i + 7] = (byte) (i4 >> 24);
        this.f11121c = i2;
    }

    @Override // com.android.p331dx.util.Output
    public void writeShort(int i) {
        int i2 = this.f11121c;
        int i3 = i2 + 2;
        if (this.f11119a) {
            m33333e(i3);
        } else if (i3 > this.f11120b.length) {
            m33329h();
            throw null;
        }
        byte[] bArr = this.f11120b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        this.f11121c = i3;
    }

    public ByteArrayAnnotatedOutput() {
        this(1000);
    }

    @Override // com.android.p331dx.util.Output
    /* renamed from: a */
    public void mo33268a(ByteArray byteArray) {
        int c = byteArray.m33351c();
        int i = this.f11121c;
        int i2 = c + i;
        if (this.f11119a) {
            m33333e(i2);
        } else if (i2 > this.f11120b.length) {
            m33329h();
            throw null;
        }
        byteArray.m33356a(this.f11120b, i);
        this.f11121c = i2;
    }

    /* renamed from: e */
    public final void m33333e(int i) {
        byte[] bArr = this.f11120b;
        if (bArr.length < i) {
            byte[] bArr2 = new byte[(i * 2) + 1000];
            System.arraycopy(bArr, 0, bArr2, 0, this.f11121c);
            this.f11120b = bArr2;
        }
    }

    public ByteArrayAnnotatedOutput(int i) {
        this(new byte[i], true);
    }

    @Override // com.android.p331dx.util.AnnotatedOutput
    /* renamed from: c */
    public boolean mo33336c() {
        return this.f11122d;
    }

    public ByteArrayAnnotatedOutput(byte[] bArr, boolean z) {
        if (bArr != null) {
            this.f11119a = z;
            this.f11120b = bArr;
            this.f11121c = 0;
            this.f11122d = false;
            this.f11123e = null;
            this.f11124f = 0;
            this.f11125g = 0;
            return;
        }
        throw new NullPointerException("data == null");
    }

    @Override // com.android.p331dx.util.AnnotatedOutput
    /* renamed from: b */
    public int mo33337b() {
        int i = this.f11125g;
        return this.f11124f - (((i * 2) + 8) + (i / 2));
    }

    /* renamed from: f */
    public void m33332f() {
        mo33335d();
        ArrayList<Annotation> arrayList = this.f11123e;
        if (arrayList != null) {
            for (int size = arrayList.size(); size > 0; size--) {
                int i = size - 1;
                Annotation annotation = this.f11123e.get(i);
                if (annotation.m33325b() > this.f11121c) {
                    this.f11123e.remove(i);
                } else {
                    int a = annotation.m33327a();
                    int i2 = this.f11121c;
                    if (a > i2) {
                        annotation.m33326a(i2);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.android.p331dx.util.AnnotatedOutput
    /* renamed from: d */
    public void mo33335d() {
        int size;
        ArrayList<Annotation> arrayList = this.f11123e;
        if (arrayList != null && (size = arrayList.size()) != 0) {
            this.f11123e.get(size - 1).m33324b(this.f11121c);
        }
    }

    /* renamed from: a */
    public void m33338a(byte[] bArr, int i, int i2) {
        int i3 = this.f11121c;
        int i4 = i3 + i2;
        int i5 = i + i2;
        if ((i | i2 | i4) < 0 || i5 > bArr.length) {
            throw new IndexOutOfBoundsException("bytes.length " + bArr.length + "; " + i + "..!" + i4);
        }
        if (this.f11119a) {
            m33333e(i4);
        } else if (i4 > this.f11120b.length) {
            m33329h();
            throw null;
        }
        System.arraycopy(bArr, i, this.f11120b, i3, i2);
        this.f11121c = i4;
    }

    @Override // com.android.p331dx.util.Output
    /* renamed from: a */
    public void mo33269a(int i) {
        if (i >= 0) {
            int i2 = this.f11121c + i;
            if (this.f11119a) {
                m33333e(i2);
            } else if (i2 > this.f11120b.length) {
                m33329h();
                throw null;
            }
            Arrays.fill(this.f11120b, this.f11121c, i2, (byte) 0);
            this.f11121c = i2;
            return;
        }
        throw new IllegalArgumentException("count < 0");
    }

    @Override // com.android.p331dx.util.AnnotatedOutput
    /* renamed from: a */
    public void mo33339a(String str) {
        if (this.f11123e != null) {
            mo33335d();
            this.f11123e.add(new Annotation(this.f11121c, str));
        }
    }

    @Override // com.android.p331dx.util.AnnotatedOutput
    /* renamed from: a */
    public void mo33342a(int i, String str) {
        if (this.f11123e != null) {
            mo33335d();
            int size = this.f11123e.size();
            int a = size == 0 ? 0 : this.f11123e.get(size - 1).m33327a();
            int i2 = this.f11121c;
            if (a <= i2) {
                a = i2;
            }
            this.f11123e.add(new Annotation(a, i + a, str));
        }
    }

    /* renamed from: a */
    public void m33341a(int i, boolean z) {
        if (this.f11123e != null || this.f11121c != 0) {
            throw new RuntimeException("cannot enable annotations");
        } else if (i >= 40) {
            int i2 = (((i - 7) / 15) + 1) & (-2);
            if (i2 < 6) {
                i2 = 6;
            } else if (i2 > 10) {
                i2 = 10;
            }
            this.f11123e = new ArrayList<>(1000);
            this.f11124f = i;
            this.f11125g = i2;
            this.f11122d = z;
        } else {
            throw new IllegalArgumentException("annotationWidth < 40");
        }
    }

    /* renamed from: a */
    public void m33340a(Writer writer) throws IOException {
        int i;
        String str;
        int b = mo33337b();
        TwoColumnOutput twoColumnOutput = new TwoColumnOutput(writer, (this.f11124f - b) - 1, b, "|");
        Writer d = twoColumnOutput.m33257d();
        Writer e = twoColumnOutput.m33256e();
        int size = this.f11123e.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.f11121c && i2 < size) {
            Annotation annotation = this.f11123e.get(i2);
            int b2 = annotation.m33325b();
            if (i3 < b2) {
                str = "";
                i = i3;
            } else {
                int a = annotation.m33327a();
                str = annotation.m33323c();
                i2++;
                i = b2;
                b2 = a;
            }
            d.write(Hex.m33313a(this.f11120b, i, b2 - i, i, this.f11125g, 6));
            e.write(str);
            twoColumnOutput.m33263a();
            i3 = b2;
        }
        int i4 = this.f11121c;
        if (i3 < i4) {
            d.write(Hex.m33313a(this.f11120b, i3, i4 - i3, i3, this.f11125g, 6));
        }
        while (i2 < size) {
            e.write(this.f11123e.get(i2).m33323c());
            i2++;
        }
        twoColumnOutput.m33263a();
    }
}
