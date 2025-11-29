package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: ReedSolomonEncoder.java */
/* renamed from: hg  reason: default package */
/* loaded from: classes.dex */
public final class hg {
    private final fg a;
    private final List<gg> b;

    public hg(fg fgVar) {
        if (fg.h.equals(fgVar)) {
            this.a = fgVar;
            this.b = new ArrayList();
            this.b.add(new gg(fgVar, new int[]{1}));
            return;
        }
        throw new IllegalArgumentException("Only QR Code is supported at this time");
    }

    private gg a(int i) {
        if (i >= this.b.size()) {
            List<gg> list = this.b;
            gg ggVar = list.get(list.size() - 1);
            for (int size = this.b.size(); size <= i; size++) {
                fg fgVar = this.a;
                ggVar = ggVar.c(new gg(fgVar, new int[]{1, fgVar.a(size - 1)}));
                this.b.add(ggVar);
            }
        }
        return this.b.get(i);
    }

    public void a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                gg a = a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new gg(this.a, iArr2).a(i, 1).b(a)[1].a();
                int length2 = i - a2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[length + i2] = 0;
                }
                System.arraycopy(a2, 0, iArr, length + length2, a2.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
