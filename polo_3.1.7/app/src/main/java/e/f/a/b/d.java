package e.f.a.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.c;

/* compiled from: VHDelegateImpl.java */
/* loaded from: classes.dex */
public abstract class d<T extends BaseListViewAdapter.c> implements c<T> {

    /* renamed from: b  reason: collision with root package name */
    public Context f8686b;

    /* renamed from: c  reason: collision with root package name */
    public View f8687c;

    /* renamed from: d  reason: collision with root package name */
    public T f8688d;

    /* renamed from: e  reason: collision with root package name */
    public int f8689e;

    /* renamed from: f  reason: collision with root package name */
    public BaseListViewAdapter<T> f8690f;

    public View a(ViewGroup viewGroup, BaseListViewAdapter<T> baseListViewAdapter) {
        try {
            this.f8686b = viewGroup.getContext();
            this.f8690f = baseListViewAdapter;
            this.f8687c = LayoutInflater.from(this.f8686b).inflate(e(), viewGroup, false);
            return this.f8687c;
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(View view, T t, int i2) {
    }

    public Context b() {
        return this.f8686b;
    }

    public boolean b(View view, T t, int i2) {
        return false;
    }

    public T c() {
        return this.f8688d;
    }

    public int d() {
        return this.f8689e;
    }

    public abstract int e();

    public View f() {
        return this.f8687c;
    }

    public BaseListViewAdapter<T> a() {
        return this.f8690f;
    }

    public void a(T t, int i2) {
        this.f8688d = t;
        this.f8689e = i2;
    }
}
