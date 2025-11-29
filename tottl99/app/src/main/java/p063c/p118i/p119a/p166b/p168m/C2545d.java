package p063c.p118i.p119a.p166b.p168m;

import android.util.Property;
import android.view.ViewGroup;
import p063c.p118i.p119a.p166b.C2535f;

/* renamed from: c.i.a.b.m.d */
/* loaded from: classes.dex */
public class C2545d extends Property<ViewGroup, Float> {

    /* renamed from: a */
    public static final Property<ViewGroup, Float> f11730a = new C2545d("childrenAlpha");

    private C2545d(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Float get(ViewGroup viewGroup) {
        Float f = (Float) viewGroup.getTag(C2535f.f11026Q);
        return f != null ? f : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(ViewGroup viewGroup, Float f) {
        float floatValue = f.floatValue();
        viewGroup.setTag(C2535f.f11026Q, Float.valueOf(floatValue));
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup.getChildAt(i).setAlpha(floatValue);
        }
    }
}
