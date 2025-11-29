package com.liulishuo.filedownloader.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.message.LargeMessageSnapshot;
import com.liulishuo.filedownloader.message.SmallMessageSnapshot;
import com.liulishuo.filedownloader.n0.h;

/* loaded from: classes2.dex */
public abstract class MessageSnapshot implements com.liulishuo.filedownloader.message.b, Parcelable {
    public static final Parcelable.Creator<MessageSnapshot> CREATOR = new a();
    private final int o0;
    protected boolean p0;

    /* loaded from: classes2.dex */
    public static class NoFieldException extends IllegalStateException {
        NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(h.a("There isn't a field for '%s' in this message %d %d %s", str, Integer.valueOf(messageSnapshot.a()), Byte.valueOf(messageSnapshot.U()), messageSnapshot.getClass().getName()));
        }
    }

    /* loaded from: classes2.dex */
    public static class StartedMessageSnapshot extends MessageSnapshot {
        /* JADX INFO: Access modifiers changed from: package-private */
        public StartedMessageSnapshot(int i) {
            super(i);
        }

        @Override // com.liulishuo.filedownloader.message.MessageSnapshot, com.liulishuo.filedownloader.message.b
        public byte U() {
            return (byte) 6;
        }

        StartedMessageSnapshot(Parcel parcel) {
            super(parcel);
        }
    }

    /* loaded from: classes2.dex */
    static class a implements Parcelable.Creator<MessageSnapshot> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageSnapshot createFromParcel(Parcel parcel) {
            MessageSnapshot messageSnapshot;
            boolean z = parcel.readByte() == 1;
            byte readByte = parcel.readByte();
            if (readByte != -4) {
                if (readByte != -3) {
                    if (readByte != -1) {
                        if (readByte != 1) {
                            if (readByte != 2) {
                                if (readByte != 3) {
                                    if (readByte != 5) {
                                        messageSnapshot = readByte != 6 ? null : new StartedMessageSnapshot(parcel);
                                    } else if (z) {
                                        messageSnapshot = new LargeMessageSnapshot.RetryMessageSnapshot(parcel);
                                    } else {
                                        messageSnapshot = new SmallMessageSnapshot.RetryMessageSnapshot(parcel);
                                    }
                                } else if (z) {
                                    messageSnapshot = new LargeMessageSnapshot.ProgressMessageSnapshot(parcel);
                                } else {
                                    messageSnapshot = new SmallMessageSnapshot.ProgressMessageSnapshot(parcel);
                                }
                            } else if (z) {
                                messageSnapshot = new LargeMessageSnapshot.ConnectedMessageSnapshot(parcel);
                            } else {
                                messageSnapshot = new SmallMessageSnapshot.ConnectedMessageSnapshot(parcel);
                            }
                        } else if (z) {
                            messageSnapshot = new LargeMessageSnapshot.PendingMessageSnapshot(parcel);
                        } else {
                            messageSnapshot = new SmallMessageSnapshot.PendingMessageSnapshot(parcel);
                        }
                    } else if (z) {
                        messageSnapshot = new LargeMessageSnapshot.ErrorMessageSnapshot(parcel);
                    } else {
                        messageSnapshot = new SmallMessageSnapshot.ErrorMessageSnapshot(parcel);
                    }
                } else if (z) {
                    messageSnapshot = new LargeMessageSnapshot.CompletedSnapshot(parcel);
                } else {
                    messageSnapshot = new SmallMessageSnapshot.CompletedSnapshot(parcel);
                }
            } else if (z) {
                messageSnapshot = new LargeMessageSnapshot.WarnMessageSnapshot(parcel);
            } else {
                messageSnapshot = new SmallMessageSnapshot.WarnMessageSnapshot(parcel);
            }
            if (messageSnapshot != null) {
                messageSnapshot.p0 = z;
                return messageSnapshot;
            }
            throw new IllegalStateException("Can't restore the snapshot because unknown status: " + ((int) readByte));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageSnapshot[] newArray(int i) {
            return new MessageSnapshot[i];
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        MessageSnapshot g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshot(int i) {
        this.o0 = i;
    }

    @Override // com.liulishuo.filedownloader.message.b
    public abstract /* synthetic */ byte U();

    @Override // com.liulishuo.filedownloader.message.b
    public int a() {
        return this.o0;
    }

    @Override // com.liulishuo.filedownloader.message.b
    public int b() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public boolean c() {
        throw new NoFieldException("isResuming", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public boolean d() {
        return this.p0;
    }

    public int describeContents() {
        return 0;
    }

    @Override // com.liulishuo.filedownloader.message.b
    public String e() {
        throw new NoFieldException("getEtag", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public int f() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public long h() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public long i() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public boolean j() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public String k() {
        throw new NoFieldException("getFileName", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public int l() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    @Override // com.liulishuo.filedownloader.message.b
    public Throwable n() {
        throw new NoFieldException("getThrowable", this);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.p0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(U());
        parcel.writeInt(this.o0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshot(Parcel parcel) {
        this.o0 = parcel.readInt();
    }
}
