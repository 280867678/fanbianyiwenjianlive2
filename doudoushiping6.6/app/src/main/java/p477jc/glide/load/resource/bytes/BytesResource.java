package p477jc.glide.load.resource.bytes;

import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.resource.bytes.BytesResource */
/* loaded from: classes.dex */
public class BytesResource implements Resource<byte[]> {
    private final byte[] bytes;

    @Override // p477jc.glide.load.engine.Resource
    public void recycle() {
    }

    public BytesResource(byte[] bArr) {
        this.bytes = (byte[]) Preconditions.checkNotNull(bArr);
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public Class<byte[]> getResourceClass() {
        return byte[].class;
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public byte[] get() {
        return this.bytes;
    }

    @Override // p477jc.glide.load.engine.Resource
    public int getSize() {
        return this.bytes.length;
    }
}
