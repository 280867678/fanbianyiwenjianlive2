package tencent.p705w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import tencent.p020a0.C0820f;
import tencent.p583s1.outline;

/* renamed from: tencent.w.c */
/* loaded from: classes.dex */
public class KeyAttributes extends AbstractC5979b {

    /* renamed from: e */
    public int f22844e = -1;

    /* renamed from: f */
    public float f22845f = Float.NaN;

    /* renamed from: g */
    public float f22846g = Float.NaN;

    /* renamed from: h */
    public float f22847h = Float.NaN;

    /* renamed from: i */
    public float f22848i = Float.NaN;

    /* renamed from: j */
    public float f22849j = Float.NaN;

    /* renamed from: k */
    public float f22850k = Float.NaN;

    /* renamed from: l */
    public float f22851l = Float.NaN;

    /* renamed from: m */
    public float f22852m = Float.NaN;

    /* renamed from: n */
    public float f22853n = Float.NaN;

    /* renamed from: o */
    public float f22854o = Float.NaN;

    /* renamed from: p */
    public float f22855p = Float.NaN;

    /* renamed from: q */
    public float f22856q = Float.NaN;

    /* renamed from: r */
    public float f22857r = Float.NaN;

    /* renamed from: s */
    public float f22858s = Float.NaN;

    /* compiled from: KeyAttributes.java */
    /* renamed from: tencent.w.c$a */
    /* loaded from: classes.dex */
    public static class C5980a {

        /* renamed from: a */
        public static SparseIntArray f22859a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22859a = sparseIntArray;
            sparseIntArray.append(0, 1);
            f22859a.append(11, 2);
            f22859a.append(7, 4);
            f22859a.append(8, 5);
            f22859a.append(9, 6);
            f22859a.append(1, 19);
            f22859a.append(2, 20);
            f22859a.append(5, 7);
            f22859a.append(17, 8);
            f22859a.append(16, 9);
            f22859a.append(15, 10);
            f22859a.append(13, 12);
            f22859a.append(12, 13);
            f22859a.append(6, 14);
            f22859a.append(3, 15);
            f22859a.append(4, 16);
            f22859a.append(10, 17);
            f22859a.append(14, 18);
        }
    }

    public KeyAttributes() {
        this.f22843d = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
        if (r1.equals("scaleY") == false) goto L12;
     */
    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo2025a(java.util.HashMap<java.lang.String, tencent.p705w.SplineSet> r7) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p705w.KeyAttributes.mo2025a(java.util.HashMap):void");
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: b */
    public void mo2024b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f22845f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f22846g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f22847h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f22848i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f22849j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f22850k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f22851l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f22855p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f22856q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f22857r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f22852m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f22853n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f22853n)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f22858s)) {
            hashSet.add("progress");
        }
        if (this.f22843d.size() > 0) {
            Iterator<String> it = this.f22843d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: c */
    public void mo2023c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5261g);
        SparseIntArray sparseIntArray = C5980a.f22859a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (C5980a.f22859a.get(index)) {
                case 1:
                    this.f22845f = obtainStyledAttributes.getFloat(index, this.f22845f);
                    break;
                case 2:
                    this.f22846g = obtainStyledAttributes.getDimension(index, this.f22846g);
                    break;
                case 3:
                case 11:
                default:
                    StringBuilder T = outline.m3646T("unused attribute 0x");
                    T.append(Integer.toHexString(index));
                    T.append("   ");
                    T.append(C5980a.f22859a.get(index));
                    Log.e("KeyAttribute", T.toString());
                    break;
                case 4:
                    this.f22847h = obtainStyledAttributes.getFloat(index, this.f22847h);
                    break;
                case 5:
                    this.f22848i = obtainStyledAttributes.getFloat(index, this.f22848i);
                    break;
                case 6:
                    this.f22849j = obtainStyledAttributes.getFloat(index, this.f22849j);
                    break;
                case 7:
                    this.f22853n = obtainStyledAttributes.getFloat(index, this.f22853n);
                    break;
                case 8:
                    this.f22852m = obtainStyledAttributes.getFloat(index, this.f22852m);
                    break;
                case 9:
                    obtainStyledAttributes.getString(index);
                    break;
                case 10:
                    if (!MotionLayout.f535M0) {
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f22842c = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f22841b = obtainStyledAttributes.getResourceId(index, this.f22841b);
                            break;
                        }
                    } else {
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f22841b);
                        this.f22841b = resourceId;
                        if (resourceId == -1) {
                            this.f22842c = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            break;
                        }
                    }
                case 12:
                    this.f22840a = obtainStyledAttributes.getInt(index, this.f22840a);
                    break;
                case 13:
                    this.f22844e = obtainStyledAttributes.getInteger(index, this.f22844e);
                    break;
                case 14:
                    this.f22854o = obtainStyledAttributes.getFloat(index, this.f22854o);
                    break;
                case 15:
                    this.f22855p = obtainStyledAttributes.getDimension(index, this.f22855p);
                    break;
                case 16:
                    this.f22856q = obtainStyledAttributes.getDimension(index, this.f22856q);
                    break;
                case 17:
                    this.f22857r = obtainStyledAttributes.getDimension(index, this.f22857r);
                    break;
                case 18:
                    this.f22858s = obtainStyledAttributes.getFloat(index, this.f22858s);
                    break;
                case 19:
                    this.f22850k = obtainStyledAttributes.getDimension(index, this.f22850k);
                    break;
                case 20:
                    this.f22851l = obtainStyledAttributes.getDimension(index, this.f22851l);
                    break;
            }
        }
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: d */
    public void mo2026d(HashMap<String, Integer> hashMap) {
        if (this.f22844e != -1) {
            if (!Float.isNaN(this.f22845f)) {
                hashMap.put("alpha", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22846g)) {
                hashMap.put("elevation", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22847h)) {
                hashMap.put("rotation", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22848i)) {
                hashMap.put("rotationX", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22849j)) {
                hashMap.put("rotationY", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22850k)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22851l)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22855p)) {
                hashMap.put("translationX", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22856q)) {
                hashMap.put("translationY", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22857r)) {
                hashMap.put("translationZ", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22852m)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22853n)) {
                hashMap.put("scaleX", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22854o)) {
                hashMap.put("scaleY", Integer.valueOf(this.f22844e));
            }
            if (!Float.isNaN(this.f22858s)) {
                hashMap.put("progress", Integer.valueOf(this.f22844e));
            }
            if (this.f22843d.size() > 0) {
                for (String str : this.f22843d.keySet()) {
                    hashMap.put(outline.m3662D("CUSTOM,", str), Integer.valueOf(this.f22844e));
                }
            }
        }
    }
}
