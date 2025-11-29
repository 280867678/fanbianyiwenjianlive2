package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;
import tencent.p211g1.IMultiInstanceInvalidationCallback;
import tencent.p211g1.IMultiInstanceInvalidationService;

/* loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* renamed from: a */
    public int f1120a = 0;

    /* renamed from: b */
    public final HashMap<Integer, String> f1121b = new HashMap<>();

    /* renamed from: c */
    public final RemoteCallbackList<IMultiInstanceInvalidationCallback> f1122c = new RemoteCallbackListC0198a();

    /* renamed from: d */
    public final IMultiInstanceInvalidationService f1123d = new BinderC0199b();

    /* renamed from: androidx.room.MultiInstanceInvalidationService$a */
    /* loaded from: classes.dex */
    public class RemoteCallbackListC0198a extends RemoteCallbackList<IMultiInstanceInvalidationCallback> {
        public RemoteCallbackListC0198a() {
        }

        @Override // android.os.RemoteCallbackList
        public void onCallbackDied(IMultiInstanceInvalidationCallback eVar, Object obj) {
            MultiInstanceInvalidationService.this.f1121b.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    /* renamed from: androidx.room.MultiInstanceInvalidationService$b */
    /* loaded from: classes.dex */
    public class BinderC0199b extends IMultiInstanceInvalidationService {
        public BinderC0199b() {
        }

        /* renamed from: A */
        public void m12148A(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f1122c) {
                String str = MultiInstanceInvalidationService.this.f1121b.get(Integer.valueOf(i));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int beginBroadcast = MultiInstanceInvalidationService.this.f1122c.beginBroadcast();
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    int intValue = ((Integer) MultiInstanceInvalidationService.this.f1122c.getBroadcastCookie(i2)).intValue();
                    String str2 = MultiInstanceInvalidationService.this.f1121b.get(Integer.valueOf(intValue));
                    if (i != intValue && str.equals(str2)) {
                        try {
                            MultiInstanceInvalidationService.this.f1122c.getBroadcastItem(i2).mo8516o(strArr);
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                }
                MultiInstanceInvalidationService.this.f1122c.finishBroadcast();
            }
        }

        /* renamed from: B */
        public int m12147B(IMultiInstanceInvalidationCallback eVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f1122c) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i = multiInstanceInvalidationService.f1120a + 1;
                multiInstanceInvalidationService.f1120a = i;
                if (multiInstanceInvalidationService.f1122c.register(eVar, Integer.valueOf(i))) {
                    MultiInstanceInvalidationService.this.f1121b.put(Integer.valueOf(i), str);
                    return i;
                }
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                multiInstanceInvalidationService2.f1120a--;
                return 0;
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f1123d;
    }
}
