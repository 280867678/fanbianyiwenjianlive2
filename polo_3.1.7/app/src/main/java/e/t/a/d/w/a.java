package e.t.a.d.w;

import android.content.Context;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: FragmentAPI.java */
/* loaded from: classes2.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public Set<Integer> f11806a;

    public a(Context context) {
        ArrayList<String> b2 = SensorsDataUtils.b(context);
        if (b2.size() > 0) {
            this.f11806a = new CopyOnWriteArraySet();
            Iterator<String> it = b2.iterator();
            while (it.hasNext()) {
                this.f11806a.add(Integer.valueOf(it.next().hashCode()));
            }
        }
    }

    @Override // e.t.a.d.w.b
    public void a() {
    }
}
