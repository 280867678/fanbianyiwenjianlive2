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
public class C5213b {

    /* renamed from: a */
    public static boolean f29126a = false;

    /* renamed from: b */
    private static final String f29127b = "FragmentUserVisibleController";

    /* renamed from: c */
    private String f29128c;

    /* renamed from: d */
    private boolean f29129d;

    /* renamed from: e */
    private Fragment f29130e;

    /* renamed from: f */
    private AbstractC5215b f29131f;

    /* renamed from: g */
    private List<AbstractC5214a> f29132g;

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.weipa.base.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5214a {
        /* renamed from: a */
        void m11472a(boolean z, boolean z2);
    }

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.weipa.base.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5215b {
        /* renamed from: a */
        void m11470a(boolean z);

        /* renamed from: a */
        void m11469a(boolean z, boolean z2);

        /* renamed from: a */
        boolean m11471a();

        /* renamed from: b */
        void m11467b(boolean z);

        /* renamed from: b */
        boolean m11468b();
    }

    public C5213b(Fragment fragment, AbstractC5215b bVar) {
        this.f29130e = fragment;
        this.f29131f = bVar;
        this.f29128c = f29126a ? fragment.getClass().getSimpleName() : null;
    }

    /* renamed from: a */
    public void m11482a() {
        Fragment parentFragment;
        if (f29126a) {
            Log.d(f29127b, this.f29128c + ": activityCreated, userVisibleHint=" + this.f29130e.getUserVisibleHint());
        }
        if (this.f29130e.getUserVisibleHint() && (parentFragment = this.f29130e.getParentFragment()) != null && !parentFragment.getUserVisibleHint()) {
            if (f29126a) {
                Log.d(f29127b, this.f29128c + ": activityCreated, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f29131f.m11470a(true);
            this.f29131f.m11467b(false);
        }
    }

    /* renamed from: b */
    public void m11478b() {
        if (f29126a) {
            Log.d(f29127b, this.f29128c + ": resumed, userVisibleHint=" + this.f29130e.getUserVisibleHint());
        }
        if (this.f29130e.getUserVisibleHint()) {
            this.f29131f.m11469a(true, true);
            m11479a(true, true);
            if (f29126a) {
                Log.i(f29127b, this.f29128c + ": visibleToUser on resumed");
            }
        }
    }

    /* renamed from: c */
    public void m11475c() {
        if (f29126a) {
            Log.d(f29127b, this.f29128c + ": paused, userVisibleHint=" + this.f29130e.getUserVisibleHint());
        }
        if (this.f29130e.getUserVisibleHint()) {
            this.f29131f.m11469a(false, true);
            m11479a(false, true);
            if (f29126a) {
                Log.d(f29127b, this.f29128c + ": hiddenToUser on paused");
            }
        }
    }

    /* renamed from: a */
    public void m11480a(boolean z) {
        Fragment parentFragment = this.f29130e.getParentFragment();
        if (f29126a) {
            String str = parentFragment != null ? "parent " + parentFragment.getClass().getSimpleName() + " userVisibleHint=" + parentFragment.getUserVisibleHint() : "parent is null";
            StringBuilder sb = new StringBuilder();
            sb.append(this.f29128c);
            sb.append(": setUserVisibleHint, userVisibleHint=");
            sb.append(z);
            sb.append(", ");
            sb.append(this.f29130e.isResumed() ? "resumed" : "paused");
            sb.append(", ");
            sb.append(str);
            Log.d(f29127b, sb.toString());
        }
        if (!z || parentFragment == null || parentFragment.getUserVisibleHint()) {
            if (this.f29130e.isResumed()) {
                this.f29131f.m11469a(z, false);
                m11479a(z, false);
                if (f29126a) {
                    if (z) {
                        Log.i(f29127b, this.f29128c + ": visibleToUser on setUserVisibleHint");
                    } else {
                        Log.d(f29127b, this.f29128c + ": hiddenToUser on setUserVisibleHint");
                    }
                }
            }
            if (this.f29130e.getActivity() != null) {
                List<Fragment> g = this.f29130e.getChildFragmentManager().mo37597g();
                if (z) {
                    if (g != null && g.size() > 0) {
                        for (Fragment fragment : g) {
                            if (fragment instanceof AbstractC5215b) {
                                AbstractC5215b bVar = (AbstractC5215b) fragment;
                                if (bVar.m11471a()) {
                                    if (f29126a) {
                                        Log.d(f29127b, this.f29128c + ": setUserVisibleHint, show child " + fragment.getClass().getSimpleName());
                                    }
                                    bVar.m11470a(false);
                                    fragment.setUserVisibleHint(true);
                                }
                            }
                        }
                    }
                } else if (g != null && g.size() > 0) {
                    for (Fragment fragment2 : g) {
                        if (fragment2 instanceof AbstractC5215b) {
                            AbstractC5215b bVar2 = (AbstractC5215b) fragment2;
                            if (fragment2.getUserVisibleHint()) {
                                if (f29126a) {
                                    Log.d(f29127b, this.f29128c + ": setUserVisibleHint, hidden child " + fragment2.getClass().getSimpleName());
                                }
                                bVar2.m11470a(true);
                                fragment2.setUserVisibleHint(false);
                            }
                        }
                    }
                }
            }
        } else {
            if (f29126a) {
                Log.d(f29127b, this.f29128c + ": setUserVisibleHint, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f29131f.m11470a(true);
            this.f29131f.m11467b(false);
        }
    }

    /* renamed from: a */
    private void m11479a(boolean z, boolean z2) {
        List<AbstractC5214a> list = this.f29132g;
        if (list != null && list.size() > 0) {
            for (AbstractC5214a aVar : this.f29132g) {
                aVar.m11472a(z, z2);
            }
        }
    }

    /* renamed from: d */
    public boolean m11474d() {
        return this.f29130e.isResumed() && this.f29130e.getUserVisibleHint();
    }

    /* renamed from: e */
    public boolean m11473e() {
        return this.f29129d;
    }

    /* renamed from: b */
    public void m11476b(boolean z) {
        this.f29129d = z;
    }

    /* renamed from: a */
    public void m11481a(AbstractC5214a aVar) {
        if (aVar != null) {
            if (this.f29132g == null) {
                this.f29132g = new LinkedList();
            }
            this.f29132g.add(aVar);
        }
    }

    /* renamed from: b */
    public void m11477b(AbstractC5214a aVar) {
        List<AbstractC5214a> list;
        if (aVar != null && (list = this.f29132g) != null) {
            list.remove(aVar);
        }
    }
}
