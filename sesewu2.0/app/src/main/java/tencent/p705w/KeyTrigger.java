package tencent.p705w;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import tencent.p020a0.C0820f;
import tencent.p583s1.outline;

/* renamed from: tencent.w.k */
/* loaded from: classes.dex */
public class KeyTrigger extends AbstractC5979b {

    /* renamed from: q */
    public Method f22940q;

    /* renamed from: r */
    public Method f22941r;

    /* renamed from: s */
    public Method f22942s;

    /* renamed from: t */
    public float f22943t;

    /* renamed from: e */
    public String f22928e = null;

    /* renamed from: f */
    public int f22929f = -1;

    /* renamed from: g */
    public String f22930g = null;

    /* renamed from: h */
    public String f22931h = null;

    /* renamed from: i */
    public int f22932i = -1;

    /* renamed from: j */
    public int f22933j = -1;

    /* renamed from: k */
    public View f22934k = null;

    /* renamed from: l */
    public float f22935l = 0.1f;

    /* renamed from: m */
    public boolean f22936m = true;

    /* renamed from: n */
    public boolean f22937n = true;

    /* renamed from: o */
    public boolean f22938o = true;

    /* renamed from: p */
    public float f22939p = Float.NaN;

    /* renamed from: u */
    public boolean f22944u = false;

    /* renamed from: v */
    public RectF f22945v = new RectF();

    /* renamed from: w */
    public RectF f22946w = new RectF();

    /* compiled from: KeyTrigger.java */
    /* renamed from: tencent.w.k$a */
    /* loaded from: classes.dex */
    public static class C6000a {

        /* renamed from: a */
        public static SparseIntArray f22947a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22947a = sparseIntArray;
            sparseIntArray.append(0, 8);
            f22947a.append(4, 4);
            f22947a.append(5, 1);
            f22947a.append(6, 2);
            f22947a.append(1, 7);
            f22947a.append(7, 6);
            f22947a.append(9, 5);
            f22947a.append(3, 9);
            f22947a.append(2, 10);
            f22947a.append(8, 11);
        }
    }

    public KeyTrigger() {
        this.f22843d = new HashMap<>();
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: a */
    public void mo2025a(HashMap<String, SplineSet> hashMap) {
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: b */
    public void mo2024b(HashSet<String> hashSet) {
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: c */
    public void mo2023c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5265k);
        SparseIntArray sparseIntArray = C6000a.f22947a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (C6000a.f22947a.get(index)) {
                case 1:
                    this.f22930g = obtainStyledAttributes.getString(index);
                    continue;
                case 2:
                    this.f22931h = obtainStyledAttributes.getString(index);
                    continue;
                case 4:
                    this.f22928e = obtainStyledAttributes.getString(index);
                    continue;
                case 5:
                    this.f22935l = obtainStyledAttributes.getFloat(index, this.f22935l);
                    continue;
                case 6:
                    this.f22932i = obtainStyledAttributes.getResourceId(index, this.f22932i);
                    continue;
                case 7:
                    if (MotionLayout.f535M0) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f22841b);
                        this.f22841b = resourceId;
                        if (resourceId == -1) {
                            this.f22842c = obtainStyledAttributes.getString(index);
                        } else {
                            continue;
                        }
                    } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                        this.f22842c = obtainStyledAttributes.getString(index);
                    } else {
                        this.f22841b = obtainStyledAttributes.getResourceId(index, this.f22841b);
                    }
                case 8:
                    int integer = obtainStyledAttributes.getInteger(index, this.f22840a);
                    this.f22840a = integer;
                    this.f22939p = (integer + 0.5f) / 100.0f;
                    continue;
                case 9:
                    this.f22933j = obtainStyledAttributes.getResourceId(index, this.f22933j);
                    continue;
                case 10:
                    this.f22944u = obtainStyledAttributes.getBoolean(index, this.f22944u);
                    continue;
                case 11:
                    this.f22929f = obtainStyledAttributes.getResourceId(index, this.f22929f);
                    break;
            }
            StringBuilder T = outline.m3646T("unused attribute 0x");
            T.append(Integer.toHexString(index));
            T.append("   ");
            T.append(C6000a.f22947a.get(index));
            Log.e("KeyTrigger", T.toString());
        }
    }

    /* renamed from: e */
    public final void m2022e(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }
}
