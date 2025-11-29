package p063c.p104h.p105a.p106a.p107b.p109c;

import com.github.penfeizhou.animation.p318io.C4251b;
import java.nio.ByteOrder;

/* renamed from: c.h.a.a.b.c.b */
/* loaded from: classes.dex */
public class C1553b extends C4251b {
    @Override // com.github.penfeizhou.animation.p318io.C4251b
    /* renamed from: d */
    public void mo12263d(int i) {
        super.mo12263d(i);
        this.f15903a.order(ByteOrder.BIG_ENDIAN);
    }

    /* renamed from: g */
    public void m20426g(int i) {
        m12265b((byte) (i & 255));
        m12265b((byte) ((i >> 8) & 255));
        m12265b((byte) ((i >> 16) & 255));
        m12265b((byte) ((i >> 24) & 255));
    }

    /* renamed from: h */
    public void m20425h(int i) {
        m12265b((byte) ((i >> 24) & 255));
        m12265b((byte) ((i >> 16) & 255));
        m12265b((byte) ((i >> 8) & 255));
        m12265b((byte) (i & 255));
    }
}
