package com.android.p331dx.dex.file;

import com.android.dex.Leb128;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.EncodedField */
/* loaded from: classes.dex */
public final class EncodedField extends EncodedMember implements Comparable<EncodedField> {

    /* renamed from: b */
    public final CstFieldRef f10067b;

    public EncodedField(CstFieldRef cstFieldRef, int i) {
        super(i);
        if (cstFieldRef != null) {
            this.f10067b = cstFieldRef;
            return;
        }
        throw new NullPointerException("field == null");
    }

    /* renamed from: a */
    public int compareTo(EncodedField encodedField) {
        return this.f10067b.compareTo(encodedField.f10067b);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10067b.mo33264c();
    }

    public boolean equals(Object obj) {
        return (obj instanceof EncodedField) && compareTo((EncodedField) obj) == 0;
    }

    /* renamed from: h */
    public CstFieldRef m34217h() {
        return this.f10067b;
    }

    public int hashCode() {
        return this.f10067b.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(EncodedField.class.getName());
        sb.append('{');
        sb.append(Hex.m33308e(m34216a()));
        sb.append(' ');
        sb.append(this.f10067b);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public void m34219a(DexFile dexFile) {
        dexFile.m34234f().m34203b(this.f10067b);
    }

    @Override // com.android.p331dx.dex.file.EncodedMember
    /* renamed from: a */
    public int mo34214a(DexFile dexFile, AnnotatedOutput annotatedOutput, int i, int i2) {
        int a = dexFile.m34234f().m34204a(this.f10067b);
        int i3 = a - i;
        int a2 = m34216a();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, String.format("  [%x] %s", Integer.valueOf(i2), this.f10067b.mo33264c()));
            int a3 = Leb128.m35162a(i3);
            annotatedOutput.mo33342a(a3, "    field_idx:    " + Hex.m33305h(a));
            int a4 = Leb128.m35162a(a2);
            annotatedOutput.mo33342a(a4, "    access_flags: " + AccessFlags.m34058b(a2));
        }
        annotatedOutput.mo33267b(i3);
        annotatedOutput.mo33267b(a2);
        return a;
    }
}
