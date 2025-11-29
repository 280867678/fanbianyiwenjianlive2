package org.apache.mina.filter.codec.demux;

import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.CumulativeProtocolDecoder;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* loaded from: classes2.dex */
public class DemuxingProtocolDecoder extends CumulativeProtocolDecoder {
    private static final Class<?>[] EMPTY_PARAMS = new Class[0];
    private final AttributeKey STATE = new AttributeKey(getClass(), "state");
    private MessageDecoderFactory[] decoderFactories = new MessageDecoderFactory[0];

    public void addMessageDecoder(Class<? extends MessageDecoder> cls) {
        if (cls != null) {
            try {
                cls.getConstructor(EMPTY_PARAMS);
                boolean z = false;
                if (MessageDecoder.class.isAssignableFrom(cls)) {
                    addMessageDecoder(new DefaultConstructorMessageDecoderFactory(cls));
                    z = true;
                }
                if (!z) {
                    throw new IllegalArgumentException("Unregisterable type: " + cls);
                }
            } catch (NoSuchMethodException unused) {
                throw new IllegalArgumentException("The specified class doesn't have a public default constructor.");
            }
        } else {
            throw new IllegalArgumentException("decoderClass");
        }
    }

    public void addMessageDecoder(MessageDecoder messageDecoder) {
        addMessageDecoder(new SingletonMessageDecoderFactory(messageDecoder));
    }

