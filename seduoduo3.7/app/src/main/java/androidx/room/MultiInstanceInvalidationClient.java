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

/* loaded from: classes.dex */
public class MultiInstanceInvalidationClient {

    /* renamed from: a */
    public final Context f5597a;

    /* renamed from: b */
    public final String f5598b;

    /* renamed from: c */
    public int f5599c;

    /* renamed from: d */
    public final InvalidationTracker f5600d;

    /* renamed from: e */
    public final InvalidationTracker.Observer f5601e;
    @Nullable

    /* renamed from: f */
    public IMultiInstanceInvalidationService f5602f;

    /* renamed from: g */
    public final Executor f5603g;

    /* renamed from: h */
    public final IMultiInstanceInvalidationCallback f5604h = new IMultiInstanceInvalidationCallback.Stub() { // from class: androidx.room.MultiInstanceInvalidationClient.1
        @Override // androidx.room.IMultiInstanceInvalidationCallback
        /* renamed from: a */
        public void mo36901a(final String[] strArr) {
            MultiInstanceInvalidationClient.this.f5603g.execute(new Runnable() { // from class: androidx.room.MultiInstanceInvalidationClient.1.1
                @Override // java.lang.Runnable
                public void run() {
                    MultiInstanceInvalidationClient.this.f5600d.m36918a(strArr);
                }
            });
        }
    };

    /* renamed from: i */
    public final AtomicBoolean f5605i = new AtomicBoolean(false);

    /* renamed from: j */
    public final ServiceConnection f5606j = new ServiceConnection() { // from class: androidx.room.MultiInstanceInvalidationClient.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MultiInstanceInvalidationClient.this.f5602f = IMultiInstanceInvalidationService.Stub.m36928a(iBinder);
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f5603g.execute(multiInstanceInvalidationClient.f5607k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f5603g.execute(multiInstanceInvalidationClient.f5608l);
            MultiInstanceInvalidationClient.this.f5602f = null;
        }
    };

    /* renamed from: k */
    public final Runnable f5607k = new Runnable() { // from class: androidx.room.MultiInstanceInvalidationClient.3
        @Override // java.lang.Runnable
        public void run() {
            try {
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = MultiInstanceInvalidationClient.this.f5602f;
                if (iMultiInstanceInvalidationService != null) {
                    MultiInstanceInvalidationClient.this.f5599c = iMultiInstanceInvalidationService.mo36896a(MultiInstanceInvalidationClient.this.f5604h, MultiInstanceInvalidationClient.this.f5598b);
                    MultiInstanceInvalidationClient.this.f5600d.m36922a(MultiInstanceInvalidationClient.this.f5601e);
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
            }
        }
    };

    /* renamed from: l */
    public final Runnable f5608l = new Runnable() { // from class: androidx.room.MultiInstanceInvalidationClient.4
        @Override // java.lang.Runnable
        public void run() {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f5600d.m36911c(multiInstanceInvalidationClient.f5601e);
        }
    };

    public MultiInstanceInvalidationClient(Context context, String str, InvalidationTracker invalidationTracker, Executor executor) {
        this.f5597a = context.getApplicationContext();
        this.f5598b = str;
        this.f5600d = invalidationTracker;
        this.f5603g = executor;
        this.f5601e = new InvalidationTracker.Observer((String[]) invalidationTracker.f5572b.keySet().toArray(new String[0])) { // from class: androidx.room.MultiInstanceInvalidationClient.5
            @Override // androidx.room.InvalidationTracker.Observer
            /* renamed from: a */
            public void mo36830a(@NonNull Set<String> set) {
                if (!MultiInstanceInvalidationClient.this.f5605i.get()) {
                    try {
                        IMultiInstanceInvalidationService iMultiInstanceInvalidationService = MultiInstanceInvalidationClient.this.f5602f;
                        if (iMultiInstanceInvalidationService != null) {
                            iMultiInstanceInvalidationService.mo36898a(MultiInstanceInvalidationClient.this.f5599c, (String[]) set.toArray(new String[0]));
                        }
                    } catch (RemoteException e) {
                        Log.w("ROOM", "Cannot broadcast invalidation", e);
                    }
                }
            }

            @Override // androidx.room.InvalidationTracker.Observer
            /* renamed from: a */
            public boolean mo36900a() {
                return true;
            }
        };
        this.f5597a.bindService(new Intent(this.f5597a, MultiInstanceInvalidationService.class), this.f5606j, 1);
    }
}
