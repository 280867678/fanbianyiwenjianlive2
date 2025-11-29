package com.kunminx.architecture.p032ui.callback;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.kunminx.architecture.p032ui.callback.ProtectedUnPeekLiveDataV3;
import java.util.Timer;
import java.util.TimerTask;

@Deprecated
/* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV3 */
/* loaded from: classes6.dex */
public class ProtectedUnPeekLiveDataV3<T> extends LiveData<T> {
    public boolean OooO00o;
    public boolean OooO0OO;
    public TimerTask OooO0o;
    public boolean OooO0oO;
    public boolean OooO0O0 = true;
    public int OooO0Oo = 1000;
    public Timer OooO0o0 = new Timer();
    public boolean OooO0oo = true;

    /* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV3$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends TimerTask {
        public OooO00o() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ProtectedUnPeekLiveDataV3.this.OooO0O0();
        }
    }

    public final void OooO0O0() {
        if (this.OooO0oo) {
            this.OooO00o = true;
            super.postValue(null);
            return;
        }
        this.OooO0O0 = true;
        this.OooO0OO = false;
    }

    public /* synthetic */ void OooO0OO(Observer observer, Object obj) {
        if (this.OooO00o) {
            this.OooO0O0 = true;
            this.OooO0OO = false;
            this.OooO00o = false;
        } else if (!this.OooO0O0) {
            this.OooO0O0 = true;
            this.OooO0OO = true;
            observer.onChanged(obj);
        } else if (this.OooO0OO) {
            observer.onChanged(obj);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull final Observer<? super T> observer) {
        super.observe(lifecycleOwner, new Observer() { // from class: com.google.android.exoplayer2.util.zo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ProtectedUnPeekLiveDataV3.this.OooO0OO(observer, obj);
            }
        });
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(@NonNull Observer<? super T> observer) {
        throw new IllegalArgumentException("Do not use observeForever for communication between pages to avoid lifecycle security issues");
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t) {
        if (this.OooO00o || this.OooO0oO || t != null) {
            this.OooO0O0 = false;
            this.OooO0OO = false;
            super.setValue(t);
            TimerTask timerTask = this.OooO0o;
            if (timerTask != null) {
                timerTask.cancel();
                this.OooO0o0.purge();
            }
            if (t != null) {
                OooO00o oooO00o = new OooO00o();
                this.OooO0o = oooO00o;
                this.OooO0o0.schedule(oooO00o, this.OooO0Oo);
            }
        }
    }
}
