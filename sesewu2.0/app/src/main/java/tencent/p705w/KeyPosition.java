package tencent.p705w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import tencent.p020a0.C0820f;
import tencent.p583s1.outline;
import tencent.p674v.Easing;

/* renamed from: tencent.w.h */
/* loaded from: classes.dex */
public class KeyPosition extends KeyPositionBase {

    /* renamed from: f */
    public String f22901f = null;

    /* renamed from: g */
    public int f22902g = -1;

    /* renamed from: h */
    public int f22903h = 0;

    /* renamed from: i */
    public float f22904i = Float.NaN;

    /* renamed from: j */
    public float f22905j = Float.NaN;

    /* renamed from: k */
    public float f22906k = Float.NaN;

    /* renamed from: l */
    public float f22907l = Float.NaN;

    /* renamed from: m */
    public int f22908m = 0;

    /* compiled from: KeyPosition.java */
    /* renamed from: tencent.w.h$a */
    /* loaded from: classes.dex */
    public static class C5998a {

        /* renamed from: a */
        public static SparseIntArray f22909a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22909a = sparseIntArray;
            sparseIntArray.append(4, 1);
            f22909a.append(2, 2);
            f22909a.append(11, 3);
            f22909a.append(0, 4);
            f22909a.append(1, 5);
            f22909a.append(8, 6);
            f22909a.append(9, 7);
            f22909a.append(3, 9);
            f22909a.append(10, 8);
            f22909a.append(7, 11);
            f22909a.append(6, 12);
            f22909a.append(5, 10);
        }
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: a */
    public void mo2025a(HashMap<String, SplineSet> hashMap) {
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: c */
    public void mo2023c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5263i);
        SparseIntArray sparseIntArray = C5998a.f22909a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (C5998a.f22909a.get(index)) {
                case 1:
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
                case 2:
                    this.f22840a = obtainStyledAttributes.getInt(index, this.f22840a);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        this.f22901f = obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        this.f22901f = Easing.f21608c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    this.f22910e = obtainStyledAttributes.getInteger(index, this.f22910e);
                    break;
                case 5:
                    this.f22903h = obtainStyledAttributes.getInt(index, this.f22903h);
                    break;
                case 6:
                    this.f22906k = obtainStyledAttributes.getFloat(index, this.f22906k);
                    break;
                case 7:
                    this.f22907l = obtainStyledAttributes.getFloat(index, this.f22907l);
                    break;
                case 8:
                    float f = obtainStyledAttributes.getFloat(index, this.f22905j);
                    this.f22904i = f;
                    this.f22905j = f;
                    break;
                case 9:
                    this.f22908m = obtainStyledAttributes.getInt(index, this.f22908m);
                    break;
                case 10:
                    this.f22902g = obtainStyledAttributes.getInt(index, this.f22902g);
                    break;
                case 11:
                    this.f22904i = obtainStyledAttributes.getFloat(index, this.f22904i);
                    break;
                case 12:
                    this.f22905j = obtainStyledAttributes.getFloat(index, this.f22905j);
                    break;
                default:
                    StringBuilder T = outline.m3646T("unused attribute 0x");
                    T.append(Integer.toHexString(index));
                    T.append("   ");
                    T.append(C5998a.f22909a.get(index));
                    Log.e("KeyPosition", T.toString());
                    break;
            }
        }
        if (this.f22840a == -1) {
            Log.e("KeyPosition", "no frame position");
        }
    }
}
