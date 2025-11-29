package d.b.a.r;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import d.b.a.c;
import d.b.a.l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: RequestManagerFragment.java */
@Deprecated
/* loaded from: classes.dex */
public class k extends Fragment {

    /* renamed from: g  reason: collision with root package name */
    private static final String f7099g = "RMFragment";

    /* renamed from: a  reason: collision with root package name */
    private final d.b.a.r.a f7100a;

    /* renamed from: b  reason: collision with root package name */
    private final m f7101b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<k> f7102c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private l f7103d;
    @h0

    /* renamed from: e  reason: collision with root package name */
    private k f7104e;
    @h0

    /* renamed from: f  reason: collision with root package name */
    private Fragment f7105f;

    /* compiled from: RequestManagerFragment.java */
    /* loaded from: classes.dex */
    private class a implements m {
        a() {
        }

        @Override // d.b.a.r.m
        @g0
        public Set<l> a() {
            Set<k> a2 = k.this.a();
            HashSet hashSet = new HashSet(a2.size());
            for (k kVar : a2) {
                if (kVar.c() != null) {
                    hashSet.add(kVar.c());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }

    public k() {
        this(new d.b.a.r.a());
    }

    @h0
    @TargetApi(17)
    private Fragment e() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f7105f;
    }

    private void f() {
        k kVar = this.f7104e;
        if (kVar != null) {
            kVar.b(this);
            this.f7104e = null;
        }
    }

    public void a(@h0 l lVar) {
        this.f7103d = lVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public d.b.a.r.a b() {
        return this.f7100a;
    }

    @h0
    public l c() {
        return this.f7103d;
    }

    @g0
    public m d() {
        return this.f7101b;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e2) {
            if (Log.isLoggable(f7099g, 5)) {
                Log.w(f7099g, "Unable to register fragment with root", e2);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f7100a.a();
        f();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        f();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f7100a.b();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f7100a.c();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + e() + "}";
    }

    @w0
    @SuppressLint({"ValidFragment"})
    k(@g0 d.b.a.r.a aVar) {
        this.f7101b = new a();
        this.f7102c = new HashSet();
        this.f7100a = aVar;
    }

    private void a(k kVar) {
        this.f7102c.add(kVar);
    }

    private void b(k kVar) {
        this.f7102c.remove(kVar);
    }

    @TargetApi(17)
    private boolean b(@g0 Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    @g0
    @TargetApi(17)
    Set<k> a() {
        if (equals(this.f7104e)) {
            return Collections.unmodifiableSet(this.f7102c);
        }
        if (this.f7104e == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (k kVar : this.f7104e.a()) {
            if (b(kVar.getParentFragment())) {
                hashSet.add(kVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@h0 Fragment fragment) {
        this.f7105f = fragment;
        if (fragment != null && fragment.getActivity() != null) {
            a(fragment.getActivity());
        }
    }

    private void a(@g0 Activity activity) {
        f();
        this.f7104e = c.b(activity).i().b(activity);
        if (!equals(this.f7104e)) {
            this.f7104e.a(this);
        }
    }
}
