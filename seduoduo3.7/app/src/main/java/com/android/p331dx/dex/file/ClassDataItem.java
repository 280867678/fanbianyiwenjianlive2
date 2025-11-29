package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.rop.cst.CstLiteralBits;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.Zeroes;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ByteArrayAnnotatedOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.android.dx.dex.file.ClassDataItem */
/* loaded from: classes.dex */
public final class ClassDataItem extends OffsettedItem {

    /* renamed from: e */
    public final ArrayList<EncodedField> f9997e;

    /* renamed from: f */
    public final HashMap<EncodedField, Constant> f9998f;

    /* renamed from: g */
    public final ArrayList<EncodedField> f9999g;

    /* renamed from: h */
    public final ArrayList<EncodedMethod> f10000h;

    /* renamed from: i */
    public final ArrayList<EncodedMethod> f10001i;

    /* renamed from: j */
    public CstArray f10002j;

    /* renamed from: k */
    public byte[] f10003k;
    public final CstType thisClass;

    public ClassDataItem(CstType cstType) {
        super(1, -1);
        if (cstType != null) {
            this.thisClass = cstType;
            this.f9997e = new ArrayList<>(20);
            this.f9998f = new HashMap<>(40);
            this.f9999g = new ArrayList<>(20);
            this.f10000h = new ArrayList<>(20);
            this.f10001i = new ArrayList<>(20);
            this.f10002j = null;
            return;
        }
        throw new NullPointerException("thisClass == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_CLASS_DATA_ITEM;
    }

    /* renamed from: b */
    public void m34308b(EncodedMethod encodedMethod) {
        if (encodedMethod != null) {
            this.f10001i.add(encodedMethod);
            return;
        }
        throw new NullPointerException("method == null");
    }

    /* renamed from: c */
    public final void m34307c(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        boolean e = annotatedOutput.mo33334e();
        if (e) {
            annotatedOutput.mo33342a(0, m34163g() + " class data for " + this.thisClass.mo33264c());
        }
        m34313a(dexFile, annotatedOutput, "static_fields", this.f9997e.size());
        m34313a(dexFile, annotatedOutput, "instance_fields", this.f9999g.size());
        m34313a(dexFile, annotatedOutput, "direct_methods", this.f10000h.size());
        m34313a(dexFile, annotatedOutput, "virtual_methods", this.f10001i.size());
        m34312a(dexFile, annotatedOutput, "static_fields", this.f9997e);
        m34312a(dexFile, annotatedOutput, "instance_fields", this.f9999g);
        m34312a(dexFile, annotatedOutput, "direct_methods", this.f10000h);
        m34312a(dexFile, annotatedOutput, "virtual_methods", this.f10001i);
        if (e) {
            annotatedOutput.mo33335d();
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return toString();
    }

    /* renamed from: i */
    public ArrayList<EncodedMethod> m34306i() {
        ArrayList<EncodedMethod> arrayList = new ArrayList<>(this.f10000h.size() + this.f10001i.size());
        arrayList.addAll(this.f10000h);
        arrayList.addAll(this.f10001i);
        return arrayList;
    }

    /* renamed from: j */
    public CstArray m34305j() {
        if (this.f10002j == null && this.f9997e.size() != 0) {
            this.f10002j = m34303p();
        }
        return this.f10002j;
    }

    /* renamed from: k */
    public boolean m34304k() {
        return this.f9997e.isEmpty() && this.f9999g.isEmpty() && this.f10000h.isEmpty() && this.f10001i.isEmpty();
    }

    /* renamed from: p */
    public final CstArray m34303p() {
        Collections.sort(this.f9997e);
        int size = this.f9997e.size();
        while (size > 0) {
            Constant constant = this.f9998f.get(this.f9997e.get(size - 1));
            if (constant instanceof CstLiteralBits) {
                if (((CstLiteralBits) constant).mo33799q() != 0) {
                    break;
                }
                size--;
            } else if (constant != null) {
                break;
            } else {
                size--;
            }
        }
        if (size == 0) {
            return null;
        }
        CstArray.List list = new CstArray.List(size);
        for (int i = 0; i < size; i++) {
            EncodedField encodedField = this.f9997e.get(i);
            Constant constant2 = this.f9998f.get(encodedField);
            if (constant2 == null) {
                constant2 = Zeroes.m33754a(encodedField.m34217h().getType());
            }
            list.m33840a(i, constant2);
        }
        list.mo33273j();
        return new CstArray(list);
    }

    /* renamed from: a */
    public void m34310a(EncodedField encodedField, Constant constant) {
        if (encodedField == null) {
            throw new NullPointerException("field == null");
        } else if (this.f10002j == null) {
            this.f9997e.add(encodedField);
            this.f9998f.put(encodedField, constant);
        } else {
            throw new UnsupportedOperationException("static fields already sorted");
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput();
        m34307c(section.m34148b(), byteArrayAnnotatedOutput);
        this.f10003k = byteArrayAnnotatedOutput.m33328i();
        m34169a(this.f10003k.length);
    }

    /* renamed from: a */
    public void m34311a(EncodedField encodedField) {
        if (encodedField != null) {
            this.f9999g.add(encodedField);
            return;
        }
        throw new NullPointerException("field == null");
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        if (annotatedOutput.mo33334e()) {
            m34307c(dexFile, annotatedOutput);
        } else {
            annotatedOutput.write(this.f10003k);
        }
    }

    /* renamed from: a */
    public void m34309a(EncodedMethod encodedMethod) {
        if (encodedMethod != null) {
            this.f10000h.add(encodedMethod);
            return;
        }
        throw new NullPointerException("method == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        if (!this.f9997e.isEmpty()) {
            m34305j();
            Iterator<EncodedField> it = this.f9997e.iterator();
            while (it.hasNext()) {
                it.next().m34219a(dexFile);
            }
        }
        if (!this.f9999g.isEmpty()) {
            Collections.sort(this.f9999g);
            Iterator<EncodedField> it2 = this.f9999g.iterator();
            while (it2.hasNext()) {
                it2.next().m34219a(dexFile);
            }
        }
        if (!this.f10000h.isEmpty()) {
            Collections.sort(this.f10000h);
            Iterator<EncodedMethod> it3 = this.f10000h.iterator();
            while (it3.hasNext()) {
                it3.next().m34215a(dexFile);
            }
        }
        if (!this.f10001i.isEmpty()) {
            Collections.sort(this.f10001i);
            Iterator<EncodedMethod> it4 = this.f10001i.iterator();
            while (it4.hasNext()) {
                it4.next().m34215a(dexFile);
            }
        }
    }

    /* renamed from: a */
    public static void m34313a(DexFile dexFile, AnnotatedOutput annotatedOutput, String str, int i) {
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33339a(String.format("  %-21s %08x", str + "_size:", Integer.valueOf(i)));
        }
        annotatedOutput.mo33267b(i);
    }

    /* renamed from: a */
    public static void m34312a(DexFile dexFile, AnnotatedOutput annotatedOutput, String str, ArrayList<? extends EncodedMember> arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            if (annotatedOutput.mo33334e()) {
                annotatedOutput.mo33342a(0, "  " + str + ":");
            }
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i = arrayList.get(i2).mo34214a(dexFile, annotatedOutput, i, i2);
            }
        }
    }
}
