package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: androidx.constraintlayout.motion.widget.e */
/* loaded from: classes.dex */
public abstract class Key {

    /* renamed from: a */
    public static int f2195a = -1;

    /* renamed from: g */
    static final String f2196g = "alpha";

    /* renamed from: h */
    static final String f2197h = "elevation";

    /* renamed from: i */
    static final String f2198i = "rotation";

    /* renamed from: j */
    static final String f2199j = "rotationX";

    /* renamed from: k */
    static final String f2200k = "rotationY";

    /* renamed from: l */
    static final String f2201l = "transformPivotX";

    /* renamed from: m */
    static final String f2202m = "transformPivotY";

    /* renamed from: n */
    static final String f2203n = "transitionPathRotate";

    /* renamed from: o */
    static final String f2204o = "scaleX";

    /* renamed from: p */
    static final String f2205p = "scaleY";

    /* renamed from: q */
    static final String f2206q = "wavePeriod";

    /* renamed from: r */
    static final String f2207r = "waveOffset";

    /* renamed from: s */
    static final String f2208s = "waveVariesBy";

    /* renamed from: t */
    static final String f2209t = "translationX";

    /* renamed from: u */
    static final String f2210u = "translationY";

    /* renamed from: v */
    static final String f2211v = "translationZ";

    /* renamed from: w */
    static final String f2212w = "progress";

    /* renamed from: x */
    static final String f2213x = "CUSTOM";

    /* renamed from: b */
    int f2214b;

    /* renamed from: c */
    int f2215c;

    /* renamed from: d */
    String f2216d = null;

    /* renamed from: e */
    protected int f2217e;

    /* renamed from: f */
    HashMap<String, ConstraintAttribute> f2218f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo41717a(Context context, AttributeSet attributeSet);

    /* renamed from: a */
    public abstract void mo41710a(String str, Object obj);

    /* renamed from: a */
    public abstract void mo41709a(HashMap<String, SplineSet> hashMap);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo41708a(HashSet<String> hashSet);

    /* renamed from: b */
    public void mo41748b(HashMap<String, Integer> hashMap) {
    }

    public Key() {
        int i = f2195a;
        this.f2214b = i;
        this.f2215c = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m41873a(String str) {
        String str2 = this.f2216d;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m41874a(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m41872b(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m41871c(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }
}
