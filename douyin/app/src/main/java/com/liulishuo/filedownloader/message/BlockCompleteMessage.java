package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.n0.h;

/* loaded from: classes2.dex */
public interface BlockCompleteMessage {

    /* loaded from: classes2.dex */
    public static class BlockCompleteMessageImpl extends MessageSnapshot implements BlockCompleteMessage {
        private final MessageSnapshot q0;

        public BlockCompleteMessageImpl(MessageSnapshot messageSnapshot) {
            super(messageSnapshot.a());
            if (messageSnapshot.U() == -3) {
                this.q0 = messageSnapshot;
                return;
            }
            throw new IllegalArgumentException(h.a("can't create the block complete message for id[%d], status[%d]", Integer.valueOf(messageSnapshot.a()), Byte.valueOf(messageSnapshot.U())));
        }

        @Override // com.liulishuo.filedownloader.message.MessageSnapshot, com.liulishuo.filedownloader.message.b
        public byte U() {
            return (byte) 4;
        }

        @Override // com.liulishuo.filedownloader.message.BlockCompleteMessage
        public MessageSnapshot m() {
            return this.q0;
        }
    }

    MessageSnapshot m();
}
