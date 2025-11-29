package p063c.p120j.p121a.p168b.p170m;

import android.util.Property;
import android.view.ViewGroup;
import p063c.p120j.p121a.p168b.C2577f;

/* renamed from: c.j.a.b.m.d */
/* loaded from: classes.dex */
public class C2587d extends Property<ViewGroup, Float> {

    /* renamed from: a */
    public static final Property<ViewGroup, Float> f11764a = new C2587d("childrenAlpha");

    private C2587d(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Float get(ViewGroup viewGroup) {
        Float f = (Float) viewGroup.getTag(C2577f.f11060Q);
        return f != null ? f : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(ViewGroup viewGroup, Float f) {
        float floatValue = f.floatValue();
        viewGroup.setTag(C2577f.f11060Q, Float.valueOf(floatValue));
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup.getChildAt(i).setAlpha(floatValue);
        }
    }
}
