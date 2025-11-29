package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class Key {

    /* renamed from: a */
    public static int f1665a = -1;

    /* renamed from: b */
    public int f1666b;

    /* renamed from: c */
    public int f1667c;

    /* renamed from: d */
    public String f1668d = null;

    /* renamed from: e */
    public int f1669e;

    /* renamed from: f */
    public HashMap<String, ConstraintAttribute> f1670f;

    public Key() {
        int i = f1665a;
        this.f1666b = i;
        this.f1667c = i;
    }

    /* renamed from: a */
    public abstract void mo41227a(Context context, AttributeSet attributeSet);

    /* renamed from: a */
    public abstract void mo41220a(HashMap<String, SplineSet> hashMap);

    /* renamed from: a */
    public abstract void mo41219a(HashSet<String> hashSet);

    /* renamed from: a */
    public boolean m41357a(String str) {
        String str2 = this.f1668d;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    /* renamed from: b */
    public void mo41257b(HashMap<String, Integer> hashMap) {
    }
}
