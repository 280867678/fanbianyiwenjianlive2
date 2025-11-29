package android.support.p025v4.p029c;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.p025v4.p029c.IResultReceiver;

/* renamed from: android.support.v4.c.g */
/* loaded from: classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new Parcelable.Creator<ResultReceiver>() { // from class: android.support.v4.c.g.1
        /* renamed from: a */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        /* renamed from: a */
        public ResultReceiver[] newArray(int i) {
            return new ResultReceiver[i];
        }
    };

    /* renamed from: a */
    final boolean f1896a = false;

    /* renamed from: b */
    final Handler f1897b = null;

    /* renamed from: c */
    IResultReceiver f1898c;

    /* renamed from: a */
    protected void mo24122a(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* compiled from: ResultReceiver.java */
    /* renamed from: android.support.v4.c.g$b */
    /* loaded from: classes.dex */
    class RunnableC0307b implements Runnable {

        /* renamed from: a */
        final int f1900a;

        /* renamed from: b */
        final Bundle f1901b;

        RunnableC0307b(int i, Bundle bundle) {
            this.f1900a = i;
            this.f1901b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.mo24122a(this.f1900a, this.f1901b);
        }
    }

    /* compiled from: ResultReceiver.java */
    /* renamed from: android.support.v4.c.g$a */
    /* loaded from: classes.dex */
    class BinderC0306a extends IResultReceiver.AbstractBinderC0302a {
        BinderC0306a() {
        }

        @Override // android.support.p025v4.p029c.IResultReceiver
        /* renamed from: a */
        public void mo24473a(int i, Bundle bundle) {
            if (ResultReceiver.this.f1897b != null) {
                ResultReceiver.this.f1897b.post(new RunnableC0307b(i, bundle));
            } else {
                ResultReceiver.this.mo24122a(i, bundle);
            }
        }
    }

    /* renamed from: b */
    public void m24476b(int i, Bundle bundle) {
        if (this.f1896a) {
            Handler handler = this.f1897b;
            if (handler != null) {
                handler.post(new RunnableC0307b(i, bundle));
            } else {
                mo24122a(i, bundle);
            }
        } else {
            IResultReceiver cVar = this.f1898c;
            if (cVar != null) {
                try {
                    cVar.mo24473a(i, bundle);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.f1898c == null) {
                this.f1898c = new BinderC0306a();
            }
            parcel.writeStrongBinder(this.f1898c.asBinder());
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f1898c = IResultReceiver.AbstractBinderC0302a.m24478a(parcel.readStrongBinder());
    }
}
