package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.IMultiInstanceInvalidationCallback;
import androidx.room.IMultiInstanceInvalidationService;
import androidx.room.InvalidationTracker;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.room.h */
/* loaded from: classes.dex */
public class MultiInstanceInvalidationClient {

    /* renamed from: a */
    final Context f8234a;

    /* renamed from: b */
    final String f8235b;

    /* renamed from: c */
    int f8236c;

    /* renamed from: d */
    final InvalidationTracker f8237d;

    /* renamed from: e */
    final InvalidationTracker.AbstractC1072b f8238e;
    @Nullable

    /* renamed from: f */
    IMultiInstanceInvalidationService f8239f;

    /* renamed from: g */
    final Executor f8240g;

    /* renamed from: h */
    final IMultiInstanceInvalidationCallback f8241h = new IMultiInstanceInvalidationCallback.AbstractBinderC1066a() { // from class: androidx.room.h.1
        @Override // androidx.room.IMultiInstanceInvalidationCallback
        /* renamed from: a */
        public void mo35898a(final String[] strArr) {
            MultiInstanceInvalidationClient.this.f8240g.execute(new Runnable() { // from class: androidx.room.h.1.1
                @Override // java.lang.Runnable
                public void run() {
                    MultiInstanceInvalidationClient.this.f8237d.m35919a(strArr);
                }
            });
        }
    };

    /* renamed from: i */
    final AtomicBoolean f8242i = new AtomicBoolean(false);

    /* renamed from: j */
    final ServiceConnection f8243j = new ServiceConnection() { // from class: androidx.room.h.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MultiInstanceInvalidationClient.this.f8239f = IMultiInstanceInvalidationService.AbstractBinderC1068a.m35933a(iBinder);
            MultiInstanceInvalidationClient.this.f8240g.execute(MultiInstanceInvalidationClient.this.f8244k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MultiInstanceInvalidationClient.this.f8240g.execute(MultiInstanceInvalidationClient.this.f8245l);
            MultiInstanceInvalidationClient.this.f8239f = null;
        }
    };

    /* renamed from: k */
    final Runnable f8244k = new Runnable() { // from class: androidx.room.h.3
        @Override // java.lang.Runnable
        public void run() {
            try {
                IMultiInstanceInvalidationService eVar = MultiInstanceInvalidationClient.this.f8239f;
                if (eVar != null) {
                    MultiInstanceInvalidationClient.this.f8236c = eVar.mo35929a(MultiInstanceInvalidationClient.this.f8241h, MultiInstanceInvalidationClient.this.f8235b);
                    MultiInstanceInvalidationClient.this.f8237d.m35921a(MultiInstanceInvalidationClient.this.f8238e);
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
            }
        }
    };

    /* renamed from: l */
    final Runnable f8245l = new Runnable() { // from class: androidx.room.h.4
        @Override // java.lang.Runnable
        public void run() {
            MultiInstanceInvalidationClient.this.f8237d.m35910c(MultiInstanceInvalidationClient.this.f8238e);
        }
    };

    /* renamed from: m */
    private final Runnable f8246m = new Runnable() { // from class: androidx.room.h.5
        @Override // java.lang.Runnable
        public void run() {
            MultiInstanceInvalidationClient.this.f8237d.m35910c(MultiInstanceInvalidationClient.this.f8238e);
            try {
                IMultiInstanceInvalidationService eVar = MultiInstanceInvalidationClient.this.f8239f;
                if (eVar != null) {
                    eVar.mo35930a(MultiInstanceInvalidationClient.this.f8241h, MultiInstanceInvalidationClient.this.f8236c);
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e);
            }
            MultiInstanceInvalidationClient.this.f8234a.unbindService(MultiInstanceInvalidationClient.this.f8243j);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiInstanceInvalidationClient(Context context, String str, InvalidationTracker gVar, Executor executor) {
        this.f8234a = context.getApplicationContext();
        this.f8235b = str;
        this.f8237d = gVar;
        this.f8240g = executor;
        this.f8238e = new InvalidationTracker.AbstractC1072b((String[]) gVar.f8207c.keySet().toArray(new String[0])) { // from class: androidx.room.h.6
            @Override // androidx.room.InvalidationTracker.AbstractC1072b
            boolean isRemote() {
                return true;
            }

            @Override // androidx.room.InvalidationTracker.AbstractC1072b
            public void onInvalidated(@NonNull Set<String> set) {
                if (!MultiInstanceInvalidationClient.this.f8242i.get()) {
                    try {
                        IMultiInstanceInvalidationService eVar = MultiInstanceInvalidationClient.this.f8239f;
                        if (eVar != null) {
                            eVar.mo35931a(MultiInstanceInvalidationClient.this.f8236c, (String[]) set.toArray(new String[0]));
                        }
                    } catch (RemoteException e) {
                        Log.w("ROOM", "Cannot broadcast invalidation", e);
                    }
                }
            }
        };
        this.f8234a.bindService(new Intent(this.f8234a, MultiInstanceInvalidationService.class), this.f8243j, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35899a() {
        if (this.f8242i.compareAndSet(false, true)) {
            this.f8240g.execute(this.f8246m);
        }
    }
}
