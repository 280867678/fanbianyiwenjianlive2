package tencent.p786yi;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import tencent.p127dc.C1563x;
import tencent.p331js.RxJavaPlugins;
import tencent.p627te.Channel;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.yi.a */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC7016a implements Callable {

    /* renamed from: a */
    public static final /* synthetic */ CallableC7016a f26539a = new CallableC7016a();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = C7023i.f26546n0;
        List<Pair<String, String>> list = C1563x.f7774a;
        C5964j.m2154d(list, "TABS");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object obj = pair.first;
            C5964j.m2154d(obj, "it.first");
            Object obj2 = pair.second;
            C5964j.m2154d(obj2, "it.second");
            arrayList.add(new Channel((String) obj, (String) obj2));
        }
        return arrayList;
    }
}
