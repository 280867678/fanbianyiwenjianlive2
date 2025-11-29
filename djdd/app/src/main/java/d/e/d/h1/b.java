package d.e.d.h1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import com.duoduo.util.v0.a;
import java.util.List;

/* compiled from: ArrayListAdapter.java */
/* loaded from: classes.dex */
public abstract class b<T> extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    protected View.OnClickListener f8637a;

    /* renamed from: b  reason: collision with root package name */
    protected List<T> f8638b;

    /* renamed from: c  reason: collision with root package name */
    protected FragmentActivity f8639c;

    /* renamed from: d  reason: collision with root package name */
    protected ListView f8640d;

    public b(FragmentActivity fragmentActivity) {
        this.f8639c = fragmentActivity;
    }

    public void a(View.OnClickListener onClickListener) {
        this.f8637a = onClickListener;
    }

    public void b(int i2) {
    }

    public void b(List<T> list) {
        List<T> list2;
        if (list != null && (list2 = this.f8638b) != null) {
            list2.addAll(0, list);
            d();
        }
    }

    public void c(List<T> list) {
        this.f8638b = list;
        b(list.size());
        d();
    }

    public void d() {
        notifyDataSetChanged();
        a.b("AdTag", "notifyDataChanged");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<T> list = this.f8638b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final T getItem(int i2) {
        List<T> list = this.f8638b;
        if (list == null || i2 >= list.size()) {
            return null;
        }
        return this.f8638b.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public abstract View getView(int i2, View view, ViewGroup viewGroup);

    public void a(int i2) {
        List<T> list = this.f8638b;
        if (list != null && list.size() != 0 && i2 < this.f8638b.size()) {
            this.f8638b.remove(i2);
            d();
        }
    }

    public final List<T> b() {
        return this.f8638b;
    }

    public final ListView c() {
        return this.f8640d;
    }

    public void a() {
        List<T> list = this.f8638b;
        if (list != null) {
            list.clear();
            d();
        }
    }

    public void a(List<T> list) {
        a(list, true);
    }

    public void a(List<T> list, boolean z) {
        List<T> list2;
        if (list != null && (list2 = this.f8638b) != null) {
            list2.addAll(list);
            if (z) {
                d();
            }
        }
    }
}
