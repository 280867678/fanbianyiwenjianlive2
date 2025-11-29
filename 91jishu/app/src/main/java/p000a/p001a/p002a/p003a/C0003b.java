package p000a.p001a.p002a.p003a;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import p000a.p001a.p002a.p003a.AbstractC0000a;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: a.a.a.a.b */
/* loaded from: classes.dex */
public class C0003b implements Parcelable {
    public static final Parcelable.Creator<C0003b> CREATOR = new C0004a();

    /* renamed from: a */
    final boolean f1a = false;

    /* renamed from: b */
    final Handler f2b = null;

    /* renamed from: c */
    AbstractC0000a f3c;

    /* renamed from: a.a.a.a.b$a */
    /* loaded from: classes.dex */
    class C0004a implements Parcelable.Creator<C0003b> {
        C0004a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C0003b createFromParcel(Parcel parcel) {
            return new C0003b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C0003b[] newArray(int i) {
            return new C0003b[i];
        }
    }

    /* renamed from: a.a.a.a.b$b */
    /* loaded from: classes.dex */
    class BinderC0005b extends AbstractC0000a.AbstractBinderC0001a {
        BinderC0005b() {
        }

        @Override // p000a.p001a.p002a.p003a.AbstractC0000a
        /* renamed from: b */
        public void mo26558b(int i, Bundle bundle) {
            C0003b c0003b = C0003b.this;
            Handler handler = c0003b.f2b;
            if (handler != null) {
                handler.post(new RunnableC0006c(i, bundle));
            } else {
                c0003b.mo26555l(i, bundle);
            }
        }
    }

    /* renamed from: a.a.a.a.b$c */
    /* loaded from: classes.dex */
    class RunnableC0006c implements Runnable {

        /* renamed from: a */
        final int f5a;

        /* renamed from: b */
        final Bundle f6b;

        RunnableC0006c(int i, Bundle bundle) {
            this.f5a = i;
            this.f6b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0003b.this.mo26555l(this.f5a, this.f6b);
        }
    }

    C0003b(Parcel parcel) {
        this.f3c = AbstractC0000a.AbstractBinderC0001a.m26561c(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: l */
    protected void mo26555l(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.f3c == null) {
                this.f3c = new BinderC0005b();
            }
            parcel.writeStrongBinder(this.f3c.asBinder());
        }
    }
}
