package b.c.a.b;

import a.l.a.j;
import a.l.a.q;
import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.List;

/* loaded from: classes.dex */
public class b extends q {

    /* renamed from: f  reason: collision with root package name */
    public final List<String> f2600f;

    /* renamed from: g  reason: collision with root package name */
    public List<Fragment> f2601g;

    public b(List<Fragment> list, List<String> list2, j jVar, Context context) {
        super(jVar);
        this.f2601g = list;
        this.f2600f = list2;
    }

    @Override // a.w.a.a
    public int c() {
        return this.f2600f.size();
    }
}
