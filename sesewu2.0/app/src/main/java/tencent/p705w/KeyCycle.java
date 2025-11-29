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

/* renamed from: tencent.w.e */
/* loaded from: classes.dex */
public class KeyCycle extends AbstractC5979b {

    /* renamed from: e */
    public int f22861e = 0;

    /* renamed from: f */
    public int f22862f = -1;

    /* renamed from: g */
    public float f22863g = Float.NaN;

    /* renamed from: h */
    public float f22864h = 0.0f;

    /* renamed from: i */
    public float f22865i = Float.NaN;

    /* renamed from: j */
    public int f22866j = -1;

    /* renamed from: k */
    public float f22867k = Float.NaN;

    /* renamed from: l */
    public float f22868l = Float.NaN;

    /* renamed from: m */
    public float f22869m = Float.NaN;

    /* renamed from: n */
    public float f22870n = Float.NaN;

    /* renamed from: o */
    public float f22871o = Float.NaN;

    /* renamed from: p */
    public float f22872p = Float.NaN;

    /* renamed from: q */
    public float f22873q = Float.NaN;

    /* renamed from: r */
    public float f22874r = Float.NaN;

    /* renamed from: s */
    public float f22875s = Float.NaN;

    /* renamed from: t */
    public float f22876t = Float.NaN;

    /* renamed from: u */
    public float f22877u = Float.NaN;

    /* compiled from: KeyCycle.java */
    /* renamed from: tencent.w.e$a */
    /* loaded from: classes.dex */
    public static class C5981a {

