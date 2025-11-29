package tencent.p429n2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import tencent.p118d3.ByteBufferUtil;
import tencent.p212g2.AbstractC2086d;
import tencent.p212g2.Options;

/* renamed from: tencent.n2.c */
/* loaded from: classes.dex */
public class ByteBufferEncoder implements AbstractC2086d<ByteBuffer> {
    @Override // tencent.p212g2.AbstractC2086d
    /* renamed from: a */
    public boolean mo3147a(ByteBuffer byteBuffer, File file, Options oVar) {
        try {
            ByteBufferUtil.m9265b(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
