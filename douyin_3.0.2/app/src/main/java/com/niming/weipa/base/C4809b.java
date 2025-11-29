package com.niming.weipa.base;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.LinkedList;
import java.util.List;

/* compiled from: FragmentUserVisibleController.java */
@SuppressLint({"LongLogTag"})
/* renamed from: com.niming.weipa.base.b */
/* loaded from: classes2.dex */
public class C4809b {

    /* renamed from: a */
    public static boolean f26890a = false;

    /* renamed from: b */
    private static final String f26891b = "FragmentUserVisibleController";

    /* renamed from: c */
    private String f26892c;

    /* renamed from: d */
    private boolean f26893d;

    /* renamed from: e */
    private Fragment f26894e;

    /* renamed from: f */
    private AbstractC4811b f26895f;

    /* renamed from: g */
    private List<AbstractC4810a> f26896g;

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.weipa.base.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4810a {
        /* renamed from: a */
        void m9120a(boolean z, boolean z2);
    }

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.weipa.base.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4811b {
        /* renamed from: a */
        void m9118a(boolean z);

        /* renamed from: a */
        void m9117a(boolean z, boolean z2);

        /* renamed from: a */
        boolean m9119a();

        /* renamed from: b */
        void m9115b(boolean z);

        /* renamed from: b */
        boolean m9116b();
    }

    public C4809b(Fragment fragment, AbstractC4811b bVar) {
        this.f26894e = fragment;
        this.f26895f = bVar;
        this.f26892c = f26890a ? fragment.getClass().getSimpleName() : null;
    }

    /* renamed from: a */
    public void m9130a() {
        Fragment parentFragment;
        if (f26890a) {
            Log.d(f26891b, this.f26892c + ": activityCreated, userVisibleHint=" + this.f26894e.getUserVisibleHint());
        }
        if (this.f26894e.getUserVisibleHint() && (parentFragment = this.f26894e.getParentFragment()) != null && !parentFragment.getUserVisibleHint()) {
            if (f26890a) {
                Log.d(f26891b, this.f26892c + ": activityCreated, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f26895f.m9118a(true);
            this.f26895f.m9115b(false);
        }
    }

    /* renamed from: b */
    public void m9126b() {
        if (f26890a) {
            Log.d(f26891b, this.f26892c + ": resumed, userVisibleHint=" + this.f26894e.getUserVisibleHint());
        }
        if (this.f26894e.getUserVisibleHint()) {
            this.f26895f.m9117a(true, true);
            m9127a(true, true);
            if (f26890a) {
                Log.i(f26891b, this.f26892c + ": visibleToUser on resumed");
            }
        }
    }

    /* renamed from: c */
    public void m9123c() {
        if (f26890a) {
            Log.d(f26891b, this.f26892c + ": paused, userVisibleHint=" + this.f26894e.getUserVisibleHint());
        }
        if (this.f26894e.getUserVisibleHint()) {
            this.f26895f.m9117a(false, true);
            m9127a(false, true);
            if (f26890a) {
                Log.d(f26891b, this.f26892c + ": hiddenToUser on paused");
            }
        }
    }

    /* renamed from: a */
    public void m9128a(boolean z) {
        Fragment parentFragment = this.f26894e.getParentFragment();
        if (f26890a) {
            String str = parentFragment != null ? "parent " + parentFragment.getClass().getSimpleName() + " userVisibleHint=" + parentFragment.getUserVisibleHint() : "parent is null";
            StringBuilder sb = new StringBuilder();
            sb.append(this.f26892c);
            sb.append(": setUserVisibleHint, userVisibleHint=");
            sb.append(z);
            sb.append(", ");
            sb.append(this.f26894e.isResumed() ? "resumed" : "paused");
            sb.append(", ");
            sb.append(str);
            Log.d(f26891b, sb.toString());
        }
        if (!z || parentFragment == null || parentFragment.getUserVisibleHint()) {
            if (this.f26894e.isResumed()) {
                this.f26895f.m9117a(z, false);
                m9127a(z, false);
                if (f26890a) {
                    if (z) {
                        Log.i(f26891b, this.f26892c + ": visibleToUser on setUserVisibleHint");
                    } else {
                        Log.d(f26891b, this.f26892c + ": hiddenToUser on setUserVisibleHint");
                    }
                }
            }
            if (this.f26894e.getActivity() != null) {
                List<Fragment> g = this.f26894e.getChildFragmentManager().mo33919g();
                if (z) {
                    if (g != null && g.size() > 0) {
                        for (Fragment fragment : g) {
                            if (fragment instanceof AbstractC4811b) {
                                AbstractC4811b bVar = (AbstractC4811b) fragment;
                                if (bVar.m9119a()) {
                                    if (f26890a) {
                                        Log.d(f26891b, this.f26892c + ": setUserVisibleHint, show child " + fragment.getClass().getSimpleName());
                                    }
                                    bVar.m9118a(false);
                                    fragment.setUserVisibleHint(true);
                                }
                            }
                        }
                    }
                } else if (g != null && g.size() > 0) {
                    for (Fragment fragment2 : g) {
                        if (fragment2 instanceof AbstractC4811b) {
                            AbstractC4811b bVar2 = (AbstractC4811b) fragment2;
                            if (fragment2.getUserVisibleHint()) {
                                if (f26890a) {
                                    Log.d(f26891b, this.f26892c + ": setUserVisibleHint, hidden child " + fragment2.getClass().getSimpleName());
                                }
                                bVar2.m9118a(true);
                                fragment2.setUserVisibleHint(false);
                            }
                        }
                    }
                }
            }
        } else {
            if (f26890a) {
                Log.d(f26891b, this.f26892c + ": setUserVisibleHint, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f26895f.m9118a(true);
            this.f26895f.m9115b(false);
        }
    }

    /* renamed from: a */
    private void m9127a(boolean z, boolean z2) {
        List<AbstractC4810a> list = this.f26896g;
        if (list != null && list.size() > 0) {
            for (AbstractC4810a aVar : this.f26896g) {
                aVar.m9120a(z, z2);
            }
        }
    }

    /* renamed from: d */
    public boolean m9122d() {
        return this.f26894e.isResumed() && this.f26894e.getUserVisibleHint();
    }

    /* renamed from: e */
    public boolean m9121e() {
        return this.f26893d;
    }

    /* renamed from: b */
    public void m9124b(boolean z) {
        this.f26893d = z;
    }

    /* renamed from: a */
    public void m9129a(AbstractC4810a aVar) {
        if (aVar != null) {
            if (this.f26896g == null) {
                this.f26896g = new LinkedList();
            }
            this.f26896g.add(aVar);
        }
    }

    /* renamed from: b */
    public void m9125b(AbstractC4810a aVar) {
        List<AbstractC4810a> list;
        if (aVar != null && (list = this.f26896g) != null) {
            list.remove(aVar);
        }
    }
}
