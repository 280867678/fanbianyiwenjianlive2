package com.kunminx.architecture.p032ui.callback;

import androidx.annotation.NonNull;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.kunminx.architecture.p032ui.callback.ProtectedUnPeekLiveDataV5;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
/* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV5 */
/* loaded from: classes6.dex */
public class ProtectedUnPeekLiveDataV5<T> extends LiveData<T> {
    public boolean OooO00o;
    public final ConcurrentHashMap<Integer, Boolean> OooO0O0 = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Integer> OooO0OO = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Observer<? super T>> OooO0Oo = new ConcurrentHashMap<>();

    public final Observer<? super T> OooO00o(@NonNull final Observer<? super T> observer, @NonNull final Integer num) {
        return new Observer() { // from class: com.google.android.exoplayer2.util.ap
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProtectedUnPeekLiveDataV5.this.OooO0OO(num, observer, obj);
            }
        };
    }

    public final Observer<? super T> OooO0O0(@NonNull LiveData<T> liveData, @NonNull Integer num) {
        try {
            Field declaredField = LiveData.class.getDeclaredField("mObservers");
            declaredField.setAccessible(true);
            SafeIterableMap safeIterableMap = (SafeIterableMap) declaredField.get(liveData);
            if (safeIterableMap == null) {
                return null;
            }
            Iterator it = safeIterableMap.iterator();
            while (it.hasNext()) {
                Observer<? super T> observer = (Observer) ((Map.Entry) it.next()).getKey();
                if (System.identityHashCode(observer) == num.intValue()) {
                    return observer;
                }
            }
            return null;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public /* synthetic */ void OooO0OO(Integer num, Observer observer, Object obj) {
        if (!this.OooO0O0.get(num).booleanValue()) {
            this.OooO0O0.put(num, Boolean.TRUE);
            if (obj != null || this.OooO00o) {
                observer.onChanged(obj);
            }
        }
    }

    public final void OooO0Oo(@NonNull Integer num, @NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        Observer<? super T> observer2;
        if (this.OooO0O0.get(num) == null) {
            this.OooO0O0.put(num, Boolean.TRUE);
        }
        if (this.OooO0OO.get(num) == null) {
            observer2 = OooO00o(observer, num);
            this.OooO0OO.put(num, Integer.valueOf(System.identityHashCode(observer2)));
        } else {
            Observer<? super T> OooO0O0 = OooO0O0(this, this.OooO0OO.get(num));
            if (OooO0O0 == null) {
                observer2 = OooO00o(observer, num);
                this.OooO0OO.put(num, Integer.valueOf(System.identityHashCode(observer2)));
            } else {
                observer2 = OooO0O0;
            }
        }
        super.observe(lifecycleOwner, observer2);
    }

    public final void OooO0o0(@NonNull Integer num, @NonNull Observer<? super T> observer) {
        if (this.OooO0O0.get(num) == null) {
            this.OooO0O0.put(num, Boolean.TRUE);
        }
        Observer<? super T> observer2 = this.OooO0Oo.get(num);
        if (observer2 == null) {
            observer2 = OooO00o(observer, num);
            this.OooO0Oo.put(num, observer2);
        }
        super.observeForever(observer2);
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        if (lifecycleOwner instanceof Fragment) {
            Fragment fragment = (Fragment) lifecycleOwner;
            if (fragment.getViewLifecycleOwner() != null) {
                lifecycleOwner = fragment.getViewLifecycleOwner();
            }
        }
        OooO0Oo(Integer.valueOf(System.identityHashCode(observer)), lifecycleOwner, observer);
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(@NonNull Observer<? super T> observer) {
        OooO0o0(Integer.valueOf(System.identityHashCode(observer)), observer);
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NonNull Observer<? super T> observer) {
        Integer valueOf = Integer.valueOf(System.identityHashCode(observer));
        Observer<? super T> remove = this.OooO0Oo.remove(valueOf);
        if (remove == null && this.OooO0OO.containsKey(valueOf)) {
            remove = OooO0O0(this, this.OooO0OO.remove(valueOf));
        }
        if (remove != null) {
            this.OooO0O0.remove(valueOf);
        }
        if (remove != null) {
            observer = remove;
        }
        super.removeObserver(observer);
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t) {
        if (t != null || this.OooO00o) {
            for (Map.Entry<Integer, Boolean> entry : this.OooO0O0.entrySet()) {
                entry.setValue(Boolean.FALSE);
            }
            super.setValue(t);
        }
    }
}
