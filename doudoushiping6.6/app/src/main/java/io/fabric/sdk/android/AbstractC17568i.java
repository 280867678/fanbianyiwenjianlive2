package io.fabric.sdk.android;

import android.content.Context;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.concurrency.AbstractC17654c;
import io.fabric.sdk.android.services.concurrency.AbstractC17672k;
import java.io.File;
import java.util.Collection;

/* renamed from: io.fabric.sdk.android.i */
/* loaded from: classes.dex */
public abstract class AbstractC17568i<Result> implements Comparable<AbstractC17568i> {

    /* renamed from: i */
    C17558d f55774i;

    /* renamed from: k */
    Context f55776k;

    /* renamed from: l */
    AbstractC17564g<Result> f55777l;

    /* renamed from: m */
    IdManager f55778m;

    /* renamed from: j */
    C17567h<Result> f55775j = new C17567h<>(this);

    /* renamed from: n */
    final AbstractC17654c f55779n = (AbstractC17654c) getClass().getAnnotation(AbstractC17654c.class);

    /* renamed from: a */
    public abstract String mo18019a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m18033a(Result result) {
    }

    /* renamed from: b */
    public abstract String mo18014b();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m18031b(Result result) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public abstract Result mo18008i();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p_ */
    public boolean mo18007p_() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m18035a(Context context, C17558d dVar, AbstractC17564g<Result> gVar, IdManager idManager) {
        this.f55774i = dVar;
        this.f55776k = new C17562e(context, mo18014b(), m18026w());
        this.f55777l = gVar;
        this.f55778m = idManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public final void m18030s() {
        this.f55775j.m17724a(this.f55774i.m18066f(), (Object[]) new Void[]{null});
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public IdManager m18029t() {
        return this.f55778m;
    }

    /* renamed from: u */
    public Context m18028u() {
        return this.f55776k;
    }

    /* renamed from: v */
    public C17558d m18027v() {
        return this.f55774i;
    }

    /* renamed from: w */
    public String m18026w() {
        return ".Fabric" + File.separator + mo18014b();
    }

    /* renamed from: a */
    public int compareTo(AbstractC17568i iVar) {
        if (m18032b(iVar)) {
            return 1;
        }
        if (iVar.m18032b((AbstractC17568i) this)) {
            return -1;
        }
        if (!m18025x() || iVar.m18025x()) {
            return (m18025x() || !iVar.m18025x()) ? 0 : -1;
        }
        return 1;
    }

    /* renamed from: b */
    boolean m18032b(AbstractC17568i iVar) {
        if (m18025x()) {
            for (Class<?> cls : this.f55779n.m17726a()) {
                if (cls.isAssignableFrom(iVar.getClass())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: x */
    boolean m18025x() {
        return this.f55779n != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: y */
    public Collection<AbstractC17672k> m18024y() {
        return this.f55775j.mo17715d();
    }
}
