package com.didi.drouter.remote;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes6.dex */
public class RemoteCommand implements Parcelable {
    public static final Parcelable.Creator<RemoteCommand> CREATOR = new OooO00o();
    public IBinder OooO;
    public final int OooO0Oo;
    public RemoteBridge OooO0o;
    public int OooO0o0;
    public WeakReference<LifecycleOwner> OooO0oO;
    public String OooO0oo;
    public boolean OooOO0;
    public int OooOO0O;
    public Bundle OooOO0o;
    public Class<?> OooOOO;
    public Map<String, Object> OooOOO0;
    public String OooOOOO;
    public Object OooOOOo;
    @Nullable
    public Object[] OooOOo;
    public String OooOOo0;
    @Nullable
    public Object[] OooOOoo;
    public Object[] OooOo00;

    /* loaded from: classes6.dex */
    public static class OooO00o implements Parcelable.Creator<RemoteCommand> {
        /* renamed from: OooO00o */
        public RemoteCommand createFromParcel(Parcel parcel) {
            return new RemoteCommand(parcel, null);
        }

        /* renamed from: OooO0O0 */
        public RemoteCommand[] newArray(int i) {
            return new RemoteCommand[i];
        }
    }

    public /* synthetic */ RemoteCommand(Parcel parcel, OooO00o oooO00o) {
        this(parcel);
    }

    public static boolean OooO00o(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteCommand)) {
            return false;
        }
        RemoteCommand remoteCommand = (RemoteCommand) obj;
        return this.OooO0Oo == remoteCommand.OooO0Oo && OooO00o(this.OooO0oo, remoteCommand.OooO0oo) && OooO00o(this.OooOOO, remoteCommand.OooOOO) && OooO00o(this.OooOOOO, remoteCommand.OooOOOO) && OooO00o(this.OooOOOo, remoteCommand.OooOOOo) && OooO00o(this.OooOOo0, remoteCommand.OooOOo0) && OooO00o(this.OooO0o, remoteCommand.OooO0o);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.OooO0Oo), this.OooO0oo, this.OooOOO, this.OooOOOO, this.OooOOOo, this.OooOOo0, this.OooO0o});
    }

    @NonNull
    public String toString() {
        int i = this.OooO0Oo;
        if (i == 0) {
            return "request uri: " + this.OooO0oo;
        } else if (i == 1) {
            return "request result";
        } else {
            if (i != 2) {
                return i == 3 ? "service_callback" : super.toString();
            }
            return "service:" + this.OooOOO.getSimpleName() + " methodName:" + this.OooOOo0;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.OooO0Oo);
        if (this.OooO0Oo == 0) {
            parcel.writeString(this.OooO0oo);
            parcel.writeStrongBinder(this.OooO);
            parcel.writeBundle(this.OooOO0o);
            parcel.writeValue(RemoteStream.OooO0Oo(this.OooOOO0));
        }
        if (this.OooO0Oo == 1) {
            parcel.writeInt(this.OooOO0 ? 1 : 0);
            parcel.writeInt(this.OooOO0O);
            parcel.writeBundle(this.OooOO0o);
            parcel.writeValue(RemoteStream.OooO0Oo(this.OooOOO0));
        }
        if (this.OooO0Oo == 2) {
            parcel.writeSerializable(this.OooOOO);
            parcel.writeString(this.OooOOOO);
            parcel.writeValue(RemoteStream.OooO0Oo(this.OooOOOo));
            parcel.writeString(this.OooOOo0);
            parcel.writeValue(RemoteStream.OooO0Oo(this.OooOOo));
            parcel.writeValue(RemoteStream.OooO0Oo(this.OooOOoo));
        }
        if (this.OooO0Oo == 3) {
            parcel.writeValue(RemoteStream.OooO0Oo(this.OooOo00));
        }
    }

    public RemoteCommand(int i) {
        this.OooO0Oo = i;
    }

    public RemoteCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        this.OooO0Oo = readInt;
        if (readInt == 0) {
            this.OooO0oo = parcel.readString();
            this.OooO = parcel.readStrongBinder();
            this.OooOO0o = parcel.readBundle(RemoteCommand.class.getClassLoader());
            this.OooOOO0 = (Map) RemoteStream.OooO0OO(parcel.readValue(RemoteCommand.class.getClassLoader()));
        }
        boolean z = true;
        if (this.OooO0Oo == 1) {
            this.OooOO0 = parcel.readInt() != 1 ? false : z;
            this.OooOO0O = parcel.readInt();
            this.OooOO0o = parcel.readBundle(RemoteCommand.class.getClassLoader());
            this.OooOOO0 = (Map) RemoteStream.OooO0OO(parcel.readValue(RemoteCommand.class.getClassLoader()));
        }
        if (this.OooO0Oo == 2) {
            this.OooOOO = (Class) parcel.readSerializable();
            this.OooOOOO = parcel.readString();
            this.OooOOOo = RemoteStream.OooO0OO(parcel.readValue(RemoteCommand.class.getClassLoader()));
            this.OooOOo0 = parcel.readString();
            this.OooOOo = (Object[]) RemoteStream.OooO0OO(parcel.readValue(RemoteCommand.class.getClassLoader()));
            this.OooOOoo = (Object[]) RemoteStream.OooO0OO(parcel.readValue(RemoteCommand.class.getClassLoader()));
        }
        if (this.OooO0Oo == 3) {
            this.OooOo00 = (Object[]) RemoteStream.OooO0OO(parcel.readValue(RemoteCommand.class.getClassLoader()));
        }
    }
}
