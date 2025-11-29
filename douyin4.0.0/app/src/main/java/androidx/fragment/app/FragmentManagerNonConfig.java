package androidx.fragment.app;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelStore;
import java.util.Collection;
import java.util.Map;

@Deprecated
/* renamed from: androidx.fragment.app.i */
/* loaded from: classes.dex */
public class FragmentManagerNonConfig {
    @Nullable

    /* renamed from: a */
    private final Collection<Fragment> f6552a;
    @Nullable

    /* renamed from: b */
    private final Map<String, FragmentManagerNonConfig> f6553b;
    @Nullable

    /* renamed from: c */
    private final Map<String, ViewModelStore> f6554c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentManagerNonConfig(@Nullable Collection<Fragment> collection, @Nullable Map<String, FragmentManagerNonConfig> map, @Nullable Map<String, ViewModelStore> map2) {
        this.f6552a = collection;
        this.f6553b = map;
        this.f6554c = map2;
    }

    /* renamed from: a */
    boolean m37548a(Fragment fragment) {
        Collection<Fragment> collection = this.f6552a;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public Collection<Fragment> m37549a() {
        return this.f6552a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Map<String, FragmentManagerNonConfig> m37547b() {
        return this.f6553b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: c */
    public Map<String, ViewModelStore> m37546c() {
        return this.f6554c;
    }
}
