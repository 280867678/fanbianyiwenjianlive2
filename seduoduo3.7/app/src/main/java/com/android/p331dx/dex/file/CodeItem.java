package com.android.p331dx.dex.file;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.dex.code.DalvCode;
import com.android.p331dx.dex.code.DalvInsnList;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.io.PrintWriter;
import java.util.Iterator;

/* renamed from: com.android.dx.dex.file.CodeItem */
/* loaded from: classes.dex */
public final class CodeItem extends OffsettedItem {

    /* renamed from: e */
    public final CstMethodRef f10013e;

    /* renamed from: f */
    public final DalvCode f10014f;

    /* renamed from: g */
    public CatchStructs f10015g;

    /* renamed from: h */
    public final boolean f10016h;

    /* renamed from: i */
    public final TypeList f10017i;

    /* renamed from: j */
    public DebugInfoItem f10018j;

    public CodeItem(CstMethodRef cstMethodRef, DalvCode dalvCode, boolean z, TypeList typeList) {
        super(4, -1);
        if (cstMethodRef == null) {
            throw new NullPointerException("ref == null");
        } else if (dalvCode == null) {
            throw new NullPointerException("code == null");
        } else if (typeList != null) {
            this.f10013e = cstMethodRef;
            this.f10014f = dalvCode;
            this.f10016h = z;
            this.f10017i = typeList;
            this.f10015g = null;
            this.f10018j = null;
        } else {
            throw new NullPointerException("throwsList == null");
        }
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_CODE_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        int i2;
        final DexFile b = section.m34148b();
        this.f10014f.m34549a(new DalvCode.AssignIndicesCallback() { // from class: com.android.dx.dex.file.CodeItem.1
            @Override // com.android.p331dx.dex.code.DalvCode.AssignIndicesCallback
            /* renamed from: a */
            public int mo34278a(Constant constant) {
                IndexedItem a = b.m34245a(constant);
                if (a == null) {
                    return -1;
                }
                return a.m34199e();
            }
        });
        CatchStructs catchStructs = this.f10015g;
        if (catchStructs != null) {
            catchStructs.m34319a(b);
            i2 = this.f10015g.m34314c();
        } else {
            i2 = 0;
        }
        int r = this.f10014f.m34545e().m34519r();
        if ((r & 1) != 0) {
            r++;
        }
        m34169a((r * 2) + 16 + i2);
    }

    /* renamed from: c */
    public final void m34282c(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        try {
            this.f10014f.m34545e().m34522a(annotatedOutput);
        } catch (RuntimeException e) {
            throw ExceptionWithContext.m35147a(e, "...while writing instructions for " + this.f10013e.mo33264c());
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return this.f10013e.mo33264c();
    }

    /* renamed from: i */
    public final int m34281i() {
        return this.f10013e.m33838a(this.f10016h);
    }

    /* renamed from: j */
    public final int m34280j() {
        return this.f10014f.m34545e().m34518s();
    }

    /* renamed from: k */
    public final int m34279k() {
        return this.f10014f.m34545e().m34517t();
    }

    public String toString() {
        return "CodeItem{" + mo34103h() + "}";
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        MixedItemSection a = dexFile.m34248a();
        TypeIdsSection q = dexFile.m34223q();
        if (this.f10014f.m34540j() || this.f10014f.m34541i()) {
            this.f10018j = new DebugInfoItem(this.f10014f, this.f10016h, this.f10013e);
            a.m34174a((OffsettedItem) this.f10018j);
        }
        if (this.f10014f.m34542h()) {
            Iterator<Type> it = this.f10014f.m34548b().iterator();
            while (it.hasNext()) {
                q.m34119b(it.next());
            }
            this.f10015g = new CatchStructs(this.f10014f);
        }
        Iterator<Constant> it2 = this.f10014f.m34546d().iterator();
        while (it2.hasNext()) {
            dexFile.m34239b(it2.next());
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        boolean e = annotatedOutput.mo33334e();
        int k = m34279k();
        int j = m34280j();
        int i = m34281i();
        int r = this.f10014f.m34545e().m34519r();
        boolean z = (r & 1) != 0;
        CatchStructs catchStructs = this.f10015g;
        int b = catchStructs == null ? 0 : catchStructs.m34315b();
        DebugInfoItem debugInfoItem = this.f10018j;
        int e2 = debugInfoItem == null ? 0 : debugInfoItem.m34165e();
        if (e) {
            annotatedOutput.mo33342a(0, m34163g() + ' ' + this.f10013e.mo33264c());
            StringBuilder sb = new StringBuilder();
            sb.append("  registers_size: ");
            sb.append(Hex.m33308e(k));
            annotatedOutput.mo33342a(2, sb.toString());
            annotatedOutput.mo33342a(2, "  ins_size:       " + Hex.m33308e(i));
            annotatedOutput.mo33342a(2, "  outs_size:      " + Hex.m33308e(j));
            annotatedOutput.mo33342a(2, "  tries_size:     " + Hex.m33308e(b));
            annotatedOutput.mo33342a(4, "  debug_off:      " + Hex.m33305h(e2));
            annotatedOutput.mo33342a(4, "  insns_size:     " + Hex.m33305h(r));
            if (this.f10017i.size() != 0) {
                annotatedOutput.mo33342a(0, "  throws " + StdTypeList.m33734b(this.f10017i));
            }
        }
        annotatedOutput.writeShort(k);
        annotatedOutput.writeShort(i);
        annotatedOutput.writeShort(j);
        annotatedOutput.writeShort(b);
        annotatedOutput.writeInt(e2);
        annotatedOutput.writeInt(r);
        m34282c(dexFile, annotatedOutput);
        if (this.f10015g != null) {
            if (z) {
                if (e) {
                    annotatedOutput.mo33342a(2, "  padding: 0");
                }
                annotatedOutput.writeShort(0);
            }
            this.f10015g.m34318a(dexFile, annotatedOutput);
        }
        if (e && this.f10018j != null) {
            annotatedOutput.mo33342a(0, "  debug info");
            this.f10018j.m34252a(dexFile, annotatedOutput, "    ");
        }
    }

    /* renamed from: a */
    public void m34283a(PrintWriter printWriter, String str, boolean z) {
        printWriter.println(this.f10013e.mo33264c() + ":");
        DalvInsnList e = this.f10014f.m34545e();
        printWriter.println("regs: " + Hex.m33308e(m34279k()) + "; ins: " + Hex.m33308e(m34281i()) + "; outs: " + Hex.m33308e(m34280j()));
        e.m34521a(printWriter, str, z);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("  ");
        String sb2 = sb.toString();
        if (this.f10015g != null) {
            printWriter.print(str);
            printWriter.println("catches");
            this.f10015g.m34317a(printWriter, sb2);
        }
        if (this.f10018j != null) {
            printWriter.print(str);
            printWriter.println("debug info");
            this.f10018j.m34250a(printWriter, sb2);
        }
    }
}
