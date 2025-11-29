package d.b.a.r;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import d.b.a.c;
import d.b.a.l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: SupportRequestManagerFragment.java */
/* loaded from: classes.dex */
public class o extends Fragment {
    private static final String j0 = "SupportRMFragment";
    private final d.b.a.r.a d0;
    private final m e0;
    private final Set<o> f0;
    @h0
    private o g0;
    @h0
    private l h0;
    @h0
    private Fragment i0;

    /* compiled from: SupportRequestManagerFragment.java */
    /* loaded from: classes.dex */
    private class a implements m {
        a() {
        }

        @Override // d.b.a.r.m
        @g0
        public Set<l> a() {
            Set<o> x0 = o.this.x0();
            HashSet hashSet = new HashSet(x0.size());
            for (o oVar : x0) {
                if (oVar.z0() != null) {
                    hashSet.add(oVar.z0());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        this(new d.b.a.r.a());
    }

    @h0
    private Fragment B0() {
        Fragment v = v();
        return v != null ? v : this.i0;
    }

    private void C0() {
        o oVar = this.g0;
        if (oVar != null) {
            oVar.b(this);
            this.g0 = null;
        }
    }

    private void b(o oVar) {
        this.f0.remove(oVar);
    }

    private boolean c(@g0 Fragment fragment) {
        Fragment B0 = B0();
        while (true) {
            Fragment v = fragment.v();
            if (v == null) {
                return false;
            }
            if (v.equals(B0)) {
                return true;
            }
            fragment = fragment.v();
        }
    }

    @g0
    public m A0() {
        return this.e0;
    }

    public void a(@h0 l lVar) {
        this.h0 = lVar;
    }

    public void a0() {
        o.super.a0();
        this.d0.a();
        C0();
    }

    public void d0() {
        o.super.d0();
        this.i0 = null;
        C0();
    }

    public void g0() {
        o.super.g0();
        this.d0.b();
    }

    public void h0() {
        o.super.h0();
        this.d0.c();
    }

    public String toString() {
        return o.super.toString() + "{parent=" + B0() + "}";
    }

    @g0
    Set<o> x0() {
        o oVar = this.g0;
        if (oVar == null) {
            return Collections.emptySet();
        }
        if (equals(oVar)) {
            return Collections.unmodifiableSet(this.f0);
        }
        HashSet hashSet = new HashSet();
        for (o oVar2 : this.g0.x0()) {
            if (c(oVar2.B0())) {
                hashSet.add(oVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public d.b.a.r.a y0() {
        return this.d0;
    }

    @h0
    public l z0() {
        return this.h0;
    }

    @w0
    @SuppressLint({"ValidFragment"})
    public o(@g0 d.b.a.r.a aVar) {
        this.e0 = new a();
        this.f0 = new HashSet();
        this.d0 = aVar;
    }

    private void a(o oVar) {
        this.f0.add(oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@h0 Fragment fragment) {
        this.i0 = fragment;
        if (fragment != null && fragment.b() != null) {
            a(fragment.b());
        }
    }

    private void a(@g0 FragmentActivity fragmentActivity) {
        C0();
        this.g0 = c.b((Context) fragmentActivity).i().b(fragmentActivity);
        if (!equals(this.g0)) {
            this.g0.a(this);
        }
    }

    public void a(Context context) {
        o.super.a(context);
        try {
            a(b());
        } catch (IllegalStateException e2) {
            if (Log.isLoggable(j0, 5)) {
                Log.w(j0, "Unable to register fragment with root", e2);
            }
        }
    }
}
