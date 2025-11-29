package android.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class MergedDataBinderMapper extends AbstractC0177j {

    /* renamed from: a */
    private static final String f111a = "MergedDataBinderMapper";

    /* renamed from: b */
    private Set<Class<? extends AbstractC0177j>> f112b = new HashSet();

    /* renamed from: c */
    private List<AbstractC0177j> f113c = new CopyOnWriteArrayList();

    /* renamed from: d */
    private List<String> f114d = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m72486a(AbstractC0177j jVar) {
        if (this.f112b.add(jVar.getClass())) {
            this.f113c.add(jVar);
            for (AbstractC0177j jVar2 : jVar.collectDependencies()) {
                m72486a(jVar2);
            }
        }
    }

    /* renamed from: a */
    protected void m72485a(String str) {
        List<String> list = this.f114d;
        list.add(str + ".DataBinderMapperImpl");
    }

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        for (AbstractC0177j jVar : this.f113c) {
            ViewDataBinding dataBinder = jVar.getDataBinder(dataBindingComponent, view, i);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (m72487a()) {
            return getDataBinder(dataBindingComponent, view, i);
        }
        return null;
    }

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        for (AbstractC0177j jVar : this.f113c) {
            ViewDataBinding dataBinder = jVar.getDataBinder(dataBindingComponent, viewArr, i);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (m72487a()) {
            return getDataBinder(dataBindingComponent, viewArr, i);
        }
        return null;
    }

    @Override // android.databinding.AbstractC0177j
    public int getLayoutId(String str) {
        for (AbstractC0177j jVar : this.f113c) {
            int layoutId = jVar.getLayoutId(str);
            if (layoutId != 0) {
                return layoutId;
            }
        }
        if (m72487a()) {
            return getLayoutId(str);
        }
        return 0;
    }

    @Override // android.databinding.AbstractC0177j
    public String convertBrIdToString(int i) {
        for (AbstractC0177j jVar : this.f113c) {
            String convertBrIdToString = jVar.convertBrIdToString(i);
            if (convertBrIdToString != null) {
                return convertBrIdToString;
            }
        }
        if (m72487a()) {
            return convertBrIdToString(i);
        }
        return null;
    }

    /* renamed from: a */
    private boolean m72487a() {
        boolean z = false;
        for (String str : this.f114d) {
            try {
                Class<?> cls = Class.forName(str);
                if (AbstractC0177j.class.isAssignableFrom(cls)) {
                    m72486a((AbstractC0177j) cls.newInstance());
                    this.f114d.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                Log.e(f111a, "unable to add feature mapper for " + str, e);
            } catch (InstantiationException e2) {
                Log.e(f111a, "unable to add feature mapper for " + str, e2);
            }
        }
        return z;
    }
}