    public void addMessageDecoder(MessageDecoderFactory messageDecoderFactory) {
        if (messageDecoderFactory != null) {
            MessageDecoderFactory[] messageDecoderFactoryArr = this.decoderFactories;
            MessageDecoderFactory[] messageDecoderFactoryArr2 = new MessageDecoderFactory[messageDecoderFactoryArr.length + 1];
            System.arraycopy(messageDecoderFactoryArr, 0, messageDecoderFactoryArr2, 0, messageDecoderFactoryArr.length);
            messageDecoderFactoryArr2[messageDecoderFactoryArr.length] = messageDecoderFactory;
            this.decoderFactories = messageDecoderFactoryArr2;
            return;
        }
        throw new IllegalArgumentException("factory");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
        if (r5 == r1.length) goto L_0x0068;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
        if (r0.currentDecoder != null) goto L_0x008d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
        r11 = r12.getHexDump();
        r12.position(r12.limit());
        r12 = new org.apache.mina.filter.codec.ProtocolDecoderException("No appropriate message decoder: " + r11);
        r12.setHexdump(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        throw r12;
     */
    /* JADX WARN: Finally extract failed */
    @Override // org.apache.mina.filter.codec.CumulativeProtocolDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean doDecode(org.apache.mina.core.session.IoSession r11, org.apache.mina.core.buffer.IoBuffer r12, org.apache.mina.filter.codec.ProtocolDecoderOutput r13) throws java.lang.Exception {
        /*
            r10 = this;
            org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder$State r0 = r10.getState(r11)
            org.apache.mina.filter.codec.demux.MessageDecoder r1 = org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$200(r0)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x008d
            org.apache.mina.filter.codec.demux.MessageDecoder[] r1 = org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$300(r0)
            int r4 = r1.length
            int r4 = r4 - r2
            r5 = 0
        L_0x0013:
            if (r4 < 0) goto L_0x005e
            r6 = r1[r4]
            int r7 = r12.limit()
            int r8 = r12.position()
            org.apache.mina.filter.codec.demux.MessageDecoderResult r9 = r6.decodable(r11, r12)     // Catch: all -> 0x0056
            r12.position(r8)
            r12.limit(r7)
            org.apache.mina.filter.codec.demux.MessageDecoderResult r7 = org.apache.mina.filter.codec.demux.MessageDecoder.f26399OK
            if (r9 != r7) goto L_0x0031
            org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$202(r0, r6)
            goto L_0x005e
        L_0x0031:
            org.apache.mina.filter.codec.demux.MessageDecoderResult r6 = org.apache.mina.filter.codec.demux.MessageDecoder.NOT_OK
            if (r9 != r6) goto L_0x0038
            int r5 = r5 + 1
            goto L_0x003c
        L_0x0038:
            org.apache.mina.filter.codec.demux.MessageDecoderResult r6 = org.apache.mina.filter.codec.demux.MessageDecoder.NEED_DATA
            if (r9 != r6) goto L_0x003f
        L_0x003c:
            int r4 = r4 + (-1)
            goto L_0x0013
        L_0x003f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "Unexpected decode result (see your decodable()): "
            r12.append(r13)
            r12.append(r9)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x0056:
            r11 = move-exception
            r12.position(r8)
            r12.limit(r7)
            throw r11
        L_0x005e:
            int r1 = r1.length
            if (r5 == r1) goto L_0x0068
            org.apache.mina.filter.codec.demux.MessageDecoder r1 = org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$200(r0)
            if (r1 != 0) goto L_0x008d
            return r3
        L_0x0068:
            java.lang.String r11 = r12.getHexDump()
            int r13 = r12.limit()
            r12.position(r13)
            org.apache.mina.filter.codec.ProtocolDecoderException r12 = new org.apache.mina.filter.codec.ProtocolDecoderException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "No appropriate message decoder: "
            r13.append(r0)
            r13.append(r11)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            r12.setHexdump(r11)
            throw r12
        L_0x008d:
            r1 = 0
            org.apache.mina.filter.codec.demux.MessageDecoder r4 = org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$200(r0)     // Catch: Exception -> 0x00cc
            org.apache.mina.filter.codec.demux.MessageDecoderResult r11 = r4.decode(r11, r12, r13)     // Catch: Exception -> 0x00cc
            org.apache.mina.filter.codec.demux.MessageDecoderResult r12 = org.apache.mina.filter.codec.demux.MessageDecoder.f26399OK     // Catch: Exception -> 0x00cc
            if (r11 != r12) goto L_0x009e
            org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$202(r0, r1)     // Catch: Exception -> 0x00cc
            return r2
        L_0x009e:
            org.apache.mina.filter.codec.demux.MessageDecoderResult r12 = org.apache.mina.filter.codec.demux.MessageDecoder.NEED_DATA     // Catch: Exception -> 0x00cc
            if (r11 != r12) goto L_0x00a3
            return r3
        L_0x00a3:
            org.apache.mina.filter.codec.demux.MessageDecoderResult r12 = org.apache.mina.filter.codec.demux.MessageDecoder.NOT_OK     // Catch: Exception -> 0x00cc
            if (r11 != r12) goto L_0x00b2
            org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$202(r0, r1)     // Catch: Exception -> 0x00cc
            org.apache.mina.filter.codec.ProtocolDecoderException r11 = new org.apache.mina.filter.codec.ProtocolDecoderException     // Catch: Exception -> 0x00cc
            java.lang.String r12 = "Message decoder returned NOT_OK."
            r11.<init>(r12)     // Catch: Exception -> 0x00cc
            throw r11     // Catch: Exception -> 0x00cc
        L_0x00b2:
            org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$202(r0, r1)     // Catch: Exception -> 0x00cc
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException     // Catch: Exception -> 0x00cc
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: Exception -> 0x00cc
            r13.<init>()     // Catch: Exception -> 0x00cc
            java.lang.String r2 = "Unexpected decode result (see your decode()): "
            r13.append(r2)     // Catch: Exception -> 0x00cc
            r13.append(r11)     // Catch: Exception -> 0x00cc
            java.lang.String r11 = r13.toString()     // Catch: Exception -> 0x00cc
            r12.<init>(r11)     // Catch: Exception -> 0x00cc
            throw r12     // Catch: Exception -> 0x00cc
        L_0x00cc:
            r11 = move-exception
            org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.State.access$202(r0, r1)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.mina.filter.codec.demux.DemuxingProtocolDecoder.doDecode(org.apache.mina.core.session.IoSession, org.apache.mina.core.buffer.IoBuffer, org.apache.mina.filter.codec.ProtocolDecoderOutput):boolean");
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoderAdapter, org.apache.mina.filter.codec.ProtocolDecoder
    public void finishDecode(IoSession ioSession, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        super.finishDecode(ioSession, protocolDecoderOutput);
        MessageDecoder messageDecoder = getState(ioSession).currentDecoder;
        if (messageDecoder != null) {
            messageDecoder.finishDecode(ioSession, protocolDecoderOutput);
        }
    }

    @Override // org.apache.mina.filter.codec.CumulativeProtocolDecoder, org.apache.mina.filter.codec.ProtocolDecoderAdapter, org.apache.mina.filter.codec.ProtocolDecoder
    public void dispose(IoSession ioSession) throws Exception {
        super.dispose(ioSession);
        ioSession.removeAttribute(this.STATE);
    }

    private State getState(IoSession ioSession) throws Exception {
        State state = (State) ioSession.getAttribute(this.STATE);
        if (state != null) {
            return state;
        }
        State state2 = new State();
        State state3 = (State) ioSession.setAttributeIfAbsent(this.STATE, state2);
        return state3 != null ? state3 : state2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class State {
        private MessageDecoder currentDecoder;
        private final MessageDecoder[] decoders;

        private State() throws Exception {
            MessageDecoderFactory[] messageDecoderFactoryArr = DemuxingProtocolDecoder.this.decoderFactories;
            this.decoders = new MessageDecoder[messageDecoderFactoryArr.length];
            for (int length = messageDecoderFactoryArr.length - 1; length >= 0; length--) {
                this.decoders[length] = messageDecoderFactoryArr[length].getDecoder();
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class SingletonMessageDecoderFactory implements MessageDecoderFactory {
        private final MessageDecoder decoder;

        private SingletonMessageDecoderFactory(MessageDecoder messageDecoder) {
            if (messageDecoder != null) {
                this.decoder = messageDecoder;
                return;
            }
            throw new IllegalArgumentException("decoder");
        }

        @Override // org.apache.mina.filter.codec.demux.MessageDecoderFactory
        public MessageDecoder getDecoder() {
            return this.decoder;
        }
    }

    /* loaded from: classes2.dex */
    private static class DefaultConstructorMessageDecoderFactory implements MessageDecoderFactory {
        private final Class<?> decoderClass;

        private DefaultConstructorMessageDecoderFactory(Class<?> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("decoderClass");
            } else if (MessageDecoder.class.isAssignableFrom(cls)) {
                this.decoderClass = cls;
            } else {
                throw new IllegalArgumentException("decoderClass is not assignable to MessageDecoder");
            }
        }

        @Override // org.apache.mina.filter.codec.demux.MessageDecoderFactory
        public MessageDecoder getDecoder() throws Exception {
            return (MessageDecoder) this.decoderClass.newInstance();
        }
    }
}
