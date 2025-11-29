package d.e.d.h1;

import android.support.v4.app.Fragment;
import android.support.v4.app.t;
import java.util.List;

/* compiled from: CommonPagerAdapter.java */
/* loaded from: classes.dex */
public class h extends i {

    /* renamed from: e  reason: collision with root package name */
    private List<c> f8667e;

    /* renamed from: f  reason: collision with root package name */
    private List<String> f8668f;

    public h(c cVar, List<c> list, List<String> list2) {
        super(cVar.h());
        this.f8667e = list;
        this.f8668f = list2;
    }

    @Override // d.e.d.h1.i
    public Fragment a(int i2) {
        List<c> list = this.f8667e;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f8667e.get(i2);
    }

    public int getCount() {
        List<c> list = this.f8667e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public CharSequence getPageTitle(int i2) {
        return this.f8668f.size() > i2 ? this.f8668f.get(i2) : "";
    }

    public void a(int i2, int i3) {
        t a2 = this.f8670a.a();
        while (i2 <= i3) {
            Fragment a3 = this.f8670a.a(a(b(i2)));
            if (a3 != null) {
                a2.d(a3);
            }
            i2++;
        }
        a2.f();
    }
}
