package com.android.p331dx.dex.file;

import com.android.dex.Leb128;
import com.android.p331dx.dex.code.DalvCode;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.io.PrintWriter;

/* renamed from: com.android.dx.dex.file.EncodedMethod */
/* loaded from: classes.dex */
public final class EncodedMethod extends EncodedMember implements Comparable<EncodedMethod> {

    /* renamed from: b */
    public final CstMethodRef f10069b;

    /* renamed from: c */
    public final CodeItem f10070c;

    public EncodedMethod(CstMethodRef cstMethodRef, int i, DalvCode dalvCode, TypeList typeList) {
        super(i);
        if (cstMethodRef != null) {
            this.f10069b = cstMethodRef;
            if (dalvCode == null) {
                this.f10070c = null;
            } else {
                this.f10070c = new CodeItem(cstMethodRef, dalvCode, (i & 8) != 0, typeList);
            }
        } else {
            throw new NullPointerException("method == null");
        }
    }

    /* renamed from: a */
    public int compareTo(EncodedMethod encodedMethod) {
        return this.f10069b.compareTo(encodedMethod.f10069b);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public final String mo33264c() {
        return this.f10069b.mo33264c();
    }

    public boolean equals(Object obj) {
        return (obj instanceof EncodedMethod) && compareTo((EncodedMethod) obj) == 0;
    }

    /* renamed from: h */
    public final CstString m34211h() {
        return this.f10069b.m33795j().m33784k();
    }

    /* renamed from: i */
    public final CstMethodRef m34210i() {
        return this.f10069b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(EncodedMethod.class.getName());
        sb.append('{');
        sb.append(Hex.m33308e(m34216a()));
        sb.append(' ');
        sb.append(this.f10069b);
        if (this.f10070c != null) {
            sb.append(' ');
            sb.append(this.f10070c);
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public void m34215a(DexFile dexFile) {
        MethodIdsSection l = dexFile.m34228l();
        MixedItemSection s = dexFile.m34221s();
        l.m34176b(this.f10069b);
        CodeItem codeItem = this.f10070c;
        if (codeItem != null) {
            s.m34174a((OffsettedItem) codeItem);
        }
    }

    /* renamed from: a */
    public void m34212a(PrintWriter printWriter, boolean z) {
        CodeItem codeItem = this.f10070c;
        if (codeItem == null) {
            printWriter.println(m34210i().mo33264c() + ": abstract or native");
            return;
        }
        codeItem.m34283a(printWriter, "  ", z);
    }

    @Override // com.android.p331dx.dex.file.EncodedMember
    /* renamed from: a */
    public int mo34214a(DexFile dexFile, AnnotatedOutput annotatedOutput, int i, int i2) {
        int a = dexFile.m34228l().m34177a((CstBaseMethodRef) this.f10069b);
        int i3 = a - i;
        int a2 = m34216a();
        int c = OffsettedItem.m34166c(this.f10070c);
        if ((c != 0) == ((a2 & 1280) == 0)) {
            if (annotatedOutput.mo33334e()) {
                annotatedOutput.mo33342a(0, String.format("  [%x] %s", Integer.valueOf(i2), this.f10069b.mo33264c()));
                int a3 = Leb128.m35162a(i3);
                annotatedOutput.mo33342a(a3, "    method_idx:   " + Hex.m33305h(a));
                int a4 = Leb128.m35162a(a2);
                annotatedOutput.mo33342a(a4, "    access_flags: " + AccessFlags.m34050j(a2));
                int a5 = Leb128.m35162a(c);
                annotatedOutput.mo33342a(a5, "    code_off:     " + Hex.m33305h(c));
            }
            annotatedOutput.mo33267b(i3);
            annotatedOutput.mo33267b(a2);
            annotatedOutput.mo33267b(c);
            return a;
        }
        throw new UnsupportedOperationException("code vs. access_flags mismatch");
    }
}
