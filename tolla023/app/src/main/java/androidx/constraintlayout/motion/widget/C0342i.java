package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0416f;
import java.util.HashMap;
import p006b.p021e.p022a.p023a.C0953c;

/* renamed from: androidx.constraintlayout.motion.widget.i */
/* loaded from: classes.dex */
public class C0342i extends AbstractC0344j {

    /* renamed from: h */
    String f1599h = null;

    /* renamed from: i */
    int f1600i = AbstractC0318c.f1526a;

    /* renamed from: j */
    int f1601j = 0;

    /* renamed from: k */
    float f1602k = Float.NaN;

    /* renamed from: l */
    float f1603l = Float.NaN;

    /* renamed from: m */
    float f1604m = Float.NaN;

    /* renamed from: n */
    float f1605n = Float.NaN;

    /* renamed from: o */
    float f1606o = Float.NaN;

    /* renamed from: p */
    float f1607p = Float.NaN;

    /* renamed from: q */
    int f1608q = 0;

    /* renamed from: r */
    private float f1609r = Float.NaN;

    /* renamed from: s */
    private float f1610s = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.i$a */
    /* loaded from: classes.dex */
    private static class C0343a {

        /* renamed from: a */
        private static SparseIntArray f1611a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1611a = sparseIntArray;
            sparseIntArray.append(C0416f.f2559u4, 1);
            f1611a.append(C0416f.f2541s4, 2);
            f1611a.append(C0416f.f2141B4, 3);
            f1611a.append(C0416f.f2523q4, 4);
            f1611a.append(C0416f.f2532r4, 5);
            f1611a.append(C0416f.f2595y4, 6);
            f1611a.append(C0416f.f2604z4, 7);
            f1611a.append(C0416f.f2550t4, 9);
            f1611a.append(C0416f.f2132A4, 8);
            f1611a.append(C0416f.f2586x4, 11);
            f1611a.append(C0416f.f2577w4, 12);
            f1611a.append(C0416f.f2568v4, 10);
        }

        /* renamed from: b */
        public static void m26221b(C0342i c0342i, TypedArray typedArray) {
            float f;
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1611a.get(index)) {
                    case 1:
                        if (MotionLayout.f1407x) {
                            int resourceId = typedArray.getResourceId(index, c0342i.f1528c);
                            c0342i.f1528c = resourceId;
                            if (resourceId != -1) {
                            }
                            c0342i.f1529d = typedArray.getString(index);
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0342i.f1528c = typedArray.getResourceId(index, c0342i.f1528c);
                                continue;
                            }
                            c0342i.f1529d = typedArray.getString(index);
                        }
                    case 2:
                        c0342i.f1527b = typedArray.getInt(index, c0342i.f1527b);
                        continue;
                    case 3:
                        c0342i.f1599h = typedArray.peekValue(index).type == 3 ? typedArray.getString(index) : C0953c.f4953b[typedArray.getInteger(index, 0)];
                        continue;
                    case 4:
                        c0342i.f1612g = typedArray.getInteger(index, c0342i.f1612g);
                        continue;
                    case 5:
                        c0342i.f1601j = typedArray.getInt(index, c0342i.f1601j);
                        continue;
                    case 6:
                        c0342i.f1604m = typedArray.getFloat(index, c0342i.f1604m);
                        continue;
                    case 7:
                        c0342i.f1605n = typedArray.getFloat(index, c0342i.f1605n);
                        continue;
                    case 8:
                        f = typedArray.getFloat(index, c0342i.f1603l);
                        c0342i.f1602k = f;
                        break;
                    case 9:
                        c0342i.f1608q = typedArray.getInt(index, c0342i.f1608q);
                        continue;
                    case 10:
                        c0342i.f1600i = typedArray.getInt(index, c0342i.f1600i);
                        continue;
                    case 11:
                        c0342i.f1602k = typedArray.getFloat(index, c0342i.f1602k);
                        continue;
                    case 12:
                        f = typedArray.getFloat(index, c0342i.f1603l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1611a.get(index));
                        continue;
                }
                c0342i.f1603l = f;
            }
            if (c0342i.f1527b == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public C0342i() {
        this.f1530e = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: a */
    public void mo26184a(HashMap<String, AbstractC0357r> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: c */
    public void mo26182c(Context context, AttributeSet attributeSet) {
        C0343a.m26221b(this, context.obtainStyledAttributes(attributeSet, C0416f.f2514p4));
    }
}
