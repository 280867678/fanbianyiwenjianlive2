package cd;

import java.util.HashMap;

/* renamed from: cd.̗̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22917 {

    /* renamed from: ̖̖̙̙  reason: not valid java name and contains not printable characters */
    private final HashMap<String, AbstractC22824> f69585 = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public final void m68788(String str, AbstractC22824 r3) {
        AbstractC22824 r0 = this.f69585.get(str);
        if (r0 != null) {
            r0.onCleared();
        }
        this.f69585.put(str, r3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public final AbstractC22824 m68789(String str) {
        return this.f69585.get(str);
    }

    public final void clear() {
        for (AbstractC22824 r1 : this.f69585.values()) {
            r1.onCleared();
        }
        this.f69585.clear();
    }
}
