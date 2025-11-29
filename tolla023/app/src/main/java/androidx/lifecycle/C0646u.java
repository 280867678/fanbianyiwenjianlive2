package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: androidx.lifecycle.u */
/* loaded from: classes.dex */
public class C0646u {

    /* renamed from: a */
    private final HashMap<String, AbstractC0639s> f3360a = new HashMap<>();

    /* renamed from: a */
    public final void m24949a() {
        for (AbstractC0639s abstractC0639s : this.f3360a.values()) {
            abstractC0639s.m24958a();
        }
        this.f3360a.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final AbstractC0639s m24948b(String str) {
        return this.f3360a.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Set<String> m24947c() {
        return new HashSet(this.f3360a.keySet());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m24946d(String str, AbstractC0639s abstractC0639s) {
        AbstractC0639s put = this.f3360a.put(str, abstractC0639s);
        if (put != null) {
            put.mo22253d();
        }
    }
}
