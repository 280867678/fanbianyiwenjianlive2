package com.niming.framework.base;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.LinkedList;
import java.util.List;

@SuppressLint({"LongLogTag"})
/* renamed from: com.niming.framework.base.d */
/* loaded from: classes2.dex */
public class FragmentUserVisibleController {

    /* renamed from: a */
    public static boolean f28733a = false;

    /* renamed from: b */
    private static final String f28734b = "FragmentUserVisibleController";

    /* renamed from: c */
    private String f28735c;

    /* renamed from: d */
    private boolean f28736d;

    /* renamed from: e */
    private Fragment f28737e;

    /* renamed from: f */
    private AbstractC5145b f28738f;

    /* renamed from: g */
    private List<AbstractC5144a> f28739g;

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.framework.base.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5144a {
        /* renamed from: a */
        void m12100a(boolean z, boolean z2);
    }

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.framework.base.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5145b {
        /* renamed from: a */
        void mo12099a(boolean z);

        /* renamed from: a */
        void mo8941a(boolean z, boolean z2);

        /* renamed from: b */
        void mo12098b(boolean z);

        /* renamed from: d */
        boolean mo12097d();

        /* renamed from: e */
        boolean mo12096e();
    }

    public FragmentUserVisibleController(Fragment fragment, AbstractC5145b bVar) {
        this.f28737e = fragment;
        this.f28738f = bVar;
        this.f28735c = f28733a ? fragment.getClass().getSimpleName() : null;
    }

    /* renamed from: a */
    public void m12110a() {
        Fragment parentFragment;
        if (f28733a) {
            Log.d(f28734b, this.f28735c + ": activityCreated, userVisibleHint=" + this.f28737e.getUserVisibleHint());
        }
        if (this.f28737e.getUserVisibleHint() && (parentFragment = this.f28737e.getParentFragment()) != null && !parentFragment.getUserVisibleHint()) {
            if (f28733a) {
                Log.d(f28734b, this.f28735c + ": activityCreated, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f28738f.mo12099a(true);
            this.f28738f.mo12098b(false);
        }
    }

    /* renamed from: b */
    public void m12106b() {
        if (f28733a) {
            Log.d(f28734b, this.f28735c + ": resume, userVisibleHint=" + this.f28737e.getUserVisibleHint());
        }
        if (this.f28737e.getUserVisibleHint()) {
            this.f28738f.mo8941a(true, true);
            m12107a(true, true);
            if (f28733a) {
                Log.i(f28734b, this.f28735c + ": visibleToUser on resume");
            }
        }
    }

    /* renamed from: c */
    public void m12103c() {
        if (f28733a) {
            Log.d(f28734b, this.f28735c + ": pause, userVisibleHint=" + this.f28737e.getUserVisibleHint());
        }
        if (this.f28737e.getUserVisibleHint()) {
            this.f28738f.mo8941a(false, true);
            m12107a(false, true);
            if (f28733a) {
                Log.d(f28734b, this.f28735c + ": hiddenToUser on pause");
            }
        }
    }

    /* renamed from: a */
    public void m12108a(boolean z) {
        Fragment parentFragment = this.f28737e.getParentFragment();
        if (f28733a) {
            String str = parentFragment != null ? "parent " + parentFragment.getClass().getSimpleName() + " userVisibleHint=" + parentFragment.getUserVisibleHint() : "parent is null";
            StringBuilder sb = new StringBuilder();
            sb.append(this.f28735c);
            sb.append(": setUserVisibleHint, userVisibleHint=");
            sb.append(z);
            sb.append(", ");
            sb.append(this.f28737e.isResumed() ? "resume" : "pause");
            sb.append(", ");
            sb.append(str);
            Log.d(f28734b, sb.toString());
        }
        if (!z || parentFragment == null || parentFragment.getUserVisibleHint()) {
            if (this.f28737e.isResumed()) {
                this.f28738f.mo8941a(z, false);
                m12107a(z, false);
                if (f28733a) {
                    if (z) {
                        Log.i(f28734b, this.f28735c + ": visibleToUser on setUserVisibleHint");
                    } else {
                        Log.d(f28734b, this.f28735c + ": hiddenToUser on setUserVisibleHint");
                    }
                }
            }
            if (this.f28737e.getActivity() != null) {
                List<Fragment> g = this.f28737e.getChildFragmentManager().mo37597g();
                if (z) {
                    if (g != null && g.size() > 0) {
                        for (Fragment fragment : g) {
                            if (fragment instanceof AbstractC5145b) {
                                AbstractC5145b bVar = (AbstractC5145b) fragment;
                                if (bVar.mo12097d()) {
                                    if (f28733a) {
                                        Log.d(f28734b, this.f28735c + ": setUserVisibleHint, show child " + fragment.getClass().getSimpleName());
                                    }
                                    bVar.mo12099a(false);
                                    fragment.setUserVisibleHint(true);
                                }
                            }
                        }
                    }
                } else if (g != null && g.size() > 0) {
                    for (Fragment fragment2 : g) {
                        if (fragment2 instanceof AbstractC5145b) {
                            AbstractC5145b bVar2 = (AbstractC5145b) fragment2;
                            if (fragment2.getUserVisibleHint()) {
                                if (f28733a) {
                                    Log.d(f28734b, this.f28735c + ": setUserVisibleHint, hidden child " + fragment2.getClass().getSimpleName());
                                }
                                bVar2.mo12099a(true);
                                fragment2.setUserVisibleHint(false);
                            }
                        }
                    }
                }
            }
        } else {
            if (f28733a) {
                Log.d(f28734b, this.f28735c + ": setUserVisibleHint, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f28738f.mo12099a(true);
            this.f28738f.mo12098b(false);
        }
    }

    /* renamed from: a */
    private void m12107a(boolean z, boolean z2) {
        List<AbstractC5144a> list = this.f28739g;
        if (list != null && list.size() > 0) {
            for (AbstractC5144a aVar : this.f28739g) {
                aVar.m12100a(z, z2);
            }
        }
    }

    /* renamed from: d */
    public boolean m12102d() {
        return this.f28737e.isResumed() && this.f28737e.getUserVisibleHint();
    }

    /* renamed from: e */
    public boolean m12101e() {
        return this.f28736d;
    }

    /* renamed from: b */
    public void m12104b(boolean z) {
        this.f28736d = z;
    }

    /* renamed from: a */
    public void m12109a(AbstractC5144a aVar) {
        if (aVar != null) {
            if (this.f28739g == null) {
                this.f28739g = new LinkedList();
            }
            this.f28739g.add(aVar);
        }
    }

    /* renamed from: b */
    public void m12105b(AbstractC5144a aVar) {
        List<AbstractC5144a> list;
        if (aVar != null && (list = this.f28739g) != null) {
            list.remove(aVar);
        }
    }
}
