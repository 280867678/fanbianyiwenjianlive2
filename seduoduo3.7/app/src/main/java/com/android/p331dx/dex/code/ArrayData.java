package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstLiteral32;
import com.android.p331dx.rop.cst.CstLiteral64;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.code.ArrayData */
/* loaded from: classes.dex */
public final class ArrayData extends VariableSizeInsn {

    /* renamed from: e */
    public final CodeAddress f9611e;

    /* renamed from: f */
    public final ArrayList<Constant> f9612f;

    /* renamed from: g */
    public final Constant f9613g;

    /* renamed from: h */
    public final int f9614h;

    /* renamed from: i */
    public final int f9615i;

    public ArrayData(SourcePosition sourcePosition, CodeAddress codeAddress, ArrayList<Constant> arrayList, Constant constant) {
        super(sourcePosition, RegisterSpecList.f10535c);
        if (codeAddress == null) {
            throw new NullPointerException("user == null");
        } else if (arrayList == null) {
            throw new NullPointerException("values == null");
        } else if (arrayList.size() > 0) {
            this.f9613g = constant;
            if (constant == CstType.f10830m || constant == CstType.f10829l) {
                this.f9614h = 1;
            } else if (constant == CstType.f10836s || constant == CstType.f10831n) {
                this.f9614h = 2;
            } else if (constant == CstType.f10835r || constant == CstType.f10833p) {
                this.f9614h = 4;
            } else if (constant == CstType.f10834q || constant == CstType.f10832o) {
                this.f9614h = 8;
            } else {
                throw new IllegalArgumentException("Unexpected constant type");
            }
            this.f9611e = codeAddress;
            this.f9612f = arrayList;
            this.f9615i = arrayList.size();
        } else {
            throw new IllegalArgumentException("Illegal number of init values");
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public void mo34364a(AnnotatedOutput annotatedOutput) {
        int size = this.f9612f.size();
        annotatedOutput.writeShort(768);
        annotatedOutput.writeShort(this.f9614h);
        annotatedOutput.writeInt(this.f9615i);
        int i = this.f9614h;
        if (i == 1) {
            for (int i2 = 0; i2 < size; i2++) {
                annotatedOutput.writeByte((byte) ((CstLiteral32) this.f9612f.get(i2)).mo33800p());
            }
        } else if (i == 2) {
            for (int i3 = 0; i3 < size; i3++) {
                annotatedOutput.writeShort((short) ((CstLiteral32) this.f9612f.get(i3)).mo33800p());
            }
        } else if (i == 4) {
            for (int i4 = 0; i4 < size; i4++) {
                annotatedOutput.writeInt(((CstLiteral32) this.f9612f.get(i4)).mo33800p());
            }
        } else if (i == 8) {
            for (int i5 = 0; i5 < size; i5++) {
                annotatedOutput.writeLong(((CstLiteral64) this.f9612f.get(i5)).mo33799q());
            }
        }
        if (this.f9614h == 1 && size % 2 != 0) {
            annotatedOutput.writeByte(0);
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public int mo34363b() {
        return (((this.f9615i * this.f9614h) + 1) / 2) + 4;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new ArrayData(m34528i(), this.f9611e, this.f9612f, this.f9613g);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        StringBuilder sb = new StringBuilder(100);
        int size = this.f9612f.size();
        for (int i = 0; i < size; i++) {
            sb.append("\n    ");
            sb.append(i);
            sb.append(": ");
            sb.append(this.f9612f.get(i).mo33264c());
        }
        return sb.toString();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34376a(boolean z) {
        int e = this.f9611e.m34532e();
        StringBuilder sb = new StringBuilder(100);
        int size = this.f9612f.size();
        sb.append("fill-array-data-payload // for fill-array-data @ ");
        sb.append(Hex.m33308e(e));
        for (int i = 0; i < size; i++) {
            sb.append("\n  ");
            sb.append(i);
            sb.append(": ");
            sb.append(this.f9612f.get(i).mo33264c());
        }
        return sb.toString();
    }
}
