package p067e.slzhibo.library.utils.permission.request;

import android.app.Dialog;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.app.FragmentActivity;
import android.support.p001v4.app.FragmentManager;
import com.slzhibo.library.utils.permission.request.InvisibleFragment;
import java.util.HashSet;
import java.util.Set;
import p067e.slzhibo.library.utils.permission.callback.ExplainReasonCallback;
import p067e.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import p067e.slzhibo.library.utils.permission.callback.ForwardToSettingsCallback;
import p067e.slzhibo.library.utils.permission.callback.RequestCallback;

/* renamed from: e.t.a.i.l0.d.e */
/* loaded from: classes2.dex */
public class PermissionBuilder {

    /* renamed from: a */
    public FragmentActivity f20268a;

    /* renamed from: b */
    public Fragment f20269b;

    /* renamed from: c */
    public Dialog f20270c;

    /* renamed from: d */
    public Set<String> f20271d;

    /* renamed from: e */
    public Set<String> f20272e;

    /* renamed from: f */
    public boolean f20273f;

    /* renamed from: g */
    public boolean f20274g = false;

    /* renamed from: h */
    public boolean f20275h = false;

    /* renamed from: i */
    public Set<String> f20276i = new HashSet();

    /* renamed from: j */
    public Set<String> f20277j = new HashSet();

    /* renamed from: k */
    public Set<String> f20278k = new HashSet();

    /* renamed from: l */
    public Set<String> f20279l = new HashSet();

    /* renamed from: m */
    public Set<String> f20280m = new HashSet();

    /* renamed from: n */
    public RequestCallback f20281n;

    /* renamed from: o */
    public ExplainReasonCallback f20282o;

    /* renamed from: p */
    public ExplainReasonCallbackWithBeforeParam f20283p;

    /* renamed from: q */
    public ForwardToSettingsCallback f20284q;

    public PermissionBuilder(FragmentActivity fragmentActivity, Fragment fragment, Set<String> set, boolean z, Set<String> set2) {
        this.f20268a = fragmentActivity;
        this.f20269b = fragment;
        if (fragmentActivity == null && fragment != null) {
            this.f20268a = fragment.getActivity();
        }
        this.f20271d = set;
        this.f20273f = z;
        this.f20272e = set2;
    }

    /* renamed from: a */
    public void m1203a(RequestCallback dVar) {
        this.f20281n = dVar;
        RequestChain gVar = new RequestChain();
        gVar.m1199a(new RequestNormalPermissions(this));
        gVar.m1199a(new RequestBackgroundLocationPermission(this));
        gVar.m1200a();
    }

    /* renamed from: a */
    public void m1201a(Set<String> set, ChainTask bVar) {
        m1204a().m13124a(this, set, bVar);
    }

    /* renamed from: a */
    public void m1202a(ChainTask bVar) {
        m1204a().m13125a(this, bVar);
    }

    /* renamed from: a */
    public final InvisibleFragment m1204a() {
        FragmentManager fragmentManager;
        Fragment fragment = this.f20269b;
        if (fragment != null) {
            fragmentManager = fragment.getChildFragmentManager();
        } else {
            fragmentManager = this.f20268a.getSupportFragmentManager();
        }
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("InvisibleFragment");
        if (findFragmentByTag != null) {
            return (InvisibleFragment) findFragmentByTag;
        }
        InvisibleFragment invisibleFragment = new InvisibleFragment();
        fragmentManager.beginTransaction().add(invisibleFragment, "InvisibleFragment").commitNowAllowingStateLoss();
        return invisibleFragment;
    }
}
