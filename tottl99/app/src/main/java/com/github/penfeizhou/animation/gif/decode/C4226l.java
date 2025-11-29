package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p318io.GifReader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.github.penfeizhou.animation.gif.decode.l */
/* loaded from: classes.dex */
public class C4226l extends AbstractC4217f {

    /* renamed from: a */
    private List<C4216e> f15886a = new ArrayList();

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4213b
    /* renamed from: a */
    public void mo14996a(GifReader gifReader) {
        gifReader.peek();
        gifReader.mo15009b();
        gifReader.mo15009b();
        gifReader.mo15009b();
        gifReader.mo15009b();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        while (true) {
            C4216e m18163c = C4216e.m18163c(gifReader);
            if (!m18163c.mo14998b()) {
                this.f15886a.add(m18163c);
            } else {
                return;
            }
        }
    }
}
