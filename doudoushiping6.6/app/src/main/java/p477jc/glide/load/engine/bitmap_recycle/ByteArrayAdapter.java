package p477jc.glide.load.engine.bitmap_recycle;

/* renamed from: jc.glide.load.engine.bitmap_recycle.ByteArrayAdapter */
/* loaded from: classes.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {
    private static final String TAG = "ByteArrayPool";

    @Override // p477jc.glide.load.engine.bitmap_recycle.ArrayAdapterInterface
    public int getElementSizeInBytes() {
        return 1;
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.ArrayAdapterInterface
    public String getTag() {
        return TAG;
    }

    public int getArrayLength(byte[] bArr) {
        return bArr.length;
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.ArrayAdapterInterface
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
