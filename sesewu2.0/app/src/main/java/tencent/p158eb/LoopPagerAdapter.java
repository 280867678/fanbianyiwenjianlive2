package tencent.p158eb;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import tencent.p552r1.PagerAdapter;

/* renamed from: tencent.eb.a */
/* loaded from: classes.dex */
public abstract class LoopPagerAdapter extends PagerAdapter {
    @Override // tencent.p552r1.PagerAdapter
    /* renamed from: a */
    public void mo4450a(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // tencent.p552r1.PagerAdapter
    @Deprecated
    /* renamed from: b */
    public final int mo4449b() {
        if (m8891g() <= 0) {
            return m8891g();
        }
        return Integer.MAX_VALUE;
    }

    @Override // tencent.p552r1.PagerAdapter
    /* renamed from: c */
    public int mo4448c(Object obj) {
        return -2;
    }

    @Override // tencent.p552r1.PagerAdapter
    /* renamed from: d */
    public Object mo4447d(ViewGroup viewGroup, int i) {
        int g = i % m8891g();
        throw null;
    }

    @Override // tencent.p552r1.PagerAdapter
    /* renamed from: e */
    public boolean mo4446e(View view, Object obj) {
        return view == obj;
    }

    @Override // tencent.p552r1.PagerAdapter
    /* renamed from: f */
    public void mo4445f(DataSetObserver dataSetObserver) {
        this.f18483a.registerObserver(dataSetObserver);
        throw null;
    }

    /* renamed from: g */
    public abstract int m8891g();
}
