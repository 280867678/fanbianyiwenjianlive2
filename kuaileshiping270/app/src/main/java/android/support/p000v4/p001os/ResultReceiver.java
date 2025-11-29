package android.support.p000v4.p001os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import com.google.android.exoplayer2.util.o00Oo0;

@SuppressLint({"BanParcelableUsage"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: android.support.v4.os.ResultReceiver */
/* loaded from: classes7.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new OooO00o();
    public o00Oo0 OooO0o;
    public final boolean OooO0Oo = false;
    public final Handler OooO0o0 = null;

    /* renamed from: android.support.v4.os.ResultReceiver$OooO00o */
    /* loaded from: classes7.dex */
    public class OooO00o implements Parcelable.Creator<ResultReceiver> {
        /* renamed from: OooO00o */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        /* renamed from: OooO0O0 */
        public ResultReceiver[] newArray(int i) {
            return new ResultReceiver[i];
        }
    }

    /* renamed from: android.support.v4.os.ResultReceiver$OooO0O0 */
    /* loaded from: classes7.dex */
    public class OooO0O0 extends o00Oo0.OooO00o {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.o00Oo0
        public void OooOOo0(int i, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.OooO0o0;
            if (handler != null) {
                handler.post(new OooO0OO(i, bundle));
            } else {
                resultReceiver.OooO00o(i, bundle);
            }
        }
    }

    /* renamed from: android.support.v4.os.ResultReceiver$OooO0OO */
    /* loaded from: classes7.dex */
    public class OooO0OO implements Runnable {
        public final int OooO0Oo;
        public final Bundle OooO0o0;

        public OooO0OO(int i, Bundle bundle) {
            this.OooO0Oo = i;
            this.OooO0o0 = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.OooO00o(this.OooO0Oo, this.OooO0o0);
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.OooO0o = o00Oo0.OooO00o.OooOOoo(parcel.readStrongBinder());
    }

    public void OooO00o(int i, Bundle bundle) {
    }

    public void OooO0O0(int i, Bundle bundle) {
        if (this.OooO0Oo) {
            Handler handler = this.OooO0o0;
            if (handler != null) {
                handler.post(new OooO0OO(i, bundle));
            } else {
                OooO00o(i, bundle);
            }
        } else {
            o00Oo0 o00oo0 = this.OooO0o;
            if (o00oo0 != null) {
                try {
                    o00oo0.OooOOo0(i, bundle);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.OooO0o == null) {
                this.OooO0o = new OooO0O0();
            }
            parcel.writeStrongBinder(this.OooO0o.asBinder());
        }
    }
}
