package androidx.fragment.app;

import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import java.util.Collection;
import java.util.Map;

/* compiled from: FragmentManagerNonConfig.java */
@Deprecated
/* loaded from: classes.dex */
public class i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Collection<Fragment> f1297a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, i> f1298b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, u> f1299c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(@Nullable Collection<Fragment> collection, @Nullable Map<String, i> map, @Nullable Map<String, u> map2) {
        this.f1297a = collection;
        this.f1298b = map;
        this.f1299c = map2;
    }

    boolean a(Fragment fragment) {
        Collection<Fragment> collection = this.f1297a;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Collection<Fragment> b() {
        return this.f1297a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Map<String, u> c() {
        return this.f1299c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Map<String, i> a() {
        return this.f1298b;
    }
}
