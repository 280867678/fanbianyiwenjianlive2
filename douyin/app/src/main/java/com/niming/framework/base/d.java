package com.niming.framework.base;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.LinkedList;
import java.util.List;

/* compiled from: FragmentUserVisibleController.java */
@SuppressLint({"LongLogTag"})
/* loaded from: classes2.dex */
public class d {
    private static final String f = "FragmentUserVisibleController";
    public static boolean g;

    /* renamed from: a  reason: collision with root package name */
    private String f8261a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f8262b;

    /* renamed from: c  reason: collision with root package name */
    private Fragment f8263c;

    /* renamed from: d  reason: collision with root package name */
    private b f8264d;
    private List<a> e;

    /* compiled from: FragmentUserVisibleController.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(boolean z, boolean z2);
    }

    /* compiled from: FragmentUserVisibleController.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(boolean z);

        void a(boolean z, boolean z2);

        void b(boolean z);

        boolean b();

        boolean c();
    }

    public d(Fragment fragment, b bVar) {
        this.f8263c = fragment;
        this.f8264d = bVar;
        this.f8261a = g ? fragment.getClass().getSimpleName() : null;
    }

    public void a() {
        Fragment parentFragment;
        if (g) {
            Log.d(f, this.f8261a + ": activityCreated, userVisibleHint=" + this.f8263c.getUserVisibleHint());
        }
        if (this.f8263c.getUserVisibleHint() && (parentFragment = this.f8263c.getParentFragment()) != null && !parentFragment.getUserVisibleHint()) {
            if (g) {
                Log.d(f, this.f8261a + ": activityCreated, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f8264d.b(true);
            this.f8264d.a(false);
        }
    }

    public boolean b() {
        return this.f8263c.isResumed() && this.f8263c.getUserVisibleHint();
    }

    public boolean c() {
        return this.f8262b;
    }

    public void d() {
        if (g) {
            Log.d(f, this.f8261a + ": pause, userVisibleHint=" + this.f8263c.getUserVisibleHint());
        }
        if (this.f8263c.getUserVisibleHint()) {
            this.f8264d.a(false, true);
            a(false, true);
            if (g) {
                Log.d(f, this.f8261a + ": hiddenToUser on pause");
            }
        }
    }

    public void e() {
        if (g) {
            Log.d(f, this.f8261a + ": resume, userVisibleHint=" + this.f8263c.getUserVisibleHint());
        }
        if (this.f8263c.getUserVisibleHint()) {
            this.f8264d.a(true, true);
            a(true, true);
            if (g) {
                Log.i(f, this.f8261a + ": visibleToUser on resume");
            }
        }
    }

    public void b(boolean z) {
        this.f8262b = z;
    }

    public void b(a aVar) {
        List<a> list;
        if (aVar != null && (list = this.e) != null) {
            list.remove(aVar);
        }
    }

    public void a(boolean z) {
        Fragment parentFragment = this.f8263c.getParentFragment();
        if (g) {
            String str = parentFragment != null ? "parent " + parentFragment.getClass().getSimpleName() + " userVisibleHint=" + parentFragment.getUserVisibleHint() : "parent is null";
            StringBuilder sb = new StringBuilder();
            sb.append(this.f8261a);
            sb.append(": setUserVisibleHint, userVisibleHint=");
            sb.append(z);
            sb.append(", ");
            sb.append(this.f8263c.isResumed() ? "resume" : "pause");
            sb.append(", ");
            sb.append(str);
            Log.d(f, sb.toString());
        }
        if (!z || parentFragment == null || parentFragment.getUserVisibleHint()) {
            if (this.f8263c.isResumed()) {
                this.f8264d.a(z, false);
                a(z, false);
                if (g) {
                    if (z) {
                        Log.i(f, this.f8261a + ": visibleToUser on setUserVisibleHint");
                    } else {
                        Log.d(f, this.f8261a + ": hiddenToUser on setUserVisibleHint");
                    }
                }
            }
            if (this.f8263c.getActivity() != null) {
                List<Fragment> e = this.f8263c.getChildFragmentManager().e();
                if (z) {
                    if (e != null && e.size() > 0) {
                        for (Fragment fragment : e) {
                            if (fragment instanceof b) {
                                b bVar = (b) fragment;
                                if (bVar.c()) {
                                    if (g) {
                                        Log.d(f, this.f8261a + ": setUserVisibleHint, show child " + fragment.getClass().getSimpleName());
                                    }
                                    bVar.b(false);
                                    fragment.setUserVisibleHint(true);
                                }
                            }
                        }
                    }
                } else if (e != null && e.size() > 0) {
                    for (Fragment fragment2 : e) {
                        if (fragment2 instanceof b) {
                            b bVar2 = (b) fragment2;
                            if (fragment2.getUserVisibleHint()) {
                                if (g) {
                                    Log.d(f, this.f8261a + ": setUserVisibleHint, hidden child " + fragment2.getClass().getSimpleName());
                                }
                                bVar2.b(true);
                                fragment2.setUserVisibleHint(false);
                            }
                        }
                    }
                }
            }
        } else {
            if (g) {
                Log.d(f, this.f8261a + ": setUserVisibleHint, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f8264d.b(true);
            this.f8264d.a(false);
        }
    }

    private void a(boolean z, boolean z2) {
        List<a> list = this.e;
        if (list != null && list.size() > 0) {
            for (a aVar : this.e) {
                aVar.a(z, z2);
            }
        }
    }

    public void a(a aVar) {
        if (aVar != null) {
            if (this.e == null) {
                this.e = new LinkedList();
            }
            this.e.add(aVar);
        }
    }
}
