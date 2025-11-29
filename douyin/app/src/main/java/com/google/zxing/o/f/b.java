package com.google.zxing.o.f;

import com.google.zxing.common.a;
import kotlin.text.Typography;

/* compiled from: BinaryShiftToken.java */
/* loaded from: classes.dex */
final class b extends g {

    /* renamed from: c  reason: collision with root package name */
    private final short f7439c;

    /* renamed from: d  reason: collision with root package name */
    private final short f7440d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(g gVar, int i, int i2) {
        super(gVar);
        this.f7439c = (short) i;
        this.f7440d = (short) i2;
    }

    @Override // com.google.zxing.o.f.g
    public void a(a aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.f7440d;
            if (i < s) {
                if (i == 0 || (i == 31 && s <= 62)) {
                    aVar.a(31, 5);
                    short s2 = this.f7440d;
                    if (s2 > 62) {
                        aVar.a(s2 - 31, 16);
                    } else if (i == 0) {
                        aVar.a(Math.min((int) s2, 31), 5);
                    } else {
                        aVar.a(s2 - 31, 5);
                    }
                }
                aVar.a(bArr[this.f7439c + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f7439c);
        sb.append("::");
        sb.append((this.f7439c + this.f7440d) - 1);
        sb.append(Typography.greater);
        return sb.toString();
    }
}
