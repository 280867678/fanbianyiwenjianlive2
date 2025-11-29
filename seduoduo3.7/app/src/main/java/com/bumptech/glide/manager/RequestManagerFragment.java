package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* loaded from: classes.dex */
public class RequestManagerFragment extends Fragment {

    /* renamed from: a */
    public final ActivityFragmentLifecycle f12127a;

    /* renamed from: b */
    public final RequestManagerTreeNode f12128b;

    /* renamed from: c */
    public final Set<RequestManagerFragment> f12129c;
    @Nullable

    /* renamed from: d */
    public RequestManager f12130d;
    @Nullable

    /* renamed from: e */
    public RequestManagerFragment f12131e;
    @Nullable

    /* renamed from: f */
    public Fragment f12132f;

    /* loaded from: classes.dex */
    private class FragmentRequestManagerTreeNode implements RequestManagerTreeNode {
        public FragmentRequestManagerTreeNode() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        @NonNull
        /* renamed from: a */
        public Set<RequestManager> mo32304a() {
            Set<RequestManagerFragment> a = RequestManagerFragment.this.m32352a();
            HashSet hashSet = new HashSet(a.size());
            for (RequestManagerFragment requestManagerFragment : a) {
                if (requestManagerFragment.m32343d() != null) {
                    hashSet.add(requestManagerFragment.m32343d());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + RequestManagerFragment.this + "}";
        }
    }

    public RequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    /* renamed from: a */
    public void m32349a(@Nullable RequestManager requestManager) {
        this.f12130d = requestManager;
    }

    @NonNull
    /* renamed from: b */
    public ActivityFragmentLifecycle m32347b() {
        return this.f12127a;
    }

    @Nullable
    @TargetApi(17)
    /* renamed from: c */
    public final Fragment m32344c() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f12132f;
    }

    @Nullable
    /* renamed from: d */
    public RequestManager m32343d() {
        return this.f12130d;
    }

    @NonNull
    /* renamed from: e */
    public RequestManagerTreeNode m32342e() {
        return this.f12128b;
    }

    /* renamed from: f */
    public final void m32341f() {
        RequestManagerFragment requestManagerFragment = this.f12131e;
        if (requestManagerFragment != null) {
            requestManagerFragment.m32345b(this);
            this.f12131e = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m32351a(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f12127a.m32363a();
        m32341f();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m32341f();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f12127a.m32362b();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f12127a.m32361c();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m32344c() + "}";
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public RequestManagerFragment(@NonNull ActivityFragmentLifecycle activityFragmentLifecycle) {
        this.f12128b = new FragmentRequestManagerTreeNode();
        this.f12129c = new HashSet();
        this.f12127a = activityFragmentLifecycle;
    }

    /* renamed from: a */
    public final void m32348a(RequestManagerFragment requestManagerFragment) {
        this.f12129c.add(requestManagerFragment);
    }

    /* renamed from: b */
    public final void m32345b(RequestManagerFragment requestManagerFragment) {
        this.f12129c.remove(requestManagerFragment);
    }

    @NonNull
    @TargetApi(17)
    /* renamed from: a */
    public Set<RequestManagerFragment> m32352a() {
        if (equals(this.f12131e)) {
            return Collections.unmodifiableSet(this.f12129c);
        }
        if (this.f12131e == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (RequestManagerFragment requestManagerFragment : this.f12131e.m32352a()) {
            if (m32350a(requestManagerFragment.getParentFragment())) {
                hashSet.add(requestManagerFragment);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: b */
    public void m32346b(@Nullable Fragment fragment) {
        this.f12132f = fragment;
        if (fragment != null && fragment.getActivity() != null) {
            m32351a(fragment.getActivity());
        }
    }

    @TargetApi(17)
    /* renamed from: a */
    public final boolean m32350a(@NonNull Fragment fragment) {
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
    public final void m32351a(@NonNull Activity activity) {
        m32341f();
        this.f12131e = Glide.m33215a((Context) activity).m33197h().m32328c(activity);
        if (!equals(this.f12131e)) {
            this.f12131e.m32348a(this);
        }
    }
}
