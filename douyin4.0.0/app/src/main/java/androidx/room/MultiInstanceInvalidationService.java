package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.IMultiInstanceInvalidationService;
import java.util.HashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* renamed from: a */
    int f8104a = 0;

    /* renamed from: b */
    final HashMap<Integer, String> f8105b = new HashMap<>();

    /* renamed from: c */
    final RemoteCallbackList<IMultiInstanceInvalidationCallback> f8106c = new RemoteCallbackList<IMultiInstanceInvalidationCallback>() { // from class: androidx.room.MultiInstanceInvalidationService.1
        /* renamed from: a */
        public void onCallbackDied(IMultiInstanceInvalidationCallback dVar, Object obj) {
            MultiInstanceInvalidationService.this.f8105b.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    };

    /* renamed from: d */
    private final IMultiInstanceInvalidationService.AbstractBinderC1068a f8107d = new IMultiInstanceInvalidationService.AbstractBinderC1068a() { // from class: androidx.room.MultiInstanceInvalidationService.2
        @Override // androidx.room.IMultiInstanceInvalidationService
        /* renamed from: a */
        public int mo35929a(IMultiInstanceInvalidationCallback dVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f8106c) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i = multiInstanceInvalidationService.f8104a + 1;
                multiInstanceInvalidationService.f8104a = i;
                if (MultiInstanceInvalidationService.this.f8106c.register(dVar, Integer.valueOf(i))) {
                    MultiInstanceInvalidationService.this.f8105b.put(Integer.valueOf(i), str);
                    return i;
                }
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                multiInstanceInvalidationService2.f8104a--;
                return 0;
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        /* renamed from: a */
        public void mo35930a(IMultiInstanceInvalidationCallback dVar, int i) {
            synchronized (MultiInstanceInvalidationService.this.f8106c) {
                MultiInstanceInvalidationService.this.f8106c.unregister(dVar);
                MultiInstanceInvalidationService.this.f8105b.remove(Integer.valueOf(i));
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        /* renamed from: a */
        public void mo35931a(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f8106c) {
                String str = MultiInstanceInvalidationService.this.f8105b.get(Integer.valueOf(i));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int beginBroadcast = MultiInstanceInvalidationService.this.f8106c.beginBroadcast();
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    int intValue = ((Integer) MultiInstanceInvalidationService.this.f8106c.getBroadcastCookie(i2)).intValue();
                    String str2 = MultiInstanceInvalidationService.this.f8105b.get(Integer.valueOf(intValue));
                    if (i != intValue && str.equals(str2)) {
                        try {
                            MultiInstanceInvalidationService.this.f8106c.getBroadcastItem(i2).mo35898a(strArr);
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                }
                MultiInstanceInvalidationService.this.f8106c.finishBroadcast();
            }
        }
    };

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.f8107d;
    }
}
