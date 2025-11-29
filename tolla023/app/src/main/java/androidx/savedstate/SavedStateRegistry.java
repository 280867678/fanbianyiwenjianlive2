package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;
import androidx.savedstate.Recreator;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0922b;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: b */
    private Bundle f3929b;

    /* renamed from: c */
    private boolean f3930c;

    /* renamed from: d */
    private Recreator.C0788a f3931d;

    /* renamed from: a */
    private C0922b<String, AbstractC0791b> f3928a = new C0922b<>();

    /* renamed from: e */
    boolean f3932e = true;

    /* renamed from: androidx.savedstate.SavedStateRegistry$a */
    /* loaded from: classes.dex */
    public interface AbstractC0790a {
        /* renamed from: a */
        void mo24042a(AbstractC0793b abstractC0793b);
    }

    /* renamed from: androidx.savedstate.SavedStateRegistry$b */
    /* loaded from: classes.dex */
    public interface AbstractC0791b {
        /* renamed from: a */
        Bundle mo24041a();
    }

    /* renamed from: a */
    public Bundle m24047a(String str) {
        if (this.f3930c) {
            Bundle bundle = this.f3929b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f3929b.remove(str);
            if (this.f3929b.isEmpty()) {
                this.f3929b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    /* renamed from: b */
    public void m24046b(AbstractC0618e abstractC0618e, Bundle bundle) {
        if (!this.f3930c) {
            if (bundle != null) {
                this.f3929b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
            abstractC0618e.mo24997a(new AbstractC0621f() { // from class: androidx.savedstate.SavedStateRegistry.1
                {
                    SavedStateRegistry.this = this;
                }

                @Override // androidx.lifecycle.AbstractC0621f
                /* renamed from: c */
                public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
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
                    savedStateRegistry.f3932e = z;
                }
            });
            this.f3930c = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    /* renamed from: c */
    public void m24045c(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3929b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0922b<String, AbstractC0791b>.C0926d m23648d = this.f3928a.m23648d();
        while (m23648d.hasNext()) {
            Map.Entry next = m23648d.next();
            bundle2.putBundle((String) next.getKey(), ((AbstractC0791b) next.getValue()).mo24041a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    /* renamed from: d */
    public void m24044d(String str, AbstractC0791b abstractC0791b) {
        if (this.f3928a.mo23645g(str, abstractC0791b) == null) {
            return;
        }
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
    }

    /* renamed from: e */
    public void m24043e(Class<? extends AbstractC0790a> cls) {
        if (this.f3932e) {
            if (this.f3931d == null) {
                this.f3931d = new Recreator.C0788a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f3931d.m24048b(cls.getName());
                return;
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }
}
