package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.message.BlockCompleteMessage;
import com.liulishuo.filedownloader.message.LargeMessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.SmallMessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p270c.DownloadStatusCallback;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.io.File;

/* renamed from: com.liulishuo.filedownloader.message.d */
/* loaded from: classes2.dex */
public class MessageSnapshotTaker {
    /* renamed from: a */
    public static MessageSnapshot m13607a(byte b, FileDownloadModel fileDownloadModel) {
        return m13606a(b, fileDownloadModel, (DownloadStatusCallback.C4799a) null);
    }

    /* renamed from: a */
    public static MessageSnapshot m13603a(int i, File file, boolean z) {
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
    public static MessageSnapshot m13605a(int i, long j, long j2, boolean z) {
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
    public static MessageSnapshot m13604a(int i, long j, Throwable th) {
        if (j > 2147483647L) {
            return new LargeMessageSnapshot.ErrorMessageSnapshot(i, j, th);
        }
        return new SmallMessageSnapshot.ErrorMessageSnapshot(i, (int) j, th);
    }

    /* renamed from: a */
    public static MessageSnapshot m13602a(BaseDownloadTask aVar) {
        if (aVar.mo13929N()) {
            return new LargeMessageSnapshot.PausedSnapshot(aVar.mo13880k(), aVar.mo13868w(), aVar.mo13865z());
        }
        return new SmallMessageSnapshot.PausedSnapshot(aVar.mo13880k(), aVar.mo13869v(), aVar.mo13866y());
    }

    /* renamed from: a */
    public static MessageSnapshot m13601a(MessageSnapshot messageSnapshot) {
        if (messageSnapshot.mo13624b() == -3) {
            return new BlockCompleteMessage.BlockCompleteMessageImpl(messageSnapshot);
        }
        throw new IllegalStateException(FileDownloadUtils.m13706a("take block completed snapshot, must has already be completed. %d %d", Integer.valueOf(messageSnapshot.mo13623c()), Byte.valueOf(messageSnapshot.mo13624b())));
    }

    /* renamed from: a */
    public static MessageSnapshot m13606a(byte b, FileDownloadModel fileDownloadModel, DownloadStatusCallback.C4799a aVar) {
        IllegalStateException illegalStateException;
        int a = fileDownloadModel.m13589a();
        if (b != -4) {
            switch (b) {
                case -3:
                    if (fileDownloadModel.m13562q()) {
                        return new LargeMessageSnapshot.CompletedSnapshot(a, false, fileDownloadModel.m13571h());
                    }
                    return new SmallMessageSnapshot.CompletedSnapshot(a, false, (int) fileDownloadModel.m13571h());
                case -2:
                case 0:
                case 4:
                default:
                    String a2 = FileDownloadUtils.m13706a("it can't takes a snapshot for the task(%s) when its status is %d,", fileDownloadModel, Byte.valueOf(b));
                    FileDownloadLog.m13736d(MessageSnapshotTaker.class, "it can't takes a snapshot for the task(%s) when its status is %d,", fileDownloadModel, Byte.valueOf(b));
                    if (aVar.m13963b() != null) {
                        illegalStateException = new IllegalStateException(a2, aVar.m13963b());
                    } else {
                        illegalStateException = new IllegalStateException(a2);
                    }
                    if (fileDownloadModel.m13562q()) {
                        return new LargeMessageSnapshot.ErrorMessageSnapshot(a, fileDownloadModel.m13572g(), illegalStateException);
                    }
                    return new SmallMessageSnapshot.ErrorMessageSnapshot(a, (int) fileDownloadModel.m13572g(), illegalStateException);
                case -1:
                    if (fileDownloadModel.m13562q()) {
                        return new LargeMessageSnapshot.ErrorMessageSnapshot(a, fileDownloadModel.m13572g(), aVar.m13963b());
                    }
                    return new SmallMessageSnapshot.ErrorMessageSnapshot(a, (int) fileDownloadModel.m13572g(), aVar.m13963b());
                case 1:
                    if (fileDownloadModel.m13562q()) {
                        return new LargeMessageSnapshot.PendingMessageSnapshot(a, fileDownloadModel.m13572g(), fileDownloadModel.m13571h());
                    }
                    return new SmallMessageSnapshot.PendingMessageSnapshot(a, (int) fileDownloadModel.m13572g(), (int) fileDownloadModel.m13571h());
                case 2:
                    String m = fileDownloadModel.m13567l() ? fileDownloadModel.m13566m() : null;
                    if (fileDownloadModel.m13562q()) {
                        return new LargeMessageSnapshot.ConnectedMessageSnapshot(a, aVar.m13967a(), fileDownloadModel.m13571h(), fileDownloadModel.m13569j(), m);
                    }
                    return new SmallMessageSnapshot.ConnectedMessageSnapshot(a, aVar.m13967a(), (int) fileDownloadModel.m13571h(), fileDownloadModel.m13569j(), m);
                case 3:
                    if (fileDownloadModel.m13562q()) {
                        return new LargeMessageSnapshot.ProgressMessageSnapshot(a, fileDownloadModel.m13572g());
                    }
                    return new SmallMessageSnapshot.ProgressMessageSnapshot(a, (int) fileDownloadModel.m13572g());
                case 5:
                    if (fileDownloadModel.m13562q()) {
                        return new LargeMessageSnapshot.RetryMessageSnapshot(a, fileDownloadModel.m13572g(), aVar.m13963b(), aVar.m13962c());
                    }
                    return new SmallMessageSnapshot.RetryMessageSnapshot(a, (int) fileDownloadModel.m13572g(), aVar.m13963b(), aVar.m13962c());
                case 6:
                    return new MessageSnapshot.StartedMessageSnapshot(a);
            }
        } else {
            throw new IllegalStateException(FileDownloadUtils.m13706a("please use #catchWarn instead %d", Integer.valueOf(a)));
        }
    }
}
