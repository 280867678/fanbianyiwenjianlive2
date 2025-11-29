package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.g;
import com.google.android.gms.common.internal.a0;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class RemoteCreator<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f6122a;

    /* renamed from: b  reason: collision with root package name */
    private T f6123b;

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
    public RemoteCreator(String str) {
        this.f6122a = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public final T a(Context context) throws RemoteCreatorException {
        if (this.f6123b == null) {
            a0.a(context);
            Context d2 = g.d(context);
            if (d2 != null) {
                try {
                    this.f6123b = a((IBinder) d2.getClassLoader().loadClass(this.f6122a).newInstance());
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
        return this.f6123b;
    }

    @KeepForSdk
    protected abstract T a(IBinder iBinder);
}
