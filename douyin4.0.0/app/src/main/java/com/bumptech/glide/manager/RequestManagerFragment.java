package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.alipay.sdk.util.C1705g;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* loaded from: classes.dex */
public class RequestManagerFragment extends Fragment {

    /* renamed from: a */
    private static final String f14074a = "RMFragment";

    /* renamed from: b */
    private final ActivityFragmentLifecycle f14075b;

    /* renamed from: c */
    private final RequestManagerTreeNode f14076c;

    /* renamed from: d */
    private final Set<RequestManagerFragment> f14077d;
    @Nullable

    /* renamed from: e */
    private RequestManager f14078e;
    @Nullable

    /* renamed from: f */
    private RequestManagerFragment f14079f;
    @Nullable

    /* renamed from: g */
    private Fragment f14080g;

    public RequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    RequestManagerFragment(@NonNull ActivityFragmentLifecycle aVar) {
        this.f14076c = new C2241a();
        this.f14077d = new HashSet();
        this.f14075b = aVar;
    }

    /* renamed from: a */
    public void m27654a(@Nullable RequestManager iVar) {
        this.f14078e = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public ActivityFragmentLifecycle m27657a() {
        return this.f14075b;
    }

    @Nullable
    /* renamed from: b */
    public RequestManager m27652b() {
        return this.f14078e;
    }

    @NonNull
    /* renamed from: c */
    public RequestManagerTreeNode m27649c() {
        return this.f14076c;
    }

    /* renamed from: a */
    private void m27653a(RequestManagerFragment requestManagerFragment) {
        this.f14077d.add(requestManagerFragment);
    }

    /* renamed from: b */
    private void m27650b(RequestManagerFragment requestManagerFragment) {
        this.f14077d.remove(requestManagerFragment);
    }

    @NonNull
    @TargetApi(17)
    /* renamed from: d */
    Set<RequestManagerFragment> m27648d() {
        if (equals(this.f14079f)) {
            return Collections.unmodifiableSet(this.f14077d);
        }
        if (this.f14079f == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (RequestManagerFragment requestManagerFragment : this.f14079f.m27648d()) {
            if (m27651b(requestManagerFragment.getParentFragment())) {
                hashSet.add(requestManagerFragment);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27655a(@Nullable Fragment fragment) {
        this.f14080g = fragment;
        if (fragment != null && fragment.getActivity() != null) {
            m27656a(fragment.getActivity());
        }
    }

    @Nullable
    @TargetApi(17)
    /* renamed from: e */
    private Fragment m27647e() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f14080g;
    }

    @TargetApi(17)
    /* renamed from: b */
    private boolean m27651b(@NonNull Fragment fragment) {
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

    /* renamed from: a */
    private void m27656a(@NonNull Activity activity) {
        m27646f();
        this.f14079f = Glide.m28640b(activity).m28628i().m27620b(activity);
        if (!equals(this.f14079f)) {
            this.f14079f.m27653a(this);
        }
    }

    /* renamed from: f */
    private void m27646f() {
        RequestManagerFragment requestManagerFragment = this.f14079f;
        if (requestManagerFragment != null) {
            requestManagerFragment.m27650b(this);
            this.f14079f = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m27656a(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable(f14074a, 5)) {
                Log.w(f14074a, "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m27646f();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14075b.m27645a();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14075b.m27644b();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14075b.m27643c();
        m27646f();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m27647e() + C1705g.f11538d;
    }

    /* renamed from: com.bumptech.glide.manager.RequestManagerFragment$a */
    /* loaded from: classes.dex */
    private class C2241a implements RequestManagerTreeNode {
        C2241a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        @NonNull
        /* renamed from: a */
        public Set<RequestManager> mo27591a() {
            Set<RequestManagerFragment> d = RequestManagerFragment.this.m27648d();
            HashSet hashSet = new HashSet(d.size());
            for (RequestManagerFragment requestManagerFragment : d) {
                if (requestManagerFragment.m27652b() != null) {
                    hashSet.add(requestManagerFragment.m27652b());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + RequestManagerFragment.this + C1705g.f11538d;
        }
    }
}
