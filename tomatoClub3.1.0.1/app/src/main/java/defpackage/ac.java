package defpackage;

import com.google.android.exoplayer2.util.o;
import java.io.IOException;

/* compiled from: Sniffer.java */
/* renamed from: ac  reason: default package */
/* loaded from: classes.dex */
final class ac {
    private final o a = new o(8);
    private int b;

    private long b(lb lbVar) throws IOException, InterruptedException {
        int i = 0;
        lbVar.a(this.a.a, 0, 1);
        int i2 = this.a.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        lbVar.a(this.a.a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.a[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public boolean a(lb lbVar) throws IOException, InterruptedException {
        long b;
        int i;
        long b2 = lbVar.b();
        long j = 1024;
        int i2 = (b2 > (-1L) ? 1 : (b2 == (-1L) ? 0 : -1));
        if (i2 != 0 && b2 <= 1024) {
            j = b2;
        }
        int i3 = (int) j;
        lbVar.a(this.a.a, 0, 4);
        long u = this.a.u();
        this.b = 4;
        while (u != 440786851) {
            int i4 = this.b + 1;
            this.b = i4;
            if (i4 == i3) {
                return false;
            }
            lbVar.a(this.a.a, 0, 1);
            u = ((u << 8) & (-256)) | (this.a.a[0] & 255);
        }
        long b3 = b(lbVar);
        long j2 = this.b;
        if (b3 == Long.MIN_VALUE || (i2 != 0 && j2 + b3 >= b2)) {
            return false;
        }
        while (true) {
            int i5 = this.b;
            long j3 = j2 + b3;
            if (i5 >= j3) {
                return ((long) i5) == j3;
            }
            if (b(lbVar) != Long.MIN_VALUE && (b = b(lbVar)) >= 0 && b <= 2147483647L) {
                if (i != 0) {
                    int i6 = (int) b;
                    lbVar.a(i6);
                    this.b += i6;
                }
            }
        }
    }
}
