package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RtspMessageChannel implements Closeable {

    /* renamed from: a */
    public static final Charset f17786a = Charsets.f24390c;

    /* renamed from: b */
    public final MessageListener f17787b;

    /* renamed from: c */
    public final Loader f17788c = new Loader("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* renamed from: d */
    public final Map<Integer, InterleavedBinaryDataListener> f17789d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e */
    public Sender f17790e;

    /* renamed from: f */
    public Socket f17791f;

    /* renamed from: g */
    public volatile boolean f17792g;

    /* loaded from: classes.dex */
    public interface InterleavedBinaryDataListener {
        /* renamed from: a */
        void mo27075a(byte[] bArr);
    }

    /* loaded from: classes.dex */
    public interface MessageListener {
        /* renamed from: a */
        void mo27135a(Exception exc);

        /* renamed from: a */
        void mo27134a(List<String> list);

        /* renamed from: a */
        void mo27133a(List<String> list, Exception exc);
    }

    public RtspMessageChannel(MessageListener messageListener) {
        this.f17787b = messageListener;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f17792g) {
            try {
                if (this.f17790e != null) {
                    this.f17790e.close();
                }
                this.f17788c.m25928f();
                if (this.f17791f != null) {
                    this.f17791f.close();
                }
            } finally {
                this.f17792g = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class Sender implements Closeable {

        /* renamed from: a */
        public final OutputStream f17799a;

        /* renamed from: b */
        public final HandlerThread f17800b = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");

        /* renamed from: c */
        public final Handler f17801c = new Handler(this.f17800b.getLooper());

        public Sender(OutputStream outputStream) {
            this.f17799a = outputStream;
            this.f17800b.start();
        }

        /* renamed from: a */
        public void m27125a(final List<String> list) {
            final byte[] a = RtspMessageUtil.m27119a(list);
            this.f17801c.post(new Runnable() { // from class: c.b.a.a.j.e.g
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMessageChannel.Sender.this.m27124a(a, list);
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Handler handler = this.f17801c;
            final HandlerThread handlerThread = this.f17800b;
            Objects.requireNonNull(handlerThread);
            handler.post(new Runnable() { // from class: c.b.a.a.j.e.h
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quit();
                }
            });
            try {
                this.f17800b.join();
            } catch (InterruptedException unused) {
                this.f17800b.interrupt();
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m27124a(byte[] bArr, List list) {
            try {
                this.f17799a.write(bArr);
            } catch (Exception e) {
                if (!RtspMessageChannel.this.f17792g) {
                    RtspMessageChannel.this.f17787b.mo27133a(list, e);
                }
            }
        }
    }

    /* renamed from: a */
    public void m27142a(List<String> list) {
        Assertions.m25712b(this.f17790e);
        this.f17790e.m27125a(list);
    }

    /* renamed from: b */
    public void m27140b(Socket socket) throws IOException {
        this.f17791f = socket;
        this.f17790e = new Sender(socket.getOutputStream());
        this.f17788c.m25939a(new Receiver(socket.getInputStream()), new LoaderCallbackImpl(), 0);
    }

    /* loaded from: classes.dex */
    private final class LoaderCallbackImpl implements Loader.Callback<Receiver> {
        public LoaderCallbackImpl() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25429a(Receiver receiver, long j, long j2) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25427a(Receiver receiver, long j, long j2, boolean z) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.LoadErrorAction mo25428a(Receiver receiver, long j, long j2, IOException iOException, int i) {
            if (!RtspMessageChannel.this.f17792g) {
                RtspMessageChannel.this.f17787b.mo27135a(iOException);
            }
            return Loader.f19231c;
        }
    }

    /* loaded from: classes.dex */
    private final class Receiver implements Loader.Loadable {

        /* renamed from: a */
        public final DataInputStream f17796a;

        /* renamed from: b */
        public final MessageParser f17797b = new MessageParser();

        /* renamed from: c */
        public volatile boolean f17798c;

        public Receiver(InputStream inputStream) {
            this.f17796a = new DataInputStream(inputStream);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: a */
        public void mo25426a() throws IOException {
            while (!this.f17798c) {
                byte readByte = this.f17796a.readByte();
                if (readByte == 36) {
                    m27126c();
                } else {
                    m27127a(readByte);
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: b */
        public void mo25425b() {
            this.f17798c = true;
        }

        /* renamed from: c */
        public final void m27126c() throws IOException {
            int readUnsignedByte = this.f17796a.readUnsignedByte();
            int readUnsignedShort = this.f17796a.readUnsignedShort();
            byte[] bArr = new byte[readUnsignedShort];
            this.f17796a.readFully(bArr, 0, readUnsignedShort);
            InterleavedBinaryDataListener interleavedBinaryDataListener = (InterleavedBinaryDataListener) RtspMessageChannel.this.f17789d.get(Integer.valueOf(readUnsignedByte));
            if (interleavedBinaryDataListener != null && !RtspMessageChannel.this.f17792g) {
                interleavedBinaryDataListener.mo27075a(bArr);
            }
        }

        /* renamed from: a */
        public final void m27127a(byte b) throws IOException {
            if (!RtspMessageChannel.this.f17792g) {
                RtspMessageChannel.this.f17787b.mo27134a(this.f17797b.m27131a(b, this.f17796a));
            }
        }
    }

    /* renamed from: a */
    public void m27144a(int i, InterleavedBinaryDataListener interleavedBinaryDataListener) {
        this.f17789d.put(Integer.valueOf(i), interleavedBinaryDataListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MessageParser {

        /* renamed from: a */
        public final List<String> f17793a = new ArrayList();

        /* renamed from: b */
        public int f17794b = 1;

        /* renamed from: c */
        public long f17795c;

        /* renamed from: b */
        public static byte[] m27129b(byte b, DataInputStream dataInputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = {b, dataInputStream.readByte()};
            byteArrayOutputStream.write(bArr);
            while (true) {
                if (bArr[0] == 13 && bArr[1] == 10) {
                    return byteArrayOutputStream.toByteArray();
                }
                bArr[0] = bArr[1];
                bArr[1] = dataInputStream.readByte();
                byteArrayOutputStream.write(bArr[1]);
            }
        }

        /* renamed from: a */
        public ImmutableList<String> m27131a(byte b, DataInputStream dataInputStream) throws IOException {
            ImmutableList<String> b2 = m27128b(m27129b(b, dataInputStream));
            while (b2 == null) {
                if (this.f17794b == 3) {
                    long j = this.f17795c;
                    if (j > 0) {
                        int a = Ints.m17129a(j);
                        Assertions.m25710b(a != -1);
                        byte[] bArr = new byte[a];
                        dataInputStream.readFully(bArr, 0, a);
                        b2 = m27130a(bArr);
                    } else {
                        throw new IllegalStateException("Expects a greater than zero Content-Length.");
                    }
                } else {
                    b2 = m27128b(m27129b(dataInputStream.readByte(), dataInputStream));
                }
            }
            return b2;
        }

        @Nullable
        /* renamed from: b */
        public final ImmutableList<String> m27128b(byte[] bArr) throws ParserException {
            Assertions.m25714a(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
            String str = new String(bArr, 0, bArr.length - 2, RtspMessageChannel.f17786a);
            this.f17793a.add(str);
            int i = this.f17794b;
            if (i != 1) {
                if (i == 2) {
                    long c = RtspMessageUtil.m27115c(str);
                    if (c != -1) {
                        this.f17795c = c;
                    }
                    if (!str.isEmpty()) {
                        return null;
                    }
                    if (this.f17795c > 0) {
                        this.f17794b = 3;
                        return null;
                    }
                    ImmutableList<String> a = ImmutableList.m18421a((Collection) this.f17793a);
                    m27132a();
                    return a;
                }
                throw new IllegalStateException();
            } else if (!RtspMessageUtil.m27117b(str)) {
                return null;
            } else {
                this.f17794b = 2;
                return null;
            }
        }

        /* renamed from: a */
        public final ImmutableList<String> m27130a(byte[] bArr) {
            String str;
            Assertions.m25710b(this.f17794b == 3);
            if (bArr.length <= 0 || bArr[bArr.length - 1] != 10) {
                throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
            }
            if (bArr.length <= 1 || bArr[bArr.length - 2] != 13) {
                str = new String(bArr, 0, bArr.length - 1, RtspMessageChannel.f17786a);
            } else {
                str = new String(bArr, 0, bArr.length - 2, RtspMessageChannel.f17786a);
            }
            this.f17793a.add(str);
            ImmutableList<String> a = ImmutableList.m18421a((Collection) this.f17793a);
            m27132a();
            return a;
        }

        /* renamed from: a */
        public final void m27132a() {
            this.f17793a.clear();
            this.f17794b = 1;
            this.f17795c = 0L;
        }
    }
}
