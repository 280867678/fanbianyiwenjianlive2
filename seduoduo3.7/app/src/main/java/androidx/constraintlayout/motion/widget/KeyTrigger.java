package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.C0220R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class KeyTrigger extends Key {

    /* renamed from: i */
    public int f1771i;

    /* renamed from: l */
    public int f1774l;

    /* renamed from: m */
    public int f1775m;

    /* renamed from: t */
    public Method f1782t;

    /* renamed from: u */
    public Method f1783u;

    /* renamed from: v */
    public Method f1784v;

    /* renamed from: w */
    public float f1785w;

    /* renamed from: g */
    public int f1769g = -1;

    /* renamed from: h */
    public String f1770h = null;

    /* renamed from: j */
    public String f1772j = null;

    /* renamed from: k */
    public String f1773k = null;

    /* renamed from: n */
    public View f1776n = null;

    /* renamed from: o */
    public float f1777o = 0.1f;

    /* renamed from: p */
    public boolean f1778p = true;

    /* renamed from: q */
    public boolean f1779q = true;

    /* renamed from: r */
    public boolean f1780r = true;

    /* renamed from: s */
    public float f1781s = Float.NaN;

    /* renamed from: x */
    public boolean f1786x = false;

    /* renamed from: y */
    public RectF f1787y = new RectF();

    /* renamed from: z */
    public RectF f1788z = new RectF();

    /* loaded from: classes.dex */
    private static class Loader {

        /* renamed from: a */
        public static SparseIntArray f1789a = new SparseIntArray();

        static {
            f1789a.append(C0220R.styleable.KeyTrigger_framePosition, 8);
            f1789a.append(C0220R.styleable.KeyTrigger_onCross, 4);
            f1789a.append(C0220R.styleable.KeyTrigger_onNegativeCross, 1);
            f1789a.append(C0220R.styleable.KeyTrigger_onPositiveCross, 2);
            f1789a.append(C0220R.styleable.KeyTrigger_motionTarget, 7);
            f1789a.append(C0220R.styleable.KeyTrigger_triggerId, 6);
            f1789a.append(C0220R.styleable.KeyTrigger_triggerSlack, 5);
            f1789a.append(C0220R.styleable.KeyTrigger_motion_triggerOnCollision, 9);
            f1789a.append(C0220R.styleable.KeyTrigger_motion_postLayoutCollision, 10);
            f1789a.append(C0220R.styleable.KeyTrigger_triggerReceiver, 11);
        }

        /* renamed from: a */
        public static void m41211a(KeyTrigger keyTrigger, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1789a.get(index)) {
                    case 1:
                        keyTrigger.f1772j = typedArray.getString(index);
                        continue;
                    case 2:
                        keyTrigger.f1773k = typedArray.getString(index);
                        continue;
                    case 4:
                        keyTrigger.f1770h = typedArray.getString(index);
                        continue;
                    case 5:
                        keyTrigger.f1777o = typedArray.getFloat(index, keyTrigger.f1777o);
                        continue;
                    case 6:
                        keyTrigger.f1774l = typedArray.getResourceId(index, keyTrigger.f1774l);
                        continue;
                    case 7:
                        if (MotionLayout.f1851y) {
                            keyTrigger.f1667c = typedArray.getResourceId(index, keyTrigger.f1667c);
                            if (keyTrigger.f1667c == -1) {
                                keyTrigger.f1668d = typedArray.getString(index);
                            } else {
                                continue;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyTrigger.f1668d = typedArray.getString(index);
                        } else {
                            keyTrigger.f1667c = typedArray.getResourceId(index, keyTrigger.f1667c);
                        }
                    case 8:
                        keyTrigger.f1666b = typedArray.getInteger(index, keyTrigger.f1666b);
                        keyTrigger.f1781s = (keyTrigger.f1666b + 0.5f) / 100.0f;
                        continue;
                    case 9:
                        keyTrigger.f1775m = typedArray.getResourceId(index, keyTrigger.f1775m);
                        continue;
                    case 10:
                        keyTrigger.f1786x = typedArray.getBoolean(index, keyTrigger.f1786x);
                        continue;
                    case 11:
                        keyTrigger.f1771i = typedArray.getResourceId(index, keyTrigger.f1771i);
                        break;
                }
                Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1789a.get(index));
            }
        }
    }

    public KeyTrigger() {
        int i = Key.f1665a;
        this.f1771i = i;
        this.f1774l = i;
        this.f1775m = i;
        this.f1669e = 5;
        this.f1670f = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41220a(HashMap<String, SplineSet> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41219a(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41227a(Context context, AttributeSet attributeSet) {
        Loader.m41211a(this, context.obtainStyledAttributes(attributeSet, C0220R.styleable.KeyTrigger), context);
    }

    /* renamed from: a */
    public final void m41226a(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41228a(float r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyTrigger.m41228a(float, android.view.View):void");
    }
}
