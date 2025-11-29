package com.google.android.exoplayer2.util;

import android.app.Application;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ExternalLiveData;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.jeremyliao.liveeventbus.utils.AppUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/* renamed from: com.google.android.exoplayer2.util.go */
/* loaded from: classes6.dex */
public final class C1436go {
    public final Map<String, OooO0O0<Object>> OooO00o;
    public boolean OooO0O0;
    public boolean OooO0OO;
    public C2045xo OooO0Oo;
    public C1935uo OooO0o;
    public final Map<String, C1505io> OooO0o0;
    public boolean OooO0oO;

    /* renamed from: com.google.android.exoplayer2.util.go$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0<T> implements AbstractC1470ho<T> {
        @NonNull
        public final String OooO00o;
        public final OooO0O0<T>.C3021OooO0O0<T> OooO0O0;
        public final Handler OooO0OO = new Handler(Looper.getMainLooper());

        /* renamed from: com.google.android.exoplayer2.util.go$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o implements Runnable {
            public final /* synthetic */ LifecycleOwner OooO0Oo;
            public final /* synthetic */ Observer OooO0o0;

            public OooO00o(LifecycleOwner lifecycleOwner, Observer observer) {
                this.OooO0Oo = lifecycleOwner;
                this.OooO0o0 = observer;
            }

            @Override // java.lang.Runnable
            public void run() {
                OooO0O0.this.OooO0o(this.OooO0Oo, this.OooO0o0);
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.go$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3021OooO0O0<T> extends ExternalLiveData<T> {
            public final String OooO00o;

            public C3021OooO0O0(String str) {
                this.OooO00o = str;
            }

            public final boolean OooO00o() {
                Boolean bool;
                if (!C1436go.this.OooO0o0.containsKey(this.OooO00o) || (bool = ((C1505io) C1436go.this.OooO0o0.get(this.OooO00o)).OooO0O0) == null) {
                    return C1436go.this.OooO0OO;
                }
                return bool.booleanValue();
            }

            public final boolean OooO0O0() {
                Boolean bool;
                if (!C1436go.this.OooO0o0.containsKey(this.OooO00o) || (bool = ((C1505io) C1436go.this.OooO0o0.get(this.OooO00o)).OooO00o) == null) {
                    return C1436go.this.OooO0O0;
                }
                return bool.booleanValue();
            }

            @Override // androidx.lifecycle.ExternalLiveData
            public Lifecycle.State observerActiveLevel() {
                return OooO0O0() ? Lifecycle.State.CREATED : Lifecycle.State.STARTED;
            }

            @Override // androidx.lifecycle.LiveData
            public void removeObserver(@NonNull Observer<? super T> observer) {
                super.removeObserver(observer);
                if (OooO00o() && !OooO0O0.this.OooO0O0.hasObservers()) {
                    C1436go.OooO0o().OooO00o.remove(this.OooO00o);
                }
                C2045xo xoVar = C1436go.this.OooO0Oo;
                Level level = Level.INFO;
                xoVar.OooO00o(level, "observer removed: " + observer);
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.go$OooO0O0$OooO0OO */
        /* loaded from: classes6.dex */
        public class OooO0OO implements Runnable {
            public Object OooO0Oo;

            public OooO0OO(@NonNull Object obj) {
                this.OooO0Oo = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                OooO0O0.this.OooO0oO(this.OooO0Oo);
            }
        }

        public OooO0O0(@NonNull String str) {
            new HashMap();
            this.OooO00o = str;
            this.OooO0O0 = new C3021OooO0O0<>(str);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1470ho
        public void OooO00o(T t) {
            if (C2082yo.OooO00o()) {
                OooO0oO(t);
            } else {
                this.OooO0OO.post(new OooO0OO(t));
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1470ho
        public void OooO0O0(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer) {
            if (C2082yo.OooO00o()) {
                OooO0o(lifecycleOwner, observer);
            } else {
                this.OooO0OO.post(new OooO00o(lifecycleOwner, observer));
            }
        }

        @MainThread
        public final void OooO0o(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<T> observer) {
            OooO0OO oooO0OO = new OooO0OO(observer);
            oooO0OO.OooO0O0 = this.OooO0O0.getVersion() > -1;
            this.OooO0O0.observe(lifecycleOwner, oooO0OO);
            C2045xo xoVar = C1436go.this.OooO0Oo;
            Level level = Level.INFO;
            xoVar.OooO00o(level, "observe observer: " + oooO0OO + "(" + observer + ") on owner: " + lifecycleOwner + " with key: " + this.OooO00o);
        }

        @MainThread
        public final void OooO0oO(T t) {
            C2045xo xoVar = C1436go.this.OooO0Oo;
            Level level = Level.INFO;
            xoVar.OooO00o(level, "post: " + t + " with key: " + this.OooO00o);
            this.OooO0O0.setValue(t);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.go$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO<T> implements Observer<T> {
        @NonNull
        public final Observer<T> OooO00o;
        public boolean OooO0O0 = false;

        public OooO0OO(@NonNull Observer<T> observer) {
            this.OooO00o = observer;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable T t) {
            if (this.OooO0O0) {
                this.OooO0O0 = false;
                return;
            }
            C2045xo xoVar = C1436go.this.OooO0Oo;
            Level level = Level.INFO;
            xoVar.OooO00o(level, "message received: " + t);
            try {
                this.OooO00o.onChanged(t);
            } catch (ClassCastException e) {
                C2045xo xoVar2 = C1436go.this.OooO0Oo;
                Level level2 = Level.WARNING;
                xoVar2.OooO0O0(level2, "class cast error on message received: " + t, e);
            } catch (Exception e2) {
                C2045xo xoVar3 = C1436go.this.OooO0Oo;
                Level level3 = Level.WARNING;
                xoVar3.OooO0O0(level3, "error on message received: " + t, e2);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.go$OooO0o */
    /* loaded from: classes6.dex */
    public static class OooO0o {
        public static final C1436go OooO00o = new C1436go();
    }

    public static C1436go OooO0o() {
        return OooO0o.OooO00o;
    }

    public void OooO0oO() {
        Application OooO00o2;
        if (!this.OooO0oO && (OooO00o2 = AppUtils.OooO00o()) != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("intent.action.ACTION_LEB_IPC");
            OooO00o2.registerReceiver(this.OooO0o, intentFilter);
            this.OooO0oO = true;
        }
    }

    public synchronized <T> AbstractC1470ho<T> OooO0oo(String str, Class<T> cls) {
        if (!this.OooO00o.containsKey(str)) {
            this.OooO00o.put(str, new OooO0O0<>(str));
        }
        return this.OooO00o.get(str);
    }

    public C1436go() {
        this.OooO0oO = false;
        this.OooO00o = new HashMap();
        this.OooO0o0 = new HashMap();
        this.OooO0O0 = true;
        this.OooO0OO = false;
        this.OooO0Oo = new C2045xo(new C1972vo());
        this.OooO0o = new C1935uo();
        OooO0oO();
    }
}
