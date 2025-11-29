package tencent.p465o7;

import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.c */
/* loaded from: classes.dex */
public final class C3696c {

    /* renamed from: a */
    public C3681b f15571a;

    /* renamed from: b */
    public C3681b f15572b;

    /* renamed from: c */
    public final List f15573c;

    public C3696c() {
        this.f15571a = new C3681b("", 0L, null);
        this.f15572b = new C3681b("", 0L, null);
        this.f15573c = new ArrayList();
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C3696c cVar = new C3696c(this.f15571a.clone());
        for (C3681b bVar : this.f15573c) {
            cVar.f15573c.add(bVar.clone());
        }
        return cVar;
    }

    public C3696c(C3681b bVar) {
        this.f15571a = bVar;
        this.f15572b = bVar.clone();
        this.f15573c = new ArrayList();
    }
}
