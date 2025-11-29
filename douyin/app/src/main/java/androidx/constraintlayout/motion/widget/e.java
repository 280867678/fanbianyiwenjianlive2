package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: Key.java */
/* loaded from: classes.dex */
public abstract class e {
    public static int f = -1;
    static final String g = "alpha";
    static final String h = "elevation";
    static final String i = "rotation";
    static final String j = "rotationX";
    static final String k = "rotationY";
    static final String l = "transformPivotX";
    static final String m = "transformPivotY";
    static final String n = "transitionPathRotate";
    static final String o = "scaleX";
    static final String p = "scaleY";
    static final String q = "wavePeriod";
    static final String r = "waveOffset";
    static final String s = "waveVariesBy";
    static final String t = "translationX";
    static final String u = "translationY";
    static final String v = "translationZ";
    static final String w = "progress";
    static final String x = "CUSTOM";

    /* renamed from: a  reason: collision with root package name */
    int f355a;

    /* renamed from: b  reason: collision with root package name */
    int f356b;

    /* renamed from: c  reason: collision with root package name */
    String f357c = null;

    /* renamed from: d  reason: collision with root package name */
    protected int f358d;
    HashMap<String, ConstraintAttribute> e;

    public e() {
        int i2 = f;
        this.f355a = i2;
        this.f356b = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(Context context, AttributeSet attributeSet);

    public abstract void a(String str, Object obj);

    public abstract void a(HashMap<String, u> hashMap);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(HashSet<String> hashSet);

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(String str) {
        String str2 = this.f357c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public void b(HashMap<String, Integer> hashMap) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }
}
