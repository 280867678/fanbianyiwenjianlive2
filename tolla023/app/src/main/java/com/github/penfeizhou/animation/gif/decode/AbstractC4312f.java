package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.decode.C4316h;
import com.github.penfeizhou.animation.gif.p322io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.f */
/* loaded from: classes.dex */
public abstract class AbstractC4312f implements AbstractC4308b {
    /* renamed from: b */
    public static AbstractC4312f m13203b(GifReader gifReader) {
        byte peek = gifReader.peek();
        if (peek != -7) {
            if (peek == 1) {
                return new C4321l();
            }
            if (peek == -2) {
                return new C4310d();
            }
            if (peek != -1) {
                throw new C4316h.C4317a();
            }
            return new C4307a();
        }
        return new C4318i();
    }
}
