package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0608f;
import androidx.lifecycle.AbstractC0610h;
import androidx.savedstate.Recreator;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0896b;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: b */
    private Bundle f3878b;

    /* renamed from: c */
    private boolean f3879c;

    /* renamed from: d */
    private Recreator.C0764a f3880d;

    /* renamed from: a */
    private C0896b<String, AbstractC0767b> f3877a = new C0896b<>();

    /* renamed from: e */
    boolean f3881e = true;

    /* renamed from: androidx.savedstate.SavedStateRegistry$a */
    /* loaded from: classes.dex */
    public interface AbstractC0766a {
        /* renamed from: a */
        void mo3564a(AbstractC0769b abstractC0769b);
    }

    /* renamed from: androidx.savedstate.SavedStateRegistry$b */
    /* loaded from: classes.dex */
    public interface AbstractC0767b {
        /* renamed from: a */
        Bundle mo3611a();
    }

    /* renamed from: a */
    public Bundle mo4603a(String str) {
        if (this.f3879c) {
            Bundle bundle = this.f3878b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f3878b.remove(str);
            if (this.f3878b.isEmpty()) {
                this.f3878b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    /* renamed from: b */
    public void mo4604b(AbstractC0605e abstractC0605e, Bundle bundle) {
        if (!this.f3879c) {
            if (bundle != null) {
                this.f3878b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
            abstractC0605e.mo3578a(new AbstractC0608f() { // from class: androidx.savedstate.SavedStateRegistry.1
                {
                    SavedStateRegistry.this = this;
                }

                @Override // androidx.lifecycle.AbstractC0608f
                /* renamed from: c */
                public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
                    SavedStateRegistry savedStateRegistry;
                    boolean z;
                    if (enumC0606a == AbstractC0605e.EnumC0606a.ON_START) {
                        savedStateRegistry = SavedStateRegistry.this;
                        z = true;
                    } else if (enumC0606a != AbstractC0605e.EnumC0606a.ON_STOP) {
                        return;
                    } else {
                        savedStateRegistry = SavedStateRegistry.this;
                        z = false;
                    }
                    savedStateRegistry.f3881e = z;
                }
            });
            this.f3879c = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    /* renamed from: c */
    public void mo4605c(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3878b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0896b<String, AbstractC0767b>.C0900d mo5231d = this.f3877a.mo5231d();
        while (mo5231d.hasNext()) {
            Map.Entry next = mo5231d.next();
            bundle2.putBundle((String) next.getKey(), ((AbstractC0767b) next.getValue()).mo3611a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    /* renamed from: d */
    public void mo4606d(String str, AbstractC0767b abstractC0767b) {
        if (this.f3877a.mo5227g(str, abstractC0767b) == null) {
            return;
        }
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
    }

    /* renamed from: e */
    public void mo4607e(Class<? extends AbstractC0766a> cls) {
        if (this.f3881e) {
            if (this.f3880d == null) {
                this.f3880d = new Recreator.C0764a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f3880d.mo4602b(cls.getName());
                return;
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }
}
