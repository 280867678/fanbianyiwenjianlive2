package com.niming.framework.base;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.LinkedList;
import java.util.List;

@SuppressLint({"LongLogTag"})
/* renamed from: com.niming.framework.base.c */
/* loaded from: classes2.dex */
public class FragmentUserVisibleController {

    /* renamed from: a */
    public static boolean f26523a = false;

    /* renamed from: b */
    private static final String f26524b = "FragmentUserVisibleController";

    /* renamed from: c */
    private String f26525c;

    /* renamed from: d */
    private boolean f26526d;

    /* renamed from: e */
    private Fragment f26527e;

    /* renamed from: f */
    private AbstractC4747b f26528f;

    /* renamed from: g */
    private List<AbstractC4746a> f26529g;

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.framework.base.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4746a {
        /* renamed from: a */
        void m9717a(boolean z, boolean z2);
    }

    /* compiled from: FragmentUserVisibleController.java */
    /* renamed from: com.niming.framework.base.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4747b {
        /* renamed from: a */
        void mo9716a(boolean z);

        /* renamed from: a */
        void mo7586a(boolean z, boolean z2);

        /* renamed from: b */
        void mo9715b(boolean z);

        /* renamed from: d */
        boolean mo9714d();

        /* renamed from: e */
        boolean mo9713e();
    }

    public FragmentUserVisibleController(Fragment fragment, AbstractC4747b bVar) {
        this.f26527e = fragment;
        this.f26528f = bVar;
        this.f26525c = f26523a ? fragment.getClass().getSimpleName() : null;
    }

    /* renamed from: a */
    public void m9727a() {
        Fragment parentFragment;
        if (f26523a) {
            Log.d(f26524b, this.f26525c + ": activityCreated, userVisibleHint=" + this.f26527e.getUserVisibleHint());
        }
        if (this.f26527e.getUserVisibleHint() && (parentFragment = this.f26527e.getParentFragment()) != null && !parentFragment.getUserVisibleHint()) {
            if (f26523a) {
                Log.d(f26524b, this.f26525c + ": activityCreated, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f26528f.mo9716a(true);
            this.f26528f.mo9715b(false);
        }
    }

    /* renamed from: b */
    public void m9723b() {
        if (f26523a) {
            Log.d(f26524b, this.f26525c + ": resume, userVisibleHint=" + this.f26527e.getUserVisibleHint());
        }
        if (this.f26527e.getUserVisibleHint()) {
            this.f26528f.mo7586a(true, true);
            m9724a(true, true);
            if (f26523a) {
                Log.i(f26524b, this.f26525c + ": visibleToUser on resume");
            }
        }
    }

    /* renamed from: c */
    public void m9720c() {
        if (f26523a) {
            Log.d(f26524b, this.f26525c + ": pause, userVisibleHint=" + this.f26527e.getUserVisibleHint());
        }
        if (this.f26527e.getUserVisibleHint()) {
            this.f26528f.mo7586a(false, true);
            m9724a(false, true);
            if (f26523a) {
                Log.d(f26524b, this.f26525c + ": hiddenToUser on pause");
            }
        }
    }

    /* renamed from: a */
    public void m9725a(boolean z) {
        Fragment parentFragment = this.f26527e.getParentFragment();
        if (f26523a) {
            String str = parentFragment != null ? "parent " + parentFragment.getClass().getSimpleName() + " userVisibleHint=" + parentFragment.getUserVisibleHint() : "parent is null";
            StringBuilder sb = new StringBuilder();
            sb.append(this.f26525c);
            sb.append(": setUserVisibleHint, userVisibleHint=");
            sb.append(z);
            sb.append(", ");
            sb.append(this.f26527e.isResumed() ? "resume" : "pause");
            sb.append(", ");
            sb.append(str);
            Log.d(f26524b, sb.toString());
        }
        if (!z || parentFragment == null || parentFragment.getUserVisibleHint()) {
            if (this.f26527e.isResumed()) {
                this.f26528f.mo7586a(z, false);
                m9724a(z, false);
                if (f26523a) {
                    if (z) {
                        Log.i(f26524b, this.f26525c + ": visibleToUser on setUserVisibleHint");
                    } else {
                        Log.d(f26524b, this.f26525c + ": hiddenToUser on setUserVisibleHint");
                    }
                }
            }
            if (this.f26527e.getActivity() != null) {
                List<Fragment> g = this.f26527e.getChildFragmentManager().mo33919g();
                if (z) {
                    if (g != null && g.size() > 0) {
                        for (Fragment fragment : g) {
                            if (fragment instanceof AbstractC4747b) {
                                AbstractC4747b bVar = (AbstractC4747b) fragment;
                                if (bVar.mo9714d()) {
                                    if (f26523a) {
                                        Log.d(f26524b, this.f26525c + ": setUserVisibleHint, show child " + fragment.getClass().getSimpleName());
                                    }
                                    bVar.mo9716a(false);
                                    fragment.setUserVisibleHint(true);
                                }
                            }
                        }
                    }
                } else if (g != null && g.size() > 0) {
                    for (Fragment fragment2 : g) {
                        if (fragment2 instanceof AbstractC4747b) {
                            AbstractC4747b bVar2 = (AbstractC4747b) fragment2;
                            if (fragment2.getUserVisibleHint()) {
                                if (f26523a) {
                                    Log.d(f26524b, this.f26525c + ": setUserVisibleHint, hidden child " + fragment2.getClass().getSimpleName());
                                }
                                bVar2.mo9716a(true);
                                fragment2.setUserVisibleHint(false);
                            }
                        }
                    }
                }
            }
        } else {
            if (f26523a) {
                Log.d(f26524b, this.f26525c + ": setUserVisibleHint, parent " + parentFragment.getClass().getSimpleName() + " is hidden, therefore hidden self");
            }
            this.f26528f.mo9716a(true);
            this.f26528f.mo9715b(false);
        }
    }

    /* renamed from: a */
    private void m9724a(boolean z, boolean z2) {
        List<AbstractC4746a> list = this.f26529g;
        if (list != null && list.size() > 0) {
            for (AbstractC4746a aVar : this.f26529g) {
                aVar.m9717a(z, z2);
            }
        }
    }

    /* renamed from: d */
    public boolean m9719d() {
        return this.f26527e.isResumed() && this.f26527e.getUserVisibleHint();
    }

    /* renamed from: e */
    public boolean m9718e() {
        return this.f26526d;
    }

    /* renamed from: b */
    public void m9721b(boolean z) {
        this.f26526d = z;
    }

    /* renamed from: a */
    public void m9726a(AbstractC4746a aVar) {
        if (aVar != null) {
            if (this.f26529g == null) {
                this.f26529g = new LinkedList();
            }
            this.f26529g.add(aVar);
        }
    }

    /* renamed from: b */
    public void m9722b(AbstractC4746a aVar) {
        List<AbstractC4746a> list;
        if (aVar != null && (list = this.f26529g) != null) {
            list.remove(aVar);
        }
    }
}
