package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;
import androidx.savedstate.Recreator;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0914b;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: b */
    private Bundle f3884b;

    /* renamed from: c */
    private boolean f3885c;

    /* renamed from: d */
    private Recreator.C0781a f3886d;

    /* renamed from: a */
    private C0914b<String, AbstractC0784b> f3883a = new C0914b<>();

    /* renamed from: e */
    boolean f3887e = true;

    /* renamed from: androidx.savedstate.SavedStateRegistry$a */
    /* loaded from: classes.dex */
    public interface AbstractC0783a {
        /* renamed from: a */
        void mo23040a(AbstractC0786b abstractC0786b);
    }

    /* renamed from: androidx.savedstate.SavedStateRegistry$b */
    /* loaded from: classes.dex */
    public interface AbstractC0784b {
        /* renamed from: a */
        Bundle mo23039a();
    }

    /* renamed from: a */
    public Bundle m23045a(String str) {
        if (this.f3885c) {
            Bundle bundle = this.f3884b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f3884b.remove(str);
            if (this.f3884b.isEmpty()) {
                this.f3884b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    /* renamed from: b */
    public void m23044b(AbstractC0618e abstractC0618e, Bundle bundle) {
        if (!this.f3885c) {
            if (bundle != null) {
                this.f3884b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
            abstractC0618e.mo23962a(new AbstractC0621f() { // from class: androidx.savedstate.SavedStateRegistry.1
                {
                    SavedStateRegistry.this = this;
                }

                @Override // androidx.lifecycle.AbstractC0621f
                /* renamed from: c */
                public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
                    SavedStateRegistry savedStateRegistry;
                    boolean z;
                    if (enumC0619a == AbstractC0618e.EnumC0619a.ON_START) {
                        savedStateRegistry = SavedStateRegistry.this;
                        z = true;
                    } else if (enumC0619a != AbstractC0618e.EnumC0619a.ON_STOP) {
                        return;
                    } else {
                        savedStateRegistry = SavedStateRegistry.this;
                        z = false;
                    }
                    savedStateRegistry.f3887e = z;
                }
            });
            this.f3885c = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    /* renamed from: c */
    public void m23043c(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3884b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0914b<String, AbstractC0784b>.C0918d m22603d = this.f3883a.m22603d();
        while (m22603d.hasNext()) {
            Map.Entry next = m22603d.next();
            bundle2.putBundle((String) next.getKey(), ((AbstractC0784b) next.getValue()).mo23039a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    /* renamed from: d */
    public void m23042d(String str, AbstractC0784b abstractC0784b) {
        if (this.f3883a.mo22600g(str, abstractC0784b) == null) {
            return;
        }
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
    }

    /* renamed from: e */
    public void m23041e(Class<? extends AbstractC0783a> cls) {
        if (this.f3887e) {
            if (this.f3886d == null) {
                this.f3886d = new Recreator.C0781a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f3886d.m23046b(cls.getName());
                return;
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }
}
