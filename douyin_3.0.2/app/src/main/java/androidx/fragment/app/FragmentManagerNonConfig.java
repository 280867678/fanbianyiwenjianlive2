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
    private final Collection<Fragment> f5105a;
    @Nullable

    /* renamed from: b */
    private final Map<String, FragmentManagerNonConfig> f5106b;
    @Nullable

    /* renamed from: c */
    private final Map<String, ViewModelStore> f5107c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentManagerNonConfig(@Nullable Collection<Fragment> collection, @Nullable Map<String, FragmentManagerNonConfig> map, @Nullable Map<String, ViewModelStore> map2) {
        this.f5105a = collection;
        this.f5106b = map;
        this.f5107c = map2;
    }

    /* renamed from: a */
    boolean m33870a(Fragment fragment) {
        Collection<Fragment> collection = this.f5105a;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public Collection<Fragment> m33871a() {
        return this.f5105a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Map<String, FragmentManagerNonConfig> m33869b() {
        return this.f5106b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: c */
    public Map<String, ViewModelStore> m33868c() {
        return this.f5107c;
    }
}
