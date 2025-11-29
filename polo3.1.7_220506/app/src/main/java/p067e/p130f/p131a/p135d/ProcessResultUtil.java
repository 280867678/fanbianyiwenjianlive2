package p067e.p130f.p131a.p135d;

import android.support.p001v4.app.FragmentActivity;
import com.comod.baselib.fragment.ProcessFragment;

/* renamed from: e.f.a.d.c0 */
/* loaded from: classes.dex */
public class ProcessResultUtil {

    /* renamed from: a */
    public ProcessFragment f13167a = new ProcessFragment();

    public ProcessResultUtil(FragmentActivity fragmentActivity) {
        fragmentActivity.getSupportFragmentManager().beginTransaction().add(this.f13167a, "ProcessFragment").commit();
    }

    /* renamed from: a */
    public void m9218a(String[] strArr, Runnable runnable) {
        this.f13167a.m20153a(strArr, runnable);
    }
}
