package com.asha.vrlib.plugins;

import android.text.TextUtils;
import com.asha.vrlib.plugins.hotspot.AbstractC3440a;
import com.asha.vrlib.plugins.hotspot.MDAbsView;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.asha.vrlib.plugins.i */
/* loaded from: classes2.dex */
public class C3448i {

    /* renamed from: a */
    private static final String f10296a = "MDPluginManager";

    /* renamed from: b */
    private List<AbstractC3430b> f10297b = new CopyOnWriteArrayList();

    /* renamed from: a */
    public void m60426a(AbstractC3430b bVar) {
        this.f10297b.add(bVar);
    }

    /* renamed from: a */
    public List<AbstractC3430b> m60427a() {
        return this.f10297b;
    }

    /* renamed from: b */
    public void m60423b(AbstractC3430b bVar) {
        if (bVar != null) {
            this.f10297b.remove(bVar);
        }
    }

    /* renamed from: b */
    public void m60424b() {
        for (AbstractC3430b bVar : this.f10297b) {
            if (bVar.mo60440c()) {
                this.f10297b.remove(bVar);
            }
        }
    }

    /* renamed from: a */
    public AbstractC3440a m60425a(String str) {
        for (AbstractC3430b bVar : this.f10297b) {
            if (bVar.mo60440c() && (bVar instanceof AbstractC3440a)) {
                AbstractC3440a aVar = (AbstractC3440a) bVar;
                if (TextUtils.equals(str, aVar.mo60439e())) {
                    return aVar;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public MDAbsView m60422b(String str) {
        for (AbstractC3430b bVar : this.f10297b) {
            if (bVar.mo60440c() && (bVar instanceof MDAbsView)) {
                MDAbsView mDAbsView = (MDAbsView) bVar;
                if (TextUtils.equals(str, mDAbsView.mo60439e())) {
                    return mDAbsView;
                }
            }
        }
        return null;
    }
}
