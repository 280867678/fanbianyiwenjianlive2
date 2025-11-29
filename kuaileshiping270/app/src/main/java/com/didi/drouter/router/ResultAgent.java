package com.didi.drouter.router;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.util.AbstractC1386f7;
import com.google.android.exoplayer2.util.C1313d7;
import com.google.android.exoplayer2.util.C1349e7;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1457h8;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class ResultAgent {
    public static final Map<String, C1349e7> OooO0o0 = new ConcurrentHashMap();
    public final Map<String, C1313d7> OooO00o = new ConcurrentHashMap();
    public final Map<String, String> OooO0O0 = new ConcurrentHashMap();
    @NonNull
    public C1313d7 OooO0OO;
    public AbstractC1386f7 OooO0Oo;

    public ResultAgent(@NonNull final C1313d7 d7Var, @Nullable Collection<C1313d7> collection, @NonNull C1349e7 e7Var, AbstractC1386f7 f7Var) {
        OooO0o0.put(d7Var.OooOO0(), e7Var);
        this.OooO0OO = d7Var;
        this.OooO0Oo = f7Var;
        if (collection != null) {
            for (C1313d7 d7Var2 : collection) {
                OooO0o0.put(d7Var2.OooOO0(), e7Var);
                this.OooO00o.put(d7Var2.OooOO0(), d7Var2);
            }
        }
        LifecycleOwner lifecycleOwner = d7Var.OooO0o;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleObserver() { // from class: com.didi.drouter.router.ResultAgent.1
                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    if (ResultAgent.OooO0o0.containsKey(d7Var.OooOO0())) {
                        C1387f8.OooO0o0().OooO0oO("request \"%s\" lifecycleOwner \"%s\" destroy and complete", d7Var.OooOO0(), d7Var.OooO0o.getLifecycle().getClass().getSimpleName());
                        ResultAgent.this.OooO0Oo = null;
                        ResultAgent.OooO0oo(d7Var.OooOO0(), "request_cancel");
                    }
                }
            });
        }
    }

    public static synchronized void OooO0Oo(String str, String str2) {
        synchronized (ResultAgent.class) {
            C1349e7 e7Var = OooO0o0.get(str);
            if (e7Var != null) {
                if ("timeout".equals(str2)) {
                    C1387f8.OooO0o0().OooO0oO("request \"%s\" time out and force-complete", str);
                }
                e7Var.OooO0Oo.OooO0O0.put(str, str2);
                OooO0o0.remove(str);
                C1387f8.OooO0o0().OooO0O0("==== request \"%s\" complete, reason \"%s\" ====", str, str2);
            }
        }
    }

    @Nullable
    public static C1349e7 OooO0o(@Nullable String str) {
        if (C1457h8.OooO0o(str)) {
            return null;
        }
        return OooO0o0.get(str);
    }

    public static synchronized void OooO0o0(@NonNull C1349e7 e7Var) {
        synchronized (ResultAgent.class) {
            C1387f8.OooO0o0().OooO0O0("primary request \"%s\" complete, router uri \"%s\", all reason %s", e7Var.OooO0Oo.OooO0OO.OooOO0(), e7Var.OooO0Oo.OooO0OO.OooOO0O(), e7Var.OooO0Oo.OooO0O0.toString());
            OooO0o0.remove(e7Var.OooO0Oo.OooO0OO.OooOO0());
            if (e7Var.OooO0Oo.OooO0Oo != null) {
                e7Var.OooO0Oo.OooO0Oo.OooO00o(e7Var);
            }
            if (!OooO0o0.containsKey(e7Var.OooO0Oo.OooO0OO.OooOO0())) {
                C1387f8.OooO0o0().OooO0O0("Request finish ------------------------------------------------------------", new Object[0]);
            }
        }
    }

    public static void OooO0oO(C1313d7 d7Var, String str) {
        if (d7Var != null) {
            OooO0oo(d7Var.OooOO0(), str);
        }
    }

    public static synchronized void OooO0oo(String str, String str2) {
        synchronized (ResultAgent.class) {
            C1349e7 OooO0o = OooO0o(str);
            if (OooO0o != null) {
                if (OooO0o.OooO0Oo.OooO0OO.OooOO0().equals(str)) {
                    if (OooO0o.OooO0Oo.OooO00o.size() > 1) {
                        C1387f8.OooO0o0().OooO0oO("be careful, all request \"%s\" will be cleared", str);
                    }
                    for (String str3 : OooO0o.OooO0Oo.OooO00o.keySet()) {
                        if (!OooO0o.OooO0Oo.OooO0O0.containsKey(str3)) {
                            OooO0Oo(str3, str2);
                        }
                    }
                } else {
                    OooO0Oo(str, str2);
                }
                if (OooO0o.OooO0Oo.OooO0O0.size() == OooO0o.OooO0Oo.OooO00o.size()) {
                    OooO0o0(OooO0o);
                }
            }
        }
    }
}
