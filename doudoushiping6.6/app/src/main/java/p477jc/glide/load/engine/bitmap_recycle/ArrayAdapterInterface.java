package p477jc.glide.load.engine.bitmap_recycle;

/* renamed from: jc.glide.load.engine.bitmap_recycle.ArrayAdapterInterface */
/* loaded from: classes.dex */
interface ArrayAdapterInterface<T> {
    int getArrayLength(T t);

    int getElementSizeInBytes();

    String getTag();

    T newArray(int i);
}
