package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SpringConfigRegistry.java */
/* renamed from: ho  reason: default package */
/* loaded from: classes2.dex */
public class ho {
    private static final ho b = new ho(true);
    private final Map<go, String> a = new HashMap();

    ho(boolean z) {
        if (z) {
            a(go.c, "default config");
        }
    }

    public static ho b() {
        return b;
    }

    public boolean a(go goVar, String str) {
        if (goVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        } else if (str == null) {
            throw new IllegalArgumentException("configName is required");
        } else if (this.a.containsKey(goVar)) {
            return false;
        } else {
            this.a.put(goVar, str);
            return true;
        }
    }

    public Map<go, String> a() {
        return Collections.unmodifiableMap(this.a);
    }
}
