package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.C0220R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class KeyTimeCycle extends Key {

    /* renamed from: g */
    public String f1751g;

    /* renamed from: h */
    public int f1752h = -1;

    /* renamed from: i */
    public float f1753i = Float.NaN;

    /* renamed from: j */
    public float f1754j = Float.NaN;

    /* renamed from: k */
    public float f1755k = Float.NaN;

    /* renamed from: l */
    public float f1756l = Float.NaN;

    /* renamed from: m */
    public float f1757m = Float.NaN;

    /* renamed from: n */
    public float f1758n = Float.NaN;

    /* renamed from: o */
    public float f1759o = Float.NaN;

    /* renamed from: p */
    public float f1760p = Float.NaN;

    /* renamed from: q */
    public float f1761q = Float.NaN;

    /* renamed from: r */
    public float f1762r = Float.NaN;

    /* renamed from: s */
    public float f1763s = Float.NaN;

    /* renamed from: t */
    public float f1764t = Float.NaN;

    /* renamed from: u */
    public int f1765u = 0;

    /* renamed from: v */
    public float f1766v = Float.NaN;

    /* renamed from: w */
    public float f1767w = 0.0f;

    /* loaded from: classes.dex */
    private static class Loader {

        /* renamed from: a */
        public static SparseIntArray f1768a = new SparseIntArray();

        static {
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_alpha, 1);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_elevation, 2);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_rotation, 4);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_rotationX, 5);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_rotationY, 6);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_scaleX, 7);
            f1768a.append(C0220R.styleable.KeyTimeCycle_transitionPathRotate, 8);
            f1768a.append(C0220R.styleable.KeyTimeCycle_transitionEasing, 9);
            f1768a.append(C0220R.styleable.KeyTimeCycle_motionTarget, 10);
            f1768a.append(C0220R.styleable.KeyTimeCycle_framePosition, 12);
            f1768a.append(C0220R.styleable.KeyTimeCycle_curveFit, 13);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_scaleY, 14);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_translationX, 15);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_translationY, 16);
            f1768a.append(C0220R.styleable.KeyTimeCycle_android_translationZ, 17);
            f1768a.append(C0220R.styleable.KeyTimeCycle_motionProgress, 18);
            f1768a.append(C0220R.styleable.KeyTimeCycle_wavePeriod, 20);
            f1768a.append(C0220R.styleable.KeyTimeCycle_waveOffset, 21);
            f1768a.append(C0220R.styleable.KeyTimeCycle_waveShape, 19);
        }

        /* renamed from: a */
        public static void m41229a(KeyTimeCycle keyTimeCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1768a.get(index)) {
                    case 1:
                        keyTimeCycle.f1753i = typedArray.getFloat(index, keyTimeCycle.f1753i);
                        break;
                    case 2:
                        keyTimeCycle.f1754j = typedArray.getDimension(index, keyTimeCycle.f1754j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1768a.get(index));
                        break;
                    case 4:
                        keyTimeCycle.f1755k = typedArray.getFloat(index, keyTimeCycle.f1755k);
                        break;
                    case 5:
                        keyTimeCycle.f1756l = typedArray.getFloat(index, keyTimeCycle.f1756l);
                        break;
                    case 6:
                        keyTimeCycle.f1757m = typedArray.getFloat(index, keyTimeCycle.f1757m);
                        break;
                    case 7:
                        keyTimeCycle.f1759o = typedArray.getFloat(index, keyTimeCycle.f1759o);
                        break;
                    case 8:
                        keyTimeCycle.f1758n = typedArray.getFloat(index, keyTimeCycle.f1758n);
                        break;
                    case 9:
                        keyTimeCycle.f1751g = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.f1851y) {
                            if (typedArray.peekValue(index).type == 3) {
                                keyTimeCycle.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                keyTimeCycle.f1667c = typedArray.getResourceId(index, keyTimeCycle.f1667c);
                                break;
                            }
                        } else {
                            keyTimeCycle.f1667c = typedArray.getResourceId(index, keyTimeCycle.f1667c);
                            if (keyTimeCycle.f1667c == -1) {
                                keyTimeCycle.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 12:
                        keyTimeCycle.f1666b = typedArray.getInt(index, keyTimeCycle.f1666b);
                        break;
                    case 13:
                        keyTimeCycle.f1752h = typedArray.getInteger(index, keyTimeCycle.f1752h);
                        break;
                    case 14:
                        keyTimeCycle.f1760p = typedArray.getFloat(index, keyTimeCycle.f1760p);
                        break;
                    case 15:
                        keyTimeCycle.f1761q = typedArray.getDimension(index, keyTimeCycle.f1761q);
                        break;
                    case 16:
                        keyTimeCycle.f1762r = typedArray.getDimension(index, keyTimeCycle.f1762r);
                        break;
                    case 17:
                        if (Build.VERSION.SDK_INT >= 21) {
                            keyTimeCycle.f1763s = typedArray.getDimension(index, keyTimeCycle.f1763s);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        keyTimeCycle.f1764t = typedArray.getFloat(index, keyTimeCycle.f1764t);
                        break;
                    case 19:
                        keyTimeCycle.f1765u = typedArray.getInt(index, keyTimeCycle.f1765u);
                        break;
                    case 20:
                        keyTimeCycle.f1766v = typedArray.getFloat(index, keyTimeCycle.f1766v);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            keyTimeCycle.f1767w = typedArray.getDimension(index, keyTimeCycle.f1767w);
                            break;
                        } else {
                            keyTimeCycle.f1767w = typedArray.getFloat(index, keyTimeCycle.f1767w);
                            break;
                        }
                }
            }
        }
    }

    public KeyTimeCycle() {
        this.f1669e = 3;
        this.f1670f = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
        if (r1.equals("scaleY") != false) goto L48;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41254c(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.TimeCycleSplineSet> r11) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyTimeCycle.m41254c(java.util.HashMap):void");
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: b */
    public void mo41257b(HashMap<String, Integer> hashMap) {
        if (this.f1752h != -1) {
            if (!Float.isNaN(this.f1753i)) {
                hashMap.put("alpha", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1754j)) {
                hashMap.put("elevation", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1755k)) {
                hashMap.put("rotation", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1756l)) {
                hashMap.put("rotationX", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1757m)) {
                hashMap.put("rotationY", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1761q)) {
                hashMap.put("translationX", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1762r)) {
                hashMap.put("translationY", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1763s)) {
                hashMap.put("translationZ", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1758n)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1759o)) {
                hashMap.put("scaleX", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1759o)) {
                hashMap.put("scaleY", Integer.valueOf(this.f1752h));
            }
            if (!Float.isNaN(this.f1764t)) {
                hashMap.put("progress", Integer.valueOf(this.f1752h));
            }
            if (this.f1670f.size() > 0) {
                Iterator<String> it = this.f1670f.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f1752h));
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41227a(Context context, AttributeSet attributeSet) {
        Loader.m41229a(this, context.obtainStyledAttributes(attributeSet, C0220R.styleable.KeyTimeCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41219a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f1753i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1754j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1755k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1756l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1757m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1761q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1762r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1763s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1758n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1759o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1760p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1764t)) {
            hashSet.add("progress");
        }
        if (this.f1670f.size() > 0) {
            Iterator<String> it = this.f1670f.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41220a(HashMap<String, SplineSet> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }
}
