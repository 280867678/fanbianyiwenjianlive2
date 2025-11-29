package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.p274g.FileDownloadUtils;

/* loaded from: classes2.dex */
public interface BlockCompleteMessage {
    /* renamed from: a */
    MessageSnapshot mo13628a();

    /* loaded from: classes2.dex */
    public static class BlockCompleteMessageImpl extends MessageSnapshot implements BlockCompleteMessage {

        /* renamed from: b */
        private final MessageSnapshot f27501b;

        @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
        /* renamed from: b */
        public byte mo13624b() {
            return (byte) 4;
        }

        public BlockCompleteMessageImpl(MessageSnapshot messageSnapshot) {
            super(messageSnapshot.mo13623c());
            if (messageSnapshot.mo13624b() == -3) {
                this.f27501b = messageSnapshot;
                return;
            }
            throw new IllegalArgumentException(FileDownloadUtils.m13706a("can't create the block complete message for id[%d], status[%d]", Integer.valueOf(messageSnapshot.mo13623c()), Byte.valueOf(messageSnapshot.mo13624b())));
        }

        @Override // com.liulishuo.filedownloader.message.BlockCompleteMessage
        /* renamed from: a */
        public MessageSnapshot mo13628a() {
            return this.f27501b;
        }
    }
}
