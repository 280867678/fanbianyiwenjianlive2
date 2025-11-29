package tencent.p769y1;

import tencent.p676v1.C5708a;
import tencent.p707w1.EnChar;
import tencent.p707w1.NumChar;
import tencent.p707w1.TxtChar;
import tencent.p707w1.TxtLine;
import tencent.p738x1.IPageDataPipeline;
import tencent.p738x1.ITxtLine;

/* renamed from: tencent.y1.t */
/* loaded from: classes.dex */
public class VerticalPageDataPipeline implements IPageDataPipeline {

    /* renamed from: a */
    public TxtReaderContext f26244a;

    public VerticalPageDataPipeline(TxtReaderContext sVar) {
        this.f26244a = sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118 A[SYNTHETIC] */
    @Override // tencent.p738x1.IPageDataPipeline
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p707w1.Page mo763a(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p769y1.VerticalPageDataPipeline.mo763a(int, int):tencent.w1.g");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7 A[EDGE_INSN: B:77:0x00d7->B:43:0x00d7 ?: BREAK  , SYNTHETIC] */
    @Override // tencent.p738x1.IPageDataPipeline
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p707w1.Page mo762b(int r21, int r22) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p769y1.VerticalPageDataPipeline.mo762b(int, int):tencent.w1.g");
    }

    /* renamed from: c */
    public final ITxtLine m761c(String str, int i, int i2, float[] fArr) {
        char[] charArray;
        TxtChar iVar;
        if (str == null || str.length() <= 0) {
            return null;
        }
        TxtLine kVar = new TxtLine();
        int i3 = 2;
        for (char c : str.toCharArray()) {
            if (Boolean.valueOf(Character.isDigit(c)).booleanValue()) {
                iVar = new NumChar(c);
            } else if (C5708a.m2896f0(c).booleanValue()) {
                iVar = new EnChar(c);
            } else {
                iVar = new TxtChar(c);
            }
            iVar.f23189b = i;
            i2++;
            iVar.f23191d = i2;
            i3++;
            iVar.f23190c = fArr[i3];
            kVar.m1929h(iVar);
        }
        return kVar;
    }
}
