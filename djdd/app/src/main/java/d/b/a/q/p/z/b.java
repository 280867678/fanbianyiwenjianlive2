package d.b.a.q.p.z;

/* compiled from: ArrayPool.java */
/* loaded from: classes.dex */
public interface b {
    public static final int STANDARD_BUFFER_SIZE_BYTES = 65536;

    <T> T a(int i2, Class<T> cls);

    void a();

    void a(int i2);

    @Deprecated
    <T> void a(T t, Class<T> cls);

    <T> T b(int i2, Class<T> cls);

    <T> void put(T t);
}
