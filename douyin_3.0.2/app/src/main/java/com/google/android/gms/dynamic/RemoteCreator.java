package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class RemoteCreator<T> {

    /* renamed from: a */
    private final String f19809a;

    /* renamed from: b */
    private T f19810b;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public RemoteCreator(String str) {
        this.f19809a = str;
    }

    @KeepForSdk
    /* renamed from: b */
    protected abstract T mo18374b(IBinder iBinder);

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class RemoteCreatorException extends Exception {
        public RemoteCreatorException(String str) {
            super(str);
        }

        public RemoteCreatorException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public final T m18375a(Context context) throws RemoteCreatorException {
        if (this.f19810b == null) {
            C2793aa.m19050a(context);
            Context h = C2777g.m19140h(context);
            if (h != null) {
                try {
                    this.f19810b = mo18374b((IBinder) h.getClassLoader().loadClass(this.f19809a).newInstance());
                } catch (ClassNotFoundException e) {
                    throw new RemoteCreatorException("Could not load creator class.", e);
                } catch (IllegalAccessException e2) {
                    throw new RemoteCreatorException("Could not access creator.", e2);
                } catch (InstantiationException e3) {
                    throw new RemoteCreatorException("Could not instantiate creator.", e3);
                }
            } else {
                throw new RemoteCreatorException("Could not get remote context.");
            }
        }
        return this.f19810b;
    }
}
