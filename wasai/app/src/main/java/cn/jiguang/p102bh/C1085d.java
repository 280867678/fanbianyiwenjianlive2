package cn.jiguang.p102bh;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.Random;

/* renamed from: cn.jiguang.bh.d */
/* loaded from: classes.dex */
public class C1085d implements Cloneable {

    /* renamed from: d */
    private static Random f5750d = new Random();

    /* renamed from: a */
    private int f5751a;

    /* renamed from: b */
    private int f5752b;

    /* renamed from: c */
    private int[] f5753c;

    public C1085d() {
        this.f5752b = 256;
        m20098d();
    }

    public C1085d(int i) {
        this.f5752b = 256;
        m20098d();
        m20104a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1085d(C1083b bVar) {
        this(bVar.m20118g());
        this.f5752b = bVar.m20118g();
        int i = 0;
        while (true) {
            int[] iArr = this.f5753c;
            if (i < iArr.length) {
                iArr[i] = bVar.m20118g();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    private void m20098d() {
        this.f5753c = new int[4];
        this.f5752b = 256;
        this.f5751a = -1;
    }

    /* renamed from: a */
    public int m20105a() {
        int i;
        int i2 = this.f5751a;
        if (i2 >= 0) {
            return i2;
        }
        synchronized (this) {
            if (this.f5751a < 0) {
                this.f5751a = f5750d.nextInt(65535);
            }
            i = this.f5751a;
        }
        return i;
    }

    /* renamed from: a */
    public void m20104a(int i) {
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException("DNS message ID " + i + " is out of range");
        }
        this.f5751a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m20103a(C1084c cVar) {
        cVar.m20107c(m20105a());
        cVar.m20107c(this.f5752b);
        int i = 0;
        while (true) {
            int[] iArr = this.f5753c;
            if (i < iArr.length) {
                cVar.m20107c(iArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public int m20102b() {
        return this.f5752b & 15;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m20101b(int i) {
        int[] iArr = this.f5753c;
        if (iArr[i] != 65535) {
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("DNS section count cannot be incremented");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m20100c() {
        return this.f5752b;
    }

    /* renamed from: c */
    public int m20099c(int i) {
        return this.f5753c[i];
    }

    public Object clone() {
        C1085d dVar = new C1085d();
        dVar.f5751a = this.f5751a;
        dVar.f5752b = this.f5752b;
        int[] iArr = this.f5753c;
        System.arraycopy(iArr, 0, dVar.f5753c, 0, iArr.length);
        return dVar;
    }

    /* renamed from: d */
    String m20097d(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(";; ->>HEADER<<- ");
        stringBuffer.append(", id: " + m20105a());
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuffer.append("; ");
        for (int i2 = 0; i2 < 4; i2++) {
            stringBuffer.append(C1096n.m20005a(i2) + ": " + m20099c(i2) + " ");
        }
        return stringBuffer.toString();
    }

    public String toString() {
        return m20097d(m20102b());
    }
}
