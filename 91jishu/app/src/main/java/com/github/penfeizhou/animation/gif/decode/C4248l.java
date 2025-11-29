package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p317io.GifReader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.github.penfeizhou.animation.gif.decode.l */
/* loaded from: classes.dex */
public class C4248l extends AbstractC4239f {

    /* renamed from: a */
    private List<C4238e> f15899a = new ArrayList();

    @Override // com.github.penfeizhou.animation.gif.decode.AbstractC4235b
    /* renamed from: a */
    public void mo12272a(GifReader gifReader) {
        gifReader.peek();
        gifReader.m12270b();
        gifReader.m12270b();
        gifReader.m12270b();
        gifReader.m12270b();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        gifReader.peek();
        while (true) {
            C4238e m12294c = C4238e.m12294c(gifReader);
            if (!m12294c.m12295b()) {
                this.f15899a.add(m12294c);
            } else {
                return;
            }
        }
    }
}
