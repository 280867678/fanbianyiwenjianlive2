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
public class KeyAttributes extends Key {

    /* renamed from: g */
    public String f1671g;

    /* renamed from: h */
    public int f1672h = -1;

    /* renamed from: i */
    public boolean f1673i = false;

    /* renamed from: j */
    public float f1674j = Float.NaN;

    /* renamed from: k */
    public float f1675k = Float.NaN;

    /* renamed from: l */
    public float f1676l = Float.NaN;

    /* renamed from: m */
    public float f1677m = Float.NaN;

    /* renamed from: n */
    public float f1678n = Float.NaN;

    /* renamed from: o */
    public float f1679o = Float.NaN;

    /* renamed from: p */
    public float f1680p = Float.NaN;

    /* renamed from: q */
    public float f1681q = Float.NaN;

    /* renamed from: r */
    public float f1682r = Float.NaN;

    /* renamed from: s */
    public float f1683s = Float.NaN;

    /* renamed from: t */
    public float f1684t = Float.NaN;

    /* renamed from: u */
    public float f1685u = Float.NaN;

    /* renamed from: v */
    public float f1686v = Float.NaN;

    /* renamed from: w */
    public float f1687w = Float.NaN;

    /* loaded from: classes.dex */
    private static class Loader {

        /* renamed from: a */
        public static SparseIntArray f1688a = new SparseIntArray();

        static {
            f1688a.append(C0220R.styleable.KeyAttribute_android_alpha, 1);
            f1688a.append(C0220R.styleable.KeyAttribute_android_elevation, 2);
            f1688a.append(C0220R.styleable.KeyAttribute_android_rotation, 4);
            f1688a.append(C0220R.styleable.KeyAttribute_android_rotationX, 5);
            f1688a.append(C0220R.styleable.KeyAttribute_android_rotationY, 6);
            f1688a.append(C0220R.styleable.KeyAttribute_android_transformPivotX, 19);
            f1688a.append(C0220R.styleable.KeyAttribute_android_transformPivotY, 20);
            f1688a.append(C0220R.styleable.KeyAttribute_android_scaleX, 7);
            f1688a.append(C0220R.styleable.KeyAttribute_transitionPathRotate, 8);
            f1688a.append(C0220R.styleable.KeyAttribute_transitionEasing, 9);
            f1688a.append(C0220R.styleable.KeyAttribute_motionTarget, 10);
            f1688a.append(C0220R.styleable.KeyAttribute_framePosition, 12);
            f1688a.append(C0220R.styleable.KeyAttribute_curveFit, 13);
            f1688a.append(C0220R.styleable.KeyAttribute_android_scaleY, 14);
            f1688a.append(C0220R.styleable.KeyAttribute_android_translationX, 15);
            f1688a.append(C0220R.styleable.KeyAttribute_android_translationY, 16);
            f1688a.append(C0220R.styleable.KeyAttribute_android_translationZ, 17);
            f1688a.append(C0220R.styleable.KeyAttribute_motionProgress, 18);
        }

        /* renamed from: a */
        public static void m41325a(KeyAttributes keyAttributes, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1688a.get(index)) {
                    case 1:
                        keyAttributes.f1674j = typedArray.getFloat(index, keyAttributes.f1674j);
                        break;
                    case 2:
                        keyAttributes.f1675k = typedArray.getDimension(index, keyAttributes.f1675k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1688a.get(index));
                        break;
                    case 4:
                        keyAttributes.f1676l = typedArray.getFloat(index, keyAttributes.f1676l);
                        break;
                    case 5:
                        keyAttributes.f1677m = typedArray.getFloat(index, keyAttributes.f1677m);
                        break;
                    case 6:
                        keyAttributes.f1678n = typedArray.getFloat(index, keyAttributes.f1678n);
                        break;
                    case 7:
                        keyAttributes.f1682r = typedArray.getFloat(index, keyAttributes.f1682r);
                        break;
                    case 8:
                        keyAttributes.f1681q = typedArray.getFloat(index, keyAttributes.f1681q);
                        break;
                    case 9:
                        keyAttributes.f1671g = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.f1851y) {
                            if (typedArray.peekValue(index).type == 3) {
                                keyAttributes.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                keyAttributes.f1667c = typedArray.getResourceId(index, keyAttributes.f1667c);
                                break;
                            }
                        } else {
                            keyAttributes.f1667c = typedArray.getResourceId(index, keyAttributes.f1667c);
                            if (keyAttributes.f1667c == -1) {
                                keyAttributes.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 12:
                        keyAttributes.f1666b = typedArray.getInt(index, keyAttributes.f1666b);
                        break;
                    case 13:
                        keyAttributes.f1672h = typedArray.getInteger(index, keyAttributes.f1672h);
                        break;
                    case 14:
                        keyAttributes.f1683s = typedArray.getFloat(index, keyAttributes.f1683s);
                        break;
                    case 15:
                        keyAttributes.f1684t = typedArray.getDimension(index, keyAttributes.f1684t);
                        break;
                    case 16:
                        keyAttributes.f1685u = typedArray.getDimension(index, keyAttributes.f1685u);
                        break;
                    case 17:
                        if (Build.VERSION.SDK_INT >= 21) {
                            keyAttributes.f1686v = typedArray.getDimension(index, keyAttributes.f1686v);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        keyAttributes.f1687w = typedArray.getFloat(index, keyAttributes.f1687w);
                        break;
                    case 19:
                        keyAttributes.f1679o = typedArray.getDimension(index, keyAttributes.f1679o);
                        break;
                    case 20:
                        keyAttributes.f1680p = typedArray.getDimension(index, keyAttributes.f1680p);
                        break;
                }
            }
        }
    }

    public KeyAttributes() {
        this.f1669e = 1;
        this.f1670f = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: b */
    public void mo41257b(HashMap<String, Integer> hashMap) {
        if (this.f1672h != -1) {
            if (!Float.isNaN(this.f1674j)) {
                hashMap.put("alpha", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1675k)) {
                hashMap.put("elevation", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1676l)) {
                hashMap.put("rotation", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1677m)) {
                hashMap.put("rotationX", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1678n)) {
                hashMap.put("rotationY", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1679o)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1680p)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1684t)) {
                hashMap.put("translationX", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1685u)) {
                hashMap.put("translationY", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1686v)) {
                hashMap.put("translationZ", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1681q)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1682r)) {
                hashMap.put("scaleX", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1683s)) {
                hashMap.put("scaleY", Integer.valueOf(this.f1672h));
            }
            if (!Float.isNaN(this.f1687w)) {
                hashMap.put("progress", Integer.valueOf(this.f1672h));
            }
            if (this.f1670f.size() > 0) {
                Iterator<String> it = this.f1670f.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put("CUSTOM," + it.next(), Integer.valueOf(this.f1672h));
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41227a(Context context, AttributeSet attributeSet) {
        Loader.m41325a(this, context.obtainStyledAttributes(attributeSet, C0220R.styleable.KeyAttribute));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41219a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f1674j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f1675k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f1676l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1677m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f1678n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f1679o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f1680p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f1684t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f1685u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f1686v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f1681q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1682r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f1682r)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f1687w)) {
            hashSet.add("progress");
        }
        if (this.f1670f.size() > 0) {
            Iterator<String> it = this.f1670f.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        if (r1.equals("transitionPathRotate") != false) goto L54;
     */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo41220a(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.SplineSet> r7) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyAttributes.mo41220a(java.util.HashMap):void");
    }
}
