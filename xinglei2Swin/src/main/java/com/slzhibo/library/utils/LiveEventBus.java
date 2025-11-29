package com.slzhibo.library.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;

public final class LiveEventBus {
    private final Map<String, BusMutableLiveData<Object>> bus;

    public interface Observable<T> {
        void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer);

        void observeForever(@NonNull Observer<T> observer);

        void observeSticky(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer);

        void observeStickyForever(@NonNull Observer<T> observer);

        void postValue(T t);

        void postValueDelay(T t, long j);

        void postValueDelay(T t, long j, TimeUnit timeUnit);

        void removeObserver(@NonNull Observer<T> observer);

        void setValue(T t);
    }

    private static class BusMutableLiveData<T> extends MutableLiveData<T> implements Observable<T> {
        @NonNull
        private final String key;
        private Handler mainHandler;
        private Map<Observer, Observer> observerMap;

        private class PostValueTask implements Runnable {
            private Object newValue;

            public PostValueTask(@NonNull Object obj) {
                this.newValue = obj;
            }

            public void run() {
                BusMutableLiveData.this.setValue(this.newValue);
            }
        }

        private BusMutableLiveData(String str) {
            this.observerMap = new HashMap();
            this.mainHandler = new Handler(Looper.getMainLooper());
            this.key = str;
        }

        public void postValue(T t) {
            this.mainHandler.post(new PostValueTask(t));
        }

        public void postValueDelay(T t, long j) {
            this.mainHandler.postDelayed(new PostValueTask(t), j);
        }

        public void postValueDelay(T t, long j, TimeUnit timeUnit) {
            postValueDelay(t, TimeUnit.MILLISECONDS.convert(j, timeUnit));
        }

        public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer) {
            Observer safeCastObserver = new SafeCastObserver(observer);
            observer = lifecycleOwner.getLifecycle();
            State currentState = observer.getCurrentState();
            int lifecycleObserverMapSize = getLifecycleObserverMapSize(observer);
            boolean isAtLeast = currentState.isAtLeast(State.STARTED);
            if (isAtLeast) {
                setLifecycleState(observer, State.INITIALIZED);
                setLifecycleObserverMapSize(observer, -1);
            }
            super.observe(lifecycleOwner, safeCastObserver);
            if (isAtLeast) {
                setLifecycleState(observer, currentState);
                setLifecycleObserverMapSize(observer, lifecycleObserverMapSize + 1);
                hookObserverActive(safeCastObserver, true);
            }
            hookObserverVersion(safeCastObserver);
        }

        public void observeSticky(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer) {
            super.observe(lifecycleOwner, new SafeCastObserver(observer));
        }

        public void observeForever(@NonNull Observer<T> observer) {
            if (!this.observerMap.containsKey(observer)) {
                this.observerMap.put(observer, new ObserverWrapper(observer));
            }
            super.observeForever((Observer) this.observerMap.get(observer));
        }

        public void observeStickyForever(@NonNull Observer<T> observer) {
            super.observeForever(observer);
        }

        public void removeObserver(@NonNull Observer<T> observer) {
            if (this.observerMap.containsKey(observer)) {
                observer = (Observer) this.observerMap.remove(observer);
            }
            super.removeObserver(observer);
            if (hasObservers() == null) {
                LiveEventBus.get().bus.remove(this.key);
            }
        }

        private void setLifecycleObserverMapSize(Lifecycle lifecycle, int i) {
            if (lifecycle != null && (lifecycle instanceof LifecycleRegistry)) {
                try {
                    Field declaredField = LifecycleRegistry.class.getDeclaredField("mObserverMap");
                    declaredField.setAccessible(true);
                    lifecycle = declaredField.get(lifecycle);
                    declaredField = lifecycle.getClass().getSuperclass().getDeclaredField("mSize");
                    declaredField.setAccessible(true);
                    declaredField.set(lifecycle, Integer.valueOf(i));
                } catch (Lifecycle lifecycle2) {
                    lifecycle2.printStackTrace();
                }
            }
        }

        private int getLifecycleObserverMapSize(Lifecycle lifecycle) {
            if (lifecycle == null || !(lifecycle instanceof LifecycleRegistry)) {
                return 0;
            }
            try {
                Field declaredField = LifecycleRegistry.class.getDeclaredField("mObserverMap");
                declaredField.setAccessible(true);
                lifecycle = declaredField.get(lifecycle);
                declaredField = lifecycle.getClass().getSuperclass().getDeclaredField("mSize");
                declaredField.setAccessible(true);
                return ((Integer) declaredField.get(lifecycle)).intValue();
            } catch (Lifecycle lifecycle2) {
                lifecycle2.printStackTrace();
                return 0;
            }
        }

        private void setLifecycleState(Lifecycle lifecycle, State state) {
            if (lifecycle != null && (lifecycle instanceof LifecycleRegistry)) {
                try {
                    Field declaredField = LifecycleRegistry.class.getDeclaredField("mState");
                    declaredField.setAccessible(true);
                    declaredField.set(lifecycle, state);
                } catch (Lifecycle lifecycle2) {
                    lifecycle2.printStackTrace();
                }
            }
        }

        private Object getObserverWrapper(@NonNull Observer<T> observer) throws Exception {
            Field declaredField = LiveData.class.getDeclaredField("mObservers");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Method declaredMethod = obj.getClass().getDeclaredMethod("get", new Class[]{Object.class});
            declaredMethod.setAccessible(true);
            observer = declaredMethod.invoke(obj, new Object[]{observer});
            return observer instanceof Entry ? ((Entry) observer).getValue() : null;
        }

        private void hookObserverVersion(@NonNull Observer<T> observer) {
            try {
                observer = getObserverWrapper(observer);
                if (observer != null) {
                    Field declaredField = observer.getClass().getSuperclass().getDeclaredField("mLastVersion");
                    declaredField.setAccessible(true);
                    Field declaredField2 = LiveData.class.getDeclaredField("mVersion");
                    declaredField2.setAccessible(true);
                    declaredField.set(observer, declaredField2.get(this));
                }
            } catch (Observer<T> observer2) {
                observer2.printStackTrace();
            }
        }

        private void hookObserverActive(@NonNull Observer<T> observer, boolean z) {
            try {
                observer = getObserverWrapper(observer);
                if (observer != null) {
                    Field declaredField = observer.getClass().getSuperclass().getDeclaredField("mActive");
                    declaredField.setAccessible(true);
                    declaredField.set(observer, Boolean.valueOf(z));
                }
            } catch (Observer<T> observer2) {
                observer2.printStackTrace();
            }
        }
    }

    private static class ObserverWrapper<T> implements Observer<T> {
        @NonNull
        private final Observer<T> observer;

        ObserverWrapper(@NonNull Observer<T> observer) {
            this.observer = observer;
        }

        public void onChanged(@Nullable T t) {
            if (!isCallOnObserve()) {
                try {
                    this.observer.onChanged(t);
                } catch (T t2) {
                    t2.printStackTrace();
                }
            }
        }

        private boolean isCallOnObserve() {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if ("androidx.lifecycle.LiveData".equals(stackTraceElement.getClassName())) {
                        if ("observeForever".equals(stackTraceElement.getMethodName())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    private static class SafeCastObserver<T> implements Observer<T> {
        @NonNull
        private final Observer<T> observer;

        SafeCastObserver(@NonNull Observer<T> observer) {
            this.observer = observer;
        }

        public void onChanged(@Nullable T t) {
            try {
                this.observer.onChanged(t);
            } catch (T t2) {
                t2.printStackTrace();
            }
        }
    }

    private static class SingletonHolder {
        private static final LiveEventBus DEFAULT_BUS = new LiveEventBus();

        private SingletonHolder() {
        }
    }

    private LiveEventBus() {
        this.bus = new HashMap();
    }

    public static LiveEventBus get() {
        return SingletonHolder.DEFAULT_BUS;
    }

    public synchronized <T> Observable<T> with(String str, Class<T> cls) {
        if (this.bus.containsKey(str) == null) {
            this.bus.put(str, new BusMutableLiveData(str));
        }
        return (Observable) this.bus.get(str);
    }

    public Observable<Object> with(String str) {
        return with(str, Object.class);
    }
}
