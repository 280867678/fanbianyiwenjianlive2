package d.k.a.d.a.d;

import java.util.List;

/* compiled from: AbsDownloadForbiddenCallback.java */
/* loaded from: classes.dex */
public abstract class a implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f9840a = false;

    @Override // d.k.a.d.a.d.a0
    public void a(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.f9840a = true;
        }
    }

    @Override // d.k.a.d.a.d.a0
    public boolean a() {
        return this.f9840a;
    }
}
