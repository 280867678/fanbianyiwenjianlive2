package com.didi.drouter.remote;

import android.content.ContentProvider;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.exoplayer2.util.AbstractC1918u6;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1422g8;
import com.google.android.exoplayer2.util.C1810r6;
import com.google.android.exoplayer2.util.C1991w6;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class RemoteProvider extends ContentProvider {
    public static final Map<String, AbstractC1918u6> OooO0Oo = new ConcurrentHashMap();

    /* loaded from: classes6.dex */
    public static class BinderParcel implements Parcelable {
        public static final Parcelable.Creator<BinderParcel> CREATOR = new OooO00o();
        public final IBinder OooO0Oo;

        /* loaded from: classes6.dex */
        public static class OooO00o implements Parcelable.Creator<BinderParcel> {
            /* renamed from: OooO00o */
            public BinderParcel createFromParcel(Parcel parcel) {
                return new BinderParcel(parcel);
            }

            /* renamed from: OooO0O0 */
            public BinderParcel[] newArray(int i) {
                return new BinderParcel[i];
            }
        }

        public BinderParcel(Parcel parcel) {
            this.OooO0Oo = parcel.readStrongBinder();
        }

        public IBinder OooO00o() {
            return this.OooO0Oo;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeStrongBinder(this.OooO0Oo);
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO00o extends AbstractC1918u6.OooO00o {
        @Override // com.google.android.exoplayer2.util.AbstractC1918u6
        public String OooOO0o() {
            return C1422g8.OooO0O0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1918u6
        public RemoteResult OooOOO(RemoteCommand remoteCommand) {
            try {
                return new C1991w6().OooO0O0(remoteCommand);
            } catch (RuntimeException e) {
                C1387f8.OooO0o0().OooO0OO("[Server] exception: %s", e);
                throw e;
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO0O0 implements IBinder.DeathRecipient {
        public final /* synthetic */ String OooO00o;

        public OooO0O0(String str) {
            this.OooO00o = str;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            RemoteProvider.OooO0Oo.remove(this.OooO00o);
            C1387f8.OooO0o0().OooO0OO("[Client] linkToDeath: remote \"%s\" is died", this.OooO00o);
        }
    }

    static {
        new OooO00o();
    }

    public static AbstractC1918u6 OooO0O0(String str) {
        AbstractC1918u6 u6Var = OooO0Oo.get(str);
        if (u6Var != null) {
            return u6Var;
        }
        try {
        } catch (RemoteException e) {
            C1387f8.OooO0o0().OooO0OO("[Client] getHostService remote exception: %s", e);
        }
        synchronized (RemoteCommand.class) {
            AbstractC1918u6 u6Var2 = OooO0Oo.get(str);
            if (u6Var2 != null) {
                return u6Var2;
            }
            Bundle bundle = null;
            for (int i = 0; i < 3; i++) {
                try {
                    Cursor query = C1810r6.OooO0OO().getContentResolver().query(Uri.parse(str.startsWith("content://") ? str : "content://" + str), null, null, null, null);
                    if (query != null) {
                        bundle = query.getExtras();
                        query.close();
                    }
                } catch (RuntimeException e2) {
                    C1387f8.OooO0o0().OooO0OO("[Client] getHostService call provider, try time %s, exception: %s", Integer.valueOf(i), e2.getMessage());
                }
                if (bundle != null) {
                    break;
                }
            }
            if (bundle != null) {
                bundle.setClassLoader(RemoteBridge.class.getClassLoader());
                BinderParcel binderParcel = (BinderParcel) bundle.getParcelable("field_remote_binder");
                if (binderParcel != null) {
                    AbstractC1918u6 OooOOoo = AbstractC1918u6.OooO00o.OooOOoo(binderParcel.OooO00o());
                    OooOOoo.asBinder().linkToDeath(new OooO0O0(str), 0);
                    OooO0Oo.put(str, OooOOoo);
                    C1387f8.OooO0o0().OooO0O0("[Client] get server binder success from provider, authority \"%s\"", str);
                    return OooOOoo;
                }
            }
            return null;
        }
    }

    public static void OooO0OO(String str) {
        OooO0Oo.remove(str);
    }
}
