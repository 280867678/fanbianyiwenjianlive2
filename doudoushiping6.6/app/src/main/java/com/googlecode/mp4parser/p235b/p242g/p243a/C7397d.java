package com.googlecode.mp4parser.p235b.p242g.p243a;

import android.support.p019v4.view.InputDeviceCompat;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.g.a.d */
/* loaded from: classes4.dex */
public class C7397d {

    /* renamed from: c */
    static final /* synthetic */ boolean f24657c = !C7397d.class.desiredAssertionStatus();

    /* renamed from: a */
    int f24658a;

    /* renamed from: b */
    int f24659b = 0;

    /* renamed from: d */
    private ByteBuffer f24660d;

    public C7397d(ByteBuffer byteBuffer) {
        this.f24660d = byteBuffer;
        this.f24658a = byteBuffer.position();
    }

    /* renamed from: a */
    public void m45399a(int i, int i2) {
        int i3;
        int i4 = 0;
        if (f24657c || i <= (i3 = (1 << i2) - 1)) {
            int i5 = this.f24659b;
            int i6 = 8 - (i5 % 8);
            if (i2 <= i6) {
                int i7 = this.f24660d.get(this.f24658a + (i5 / 8));
                if (i7 < 0) {
                    i7 += 256;
                }
                int i8 = i7 + (i << (i6 - i2));
                ByteBuffer byteBuffer = this.f24660d;
                int i9 = this.f24658a + (this.f24659b / 8);
                if (i8 > 127) {
                    i8 += InputDeviceCompat.SOURCE_ANY;
                }
                byteBuffer.put(i9, (byte) i8);
                this.f24659b += i2;
            } else {
                int i10 = i2 - i6;
                m45399a(i >> i10, i6);
                m45399a(i & ((1 << i10) - 1), i10);
            }
            ByteBuffer byteBuffer2 = this.f24660d;
            int i11 = this.f24658a;
            int i12 = this.f24659b;
            int i13 = i11 + (i12 / 8);
            if (i12 % 8 > 0) {
                i4 = 1;
            }
            byteBuffer2.position(i13 + i4);
            return;
        }
        throw new AssertionError(String.format("Trying to write a value bigger (%s) than the number bits (%s) allows. Please mask the value before writing it and make your code is really working as intended.", Integer.valueOf(i), Integer.valueOf(i3)));
    }
}
