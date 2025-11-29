package androidx.constraintlayout.motion.widget;

import java.util.Arrays;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.motion.widget.e */
/* loaded from: classes.dex */
public class C0321e {

    /* renamed from: a */
    HashMap<Object, HashMap<String, float[]>> f1550a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m25245a(Object obj, String str, int i) {
        if (!this.f1550a.containsKey(obj)) {
            return Float.NaN;
        }
        HashMap<String, float[]> hashMap = this.f1550a.get(obj);
        if (!hashMap.containsKey(str)) {
            return Float.NaN;
        }
        float[] fArr = hashMap.get(str);
        if (fArr.length <= i) {
            return Float.NaN;
        }
        return fArr[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25244b(Object obj, String str, int i, float f) {
        HashMap<String, float[]> hashMap;
        if (!this.f1550a.containsKey(obj)) {
            hashMap = new HashMap<>();
            float[] fArr = new float[i + 1];
            fArr[i] = f;
            hashMap.put(str, fArr);
        } else {
            hashMap = this.f1550a.get(obj);
            if (hashMap.containsKey(str)) {
                float[] fArr2 = hashMap.get(str);
                if (fArr2.length <= i) {
                    fArr2 = Arrays.copyOf(fArr2, i + 1);
                }
                fArr2[i] = f;
                hashMap.put(str, fArr2);
                return;
            }
            float[] fArr3 = new float[i + 1];
            fArr3[i] = f;
            hashMap.put(str, fArr3);
        }
        this.f1550a.put(obj, hashMap);
    }
}
