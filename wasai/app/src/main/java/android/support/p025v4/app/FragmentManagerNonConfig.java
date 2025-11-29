package android.support.p025v4.app;

import android.arch.lifecycle.ViewModelStore;
import java.util.List;

/* renamed from: android.support.v4.app.l */
/* loaded from: classes.dex */
public class FragmentManagerNonConfig {

    /* renamed from: a */
    private final List<Fragment> f1740a;

    /* renamed from: b */
    private final List<FragmentManagerNonConfig> f1741b;

    /* renamed from: c */
    private final List<ViewModelStore> f1742c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentManagerNonConfig(List<Fragment> list, List<FragmentManagerNonConfig> list2, List<ViewModelStore> list3) {
        this.f1740a = list;
        this.f1741b = list2;
        this.f1742c = list3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<Fragment> m24613a() {
        return this.f1740a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public List<FragmentManagerNonConfig> m24612b() {
        return this.f1741b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<ViewModelStore> m24611c() {
        return this.f1742c;
    }
}