        /* renamed from: a */
        public static SparseIntArray f22878a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22878a = sparseIntArray;
            sparseIntArray.append(13, 1);
            f22878a.append(11, 2);
            f22878a.append(14, 3);
            f22878a.append(10, 4);
            f22878a.append(18, 5);
            f22878a.append(17, 6);
            f22878a.append(16, 7);
            f22878a.append(19, 8);
            f22878a.append(0, 9);
            f22878a.append(9, 10);
            f22878a.append(5, 11);
            f22878a.append(6, 12);
            f22878a.append(7, 13);
            f22878a.append(15, 14);
            f22878a.append(3, 15);
            f22878a.append(4, 16);
            f22878a.append(1, 17);
            f22878a.append(2, 18);
            f22878a.append(8, 19);
            f22878a.append(12, 20);
        }
    }

    public KeyCycle() {
        this.f22843d = new HashMap<>();
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: a */
    public void mo2025a(HashMap<String, SplineSet> hashMap) {
        StringBuilder T = outline.m3646T("add ");
        T.append(hashMap.size());
        T.append(" values");
        String sb = T.toString();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int min = Math.min(2, stackTrace.length - 1);
        String str = " ";
        for (int i = 1; i <= min; i++) {
            StackTraceElement stackTraceElement = stackTrace[i];
            StringBuilder T2 = outline.m3646T(".(");
            T2.append(stackTrace[i].getFileName());
            T2.append(":");
            T2.append(stackTrace[i].getLineNumber());
            T2.append(") ");
            T2.append(stackTrace[i].getMethodName());
            String sb2 = T2.toString();
            str = outline.m3662D(str, " ");
            Log.v("KeyCycle", sb + str + sb2 + str);
        }
        for (String str2 : hashMap.keySet()) {
            SplineSet qVar = hashMap.get(str2);
            str2.hashCode();
            str2.hashCode();
            char c = 65535;
            switch (str2.hashCode()) {
                case -1249320806:
                    if (str2.equals("rotationX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str2.equals("rotationY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str2.equals("translationX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str2.equals("translationY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str2.equals("translationZ")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str2.equals("progress")) {
                        c = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str2.equals("scaleX")) {
                        c = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str2.equals("scaleY")) {
                        c = 7;
                        break;
                    }
                    break;
                case -40300674:
                    if (str2.equals("rotation")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -4379043:
                    if (str2.equals("elevation")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 37232917:
                    if (str2.equals("transitionPathRotate")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 92909918:
                    if (str2.equals("alpha")) {
                        c = 11;
                        break;
                    }
                    break;
                case 156108012:
                    if (str2.equals("waveOffset")) {
                        c = '\f';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    qVar.mo1990b(this.f22840a, this.f22871o);
                    break;
                case 1:
                    qVar.mo1990b(this.f22840a, this.f22872p);
                    break;
                case 2:
                    qVar.mo1990b(this.f22840a, this.f22875s);
                    break;
                case 3:
                    qVar.mo1990b(this.f22840a, this.f22876t);
                    break;
                case 4:
                    qVar.mo1990b(this.f22840a, this.f22877u);
                    break;
                case 5:
                    qVar.mo1990b(this.f22840a, this.f22865i);
                    break;
                case 6:
                    qVar.mo1990b(this.f22840a, this.f22873q);
                    break;
                case 7:
                    qVar.mo1990b(this.f22840a, this.f22874r);
                    break;
                case '\b':
                    qVar.mo1990b(this.f22840a, this.f22869m);
                    break;
                case '\t':
                    qVar.mo1990b(this.f22840a, this.f22868l);
                    break;
                case '\n':
                    qVar.mo1990b(this.f22840a, this.f22870n);
                    break;
                case 11:
                    qVar.mo1990b(this.f22840a, this.f22867k);
                    break;
                case '\f':
                    qVar.mo1990b(this.f22840a, this.f22864h);
                    break;
                default:
                    Log.v("WARNING KeyCycle", "  UNKNOWN  " + str2);
                    break;
            }
        }
    }

    @Override // tencent.p705w.AbstractC5979b
    /* renamed from: b */
    public void mo2024b(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f22867k)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f22868l)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f22869m)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f22871o)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f22872p)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f22873q)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f22874r)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f22870n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f22875s)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f22876t)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f22877u)) {
            hashSet.add("translationZ");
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5262h);
        SparseIntArray sparseIntArray = C5981a.f22878a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (C5981a.f22878a.get(index)) {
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
                    obtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f22861e = obtainStyledAttributes.getInteger(index, this.f22861e);
                    break;
                case 5:
                    this.f22862f = obtainStyledAttributes.getInt(index, this.f22862f);
                    break;
                case 6:
                    this.f22863g = obtainStyledAttributes.getFloat(index, this.f22863g);
                    break;
                case 7:
                    if (obtainStyledAttributes.peekValue(index).type == 5) {
                        this.f22864h = obtainStyledAttributes.getDimension(index, this.f22864h);
                        break;
                    } else {
                        this.f22864h = obtainStyledAttributes.getFloat(index, this.f22864h);
                        break;
                    }
                case 8:
                    this.f22866j = obtainStyledAttributes.getInt(index, this.f22866j);
                    break;
                case 9:
                    this.f22867k = obtainStyledAttributes.getFloat(index, this.f22867k);
                    break;
                case 10:
                    this.f22868l = obtainStyledAttributes.getDimension(index, this.f22868l);
                    break;
                case 11:
                    this.f22869m = obtainStyledAttributes.getFloat(index, this.f22869m);
                    break;
                case 12:
                    this.f22871o = obtainStyledAttributes.getFloat(index, this.f22871o);
                    break;
                case 13:
                    this.f22872p = obtainStyledAttributes.getFloat(index, this.f22872p);
                    break;
                case 14:
                    this.f22870n = obtainStyledAttributes.getFloat(index, this.f22870n);
                    break;
                case 15:
                    this.f22873q = obtainStyledAttributes.getFloat(index, this.f22873q);
                    break;
                case 16:
                    this.f22874r = obtainStyledAttributes.getFloat(index, this.f22874r);
                    break;
                case 17:
                    this.f22875s = obtainStyledAttributes.getDimension(index, this.f22875s);
                    break;
                case 18:
                    this.f22876t = obtainStyledAttributes.getDimension(index, this.f22876t);
                    break;
                case 19:
                    this.f22877u = obtainStyledAttributes.getDimension(index, this.f22877u);
                    break;
                case 20:
                    this.f22865i = obtainStyledAttributes.getFloat(index, this.f22865i);
                    break;
                default:
                    StringBuilder T = outline.m3646T("unused attribute 0x");
                    T.append(Integer.toHexString(index));
                    T.append("   ");
                    T.append(C5981a.f22878a.get(index));
                    Log.e("KeyCycle", T.toString());
                    break;
            }
        }
    }
}
