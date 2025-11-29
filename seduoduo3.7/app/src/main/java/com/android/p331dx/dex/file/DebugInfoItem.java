package com.android.p331dx.dex.file;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.dex.code.DalvCode;
import com.android.p331dx.dex.code.DalvInsnList;
import com.android.p331dx.dex.code.LocalList;
import com.android.p331dx.dex.code.PositionList;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.util.AnnotatedOutput;
import java.io.PrintWriter;

/* renamed from: com.android.dx.dex.file.DebugInfoItem */
/* loaded from: classes.dex */
public class DebugInfoItem extends OffsettedItem {

    /* renamed from: e */
    public final DalvCode f10041e;

    /* renamed from: f */
    public byte[] f10042f;

    /* renamed from: g */
    public final boolean f10043g;

    /* renamed from: h */
    public final CstMethodRef f10044h;

    public DebugInfoItem(DalvCode dalvCode, boolean z, CstMethodRef cstMethodRef) {
        super(1, -1);
        if (dalvCode != null) {
            this.f10041e = dalvCode;
            this.f10043g = z;
            this.f10044h = cstMethodRef;
            return;
        }
        throw new NullPointerException("code == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_DEBUG_INFO_ITEM;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        try {
            this.f10042f = m34251a(section.m34148b(), null, null, null, false);
            m34169a(this.f10042f.length);
        } catch (RuntimeException e) {
            throw ExceptionWithContext.m35147a(e, "...while placing debug info for " + this.f10044h.mo33264c());
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        throw new RuntimeException("unsupported");
    }

    /* renamed from: a */
    public void m34252a(DexFile dexFile, AnnotatedOutput annotatedOutput, String str) {
        m34251a(dexFile, str, null, annotatedOutput, false);
    }

    /* renamed from: a */
    public void m34250a(PrintWriter printWriter, String str) {
        m34251a(null, str, printWriter, null, false);
    }

    /* renamed from: a */
    public final byte[] m34251a(DexFile dexFile, String str, PrintWriter printWriter, AnnotatedOutput annotatedOutput, boolean z) {
        return m34249b(dexFile, str, printWriter, annotatedOutput, z);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33339a(m34163g() + " debug info");
            m34251a(dexFile, null, null, annotatedOutput, true);
        }
        annotatedOutput.write(this.f10042f);
    }

    /* renamed from: b */
    public final byte[] m34249b(DexFile dexFile, String str, PrintWriter printWriter, AnnotatedOutput annotatedOutput, boolean z) {
        PositionList g = this.f10041e.m34543g();
        LocalList f = this.f10041e.m34544f();
        DalvInsnList e = this.f10041e.m34545e();
        DebugInfoEncoder debugInfoEncoder = new DebugInfoEncoder(g, f, dexFile, e.m34519r(), e.m34517t(), this.f10043g, this.f10044h);
        if (printWriter == null && annotatedOutput == null) {
            return debugInfoEncoder.m34266b();
        }
        return debugInfoEncoder.m34268a(str, printWriter, annotatedOutput, z);
    }
}
