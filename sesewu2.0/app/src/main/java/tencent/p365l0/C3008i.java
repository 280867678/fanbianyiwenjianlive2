package tencent.p365l0;

import java.util.ArrayList;
import tencent.p365l0.C3009j;
import tencent.p427n0.Consumer;
import tencent.p643u.SimpleArrayMap;

/* compiled from: FontRequestWorker.java */
/* renamed from: tencent.l0.i */
/* loaded from: classes.dex */
public class C3008i implements Consumer<C3009j.C3010a> {

    /* renamed from: a */
    public final /* synthetic */ String f13008a;

    public C3008i(String str) {
        this.f13008a = str;
    }

    /* renamed from: a */
    public void accept(C3009j.C3010a aVar) {
        synchronized (C3009j.f13011c) {
            SimpleArrayMap<String, ArrayList<Consumer<C3009j.C3010a>>> hVar = C3009j.f13012d;
            ArrayList<Consumer<C3009j.C3010a>> arrayList = hVar.get(this.f13008a);
            if (arrayList != null) {
                hVar.remove(this.f13008a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).accept(aVar);
                }
            }
        }
    }
}
