package com.google.firebase.iid;

import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes2.dex */
public class zzm implements Parcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new C4467an();

    /* renamed from: a */
    private Messenger f25275a;

    /* renamed from: b */
    private AbstractC4477ax f25276b;

    /* renamed from: com.google.firebase.iid.zzm$a */
    /* loaded from: classes2.dex */
    public static final class C4506a extends ClassLoader {
        @Override // java.lang.ClassLoader
        protected final Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
            if (!"com.google.android.gms.iid.MessengerCompat".equals(str)) {
                return super.loadClass(str, z);
            }
            if (!FirebaseInstanceId.m16626j()) {
                return zzm.class;
            }
            Log.d("FirebaseInstanceId", "Using renamed FirebaseIidMessengerCompat class");
            return zzm.class;
        }
    }

    public zzm(IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f25275a = new Messenger(iBinder);
        } else {
            this.f25276b = new C4476aw(iBinder);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public final void m16473a(Message message) throws RemoteException {
        Messenger messenger = this.f25275a;
        if (messenger != null) {
            messenger.send(message);
        } else {
            this.f25276b.mo16575a(message);
        }
    }

    /* renamed from: a */
    private final IBinder m16474a() {
        Messenger messenger = this.f25275a;
        return messenger != null ? messenger.getBinder() : this.f25276b.asBinder();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return m16474a().equals(((zzm) obj).m16474a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        return m16474a().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Messenger messenger = this.f25275a;
        if (messenger != null) {
            parcel.writeStrongBinder(messenger.getBinder());
        } else {
            parcel.writeStrongBinder(this.f25276b.asBinder());
        }
    }
}
