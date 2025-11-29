package tencent.p800z1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.Iterator;
import java.util.List;
import tencent.p676v1.C5708a;
import tencent.p707w1.EnChar;
import tencent.p707w1.NumChar;
import tencent.p707w1.Page;
import tencent.p707w1.TxtChar;
import tencent.p738x1.ILoadListener;
import tencent.p738x1.ITxtLine;
import tencent.p738x1.ITxtTask;
import tencent.p769y1.PageData;
import tencent.p769y1.PageParam;
import tencent.p769y1.PaintContext;
import tencent.p769y1.TxtConfig;
import tencent.p769y1.TxtReaderContext;

/* renamed from: tencent.z1.a */
/* loaded from: classes.dex */
public class BitmapProduceTask implements ITxtTask {
    @Override // tencent.p738x1.ITxtTask
    /* renamed from: a */
    public void mo437a(ILoadListener cVar, TxtReaderContext sVar) {
        int i;
        int i2;
        int[] iArr;
        Page[] gVarArr;
        Bitmap bitmap;
        Iterator<ITxtLine> it;
        Bitmap bitmap2;
        C5708a.m2888j0("BitmapProduceTask", "produce bitmap");
        cVar.mo801c("start to  produce bitmap");
        PageData hVar = sVar.f26243k;
        int[] iArr2 = hVar.f26187b;
        Page[] gVarArr2 = hVar.f26186a;
        Bitmap[] bitmapArr = sVar.f26242j.f26179a;
        int length = iArr2.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr2[i3];
            Page gVar = gVarArr2[i4];
            if (i5 == 1) {
                C5708a.m2888j0("BitmapProduceTask", "page " + i4 + " neeRefresh");
                if (sVar.m764d().f26225h.booleanValue()) {
                    Bitmap bitmap3 = sVar.f26242j.f26180b;
                    PaintContext c = sVar.m765c();
                    PageParam kVar = sVar.f26235c;
                    TxtConfig d = sVar.m764d();
                    if (gVar == null || !gVar.m1941b().booleanValue() || bitmap3 == null || bitmap3.isRecycled()) {
                        gVarArr = gVarArr2;
                        iArr = iArr2;
                        i2 = length;
                        i = i3;
                        bitmap = null;
                        bitmapArr[i4] = bitmap;
                    } else {
                        Bitmap copy = bitmap3.copy(Bitmap.Config.ARGB_8888, true);
                        Canvas canvas = new Canvas(copy);
                        List<ITxtLine> list = gVar.f23181b;
                        gVarArr = gVarArr2;
                        int i6 = d.f26219b;
                        iArr = iArr2;
                        int i7 = (int) kVar.f26200h;
                        i2 = length;
                        Paint paint = c.f26204a;
                        int i8 = d.f26220c;
                        int d2 = gVar.m1939d();
                        int i9 = kVar.f26202j;
                        i = i3;
                        int i10 = d.f26219b;
                        float f = (i9 - (((i9 - (i10 * d2)) - ((d2 - 1) * kVar.f26198f)) / 2)) - i10;
                        float f2 = kVar.f26195c + i6;
                        if (!d.f26227j.booleanValue()) {
                            paint.setColor(i8);
                        }
                        Iterator<ITxtLine> it2 = list.iterator();
                        while (it2.hasNext()) {
                            ITxtLine next = it2.next();
                            if (next.mo1633d().booleanValue()) {
                                float f3 = f2;
                                for (TxtChar iVar : next.mo1634c()) {
                                    f2 = f2;
                                    if (d.f26227j.booleanValue()) {
                                        if ((iVar instanceof NumChar) || (iVar instanceof EnChar)) {
                                            paint.setColor(iVar.mo1931a());
                                        } else {
                                            paint.setColor(i8);
                                        }
                                    }
                                    canvas.drawText(String.valueOf(iVar.f23188a), f, f3, paint);
                                    iVar.f23192e = (int) f;
                                    float f4 = i6;
                                    i6 = i6;
                                    iVar.f23193f = (int) (f + f4 + 5.0f);
                                    float f5 = f3 + 5.0f;
                                    int i11 = (int) f5;
                                    iVar.f23194g = i11;
                                    it2 = it2;
                                    iVar.f23195h = (int) (i11 - iVar.f23190c);
                                    f3 = f5 + f4;
                                }
                                i6 = i6;
                                f -= i7;
                            }
                        }
                        bitmap = copy;
                        bitmapArr[i4] = bitmap;
                    }
                } else {
                    gVarArr = gVarArr2;
                    iArr = iArr2;
                    i2 = length;
                    i = i3;
                    Bitmap bitmap4 = sVar.f26242j.f26180b;
                    PaintContext c2 = sVar.m765c();
                    PageParam kVar2 = sVar.f26235c;
                    TxtConfig d3 = sVar.m764d();
                    if (gVar != null && gVar.m1941b().booleanValue() && bitmap4 != null && !bitmap4.isRecycled()) {
                        bitmap = bitmap4.copy(Bitmap.Config.ARGB_8888, true);
                        Canvas canvas2 = new Canvas(bitmap);
                        List<ITxtLine> list2 = gVar.f23181b;
                        int i12 = d3.f26219b;
                        int i13 = kVar2.f26198f + i12;
                        int i14 = kVar2.f26197e;
                        Paint paint2 = c2.f26204a;
                        int i15 = d3.f26220c;
                        float f6 = ((int) (kVar2.f26193a + 5.0f)) + 3;
                        float f7 = kVar2.f26195c + i12;
                        if (!d3.f26227j.booleanValue()) {
                            paint2.setColor(i15);
                        }
                        Iterator<ITxtLine> it3 = list2.iterator();
                        float f8 = f6;
                        while (it3.hasNext()) {
                            ITxtLine next2 = it3.next();
                            if (next2.mo1633d().booleanValue()) {
                                for (TxtChar iVar2 : next2.mo1634c()) {
                                    it3 = it3;
                                    bitmap = bitmap;
                                    if (d3.f26227j.booleanValue()) {
                                        if ((iVar2 instanceof NumChar) || (iVar2 instanceof EnChar)) {
                                            paint2.setColor(iVar2.mo1931a());
                                        } else {
                                            paint2.setColor(i15);
                                        }
                                    }
                                    canvas2.drawText(String.valueOf(iVar2.f23188a), f8, f7, paint2);
                                    iVar2.f23192e = (int) f8;
                                    int i16 = (int) (f8 + iVar2.f23190c);
                                    iVar2.f23193f = i16;
                                    int i17 = ((int) f7) + 5;
                                    iVar2.f23194g = i17;
                                    iVar2.f23195h = i17 - i12;
                                    f8 = i16 + 5.0f;
                                }
                                it = it3;
                                bitmap2 = bitmap;
                                f7 += i13;
                                if (next2.mo1631f()) {
                                    f7 += i14;
                                }
                                f8 = f6;
                            } else {
                                it = it3;
                                bitmap2 = bitmap;
                            }
                            bitmap = bitmap2;
                            it3 = it;
                        }
                        bitmapArr[i4] = bitmap;
                    }
                    bitmap = null;
                    bitmapArr[i4] = bitmap;
                }
            } else {
                gVarArr = gVarArr2;
                iArr = iArr2;
                i2 = length;
                i = i3;
                C5708a.m2888j0("BitmapProduceTask", "page " + i4 + " no neeRefresh");
            }
            i4++;
            i3 = i + 1;
            gVarArr2 = gVarArr;
            iArr2 = iArr;
            length = i2;
        }
        C5708a.m2888j0("BitmapProduceTask", "already done ,call back success");
        cVar.mo801c("already done ,call back success");
        sVar.f26241i = Boolean.TRUE;
        cVar.mo1640b();
    }
}
