package com.kwai.filedownloader.message;

/* loaded from: classes6.dex */
public interface a {

    /* renamed from: com.kwai.filedownloader.message.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0333a extends MessageSnapshot implements a {

        /* renamed from: b  reason: collision with root package name */
        private final MessageSnapshot f3914b;

        public C0333a(MessageSnapshot messageSnapshot) {
            super(messageSnapshot.m());
            if (messageSnapshot.b() == -3) {
                this.f3914b = messageSnapshot;
                return;
            }
            throw new IllegalArgumentException(com.kwai.filedownloader.e.f.a("can't create the block complete message for id[%d], status[%d]", Integer.valueOf(messageSnapshot.m()), Byte.valueOf(messageSnapshot.b())));
        }

        @Override // com.kwai.filedownloader.message.c
        public final byte b() {
            return (byte) 4;
        }

        @Override // com.kwai.filedownloader.message.a
        public final MessageSnapshot o_() {
            return this.f3914b;
        }
    }

    MessageSnapshot o_();
}
