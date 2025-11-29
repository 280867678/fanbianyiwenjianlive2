package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.decode.C4243h;
import com.github.penfeizhou.animation.gif.p317io.GifReader;

/* renamed from: com.github.penfeizhou.animation.gif.decode.f */
/* loaded from: classes.dex */
public abstract class AbstractC4239f implements AbstractC4235b {
    /* renamed from: b */
    public static AbstractC4239f m12293b(GifReader gifReader) {
        byte peek = gifReader.peek();
        if (peek != -7) {
            if (peek == 1) {
                return new C4248l();
            }
            if (peek == -2) {
                return new C4237d();
            }
            if (peek != -1) {
                throw new C4243h.C4244a();
            }
            return new C4234a();
        }
        return new C4245i();
    }
}
