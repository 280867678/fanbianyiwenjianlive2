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
import com.alipay.sdk.util.C1493g;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* loaded from: classes.dex */
public class RequestManagerFragment extends Fragment {

    /* renamed from: a */
    private static final String f12330a = "RMFragment";

    /* renamed from: b */
    private final ActivityFragmentLifecycle f12331b;

    /* renamed from: c */
    private final RequestManagerTreeNode f12332c;

    /* renamed from: d */
    private final Set<RequestManagerFragment> f12333d;
    @Nullable

    /* renamed from: e */
    private RequestManager f12334e;
    @Nullable

    /* renamed from: f */
    private RequestManagerFragment f12335f;
    @Nullable

    /* renamed from: g */
    private Fragment f12336g;

    public RequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    RequestManagerFragment(@NonNull ActivityFragmentLifecycle aVar) {
        this.f12332c = new C1956a();
        this.f12333d = new HashSet();
        this.f12331b = aVar;
    }

    /* renamed from: a */
    public void m24521a(@Nullable RequestManager iVar) {
        this.f12334e = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public ActivityFragmentLifecycle m24524a() {
        return this.f12331b;
    }

    @Nullable
    /* renamed from: b */
    public RequestManager m24519b() {
        return this.f12334e;
    }

    @NonNull
    /* renamed from: c */
    public RequestManagerTreeNode m24516c() {
        return this.f12332c;
    }

    /* renamed from: a */
    private void m24520a(RequestManagerFragment requestManagerFragment) {
        this.f12333d.add(requestManagerFragment);
    }

    /* renamed from: b */
    private void m24517b(RequestManagerFragment requestManagerFragment) {
        this.f12333d.remove(requestManagerFragment);
    }

    @NonNull
    @TargetApi(17)
    /* renamed from: d */
    Set<RequestManagerFragment> m24515d() {
        if (equals(this.f12335f)) {
            return Collections.unmodifiableSet(this.f12333d);
        }
        if (this.f12335f == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (RequestManagerFragment requestManagerFragment : this.f12335f.m24515d()) {
            if (m24518b(requestManagerFragment.getParentFragment())) {
                hashSet.add(requestManagerFragment);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24522a(@Nullable Fragment fragment) {
        this.f12336g = fragment;
        if (fragment != null && fragment.getActivity() != null) {
            m24523a(fragment.getActivity());
        }
    }

    @Nullable
    @TargetApi(17)
    /* renamed from: e */
    private Fragment m24514e() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f12336g;
    }

    @TargetApi(17)
    /* renamed from: b */
    private boolean m24518b(@NonNull Fragment fragment) {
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
    private void m24523a(@NonNull Activity activity) {
        m24513f();
        this.f12335f = Glide.m25507b(activity).m25495i().m24487b(activity);
        if (!equals(this.f12335f)) {
            this.f12335f.m24520a(this);
        }
    }

    /* renamed from: f */
    private void m24513f() {
        RequestManagerFragment requestManagerFragment = this.f12335f;
        if (requestManagerFragment != null) {
            requestManagerFragment.m24517b(this);
            this.f12335f = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m24523a(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable(f12330a, 5)) {
                Log.w(f12330a, "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m24513f();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f12331b.m24512a();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f12331b.m24511b();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f12331b.m24510c();
        m24513f();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m24514e() + C1493g.f10008d;
    }

    /* renamed from: com.bumptech.glide.manager.RequestManagerFragment$a */
    /* loaded from: classes.dex */
    private class C1956a implements RequestManagerTreeNode {
        C1956a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        @NonNull
        /* renamed from: a */
        public Set<RequestManager> mo24458a() {
            Set<RequestManagerFragment> d = RequestManagerFragment.this.m24515d();
            HashSet hashSet = new HashSet(d.size());
            for (RequestManagerFragment requestManagerFragment : d) {
                if (requestManagerFragment.m24519b() != null) {
                    hashSet.add(requestManagerFragment.m24519b());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + RequestManagerFragment.this + C1493g.f10008d;
        }
    }
}
