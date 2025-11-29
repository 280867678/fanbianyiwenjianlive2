package com.android.p331dx.dex.file;

import com.android.p331dx.rop.annotation.Annotation;
import com.android.p331dx.rop.annotation.AnnotationVisibility;
import com.android.p331dx.rop.annotation.NameValuePair;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ByteArrayAnnotatedOutput;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: com.android.dx.dex.file.AnnotationItem */
/* loaded from: classes.dex */
public final class AnnotationItem extends OffsettedItem {

    /* renamed from: e */
    public static final TypeIdSorter f9963e = new TypeIdSorter(null);

    /* renamed from: f */
    public final Annotation f9964f;

    /* renamed from: g */
    public TypeIdItem f9965g;

    /* renamed from: h */
    public byte[] f9966h;

    /* renamed from: com.android.dx.dex.file.AnnotationItem$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C27191 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9967a = new int[AnnotationVisibility.values().length];

        static {
            try {
                f9967a[AnnotationVisibility.BUILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9967a[AnnotationVisibility.RUNTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9967a[AnnotationVisibility.SYSTEM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.android.dx.dex.file.AnnotationItem$TypeIdSorter */
    /* loaded from: classes.dex */
    private static class TypeIdSorter implements Comparator<AnnotationItem> {
        public TypeIdSorter() {
        }

        /* renamed from: a */
        public int compare(AnnotationItem annotationItem, AnnotationItem annotationItem2) {
            int e = annotationItem.f9965g.m34199e();
            int e2 = annotationItem2.f9965g.m34199e();
            if (e < e2) {
                return -1;
            }
            return e > e2 ? 1 : 0;
        }

        public /* synthetic */ TypeIdSorter(C27191 r1) {
            this();
        }
    }

    public AnnotationItem(Annotation annotation, DexFile dexFile) {
        super(1, -1);
        if (annotation != null) {
            this.f9964f = annotation;
            this.f9965g = null;
            this.f9966h = null;
            mo34108a(dexFile);
            return;
        }
        throw new NullPointerException("annotation == null");
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public int mo34116b(OffsettedItem offsettedItem) {
        return this.f9964f.compareTo(((AnnotationItem) offsettedItem).f9964f);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return this.f9964f.mo33264c();
    }

    public int hashCode() {
        return this.f9964f.hashCode();
    }

    /* renamed from: a */
    public static void m34348a(AnnotationItem[] annotationItemArr) {
        Arrays.sort(annotationItemArr, f9963e);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_ANNOTATION_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput();
        new ValueEncoder(section.m34148b(), byteArrayAnnotatedOutput).m34098a(this.f9964f, false);
        this.f9966h = byteArrayAnnotatedOutput.m33328i();
        m34169a(this.f9966h.length + 1);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        this.f9965g = dexFile.m34223q().m34120b(this.f9964f.getType());
        ValueEncoder.m34100a(dexFile, this.f9964f);
    }

    /* renamed from: a */
    public void m34349a(AnnotatedOutput annotatedOutput, String str) {
        annotatedOutput.mo33342a(0, str + "visibility: " + this.f9964f.m34072r().mo33264c());
        annotatedOutput.mo33342a(0, str + "type: " + this.f9964f.getType().mo33264c());
        for (NameValuePair nameValuePair : this.f9964f.m34073q()) {
            CstString a = nameValuePair.m34063a();
            Constant c = nameValuePair.m34061c();
            annotatedOutput.mo33342a(0, str + a.mo33264c() + ": " + ValueEncoder.m34097a(c));
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        boolean e = annotatedOutput.mo33334e();
        AnnotationVisibility r = this.f9964f.m34072r();
        if (e) {
            annotatedOutput.mo33342a(0, m34163g() + " annotation");
            annotatedOutput.mo33342a(1, "  visibility: VISBILITY_" + r);
        }
        int i = C27191.f9967a[r.ordinal()];
        if (i == 1) {
            annotatedOutput.writeByte(0);
        } else if (i == 2) {
            annotatedOutput.writeByte(1);
        } else if (i == 3) {
            annotatedOutput.writeByte(2);
        } else {
            throw new RuntimeException("shouldn't happen");
        }
        if (e) {
            new ValueEncoder(dexFile, annotatedOutput).m34098a(this.f9964f, true);
        } else {
            annotatedOutput.write(this.f9966h);
        }
    }
}
