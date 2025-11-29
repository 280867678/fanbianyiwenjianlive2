package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: KeyTrigger.java */
/* loaded from: classes.dex */
public class n extends e {
    static final String S = "KeyTrigger";
    private static final String T = "KeyTrigger";
    public static final int U = 5;
    private int A;
    private int D;
    private int E;
    private Method L;
    private Method M;
    private Method N;
    private float O;
    private int y = -1;
    private String z = null;
    private String B = null;
    private String C = null;
    private View F = null;
    float G = 0.1f;
    private boolean H = true;
    private boolean I = true;
    private boolean J = true;
    private float K = Float.NaN;
    private boolean P = false;
    RectF Q = new RectF();
    RectF R = new RectF();

    /* compiled from: KeyTrigger.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f392a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f393b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f394c = 4;

        /* renamed from: d  reason: collision with root package name */
        private static final int f395d = 5;
        private static final int e = 6;
        private static final int f = 7;
        private static final int g = 8;
        private static final int h = 9;
        private static final int i = 10;
        private static final int j = 11;
        private static SparseIntArray k = new SparseIntArray();

        static {
            k.append(R.styleable.KeyTrigger_framePosition, 8);
            k.append(R.styleable.KeyTrigger_onCross, 4);
            k.append(R.styleable.KeyTrigger_onNegativeCross, 1);
            k.append(R.styleable.KeyTrigger_onPositiveCross, 2);
            k.append(R.styleable.KeyTrigger_motionTarget, 7);
            k.append(R.styleable.KeyTrigger_triggerId, 6);
            k.append(R.styleable.KeyTrigger_triggerSlack, 5);
            k.append(R.styleable.KeyTrigger_motion_triggerOnCollision, 9);
            k.append(R.styleable.KeyTrigger_motion_postLayoutCollision, 10);
            k.append(R.styleable.KeyTrigger_triggerReceiver, 11);
        }

        private a() {
        }

        public static void a(n nVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                switch (k.get(index)) {
                    case 1:
                        nVar.B = typedArray.getString(index);
                        continue;
                    case 2:
                        nVar.C = typedArray.getString(index);
                        continue;
                    case 4:
                        nVar.z = typedArray.getString(index);
                        continue;
                    case 5:
                        nVar.G = typedArray.getFloat(index, nVar.G);
                        continue;
                    case 6:
                        nVar.D = typedArray.getResourceId(index, nVar.D);
                        continue;
                    case 7:
                        if (MotionLayout.p2) {
                            nVar.f356b = typedArray.getResourceId(index, nVar.f356b);
                            if (nVar.f356b == -1) {
                                nVar.f357c = typedArray.getString(index);
                            } else {
                                continue;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            nVar.f357c = typedArray.getString(index);
                        } else {
                            nVar.f356b = typedArray.getResourceId(index, nVar.f356b);
                        }
                    case 8:
                        nVar.f355a = typedArray.getInteger(index, nVar.f355a);
                        nVar.K = (nVar.f355a + 0.5f) / 100.0f;
                        continue;
                    case 9:
                        nVar.E = typedArray.getResourceId(index, nVar.E);
                        continue;
                    case 10:
                        nVar.P = typedArray.getBoolean(index, nVar.P);
                        continue;
                    case 11:
                        nVar.A = typedArray.getResourceId(index, nVar.A);
                        break;
                }
                Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + k.get(index));
            }
        }
    }

    public n() {
        int i = e.f;
        this.A = i;
        this.D = i;
        this.E = i;
        this.f358d = 5;
        this.e = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(String str, Object obj) {
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(HashMap<String, u> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.e
    public void a(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyTrigger), context);
    }

    int a() {
        return this.y;
    }

    private void a(RectF rectF, View view, boolean z) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(float r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.n.a(float, android.view.View):void");
    }
}
