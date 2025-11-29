package com.google.zxing.s.c0.g.e;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AI013x0x1xDecoder.java */
/* loaded from: classes2.dex */
public final class e extends i {
    private static final int f = 8;
    private static final int g = 20;
    private static final int h = 16;

    /* renamed from: d  reason: collision with root package name */
    private final String f7580d;
    private final String e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(a aVar, String str, String str2) {
        super(aVar);
        this.f7580d = str2;
        this.e = str;
    }

    @Override // com.google.zxing.s.c0.g.e.i
    protected int a(int i) {
        return i % com.google.android.exoplayer2.e0.q.a.q;
    }

    @Override // com.google.zxing.s.c0.g.e.i
    protected void b(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.e);
        sb.append(i / com.google.android.exoplayer2.e0.q.a.q);
        sb.append(')');
    }

    @Override // com.google.zxing.s.c0.g.e.j
    public String c() throws NotFoundException {
        if (b().e() == 84) {
            StringBuilder sb = new StringBuilder();
            a(sb, 8);
            b(sb, 48, 20);
            c(sb, 68);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private void c(StringBuilder sb, int i) {
        int a2 = a().a(i, 16);
        if (a2 != 38400) {
            sb.append('(');
            sb.append(this.f7580d);
            sb.append(')');
            int i2 = a2 % 32;
            int i3 = a2 / 32;
            int i4 = (i3 % 12) + 1;
            int i5 = i3 / 12;
            if (i5 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i5);
            if (i4 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i4);
            if (i2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i2);
        }
    }
}
