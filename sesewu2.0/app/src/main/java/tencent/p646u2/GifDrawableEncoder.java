package tencent.p646u2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import tencent.p118d3.ByteBufferUtil;
import tencent.p212g2.EncodeStrategy;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceEncoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.u2.d */
/* loaded from: classes.dex */
public class GifDrawableEncoder implements ResourceEncoder<GifDrawable> {
    @Override // tencent.p212g2.AbstractC2086d
    /* renamed from: a */
    public boolean mo3147a(Object obj, File file, Options oVar) {
        try {
            ByteBufferUtil.m9265b(((GifDrawable) ((Resource) obj).get()).f20988a.f20998a.f21000a.mo8956g().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }

    @Override // tencent.p212g2.ResourceEncoder
    /* renamed from: b */
    public EncodeStrategy mo3146b(Options oVar) {
        return EncodeStrategy.SOURCE;
    }
}
