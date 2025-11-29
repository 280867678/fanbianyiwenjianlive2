package com.kwai.filedownloader.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.kwai.filedownloader.message.d;
import com.kwai.filedownloader.message.h;

/* loaded from: classes6.dex */
public abstract class MessageSnapshot implements Parcelable, c {
    public static final Parcelable.Creator<MessageSnapshot> CREATOR = new Parcelable.Creator<MessageSnapshot>() { // from class: com.kwai.filedownloader.message.MessageSnapshot.1
        /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static MessageSnapshot a(Parcel parcel) {
            MessageSnapshot jVar;
            MessageSnapshot messageSnapshot;
            boolean z = parcel.readByte() == 1;
            byte readByte = parcel.readByte();
            if (readByte == -4) {
                jVar = z ? new d.j(parcel) : new h.j(parcel);
            } else if (readByte == -3) {
                jVar = z ? new d.b(parcel) : new h.b(parcel);
            } else if (readByte == -1) {
                jVar = z ? new d.C0334d(parcel) : new h.d(parcel);
            } else if (readByte == 1) {
                jVar = z ? new d.f(parcel) : new h.f(parcel);
            } else if (readByte == 2) {
                jVar = z ? new d.c(parcel) : new h.c(parcel);
            } else if (readByte == 3) {
                jVar = z ? new d.g(parcel) : new h.g(parcel);
            } else if (readByte == 5) {
                jVar = z ? new d.h(parcel) : new h.C0335h(parcel);
            } else if (readByte != 6) {
                messageSnapshot = null;
                if (messageSnapshot == null) {
                    messageSnapshot.f3912a = z;
                    return messageSnapshot;
                }
                throw new IllegalStateException("Can't restore the snapshot because unknown status: " + ((int) readByte));
            } else {
                jVar = new b(parcel);
            }
            messageSnapshot = jVar;
            if (messageSnapshot == null) {
            }
        }

        private static MessageSnapshot[] a(int i) {
            return new MessageSnapshot[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MessageSnapshot createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MessageSnapshot[] newArray(int i) {
            return a(i);
        }
    };

    /* renamed from: a */
    protected boolean f3912a;

    /* renamed from: b */
    private final int f3913b;

    /* loaded from: classes6.dex */
    public static class NoFieldException extends IllegalStateException {
        NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(com.kwai.filedownloader.e.f.a("There isn't a field for '%s' in this message %d %d %s", str, Integer.valueOf(messageSnapshot.m()), Byte.valueOf(messageSnapshot.b()), messageSnapshot.getClass().getName()));
        }
    }

    /* loaded from: classes6.dex */
    public interface a {
        MessageSnapshot l();
    }

    /* loaded from: classes6.dex */
    public static class b extends MessageSnapshot {
        public b(int i) {
            super(i);
        }

        b(Parcel parcel) {
            super(parcel);
        }

        @Override // com.kwai.filedownloader.message.c
        public final byte b() {
            return (byte) 6;
        }
    }

    public MessageSnapshot(int i) {
        this.f3913b = i;
    }

    public MessageSnapshot(Parcel parcel) {
        this.f3913b = parcel.readInt();
    }

    public int a() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    public int c() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    public long d() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    public String f() {
        throw new NoFieldException("getFileName", this);
    }

    public boolean g() {
        throw new NoFieldException("isResuming", this);
    }

    public String h() {
        throw new NoFieldException("getEtag", this);
    }

    public long i() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    public Throwable j() {
        throw new NoFieldException("getThrowable", this);
    }

    public int k() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    public final int m() {
        return this.f3913b;
    }

    public final boolean n() {
        return this.f3912a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f3912a ? (byte) 1 : (byte) 0);
        parcel.writeByte(b());
        parcel.writeInt(this.f3913b);
    }
}
