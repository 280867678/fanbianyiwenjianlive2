package e.f.a.d;

import android.support.v4.app.FragmentActivity;
import com.comod.baselib.fragment.ProcessFragment;

/* compiled from: ProcessResultUtil.java */
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: a  reason: collision with root package name */
    public ProcessFragment f8694a = new ProcessFragment();

    public c0(FragmentActivity fragmentActivity) {
        fragmentActivity.getSupportFragmentManager().beginTransaction().add(this.f8694a, "ProcessFragment").commit();
    }

    public void a(String[] strArr, Runnable runnable) {
        this.f8694a.a(strArr, runnable);
    }
}
