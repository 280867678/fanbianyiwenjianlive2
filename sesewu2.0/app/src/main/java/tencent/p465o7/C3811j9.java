package tencent.p465o7;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.j9 */
/* loaded from: classes.dex */
public final class C3811j9 extends C3931r9 {
    public C3811j9(int i) {
        super(i);
    }

    @Override // tencent.p465o7.C3931r9
    /* renamed from: a */
    public final void mo5738a() {
        if (!this.f16051d) {
            for (int i = 0; i < m5737b(); i++) {
                Map.Entry d = m5735d(i);
                if (((AbstractC3824k7) d.getKey()).m6086e()) {
                    d.setValue(Collections.unmodifiableList((List) d.getValue()));
                }
            }
            for (Map.Entry entry : this.f16050c.isEmpty() ? C3871n9.f15954b : this.f16050c.entrySet()) {
                if (((AbstractC3824k7) entry.getKey()).m6086e()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo5738a();
    }
}
