package com.liulishuo.filedownloader.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.message.LargeMessageSnapshot;
import com.liulishuo.filedownloader.message.SmallMessageSnapshot;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;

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
                messageSnapshot.f27514a = z;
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
    protected boolean f27514a;

    /* renamed from: b */
    private final int f27515b;

    /* renamed from: com.liulishuo.filedownloader.message.MessageSnapshot$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4838a {
        /* renamed from: a */
        MessageSnapshot mo13625a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshot(int i) {
        this.f27515b = i;
    }

    @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
    /* renamed from: c */
    public int mo13623c() {
        return this.f27515b;
    }

    /* renamed from: d */
    public Throwable mo13622d() {
        throw new NoFieldException("getThrowable", this);
    }

    /* renamed from: e */
    public int mo13621e() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    /* renamed from: f */
    public boolean mo13620f() {
        throw new NoFieldException("isResuming", this);
    }

    /* renamed from: g */
    public String mo13619g() {
        throw new NoFieldException("getEtag", this);
    }

    /* renamed from: h */
    public long mo13618h() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    /* renamed from: i */
    public long mo13617i() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    /* renamed from: j */
    public int mo13616j() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    /* renamed from: k */
    public int mo13615k() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    /* renamed from: l */
    public boolean mo13614l() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    /* renamed from: n */
    public String mo13612n() {
        throw new NoFieldException("getFileName", this);
    }

    @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
    /* renamed from: m */
    public boolean mo13613m() {
        return this.f27514a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f27514a ? (byte) 1 : (byte) 0);
        parcel.writeByte(mo13624b());
        parcel.writeInt(this.f27515b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageSnapshot(Parcel parcel) {
        this.f27515b = parcel.readInt();
    }

    /* loaded from: classes2.dex */
    public static class NoFieldException extends IllegalStateException {
        NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(FileDownloadUtils.m13706a("There isn't a field for '%s' in this message %d %d %s", str, Integer.valueOf(messageSnapshot.mo13623c()), Byte.valueOf(messageSnapshot.mo13624b()), messageSnapshot.getClass().getName()));
        }
    }

    /* loaded from: classes2.dex */
    public static class StartedMessageSnapshot extends MessageSnapshot {
        @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
        /* renamed from: b */
        public byte mo13624b() {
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
