package p444g.p445a.p446a.p447c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: g.a.a.c.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7263a<T> {

    /* renamed from: a */
    private LayoutInflater f26376a;

    /* renamed from: b */
    protected List<T> f26377b;

    public AbstractC7263a(Context context, List<T> list) {
        this.f26377b = list;
        this.f26376a = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int mo25060a() {
        List<T> list = this.f26377b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public View mo25061b(int i) {
        return this.f26376a.inflate(i, (ViewGroup) null);
    }

    /* renamed from: c */
    public abstract View mo19342c(int i);
}
