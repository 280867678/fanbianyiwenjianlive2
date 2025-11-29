package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a */
    public Random f57a = new Random();

    /* renamed from: b */
    public final Map<Integer, String> f58b = new HashMap();

    /* renamed from: c */
    public final Map<String, Integer> f59c = new HashMap();

    /* renamed from: d */
    public final Map<String, LifecycleContainer> f60d = new HashMap();

    /* renamed from: e */
    public ArrayList<String> f61e = new ArrayList<>();

    /* renamed from: f */
    public final transient Map<String, CallbackAndContract<?>> f62f = new HashMap();

    /* renamed from: g */
    public final Map<String, Object> f63g = new HashMap();

    /* renamed from: h */
    public final Bundle f64h = new Bundle();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CallbackAndContract<O> {

        /* renamed from: a */
        public final ActivityResultCallback<O> f74a;

        /* renamed from: b */
        public final ActivityResultContract<?, O> f75b;

        public CallbackAndContract(ActivityResultCallback<O> activityResultCallback, ActivityResultContract<?, O> activityResultContract) {
            this.f74a = activityResultCallback;
            this.f75b = activityResultContract;
        }
    }

    @NonNull
    /* renamed from: a */
    public final <I, O> ActivityResultLauncher<I> m42764a(@NonNull final String str, @NonNull LifecycleOwner lifecycleOwner, @NonNull final ActivityResultContract<I, O> activityResultContract, @NonNull final ActivityResultCallback<O> activityResultCallback) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (!lifecycle.mo38246a().m38247a(Lifecycle.State.STARTED)) {
            final int a = m42767a(str);
            LifecycleContainer lifecycleContainer = this.f60d.get(str);
            if (lifecycleContainer == null) {
                lifecycleContainer = new LifecycleContainer(lifecycle);
            }
            lifecycleContainer.m42760a(new LifecycleEventObserver() { // from class: androidx.activity.result.ActivityResultRegistry.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                /* renamed from: a */
                public void mo36196a(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                    if (Lifecycle.Event.ON_START.equals(event)) {
                        ActivityResultRegistry.this.f62f.put(str, new CallbackAndContract<>(activityResultCallback, activityResultContract));
                        if (ActivityResultRegistry.this.f63g.containsKey(str)) {
                            Object obj = ActivityResultRegistry.this.f63g.get(str);
                            ActivityResultRegistry.this.f63g.remove(str);
                            activityResultCallback.mo38474a(obj);
                        }
                        ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.f64h.getParcelable(str);
                        if (activityResult != null) {
                            ActivityResultRegistry.this.f64h.remove(str);
                            activityResultCallback.mo38474a(activityResultContract.mo38473a(activityResult.m42775b(), activityResult.m42777a()));
                        }
                    } else if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ActivityResultRegistry.this.f62f.remove(str);
                    } else if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                        ActivityResultRegistry.this.m42762b(str);
                    }
                }
            });
            this.f60d.put(str, lifecycleContainer);
            return new ActivityResultLauncher<I>() { // from class: androidx.activity.result.ActivityResultRegistry.2
                @Override // androidx.activity.result.ActivityResultLauncher
                /* renamed from: a */
                public void mo38677a(I i, @Nullable ActivityOptionsCompat activityOptionsCompat) {
                    ActivityResultRegistry.this.f61e.add(str);
                    Integer num = ActivityResultRegistry.this.f59c.get(str);
                    ActivityResultRegistry.this.mo42771a(num != null ? num.intValue() : a, (ActivityResultContract<ActivityResultContract, O>) activityResultContract, (ActivityResultContract) i, activityOptionsCompat);
                }

                @Override // androidx.activity.result.ActivityResultLauncher
                /* renamed from: a */
                public void mo38678a() {
                    ActivityResultRegistry.this.m42762b(str);
                }
            };
        }
        throw new IllegalStateException("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.mo38246a() + ". LifecycleOwners must call register before they are STARTED.");
    }

    @MainThread
    /* renamed from: a */
    public abstract <I, O> void mo42771a(int i, @NonNull ActivityResultContract<I, O> activityResultContract, @SuppressLint({"UnknownNullness"}) I i2, @Nullable ActivityOptionsCompat activityOptionsCompat);

    @MainThread
    /* renamed from: b */
    public final void m42762b(@NonNull String str) {
        Integer remove;
        if (!this.f61e.contains(str) && (remove = this.f59c.remove(str)) != null) {
            this.f58b.remove(remove);
        }
        this.f62f.remove(str);
        if (this.f63g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f63g.get(str));
            this.f63g.remove(str);
        }
        if (this.f64h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f64h.getParcelable(str));
            this.f64h.remove(str);
        }
        LifecycleContainer lifecycleContainer = this.f60d.get(str);
        if (lifecycleContainer != null) {
            lifecycleContainer.m42761a();
            this.f60d.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LifecycleContainer {

        /* renamed from: a */
        public final Lifecycle f76a;

        /* renamed from: b */
        public final ArrayList<LifecycleEventObserver> f77b = new ArrayList<>();

        public LifecycleContainer(@NonNull Lifecycle lifecycle) {
            this.f76a = lifecycle;
        }

        /* renamed from: a */
        public void m42760a(@NonNull LifecycleEventObserver lifecycleEventObserver) {
            this.f76a.mo38242a(lifecycleEventObserver);
            this.f77b.add(lifecycleEventObserver);
        }

        /* renamed from: a */
        public void m42761a() {
            Iterator<LifecycleEventObserver> it = this.f77b.iterator();
            while (it.hasNext()) {
                this.f76a.mo38237b(it.next());
            }
            this.f77b.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    public final <I, O> ActivityResultLauncher<I> m42765a(@NonNull final String str, @NonNull final ActivityResultContract<I, O> activityResultContract, @NonNull ActivityResultCallback<O> activityResultCallback) {
        final int a = m42767a(str);
        this.f62f.put(str, new CallbackAndContract<>(activityResultCallback, activityResultContract));
        if (this.f63g.containsKey(str)) {
            Object obj = this.f63g.get(str);
            this.f63g.remove(str);
            activityResultCallback.mo38474a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f64h.getParcelable(str);
        if (activityResult != null) {
            this.f64h.remove(str);
            activityResultCallback.mo38474a(activityResultContract.mo38473a(activityResult.m42775b(), activityResult.m42777a()));
        }
        return new ActivityResultLauncher<I>() { // from class: androidx.activity.result.ActivityResultRegistry.3
            @Override // androidx.activity.result.ActivityResultLauncher
            /* renamed from: a */
            public void mo38677a(I i, @Nullable ActivityOptionsCompat activityOptionsCompat) {
                ActivityResultRegistry.this.f61e.add(str);
                Integer num = ActivityResultRegistry.this.f59c.get(str);
                ActivityResultRegistry.this.mo42771a(num != null ? num.intValue() : a, (ActivityResultContract<ActivityResultContract, O>) activityResultContract, (ActivityResultContract) i, activityOptionsCompat);
            }

            @Override // androidx.activity.result.ActivityResultLauncher
            /* renamed from: a */
            public void mo38678a() {
                ActivityResultRegistry.this.m42762b(str);
            }
        };
    }

    /* renamed from: b */
    public final void m42763b(@NonNull Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f59c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f59c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f61e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f64h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f57a);
    }

    /* renamed from: a */
    public final void m42768a(@Nullable Bundle bundle) {
        if (bundle != null) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (!(stringArrayList == null || integerArrayList == null)) {
                this.f61e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                this.f57a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                this.f64h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                for (int i = 0; i < stringArrayList.size(); i++) {
                    String str = stringArrayList.get(i);
                    if (this.f59c.containsKey(str)) {
                        Integer remove = this.f59c.remove(str);
                        if (!this.f64h.containsKey(str)) {
                            this.f58b.remove(remove);
                        }
                    }
                    m42769a(integerArrayList.get(i).intValue(), stringArrayList.get(i));
                }
            }
        }
    }

    @MainThread
    /* renamed from: a */
    public final boolean m42772a(int i, int i2, @Nullable Intent intent) {
        String str = this.f58b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.f61e.remove(str);
        m42766a(str, i2, intent, this.f62f.get(str));
        return true;
    }

    @MainThread
    /* renamed from: a */
    public final <O> boolean m42770a(int i, @SuppressLint({"UnknownNullness"}) O o) {
        ActivityResultCallback<?> activityResultCallback;
        String str = this.f58b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.f61e.remove(str);
        CallbackAndContract<?> callbackAndContract = this.f62f.get(str);
        if (callbackAndContract == null || (activityResultCallback = callbackAndContract.f74a) == null) {
            this.f64h.remove(str);
            this.f63g.put(str, o);
            return true;
        }
        activityResultCallback.mo38474a(o);
        return true;
    }

    /* renamed from: a */
    public final <O> void m42766a(String str, int i, @Nullable Intent intent, @Nullable CallbackAndContract<O> callbackAndContract) {
        ActivityResultCallback<O> activityResultCallback;
        if (callbackAndContract == null || (activityResultCallback = callbackAndContract.f74a) == null) {
            this.f63g.remove(str);
            this.f64h.putParcelable(str, new ActivityResult(i, intent));
            return;
        }
        activityResultCallback.mo38474a(callbackAndContract.f75b.mo38473a(i, intent));
    }

    /* renamed from: a */
    public final int m42767a(String str) {
        Integer num = this.f59c.get(str);
        if (num != null) {
            return num.intValue();
        }
        int a = m42773a();
        m42769a(a, str);
        return a;
    }

    /* renamed from: a */
    public final int m42773a() {
        int nextInt = this.f57a.nextInt(2147418112);
        while (true) {
            int i = nextInt + 65536;
            if (!this.f58b.containsKey(Integer.valueOf(i))) {
                return i;
            }
            nextInt = this.f57a.nextInt(2147418112);
        }
    }

    /* renamed from: a */
    public final void m42769a(int i, String str) {
        this.f58b.put(Integer.valueOf(i), str);
        this.f59c.put(str, Integer.valueOf(i));
    }
}
