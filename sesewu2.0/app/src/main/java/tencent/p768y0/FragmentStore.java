package tencent.p768y0;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: tencent.y0.i0 */
/* loaded from: classes.dex */
public class FragmentStore {

    /* renamed from: a */
    public final ArrayList<Fragment> f25939a = new ArrayList<>();

    /* renamed from: b */
    public final HashMap<String, FragmentStateManager> f25940b = new HashMap<>();

    /* renamed from: c */
    public FragmentManagerViewModel f25941c;

    /* renamed from: a */
    public void m990a(Fragment mVar) {
        if (!this.f25939a.contains(mVar)) {
            synchronized (this.f25939a) {
                this.f25939a.add(mVar);
            }
            mVar.f26018k = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + mVar);
    }

    /* renamed from: b */
    public void m989b() {
        this.f25940b.values().removeAll(Collections.singleton(null));
    }

    /* renamed from: c */
    public boolean m988c(String str) {
        return this.f25940b.get(str) != null;
    }

    /* renamed from: d */
    public Fragment m987d(String str) {
        FragmentStateManager h0Var = this.f25940b.get(str);
        if (h0Var != null) {
            return h0Var.f25932c;
        }
        return null;
    }

    /* renamed from: e */
    public Fragment m986e(String str) {
        for (FragmentStateManager h0Var : this.f25940b.values()) {
            if (h0Var != null) {
                Fragment mVar = h0Var.f25932c;
                if (!str.equals(mVar.f26012e)) {
                    mVar = mVar.f26027t.f25844c.m986e(str);
                }
                if (mVar != null) {
                    return mVar;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public List<FragmentStateManager> m985f() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager h0Var : this.f25940b.values()) {
            if (h0Var != null) {
                arrayList.add(h0Var);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public List<Fragment> m984g() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager h0Var : this.f25940b.values()) {
            if (h0Var != null) {
                arrayList.add(h0Var.f25932c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public FragmentStateManager m983h(String str) {
        return this.f25940b.get(str);
    }

    /* renamed from: i */
    public List<Fragment> m982i() {
        ArrayList arrayList;
        if (this.f25939a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f25939a) {
            arrayList = new ArrayList(this.f25939a);
        }
        return arrayList;
    }

    /* renamed from: j */
    public void m981j(FragmentStateManager h0Var) {
        Fragment mVar = h0Var.f25932c;
        if (!m988c(mVar.f26012e)) {
            this.f25940b.put(mVar.f26012e, h0Var);
            if (FragmentManager.m1076P(2)) {
                Log.v("FragmentManager", "Added fragment to active set " + mVar);
            }
        }
    }

    /* renamed from: k */
    public void m980k(FragmentStateManager h0Var) {
        Fragment mVar = h0Var.f25932c;
        if (mVar.f25989A) {
            this.f25941c.m1011b(mVar);
        }
        if (this.f25940b.put(mVar.f26012e, null) != null && FragmentManager.m1076P(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + mVar);
        }
    }

    /* renamed from: l */
    public void m979l(Fragment mVar) {
        synchronized (this.f25939a) {
            this.f25939a.remove(mVar);
        }
        mVar.f26018k = false;
    }
}
