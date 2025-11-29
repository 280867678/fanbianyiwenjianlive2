package com.liulishuo.filedownloader.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.message.LargeMessageSnapshot;
import com.liulishuo.filedownloader.message.SmallMessageSnapshot;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;

/* loaded from: classes2.dex */
public abstract class MessageSnapshot implements Parcelable, IMessageSnapshot {
    public static final Parcelable.Creator<MessageSnapshot> CREATOR = new Parcelable.Creator<MessageSnapshot>() { // from class: com.liulishuo.filedownloader.message.MessageSnapshot.1
        /* renamed from: a */
        public MessageSnapshot createFromParcel(Parcel parcel) {
            MessageSnapshot messageSnapshot;
            boolean z = true;
            if (parcel.readByte() != 1) {
                z = false;
            }
            byte readByte = parcel.readByte();
            switch (readByte) {
                case -4:
                    if (!z) {
                        messageSnapshot = new SmallMessageSnapshot.WarnMessageSnapshot(parcel);
                        break;
                    } else {
                        messageSnapshot = new LargeMessageSnapshot.WarnMessageSnapshot(parcel);
                        break;
                    }
                case -3:
                    if (!z) {
                        messageSnapshot = new SmallMessageSnapshot.CompletedSnapshot(parcel);
                        break;
                    } else {
                        messageSnapshot = new LargeMessageSnapshot.CompletedSnapshot(parcel);
                        break;
                    }
                case -2:
                case 0:
                case 4:
                default:
                    messageSnapshot = null;
                    break;
                case -1:
                    if (!z) {
                        messageSnapshot = new SmallMessageSnapshot.ErrorMessageSnapshot(parcel);
                        break;
                    } else {
                        messageSnapshot = new LargeMessageSnapshot.ErrorMessageSnapshot(parcel);
                        break;
                    }
                case 1:
                    if (!z) {
                        messageSnapshot = new SmallMessageSnapshot.PendingMessageSnapshot(parcel);
                        break;
                    } else {
                        messageSnapshot = new LargeMessageSnapshot.PendingMessageSnapshot(parcel);
                        break;
                    }
                case 2:
                    if (!z) {
                        messageSnapshot = new SmallMessageSnapshot.ConnectedMessageSnapshot(parcel);
                        break;
                    } else {
                        messageSnapshot = new LargeMessageSnapshot.ConnectedMessageSnapshot(parcel);
                        break;
                    }
                case 3:
                    if (!z) {
                        messageSnapshot = new SmallMessageSnapshot.ProgressMessageSnapshot(parcel);
                        break;
                    } else {
                        messageSnapshot = new LargeMessageSnapshot.ProgressMessageSnapshot(parcel);
                        break;
                    }
                case 5:
                    if (!z) {
                        messageSnapshot = new SmallMessageSnapshot.RetryMessageSnapshot(parcel);
                        break;
                    } else {
                        messageSnapshot = new LargeMessageSnapshot.RetryMessageSnapshot(parcel);
                        break;
                    }
                case 6:
                    messageSnapshot = new StartedMessageSnapshot(parcel);
                    break;
            }
            if (messageSnapshot != null) {
                messageSnapshot.f25330a = z;
                return messageSnapshot;
            }
            throw new IllegalStateException("Can't restore the snapshot because unknown status: " + ((int) readByte));
        }

        /* renamed from: a */
        public MessageSnapshot[] newArray(int i) {
            return new MessageSnapshot[i];
        }
    };

    /* renamed from: a */
    protected boolean f25330a;

    /* renamed from: b */
    private final int f25331b;

    /* renamed from: com.liulishuo.filedownloader.message.MessageSnapshot$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4449a {
        /* renamed from: a */
        MessageSnapshot mo11223a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshot(int i) {
        this.f25331b = i;
    }

    @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
    /* renamed from: c */
    public int mo11221c() {
        return this.f25331b;
    }

    /* renamed from: d */
    public Throwable mo11220d() {
        throw new NoFieldException("getThrowable", this);
    }

    /* renamed from: e */
    public int mo11219e() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    /* renamed from: f */
    public boolean mo11218f() {
        throw new NoFieldException("isResuming", this);
    }

    /* renamed from: g */
    public String mo11217g() {
        throw new NoFieldException("getEtag", this);
    }

    /* renamed from: h */
    public long mo11216h() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    /* renamed from: i */
    public long mo11215i() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    /* renamed from: j */
    public int mo11214j() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    /* renamed from: k */
    public int mo11213k() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    /* renamed from: l */
    public boolean mo11212l() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    /* renamed from: n */
    public String mo11210n() {
        throw new NoFieldException("getFileName", this);
    }

    @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
    /* renamed from: m */
    public boolean mo11211m() {
        return this.f25330a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f25330a ? (byte) 1 : (byte) 0);
        parcel.writeByte(mo11222b());
        parcel.writeInt(this.f25331b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshot(Parcel parcel) {
        this.f25331b = parcel.readInt();
    }

    /* loaded from: classes2.dex */
    public static class NoFieldException extends IllegalStateException {
        NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(FileDownloadUtils.m11304a("There isn't a field for '%s' in this message %d %d %s", str, Integer.valueOf(messageSnapshot.mo11221c()), Byte.valueOf(messageSnapshot.mo11222b()), messageSnapshot.getClass().getName()));
        }
    }

    /* loaded from: classes2.dex */
    public static class StartedMessageSnapshot extends MessageSnapshot {
        @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
        /* renamed from: b */
        public byte mo11222b() {
            return (byte) 6;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public StartedMessageSnapshot(int i) {
            super(i);
        }

        StartedMessageSnapshot(Parcel parcel) {
            super(parcel);
        }
    }
}
