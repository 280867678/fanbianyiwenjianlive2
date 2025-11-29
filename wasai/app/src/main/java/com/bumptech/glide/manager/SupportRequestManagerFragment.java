package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentActivity;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private final ActivityFragmentLifecycle f14356a;

    /* renamed from: b */
    private final RequestManagerTreeNode f14357b;

    /* renamed from: c */
    private final Set<SupportRequestManagerFragment> f14358c;

    /* renamed from: d */
    private SupportRequestManagerFragment f14359d;

    /* renamed from: e */
    private RequestManager f14360e;

    /* renamed from: f */
    private Fragment f14361f;

    public SupportRequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    @SuppressLint({"ValidFragment"})
    public SupportRequestManagerFragment(ActivityFragmentLifecycle aVar) {
        this.f14357b = new C2903a();
        this.f14358c = new HashSet();
        this.f14356a = aVar;
    }

    /* renamed from: a */
    public void m10459a(RequestManager jVar) {
        this.f14360e = jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ActivityFragmentLifecycle m10462a() {
        return this.f14356a;
    }

    /* renamed from: b */
    public RequestManager m10457b() {
        return this.f14360e;
    }

    /* renamed from: c */
    public RequestManagerTreeNode m10455c() {
        return this.f14357b;
    }

    /* renamed from: a */
    private void m10458a(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14358c.add(supportRequestManagerFragment);
    }

    /* renamed from: b */
    private void m10456b(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f14358c.remove(supportRequestManagerFragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10460a(Fragment fVar) {
        this.f14361f = fVar;
        if (fVar != null && fVar.getActivity() != null) {
            m10461a(fVar.getActivity());
        }
    }

    /* renamed from: d */
    private Fragment m10454d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f14361f;
    }

    /* renamed from: a */
    private void m10461a(FragmentActivity fragmentActivity) {
        m10453e();
        this.f14359d = Glide.m11479a((Context) fragmentActivity).m11461g().m10425b(fragmentActivity);
        if (!equals(this.f14359d)) {
            this.f14359d.m10458a(this);
        }
    }

    /* renamed from: e */
    private void m10453e() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14359d;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.m10456b(this);
            this.f14359d = null;
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            m10461a(getActivity());
        } catch (IllegalStateException e) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f14361f = null;
        m10453e();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14356a.m10452a();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14356a.m10451b();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14356a.m10450c();
        m10453e();
    }

    @Override // android.support.p025v4.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m10454d() + "}";
    }

    /* renamed from: com.bumptech.glide.manager.SupportRequestManagerFragment$a */
    /* loaded from: classes.dex */
    private class C2903a implements RequestManagerTreeNode {
        C2903a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }
}
