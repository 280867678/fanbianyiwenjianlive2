package com.kwad.components.core.l;

import android.content.Context;
import com.kwad.sdk.utils.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class b {
    private static volatile b e;

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.utils.h f2601a;

    /* renamed from: b  reason: collision with root package name */
    private List<WeakReference<h.a>> f2602b = new ArrayList();
    private boolean c = false;
    private boolean d = false;

    private b(Context context) {
        b(context);
    }

    public static b a(Context context) {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = new b(context.getApplicationContext());
                }
            }
        }
        return e;
    }

    private void b(Context context) {
        this.c = false;
        com.kwad.sdk.utils.h hVar = new com.kwad.sdk.utils.h(context);
        this.f2601a = hVar;
        hVar.a(new h.a() { // from class: com.kwad.components.core.l.b.1
            @Override // com.kwad.sdk.utils.h.a
            public final void a() {
                h.a aVar;
                Iterator it = b.this.f2602b.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference == null || (aVar = (h.a) weakReference.get()) == null) {
                        it.remove();
                    } else {
                        aVar.a();
                    }
                }
                b.this.d = true;
            }

            @Override // com.kwad.sdk.utils.h.a
            public final void b() {
                h.a aVar;
                Iterator it = b.this.f2602b.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference == null || (aVar = (h.a) weakReference.get()) == null) {
                        it.remove();
                    } else {
                        aVar.b();
                    }
                }
            }
        });
    }

    public final void a(h.a aVar) {
        this.f2602b.add(new WeakReference<>(aVar));
    }

    public final boolean a() {
        return this.d;
    }

    public final boolean a(boolean z) {
        com.kwad.sdk.utils.h hVar = this.f2601a;
        if (hVar == null) {
            return false;
        }
        if (!z && this.c) {
            return false;
        }
        this.c = true;
        this.d = false;
        return hVar.a();
    }

    public final void b(h.a aVar) {
        Iterator<WeakReference<h.a>> it = this.f2602b.iterator();
        while (it.hasNext()) {
            WeakReference<h.a> next = it.next();
            if (next == null || next.get() == aVar) {
                it.remove();
            }
        }
    }

    public final boolean b() {
        return this.c;
    }
}
