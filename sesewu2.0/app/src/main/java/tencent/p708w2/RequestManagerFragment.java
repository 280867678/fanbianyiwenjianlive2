package tencent.p708w2;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import tencent.p085c2.Glide;
import tencent.p085c2.RequestManager;

@Deprecated
/* renamed from: tencent.w2.o */
/* loaded from: classes.dex */
public class RequestManagerFragment extends Fragment {

    /* renamed from: a */
    public final ActivityFragmentLifecycle f23215a;

    /* renamed from: b */
    public final RequestManagerTreeNode f23216b = new C6042a();

    /* renamed from: c */
    public final Set<RequestManagerFragment> f23217c = new HashSet();

    /* renamed from: d */
    public RequestManager f23218d;

    /* renamed from: e */
    public RequestManagerFragment f23219e;

    /* renamed from: f */
    public Fragment f23220f;

    /* compiled from: RequestManagerFragment.java */
    /* renamed from: tencent.w2.o$a */
    /* loaded from: classes.dex */
    public class C6042a implements RequestManagerTreeNode {
        public C6042a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + RequestManagerFragment.this + "}";
        }
    }

    public RequestManagerFragment() {
        ActivityFragmentLifecycle aVar = new ActivityFragmentLifecycle();
        this.f23215a = aVar;
    }

    /* renamed from: a */
    public final void m1920a(Activity activity) {
        m1919b();
        RequestManagerRetriever pVar = Glide.m9552b(activity).f6422f;
        Objects.requireNonNull(pVar);
        RequestManagerFragment e = pVar.m1914e(activity.getFragmentManager(), null);
        this.f23219e = e;
        if (!equals(e)) {
            this.f23219e.f23217c.add(this);
        }
    }

    /* renamed from: b */
    public final void m1919b() {
        RequestManagerFragment oVar = this.f23219e;
        if (oVar != null) {
            oVar.f23217c.remove(this);
            this.f23219e = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m1920a(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f23215a.m1927c();
        m1919b();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m1919b();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f23215a.m1926d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f23215a.m1925e();
    }

    @Override // android.app.Fragment
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f23220f;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
