package p063c.p104h.p105a.p106a.p107b.p109c;

import com.github.penfeizhou.animation.p319io.C4229b;
import java.nio.ByteOrder;

/* renamed from: c.h.a.a.b.c.b */
/* loaded from: classes.dex */
public class C1535b extends C4229b {
    @Override // com.github.penfeizhou.animation.p319io.C4229b
    /* renamed from: d */
    public void mo6898d(int i) {
        super.mo6898d(i);
        this.f15890a.order(ByteOrder.BIG_ENDIAN);
    }

    /* renamed from: g */
    public void mo6899g(int i) {
        mo15023b((byte) (i & 255));
        mo15023b((byte) ((i >> 8) & 255));
        mo15023b((byte) ((i >> 16) & 255));
        mo15023b((byte) ((i >> 24) & 255));
    }

    /* renamed from: h */
    public void mo6900h(int i) {
        mo15023b((byte) ((i >> 24) & 255));
        mo15023b((byte) ((i >> 16) & 255));
        mo15023b((byte) ((i >> 8) & 255));
        mo15023b((byte) (i & 255));
    }
}
