package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.p250g.FileDownloadUtils;

/* loaded from: classes2.dex */
public interface BlockCompleteMessage {
    /* renamed from: a */
    MessageSnapshot mo11226a();

    /* loaded from: classes2.dex */
    public static class BlockCompleteMessageImpl extends MessageSnapshot implements BlockCompleteMessage {

        /* renamed from: b */
        private final MessageSnapshot f25317b;

        @Override // com.liulishuo.filedownloader.message.IMessageSnapshot
        /* renamed from: b */
        public byte mo11222b() {
            return (byte) 4;
        }

        public BlockCompleteMessageImpl(MessageSnapshot messageSnapshot) {
            super(messageSnapshot.mo11221c());
            if (messageSnapshot.mo11222b() == -3) {
                this.f25317b = messageSnapshot;
                return;
            }
            throw new IllegalArgumentException(FileDownloadUtils.m11304a("can't create the block complete message for id[%d], status[%d]", Integer.valueOf(messageSnapshot.mo11221c()), Byte.valueOf(messageSnapshot.mo11222b())));
        }

        @Override // com.liulishuo.filedownloader.message.BlockCompleteMessage
        /* renamed from: a */
        public MessageSnapshot mo11226a() {
            return this.f25317b;
        }
    }
}
