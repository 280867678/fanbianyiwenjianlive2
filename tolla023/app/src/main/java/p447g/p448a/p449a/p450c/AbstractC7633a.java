package p447g.p448a.p449a.p450c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: g.a.a.c.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7633a<T> {

    /* renamed from: a */
    private LayoutInflater f29984a;

    /* renamed from: b */
    protected List<T> f29985b;

    public AbstractC7633a(Context context, List<T> list) {
        this.f29985b = list;
        this.f29984a = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m1912a() {
        List<T> list = this.f29985b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public View m1911b(int i) {
        return this.f29984a.inflate(i, (ViewGroup) null);
    }

    /* renamed from: c */
    public abstract View mo1910c(int i);
}
