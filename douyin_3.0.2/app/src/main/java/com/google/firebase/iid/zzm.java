package com.google.firebase.iid;

import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
public class zzm implements Parcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new C4104an();

    /* renamed from: a */
    private Messenger f23249a;

    /* renamed from: b */
    private AbstractC4114ax f23250b;

    /* renamed from: com.google.firebase.iid.zzm$a */
    /* loaded from: classes.dex */
    public static final class C4143a extends ClassLoader {
        @Override // java.lang.ClassLoader
        protected final Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
            if (!"com.google.android.gms.iid.MessengerCompat".equals(str)) {
                return super.loadClass(str, z);
            }
            if (!FirebaseInstanceId.m14041j()) {
                return zzm.class;
            }
            Log.d("FirebaseInstanceId", "Using renamed FirebaseIidMessengerCompat class");
            return zzm.class;
        }
    }

    public zzm(IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f23249a = new Messenger(iBinder);
        } else {
            this.f23250b = new C4113aw(iBinder);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public final void m13888a(Message message) throws RemoteException {
        Messenger messenger = this.f23249a;
        if (messenger != null) {
            messenger.send(message);
        } else {
            this.f23250b.mo13990a(message);
        }
    }

    /* renamed from: a */
    private final IBinder m13889a() {
        Messenger messenger = this.f23249a;
        return messenger != null ? messenger.getBinder() : this.f23250b.asBinder();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return m13889a().equals(((zzm) obj).m13889a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        return m13889a().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Messenger messenger = this.f23249a;
        if (messenger != null) {
            parcel.writeStrongBinder(messenger.getBinder());
        } else {
            parcel.writeStrongBinder(this.f23250b.asBinder());
        }
    }
}
