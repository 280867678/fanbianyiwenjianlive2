package d.c.c.c;

import a.b.a.g0;
import a.b.a.h0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CallCenter.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private Map<f, List<b>> f7535a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f7536b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final List<j> f7537c = new CopyOnWriteArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final List<j> f7538d = new CopyOnWriteArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<j> f7539e = new CopyOnWriteArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final List<j> f7540f = new CopyOnWriteArrayList();

    /* renamed from: g  reason: collision with root package name */
    private l f7541g = null;

    @h0
    public List<b> a(f fVar) {
        return this.f7535a.get(fVar);
    }

    @g0
    public List<j> b() {
        return this.f7538d;
    }

    @g0
    public List<j> c() {
        return this.f7540f;
    }

    @h0
    public l d() {
        return this.f7541g;
    }

    public Map<String, String> a() {
        return this.f7536b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(l lVar) {
        this.f7541g = lVar;
    }
}
