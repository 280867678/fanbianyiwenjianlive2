package tencent.p465o7;

import java.util.Iterator;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.t */
/* loaded from: classes.dex */
public final class C3951t implements Iterable, AbstractC3891p {

    /* renamed from: a */
    public final String f16081a;

    public C3951t(String str) {
        if (str != null) {
            this.f16081a = str;
            return;
        }
        throw new IllegalArgumentException("StringValue cannot be null.");
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        if (this.f16081a.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.f16081a);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3951t)) {
            return false;
        }
        return this.f16081a.equals(((C3951t) obj).f16081a);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        return new C3951t(this.f16081a);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        return Boolean.valueOf(!this.f16081a.isEmpty());
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        return this.f16081a;
    }

    public final int hashCode() {
        return this.f16081a.hashCode();
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return new C3921r(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C3936s(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02fa, code lost:
        if (r1[r7].isEmpty() == false) goto L137;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0154  */
    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p465o7.AbstractC3891p mo5674l(java.lang.String r19, tencent.p465o7.C3806j4 r20, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 1724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C3951t.mo5674l(java.lang.String, tencent.o7.j4, java.util.List):tencent.o7.p");
    }

    public final String toString() {
        return outline.m3661E("\"", this.f16081a, "\"");
    }
}
