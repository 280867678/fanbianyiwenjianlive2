package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.message.BlockCompleteMessage;
import com.liulishuo.filedownloader.message.LargeMessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.SmallMessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p246c.DownloadStatusCallback;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.io.File;

/* renamed from: com.liulishuo.filedownloader.message.d */
/* loaded from: classes2.dex */
public class MessageSnapshotTaker {
    /* renamed from: a */
    public static MessageSnapshot m11205a(byte b, FileDownloadModel fileDownloadModel) {
        return m11204a(b, fileDownloadModel, (DownloadStatusCallback.C4410a) null);
    }

    /* renamed from: a */
    public static MessageSnapshot m11201a(int i, File file, boolean z) {
        long length = file.length();
        if (length > 2147483647L) {
            if (z) {
                return new LargeMessageSnapshot.CompletedFlowDirectlySnapshot(i, true, length);
            }
            return new LargeMessageSnapshot.CompletedSnapshot(i, true, length);
        } else if (z) {
            return new SmallMessageSnapshot.CompletedFlowDirectlySnapshot(i, true, (int) length);
        } else {
            return new SmallMessageSnapshot.CompletedSnapshot(i, true, (int) length);
        }
    }

    /* renamed from: a */
    public static MessageSnapshot m11203a(int i, long j, long j2, boolean z) {
        if (j2 > 2147483647L) {
            if (z) {
                return new LargeMessageSnapshot.WarnFlowDirectlySnapshot(i, j, j2);
            }
            return new LargeMessageSnapshot.WarnMessageSnapshot(i, j, j2);
        } else if (z) {
            return new SmallMessageSnapshot.WarnFlowDirectlySnapshot(i, (int) j, (int) j2);
        } else {
            return new SmallMessageSnapshot.WarnMessageSnapshot(i, (int) j, (int) j2);
        }
    }

    /* renamed from: a */
    public static MessageSnapshot m11202a(int i, long j, Throwable th) {
        if (j > 2147483647L) {
            return new LargeMessageSnapshot.ErrorMessageSnapshot(i, j, th);
        }
        return new SmallMessageSnapshot.ErrorMessageSnapshot(i, (int) j, th);
    }

    /* renamed from: a */
    public static MessageSnapshot m11200a(BaseDownloadTask aVar) {
        if (aVar.mo11527N()) {
            return new LargeMessageSnapshot.PausedSnapshot(aVar.mo11478k(), aVar.mo11466w(), aVar.mo11463z());
        }
        return new SmallMessageSnapshot.PausedSnapshot(aVar.mo11478k(), aVar.mo11467v(), aVar.mo11464y());
    }

    /* renamed from: a */
    public static MessageSnapshot m11199a(MessageSnapshot messageSnapshot) {
        if (messageSnapshot.mo11222b() == -3) {
            return new BlockCompleteMessage.BlockCompleteMessageImpl(messageSnapshot);
        }
        throw new IllegalStateException(FileDownloadUtils.m11304a("take block completed snapshot, must has already be completed. %d %d", Integer.valueOf(messageSnapshot.mo11221c()), Byte.valueOf(messageSnapshot.mo11222b())));
    }

    /* renamed from: a */
    public static MessageSnapshot m11204a(byte b, FileDownloadModel fileDownloadModel, DownloadStatusCallback.C4410a aVar) {
        IllegalStateException illegalStateException;
        int a = fileDownloadModel.m11187a();
        if (b != -4) {
            switch (b) {
                case -3:
                    if (fileDownloadModel.m11160q()) {
                        return new LargeMessageSnapshot.CompletedSnapshot(a, false, fileDownloadModel.m11169h());
                    }
                    return new SmallMessageSnapshot.CompletedSnapshot(a, false, (int) fileDownloadModel.m11169h());
                case -2:
                case 0:
                case 4:
                default:
                    String a2 = FileDownloadUtils.m11304a("it can't takes a snapshot for the task(%s) when its status is %d,", fileDownloadModel, Byte.valueOf(b));
                    FileDownloadLog.m11334d(MessageSnapshotTaker.class, "it can't takes a snapshot for the task(%s) when its status is %d,", fileDownloadModel, Byte.valueOf(b));
                    if (aVar.m11561b() != null) {
                        illegalStateException = new IllegalStateException(a2, aVar.m11561b());
                    } else {
                        illegalStateException = new IllegalStateException(a2);
                    }
                    if (fileDownloadModel.m11160q()) {
                        return new LargeMessageSnapshot.ErrorMessageSnapshot(a, fileDownloadModel.m11170g(), illegalStateException);
                    }
                    return new SmallMessageSnapshot.ErrorMessageSnapshot(a, (int) fileDownloadModel.m11170g(), illegalStateException);
                case -1:
                    if (fileDownloadModel.m11160q()) {
                        return new LargeMessageSnapshot.ErrorMessageSnapshot(a, fileDownloadModel.m11170g(), aVar.m11561b());
                    }
                    return new SmallMessageSnapshot.ErrorMessageSnapshot(a, (int) fileDownloadModel.m11170g(), aVar.m11561b());
                case 1:
                    if (fileDownloadModel.m11160q()) {
                        return new LargeMessageSnapshot.PendingMessageSnapshot(a, fileDownloadModel.m11170g(), fileDownloadModel.m11169h());
                    }
                    return new SmallMessageSnapshot.PendingMessageSnapshot(a, (int) fileDownloadModel.m11170g(), (int) fileDownloadModel.m11169h());
                case 2:
                    String m = fileDownloadModel.m11165l() ? fileDownloadModel.m11164m() : null;
                    if (fileDownloadModel.m11160q()) {
                        return new LargeMessageSnapshot.ConnectedMessageSnapshot(a, aVar.m11565a(), fileDownloadModel.m11169h(), fileDownloadModel.m11167j(), m);
                    }
                    return new SmallMessageSnapshot.ConnectedMessageSnapshot(a, aVar.m11565a(), (int) fileDownloadModel.m11169h(), fileDownloadModel.m11167j(), m);
                case 3:
                    if (fileDownloadModel.m11160q()) {
                        return new LargeMessageSnapshot.ProgressMessageSnapshot(a, fileDownloadModel.m11170g());
                    }
                    return new SmallMessageSnapshot.ProgressMessageSnapshot(a, (int) fileDownloadModel.m11170g());
                case 5:
                    if (fileDownloadModel.m11160q()) {
                        return new LargeMessageSnapshot.RetryMessageSnapshot(a, fileDownloadModel.m11170g(), aVar.m11561b(), aVar.m11560c());
                    }
                    return new SmallMessageSnapshot.RetryMessageSnapshot(a, (int) fileDownloadModel.m11170g(), aVar.m11561b(), aVar.m11560c());
                case 6:
                    return new MessageSnapshot.StartedMessageSnapshot(a);
            }
        } else {
            throw new IllegalStateException(FileDownloadUtils.m11304a("please use #catchWarn instead %d", Integer.valueOf(a)));
        }
    }
}
