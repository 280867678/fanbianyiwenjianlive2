package a.b.m.a;

import a.b.a.o0;
import android.animation.TypeEvaluator;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ArgbEvaluator.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class f implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    private static final f f246a = new f();

    public static f a() {
        return f246a;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f2, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        float f3 = ((intValue >> 24) & ISdkLite.REGION_UNSET) / 255.0f;
        int intValue2 = ((Integer) obj2).intValue();
        float pow = (float) Math.pow(((intValue >> 16) & ISdkLite.REGION_UNSET) / 255.0f, 2.2d);
        float pow2 = (float) Math.pow(((intValue >> 8) & ISdkLite.REGION_UNSET) / 255.0f, 2.2d);
        float pow3 = (float) Math.pow((intValue & ISdkLite.REGION_UNSET) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(((intValue2 >> 16) & ISdkLite.REGION_UNSET) / 255.0f, 2.2d);
        float pow5 = pow3 + (f2 * (((float) Math.pow((intValue2 & ISdkLite.REGION_UNSET) / 255.0f, 2.2d)) - pow3));
        return Integer.valueOf((Math.round(((float) Math.pow(pow + ((pow4 - pow) * f2), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round((f3 + (((((intValue2 >> 24) & ISdkLite.REGION_UNSET) / 255.0f) - f3) * f2)) * 255.0f) << 24) | (Math.round(((float) Math.pow(pow2 + ((((float) Math.pow(((intValue2 >> 8) & ISdkLite.REGION_UNSET) / 255.0f, 2.2d)) - pow2) * f2), 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(pow5, 0.45454545454545453d)) * 255.0f));
    }
}
