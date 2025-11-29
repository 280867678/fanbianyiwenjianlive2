package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p322io.GifReader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.github.penfeizhou.animation.gif.decode.l */
/* loaded from: classes.dex */
public class C4321l extends AbstractC4312f {

    /* renamed from: a */
    private List<C4311e> f16072a = new ArrayList();

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4308b
    /* renamed from: a */
    public void mo13182a(GifReader gifReader) {
        gifReader.peek();
        gifReader.m13180b();
        gifReader.m13180b();
        gifReader.m13180b();
        gifReader.m13180b();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        while (true) {
            C4311e m13204c = C4311e.m13204c(gifReader);
            if (!m13204c.m13205b()) {
                this.f16072a.add(m13204c);
            } else {
                return;
            }
        }
    }
}
