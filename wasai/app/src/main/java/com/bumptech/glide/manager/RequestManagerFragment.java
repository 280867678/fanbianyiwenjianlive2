package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.HashSet;
import java.util.Set;

@Deprecated
/* loaded from: classes.dex */
public class RequestManagerFragment extends Fragment {

    /* renamed from: a */
    private final ActivityFragmentLifecycle f14349a;

    /* renamed from: b */
    private final RequestManagerTreeNode f14350b;

    /* renamed from: c */
    private final Set<RequestManagerFragment> f14351c;

    /* renamed from: d */
    private RequestManager f14352d;

    /* renamed from: e */
    private RequestManagerFragment f14353e;

    /* renamed from: f */
    private Fragment f14354f;

    public RequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    @SuppressLint({"ValidFragment"})
    RequestManagerFragment(ActivityFragmentLifecycle aVar) {
        this.f14350b = new C2902a();
        this.f14351c = new HashSet();
        this.f14349a = aVar;
    }

    /* renamed from: a */
    public void m10469a(RequestManager jVar) {
        this.f14352d = jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ActivityFragmentLifecycle m10472a() {
        return this.f14349a;
    }

    /* renamed from: b */
    public RequestManager m10467b() {
        return this.f14352d;
    }

    /* renamed from: c */
    public RequestManagerTreeNode m10465c() {
        return this.f14350b;
    }

    /* renamed from: a */
    private void m10468a(RequestManagerFragment requestManagerFragment) {
        this.f14351c.add(requestManagerFragment);
    }

    /* renamed from: b */
    private void m10466b(RequestManagerFragment requestManagerFragment) {
        this.f14351c.remove(requestManagerFragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10470a(Fragment fragment) {
        this.f14354f = fragment;
        if (fragment != null && fragment.getActivity() != null) {
            m10471a(fragment.getActivity());
        }
    }

    @TargetApi(17)
    /* renamed from: d */
    private Fragment m10464d() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f14354f;
    }

    /* renamed from: a */
    private void m10471a(Activity activity) {
        m10463e();
        this.f14353e = Glide.m11479a((Context) activity).m11461g().m10428b(activity);
        if (!equals(this.f14353e)) {
            this.f14353e.m10468a(this);
        }
    }

    /* renamed from: e */
    private void m10463e() {
        RequestManagerFragment requestManagerFragment = this.f14353e;
        if (requestManagerFragment != null) {
            requestManagerFragment.m10466b(this);
            this.f14353e = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m10471a(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m10463e();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14349a.m10452a();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14349a.m10451b();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14349a.m10450c();
        m10463e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m10464d() + "}";
    }

    /* renamed from: com.bumptech.glide.manager.RequestManagerFragment$a */
    /* loaded from: classes.dex */
    private class C2902a implements RequestManagerTreeNode {
        C2902a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + RequestManagerFragment.this + "}";
        }
    }
}
