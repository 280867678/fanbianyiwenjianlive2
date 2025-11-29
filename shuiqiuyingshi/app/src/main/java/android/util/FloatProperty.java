package android.util;

/* loaded from: classes7.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    /* renamed from: get */
    public abstract Float mo2365get(T t);

    public abstract void setValue(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    /* renamed from: get  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Float mo27get(Object obj) {
        return mo2365get((FloatProperty<T>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Float f) {
        set2((FloatProperty<T>) obj, f);
    }

    public FloatProperty(String str) {
        super(Float.class, str);
    }

    /* renamed from: set  reason: avoid collision after fix types in other method */
    public final void set2(T t, Float f) {
        setValue(t, f.floatValue());
    }
}
