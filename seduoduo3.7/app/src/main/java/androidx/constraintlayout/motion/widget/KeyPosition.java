package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.C0220R;
import java.util.HashMap;

/* loaded from: classes.dex */
public class KeyPosition extends KeyPositionBase {

    /* renamed from: h */
    public String f1737h = null;

    /* renamed from: i */
    public int f1738i = Key.f1665a;

    /* renamed from: j */
    public int f1739j = 0;

    /* renamed from: k */
    public float f1740k = Float.NaN;

    /* renamed from: l */
    public float f1741l = Float.NaN;

    /* renamed from: m */
    public float f1742m = Float.NaN;

    /* renamed from: n */
    public float f1743n = Float.NaN;

    /* renamed from: o */
    public float f1744o = Float.NaN;

    /* renamed from: p */
    public float f1745p = Float.NaN;

    /* renamed from: q */
    public int f1746q = 0;

    /* renamed from: r */
    public float f1747r = Float.NaN;

    /* renamed from: s */
    public float f1748s = Float.NaN;

    /* loaded from: classes.dex */
    private static class Loader {

        /* renamed from: a */
        public static SparseIntArray f1749a = new SparseIntArray();

        static {
            f1749a.append(C0220R.styleable.KeyPosition_motionTarget, 1);
            f1749a.append(C0220R.styleable.KeyPosition_framePosition, 2);
            f1749a.append(C0220R.styleable.KeyPosition_transitionEasing, 3);
            f1749a.append(C0220R.styleable.KeyPosition_curveFit, 4);
            f1749a.append(C0220R.styleable.KeyPosition_drawPath, 5);
            f1749a.append(C0220R.styleable.KeyPosition_percentX, 6);
            f1749a.append(C0220R.styleable.KeyPosition_percentY, 7);
            f1749a.append(C0220R.styleable.KeyPosition_keyPositionType, 9);
            f1749a.append(C0220R.styleable.KeyPosition_sizePercent, 8);
            f1749a.append(C0220R.styleable.KeyPosition_percentWidth, 11);
            f1749a.append(C0220R.styleable.KeyPosition_percentHeight, 12);
            f1749a.append(C0220R.styleable.KeyPosition_pathMotionArc, 10);
        }

        /* renamed from: b */
        public static void m41265b(KeyPosition keyPosition, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1749a.get(index)) {
                    case 1:
                        if (!MotionLayout.f1851y) {
                            if (typedArray.peekValue(index).type == 3) {
                                keyPosition.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                keyPosition.f1667c = typedArray.getResourceId(index, keyPosition.f1667c);
                                break;
                            }
                        } else {
                            keyPosition.f1667c = typedArray.getResourceId(index, keyPosition.f1667c);
                            if (keyPosition.f1667c == -1) {
                                keyPosition.f1668d = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 2:
                        keyPosition.f1666b = typedArray.getInt(index, keyPosition.f1666b);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            keyPosition.f1737h = typedArray.getString(index);
                            break;
                        } else {
                            keyPosition.f1737h = Easing.f1618b[typedArray.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        keyPosition.f1750g = typedArray.getInteger(index, keyPosition.f1750g);
                        break;
                    case 5:
                        keyPosition.f1739j = typedArray.getInt(index, keyPosition.f1739j);
                        break;
                    case 6:
                        keyPosition.f1742m = typedArray.getFloat(index, keyPosition.f1742m);
                        break;
                    case 7:
                        keyPosition.f1743n = typedArray.getFloat(index, keyPosition.f1743n);
                        break;
                    case 8:
                        float f = typedArray.getFloat(index, keyPosition.f1741l);
                        keyPosition.f1740k = f;
                        keyPosition.f1741l = f;
                        break;
                    case 9:
                        keyPosition.f1746q = typedArray.getInt(index, keyPosition.f1746q);
                        break;
                    case 10:
                        keyPosition.f1738i = typedArray.getInt(index, keyPosition.f1738i);
                        break;
                    case 11:
                        keyPosition.f1740k = typedArray.getFloat(index, keyPosition.f1740k);
                        break;
                    case 12:
                        keyPosition.f1741l = typedArray.getFloat(index, keyPosition.f1741l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1749a.get(index));
                        break;
                }
            }
            if (keyPosition.f1666b == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public KeyPosition() {
        this.f1669e = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41227a(Context context, AttributeSet attributeSet) {
        Loader.m41265b(this, context.obtainStyledAttributes(attributeSet, C0220R.styleable.KeyPosition));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41220a(HashMap<String, SplineSet> hashMap) {
    }
}
