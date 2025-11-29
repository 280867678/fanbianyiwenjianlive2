package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.g1;
import java.util.HashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {
    int o0 = 0;
    final HashMap<Integer, String> p0 = new HashMap<>();
    final RemoteCallbackList<f1> q0 = new a();
    private final g1.b r0 = new b();

    /* loaded from: classes.dex */
    class a extends RemoteCallbackList<f1> {
        a() {
        }

        /* renamed from: a */
        public void onCallbackDied(f1 f1Var, Object obj) {
            MultiInstanceInvalidationService.this.p0.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.r0;
    }

    /* loaded from: classes.dex */
    class b extends g1.b {
        b() {
        }

        @Override // androidx.room.g1
        public int a(f1 f1Var, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.q0) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i = multiInstanceInvalidationService.o0 + 1;
                multiInstanceInvalidationService.o0 = i;
                if (MultiInstanceInvalidationService.this.q0.register(f1Var, Integer.valueOf(i))) {
                    MultiInstanceInvalidationService.this.p0.put(Integer.valueOf(i), str);
                    return i;
                }
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                multiInstanceInvalidationService2.o0--;
                return 0;
            }
        }

        @Override // androidx.room.g1
        public void a(f1 f1Var, int i) {
            synchronized (MultiInstanceInvalidationService.this.q0) {
                MultiInstanceInvalidationService.this.q0.unregister(f1Var);
                MultiInstanceInvalidationService.this.p0.remove(Integer.valueOf(i));
            }
        }

        @Override // androidx.room.g1
        public void a(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.q0) {
                String str = MultiInstanceInvalidationService.this.p0.get(Integer.valueOf(i));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int beginBroadcast = MultiInstanceInvalidationService.this.q0.beginBroadcast();
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    int intValue = ((Integer) MultiInstanceInvalidationService.this.q0.getBroadcastCookie(i2)).intValue();
                    String str2 = MultiInstanceInvalidationService.this.p0.get(Integer.valueOf(intValue));
                    if (i != intValue && str.equals(str2)) {
                        try {
                            MultiInstanceInvalidationService.this.q0.getBroadcastItem(i2).a(strArr);
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                }
                MultiInstanceInvalidationService.this.q0.finishBroadcast();
            }
        }
    }
}
