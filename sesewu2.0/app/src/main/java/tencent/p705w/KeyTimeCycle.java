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

/* renamed from: tencent.w.j */
/* loaded from: classes.dex */
public class KeyTimeCycle extends AbstractC5979b {

    /* renamed from: e */
    public int f22911e = -1;

    /* renamed from: f */
    public float f22912f = Float.NaN;

    /* renamed from: g */
    public float f22913g = Float.NaN;

    /* renamed from: h */
    public float f22914h = Float.NaN;

    /* renamed from: i */
    public float f22915i = Float.NaN;

    /* renamed from: j */
    public float f22916j = Float.NaN;

    /* renamed from: k */
    public float f22917k = Float.NaN;

    /* renamed from: l */
    public float f22918l = Float.NaN;

    /* renamed from: m */
    public float f22919m = Float.NaN;

    /* renamed from: n */
    public float f22920n = Float.NaN;

    /* renamed from: o */
    public float f22921o = Float.NaN;

    /* renamed from: p */
    public float f22922p = Float.NaN;

    /* renamed from: q */
    public float f22923q = Float.NaN;

    /* renamed from: r */
    public int f22924r = 0;

    /* renamed from: s */
    public float f22925s = Float.NaN;

    /* renamed from: t */
    public float f22926t = 0.0f;

    /* compiled from: KeyTimeCycle.java */
    /* renamed from: tencent.w.j$a */
    /* loaded from: classes.dex */
    public static class C5999a {

        /* renamed from: a */
        public static SparseIntArray f22927a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22927a = sparseIntArray;
            sparseIntArray.append(0, 1);
            f22927a.append(9, 2);
            f22927a.append(5, 4);
            f22927a.append(6, 5);
            f22927a.append(7, 6);
            f22927a.append(3, 7);
            f22927a.append(15, 8);
            f22927a.append(14, 9);
            f22927a.append(13, 10);
            f22927a.append(11, 12);
            f22927a.append(10, 13);
            f22927a.append(4, 14);
            f22927a.append(1, 15);
            f22927a.append(2, 16);
            f22927a.append(8, 17);
            f22927a.append(12, 18);
            f22927a.append(18, 20);
            f22927a.append(17, 21);
            f22927a.append(19, 19);
        }
    }

    public KeyTimeCycle() {
        this.f22843d = new HashMap<>();
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: a */
    public void mo2025a(HashMap<String, SplineSet> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: b */
    public void mo2024b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f22912f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f22913g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f22914h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f22915i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f22916j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f22920n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f22921o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f22922p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f22917k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f22918l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f22919m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f22923q)) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5264j);
        SparseIntArray sparseIntArray = C5999a.f22927a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (C5999a.f22927a.get(index)) {
                case 1:
                    this.f22912f = obtainStyledAttributes.getFloat(index, this.f22912f);
                    break;
                case 2:
                    this.f22913g = obtainStyledAttributes.getDimension(index, this.f22913g);
                    break;
                case 3:
                case 11:
                default:
                    StringBuilder T = outline.m3646T("unused attribute 0x");
                    T.append(Integer.toHexString(index));
                    T.append("   ");
                    T.append(C5999a.f22927a.get(index));
                    Log.e("KeyTimeCycle", T.toString());
                    break;
                case 4:
                    this.f22914h = obtainStyledAttributes.getFloat(index, this.f22914h);
                    break;
                case 5:
                    this.f22915i = obtainStyledAttributes.getFloat(index, this.f22915i);
                    break;
                case 6:
                    this.f22916j = obtainStyledAttributes.getFloat(index, this.f22916j);
                    break;
                case 7:
                    this.f22918l = obtainStyledAttributes.getFloat(index, this.f22918l);
                    break;
                case 8:
                    this.f22917k = obtainStyledAttributes.getFloat(index, this.f22917k);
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
                    this.f22911e = obtainStyledAttributes.getInteger(index, this.f22911e);
                    break;
                case 14:
                    this.f22919m = obtainStyledAttributes.getFloat(index, this.f22919m);
                    break;
                case 15:
                    this.f22920n = obtainStyledAttributes.getDimension(index, this.f22920n);
                    break;
                case 16:
                    this.f22921o = obtainStyledAttributes.getDimension(index, this.f22921o);
                    break;
                case 17:
                    this.f22922p = obtainStyledAttributes.getDimension(index, this.f22922p);
                    break;
                case 18:
                    this.f22923q = obtainStyledAttributes.getFloat(index, this.f22923q);
                    break;
                case 19:
                    this.f22924r = obtainStyledAttributes.getInt(index, this.f22924r);
                    break;
                case 20:
                    this.f22925s = obtainStyledAttributes.getFloat(index, this.f22925s);
                    break;
                case 21:
                    if (obtainStyledAttributes.peekValue(index).type == 5) {
                        this.f22926t = obtainStyledAttributes.getDimension(index, this.f22926t);
                        break;
                    } else {
                        this.f22926t = obtainStyledAttributes.getFloat(index, this.f22926t);
                        break;
                    }
            }
        }
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: d */
    public void mo2026d(HashMap<String, Integer> hashMap) {
        if (this.f22911e != -1) {
            if (!Float.isNaN(this.f22912f)) {
                hashMap.put("alpha", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22913g)) {
                hashMap.put("elevation", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22914h)) {
                hashMap.put("rotation", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22915i)) {
                hashMap.put("rotationX", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22916j)) {
                hashMap.put("rotationY", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22920n)) {
                hashMap.put("translationX", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22921o)) {
                hashMap.put("translationY", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22922p)) {
                hashMap.put("translationZ", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22917k)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22918l)) {
                hashMap.put("scaleX", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22918l)) {
                hashMap.put("scaleY", Integer.valueOf(this.f22911e));
            }
            if (!Float.isNaN(this.f22923q)) {
                hashMap.put("progress", Integer.valueOf(this.f22911e));
            }
            if (this.f22843d.size() > 0) {
                for (String str : this.f22843d.keySet()) {
                    hashMap.put(outline.m3662D("CUSTOM,", str), Integer.valueOf(this.f22911e));
                }
            }
        }
    }
}
