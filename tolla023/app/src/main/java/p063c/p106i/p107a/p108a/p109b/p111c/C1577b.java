package p063c.p106i.p107a.p108a.p109b.p111c;

import com.github.penfeizhou.animation.p323io.C4324b;
import java.nio.ByteOrder;

/* renamed from: c.i.a.a.b.c.b */
/* loaded from: classes.dex */
public class C1577b extends C4324b {
    @Override // com.github.penfeizhou.animation.p323io.C4324b
    /* renamed from: d */
    public void mo13173d(int i) {
        super.mo13173d(i);
        this.f16076a.order(ByteOrder.BIG_ENDIAN);
    }

    /* renamed from: g */
    public void m21433g(int i) {
        m13175b((byte) (i & 255));
        m13175b((byte) ((i >> 8) & 255));
        m13175b((byte) ((i >> 16) & 255));
        m13175b((byte) ((i >> 24) & 255));
    }

    /* renamed from: h */
    public void m21432h(int i) {
        m13175b((byte) ((i >> 24) & 255));
        m13175b((byte) ((i >> 16) & 255));
        m13175b((byte) ((i >> 8) & 255));
        m13175b((byte) (i & 255));
    }
}
