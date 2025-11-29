package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class FragmentLifecycleCallbacksDispatcher {
    @NonNull

    /* renamed from: a */
    public final CopyOnWriteArrayList<FragmentLifecycleCallbacksHolder> f4307a = new CopyOnWriteArrayList<>();
    @NonNull

    /* renamed from: b */
    public final FragmentManager f4308b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class FragmentLifecycleCallbacksHolder {
        @NonNull

        /* renamed from: a */
        public final FragmentManager.FragmentLifecycleCallbacks f4309a;

        /* renamed from: b */
        public final boolean f4310b;

        public FragmentLifecycleCallbacksHolder(@NonNull FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
            this.f4309a = fragmentLifecycleCallbacks;
            this.f4310b = z;
        }
    }

    public FragmentLifecycleCallbacksDispatcher(@NonNull FragmentManager fragmentManager) {
        this.f4308b = fragmentManager;
    }

    /* renamed from: a */
    public void m38619a(@NonNull FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
        this.f4307a.add(new FragmentLifecycleCallbacksHolder(fragmentLifecycleCallbacks, z));
    }

    /* renamed from: b */
    public void m38618b(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38618b(fragment, bundle, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38465b(this.f4308b, fragment, bundle);
            }
        }
    }

    /* renamed from: c */
    public void m38616c(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38616c(fragment, bundle, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38463c(this.f4308b, fragment, bundle);
            }
        }
    }

    /* renamed from: d */
    public void m38613d(@NonNull Fragment fragment, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38613d(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38464c(this.f4308b, fragment);
            }
        }
    }

    /* renamed from: e */
    public void m38612e(@NonNull Fragment fragment, boolean z) {
        Context c = this.f4308b.m38606B().m38628c();
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38612e(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38466b(this.f4308b, fragment, c);
            }
        }
    }

    /* renamed from: f */
    public void m38611f(@NonNull Fragment fragment, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38611f(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38462d(this.f4308b, fragment);
            }
        }
    }

    /* renamed from: g */
    public void m38610g(@NonNull Fragment fragment, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38610g(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38460e(this.f4308b, fragment);
            }
        }
    }

    /* renamed from: h */
    public void m38609h(@NonNull Fragment fragment, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38609h(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38459f(this.f4308b, fragment);
            }
        }
    }

    /* renamed from: i */
    public void m38608i(@NonNull Fragment fragment, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38608i(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38458g(this.f4308b, fragment);
            }
        }
    }

    /* renamed from: a */
    public void m38620a(@NonNull FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        synchronized (this.f4307a) {
            int i = 0;
            int size = this.f4307a.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (this.f4307a.get(i).f4309a == fragmentLifecycleCallbacks) {
                    this.f4307a.remove(i);
                    break;
                } else {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    public void m38621a(@NonNull Fragment fragment, boolean z) {
        Context c = this.f4308b.m38606B().m38628c();
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38621a(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38469a(this.f4308b, fragment, c);
            }
        }
    }

    /* renamed from: b */
    public void m38617b(@NonNull Fragment fragment, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38617b(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38470a(this.f4308b, fragment);
            }
        }
    }

    /* renamed from: c */
    public void m38615c(@NonNull Fragment fragment, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38615c(fragment, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38467b(this.f4308b, fragment);
            }
        }
    }

    /* renamed from: d */
    public void m38614d(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38614d(fragment, bundle, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38461d(this.f4308b, fragment, bundle);
            }
        }
    }

    /* renamed from: a */
    public void m38623a(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38623a(fragment, bundle, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.m38468a(this.f4308b, fragment, bundle);
            }
        }
    }

    /* renamed from: a */
    public void m38622a(@NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle, boolean z) {
        Fragment E = this.f4308b.m38603E();
        if (E != null) {
            E.m38819A().m38604D().m38622a(fragment, view, bundle, true);
        }
        Iterator<FragmentLifecycleCallbacksHolder> it = this.f4307a.iterator();
        while (it.hasNext()) {
            FragmentLifecycleCallbacksHolder next = it.next();
            if (!z || next.f4310b) {
                next.f4309a.mo36201a(this.f4308b, fragment, view, bundle);
            }
        }
    }
}
