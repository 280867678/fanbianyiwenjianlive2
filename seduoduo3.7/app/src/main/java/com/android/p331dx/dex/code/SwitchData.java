package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;

/* renamed from: com.android.dx.dex.code.SwitchData */
/* loaded from: classes.dex */
public final class SwitchData extends VariableSizeInsn {

    /* renamed from: e */
    public final CodeAddress f9931e;

    /* renamed from: f */
    public final IntList f9932f;

    /* renamed from: g */
    public final CodeAddress[] f9933g;

    /* renamed from: h */
    public final boolean f9934h;

    public SwitchData(SourcePosition sourcePosition, CodeAddress codeAddress, IntList intList, CodeAddress[] codeAddressArr) {
        super(sourcePosition, RegisterSpecList.f10535c);
        if (codeAddress == null) {
            throw new NullPointerException("user == null");
        } else if (intList == null) {
            throw new NullPointerException("cases == null");
        } else if (codeAddressArr != null) {
            int size = intList.size();
            if (size != codeAddressArr.length) {
                throw new IllegalArgumentException("cases / targets mismatch");
            } else if (size <= 65535) {
                this.f9931e = codeAddress;
                this.f9932f = intList;
                this.f9933g = codeAddressArr;
                this.f9934h = m34375b(intList);
            } else {
                throw new IllegalArgumentException("too many cases");
            }
        } else {
            throw new NullPointerException("targets == null");
        }
    }

    /* renamed from: c */
    public static long m34374c(IntList intList) {
        return (intList.size() * 4) + 2;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public void mo34364a(AnnotatedOutput annotatedOutput) {
        int e = this.f9931e.m34532e();
        int i = Dops.f9723T.m34515b().mo34355a();
        int length = this.f9933g.length;
        int i2 = 0;
        if (this.f9934h) {
            int i3 = length == 0 ? 0 : this.f9932f.get(0);
            int i4 = ((length == 0 ? 0 : this.f9932f.get(length - 1)) - i3) + 1;
            annotatedOutput.writeShort(256);
            annotatedOutput.writeShort(i4);
            annotatedOutput.writeInt(i3);
            int i5 = 0;
            while (i2 < i4) {
                if (this.f9932f.get(i5) <= i3 + i2) {
                    i = this.f9933g[i5].m34532e() - e;
                    i5++;
                }
                annotatedOutput.writeInt(i);
                i2++;
            }
            return;
        }
        annotatedOutput.writeShort(512);
        annotatedOutput.writeShort(length);
        for (int i6 = 0; i6 < length; i6++) {
            annotatedOutput.writeInt(this.f9932f.get(i6));
        }
        while (i2 < length) {
            annotatedOutput.writeInt(this.f9933g[i2].m34532e() - e);
            i2++;
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public int mo34363b() {
        return (int) (this.f9934h ? m34377a(this.f9932f) : m34374c(this.f9932f));
    }

    /* renamed from: n */
    public boolean m34373n() {
        return this.f9934h;
    }

    /* renamed from: b */
    public static boolean m34375b(IntList intList) {
        if (intList.size() < 2) {
            return true;
        }
        long a = m34377a(intList);
        return a >= 0 && a <= (m34374c(intList) * 5) / 4;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new SwitchData(m34528i(), this.f9931e, this.f9932f, this.f9933g);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        StringBuilder sb = new StringBuilder(100);
        int length = this.f9933g.length;
        for (int i = 0; i < length; i++) {
            sb.append("\n    ");
            sb.append(this.f9932f.get(i));
            sb.append(": ");
            sb.append(this.f9933g[i]);
        }
        return sb.toString();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34376a(boolean z) {
        int e = this.f9931e.m34532e();
        StringBuilder sb = new StringBuilder(100);
        int length = this.f9933g.length;
        sb.append(this.f9934h ? "packed" : "sparse");
        sb.append("-switch-payload // for switch @ ");
        sb.append(Hex.m33308e(e));
        for (int i = 0; i < length; i++) {
            int e2 = this.f9933g[i].m34532e();
            sb.append("\n  ");
            sb.append(this.f9932f.get(i));
            sb.append(": ");
            sb.append(Hex.m33305h(e2));
            sb.append(" // ");
            sb.append(Hex.m33310c(e2 - e));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static long m34377a(IntList intList) {
        long j = (((intList.get(intList.size() - 1) - intList.get(0)) + 1) * 2) + 4;
        if (j <= 2147483647L) {
            return j;
        }
        return -1L;
    }
}
