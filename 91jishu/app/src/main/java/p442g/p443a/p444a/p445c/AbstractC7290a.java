package p442g.p443a.p444a.p445c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: g.a.a.c.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7290a<T> {

    /* renamed from: a */
    private LayoutInflater f29225a;

    /* renamed from: b */
    protected List<T> f29226b;

    public AbstractC7290a(Context context, List<T> list) {
        this.f29226b = list;
        this.f29225a = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m1795a() {
        List<T> list = this.f29226b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public View m1794b(int i) {
        return this.f29225a.inflate(i, (ViewGroup) null);
    }

    /* renamed from: c */
    public abstract View mo1793c(int i);
}
