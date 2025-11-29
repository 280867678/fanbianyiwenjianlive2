package e.f.a.e.g;

import android.util.Log;
import android.view.View;
import com.comod.baselib.view.tag.FlowLayout;
import java.util.HashSet;
import java.util.List;

/* compiled from: TagAdapter.java */
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public List<T> f8764a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public HashSet<Integer> f8765b = new HashSet<>();

    /* compiled from: TagAdapter.java */
    /* renamed from: e.f.a.e.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0088a {
    }

    public a(List<T> list) {
        this.f8764a = list;
    }

    public int a() {
        List<T> list = this.f8764a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public abstract View a(FlowLayout flowLayout, int i2, T t);

    public boolean a(int i2, T t) {
        return false;
    }

    @Deprecated
    public HashSet<Integer> b() {
        return this.f8765b;
    }

    public void setOnDataChangedListener(AbstractC0088a aVar) {
    }

    public T a(int i2) {
        return this.f8764a.get(i2);
    }

    public void b(int i2, View view) {
        Log.d("zhy", "unSelected " + i2);
    }

    public void a(int i2, View view) {
        Log.d("zhy", "onSelected " + i2);
    }
}
