package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.decode.C4221h;
import com.github.penfeizhou.animation.gif.p318io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.f */
/* loaded from: classes.dex */
public abstract class AbstractC4217f implements AbstractC4213b {
    /* renamed from: b */
    public static AbstractC4217f m18166b(GifReader gifReader) {
        byte peek = gifReader.peek();
        if (peek != -7) {
            if (peek == 1) {
                return new C4226l();
            }
            if (peek == -2) {
                return new C4215d();
            }
            if (peek != -1) {
                throw new C4221h.C4222a();
            }
            return new C4212a();
        }
        return new C4223i();
    }
}
