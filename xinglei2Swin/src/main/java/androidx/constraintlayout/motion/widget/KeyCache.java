package androidx.constraintlayout.motion.widget;

import java.util.Arrays;
import java.util.HashMap;

public class KeyCache {
    HashMap<Object, HashMap<String, float[]>> map = new HashMap();

    void setFloatValue(Object obj, String str, int i, float f) {
        HashMap hashMap;
        if (this.map.containsKey(obj)) {
            hashMap = (HashMap) this.map.get(obj);
            if (hashMap.containsKey(str)) {
                obj = (float[]) hashMap.get(str);
                if (obj.length <= i) {
                    obj = Arrays.copyOf(obj, i + 1);
                }
                obj[i] = f;
                hashMap.put(str, obj);
                return;
            }
            Object obj2 = new float[(i + 1)];
            obj2[i] = f;
            hashMap.put(str, obj2);
            this.map.put(obj, hashMap);
            return;
        }
        hashMap = new HashMap();
        obj2 = new float[(i + 1)];
        obj2[i] = f;
        hashMap.put(str, obj2);
        this.map.put(obj, hashMap);
    }

    float getFloatValue(Object obj, String str, int i) {
        if (!this.map.containsKey(obj)) {
            return Float.NaN;
        }
        HashMap hashMap = (HashMap) this.map.get(obj);
        if (!hashMap.containsKey(str)) {
            return Float.NaN;
        }
        float[] fArr = (float[]) hashMap.get(str);
        if (fArr.length > i) {
            return fArr[i];
        }
        return Float.NaN;
    }
}
