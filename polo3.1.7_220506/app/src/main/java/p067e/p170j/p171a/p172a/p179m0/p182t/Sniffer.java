package p067e.p170j.p171a.p172a.p179m0.p182t;

import com.flurry.android.Constants;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.t.f */
/* loaded from: classes.dex */
public final class Sniffer {

    /* renamed from: a */
    public final ParsableByteArray f14051a = new ParsableByteArray(8);

    /* renamed from: b */
    public int f14052b;

    /* renamed from: a */
    public final long m8197a(ExtractorInput hVar) throws IOException, InterruptedException {
        int i = 0;
        hVar.mo8295a(this.f14051a.f16474a, 0, 1);
        int i2 = this.f14051a.f16474a[0] & Constants.UNKNOWN;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (i3 ^ (-1));
        hVar.mo8295a(this.f14051a.f16474a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f14051a.f16474a[i] & Constants.UNKNOWN) + (i5 << 8);
        }
        this.f14052b += i4 + 1;
        return i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
        return false;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m8196b(ExtractorInput hVar) throws IOException, InterruptedException {
        long a = hVar.mo8298a();
        long j = 1024;
        if (a != -1 && a <= 1024) {
            j = a;
        }
        int i = (int) j;
        hVar.mo8295a(this.f14051a.f16474a, 0, 4);
        long w = this.f14051a.m6096w();
        this.f14052b = 4;
        while (w != 440786851) {
            int i2 = this.f14052b + 1;
            this.f14052b = i2;
            if (i2 == i) {
                return false;
            }
            hVar.mo8295a(this.f14051a.f16474a, 0, 1);
            w = ((w << 8) & (-256)) | (this.f14051a.f16474a[0] & Constants.UNKNOWN);
        }
        long a2 = m8197a(hVar);
        long j2 = this.f14052b;
        if (a2 == Long.MIN_VALUE || (a != -1 && j2 + a2 >= a)) {
            return false;
        }
        while (true) {
            int i3 = this.f14052b;
            long j3 = j2 + a2;
            if (i3 >= j3) {
                return ((long) i3) == j3;
            }
            if (m8197a(hVar) == Long.MIN_VALUE) {
                return false;
            }
            long a3 = m8197a(hVar);
            if (a3 < 0 || a3 > 2147483647L) {
                break;
            } else if (a3 != 0) {
                int i4 = (int) a3;
                hVar.mo8297a(i4);
                this.f14052b += i4;
            }
        }
    }
}
