package tencent.p740x3;

import java.util.HashMap;
import java.util.Map;

/* renamed from: tencent.x3.l */
/* loaded from: classes.dex */
public final class C6481l {

    /* renamed from: a */
    public Map<EnumC6490m, String> f24381a;

    /* renamed from: b */
    public boolean f24382b;

    public C6481l() {
        this.f24381a = new HashMap();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f24381a);
        sb.append(this.f24382b);
        return sb.toString();
    }

    public C6481l(Map<EnumC6490m, String> map, boolean z) {
        this.f24381a = map;
        this.f24382b = z;
    }
}
