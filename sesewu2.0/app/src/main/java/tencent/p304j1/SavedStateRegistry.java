package tencent.p304j1;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.savedstate.Recreator;
import tencent.p550r.SafeIterableMap;
import tencent.p583s1.outline;

@SuppressLint({"RestrictedApi"})
/* renamed from: tencent.j1.a */
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: b */
    public Bundle f11146b;

    /* renamed from: c */
    public boolean f11147c;

    /* renamed from: d */
    public Recreator.C0200a f11148d;

    /* renamed from: a */
    public SafeIterableMap<String, AbstractC2532b> f11145a = new SafeIterableMap<>();

    /* renamed from: e */
    public boolean f11149e = true;

    /* compiled from: SavedStateRegistry.java */
    /* renamed from: tencent.j1.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2531a {
        /* renamed from: a */
        void mo7954a(SavedStateRegistryOwner cVar);
    }

    /* compiled from: SavedStateRegistry.java */
    /* renamed from: tencent.j1.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2532b {
        Bundle saveState();
    }

    /* renamed from: a */
    public Bundle m7957a(String str) {
        if (this.f11147c) {
            Bundle bundle = this.f11146b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f11146b.remove(str);
            if (this.f11146b.isEmpty()) {
                this.f11146b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    /* renamed from: b */
    public void m7956b(String str, AbstractC2532b bVar) {
        if (this.f11145a.mo4464i(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* renamed from: c */
    public void m7955c(Class<? extends AbstractC2531a> cls) {
        if (this.f11149e) {
            if (this.f11148d == null) {
                this.f11148d = new Recreator.C0200a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                Recreator.C0200a aVar = this.f11148d;
                aVar.f1125a.add(cls.getName());
            } catch (NoSuchMethodException e) {
                StringBuilder T = outline.m3646T("Class");
                T.append(cls.getSimpleName());
                T.append(" must have default constructor in order to be automatically recreated");
                throw new IllegalArgumentException(T.toString(), e);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }
}
