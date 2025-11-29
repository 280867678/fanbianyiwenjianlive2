package tencent.p216g6;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.umeng.analytics.pro.UContent;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p060b9.C1048c;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p092c9.RegularImmutableMap;
import tencent.p216g6.RtspClient;
import tencent.p216g6.RtspHeaders;
import tencent.p216g6.RtspMediaPeriod;
import tencent.p216g6.RtspMessageUtil;
import tencent.p679v4.C;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.Loader;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.u */
/* loaded from: classes.dex */
public final class RtspMessageChannel implements Closeable {

    /* renamed from: g */
    public static final Charset f9824g = C1048c.f5976c;

    /* renamed from: a */
    public final AbstractC2134d f9825a;

    /* renamed from: b */
    public final Loader f9826b = new Loader("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* renamed from: c */
    public final Map<Integer, AbstractC2132b> f9827c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d */
    public C2137g f9828d;

    /* renamed from: e */
    public Socket f9829e;

    /* renamed from: f */
    public volatile boolean f9830f;

    /* compiled from: RtspMessageChannel.java */
    /* renamed from: tencent.g6.u$b */
    /* loaded from: classes.dex */
    public interface AbstractC2132b {
        /* renamed from: l */
        void mo8447l(byte[] bArr);
    }

    /* compiled from: RtspMessageChannel.java */
    /* renamed from: tencent.g6.u$c */
    /* loaded from: classes.dex */
    public final class C2133c implements Loader.AbstractC6143b<C2136f> {
        public C2133c(C2131a aVar) {
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: k */
        public void mo330k(C2136f fVar, long j, long j2, boolean z) {
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: p */
        public Loader.C6144c mo329p(C2136f fVar, long j, long j2, IOException iOException, int i) {
            if (!RtspMessageChannel.this.f9830f) {
                Objects.requireNonNull(RtspMessageChannel.this.f9825a);
            }
            return Loader.f23552e;
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: r */
        public void mo327r(C2136f fVar, long j, long j2) {
        }
    }

    /* compiled from: RtspMessageChannel.java */
    /* renamed from: tencent.g6.u$d */
    /* loaded from: classes.dex */
    public interface AbstractC2134d {
    }

    /* compiled from: RtspMessageChannel.java */
    /* renamed from: tencent.g6.u$e */
    /* loaded from: classes.dex */
    public static final class C2135e {

        /* renamed from: a */
        public final List<String> f9831a = new ArrayList();
        @RtspMessageChannel.MessageParser.ReadingState

        /* renamed from: b */
        public int f9832b = 1;

        /* renamed from: c */
        public long f9833c;

        /* renamed from: b */
        public static byte[] m8445b(byte b, DataInputStream dataInputStream) {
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
        public final ImmutableList<String> m8446a(byte[] bArr) {
            long j;
            boolean z = false;
            C5817h0.m2460f(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
            String str = new String(bArr, 0, bArr.length - 2, RtspMessageChannel.f9824g);
            this.f9831a.add(str);
            int i = this.f9832b;
            if (i == 1) {
                if (RtspMessageUtil.f9840a.matcher(str).matches() || RtspMessageUtil.f9841b.matcher(str).matches()) {
                    z = true;
                }
                if (!z) {
                    return null;
                }
                this.f9832b = 2;
                return null;
            } else if (i == 2) {
                Pattern pattern = RtspMessageUtil.f9840a;
                try {
                    Matcher matcher = RtspMessageUtil.f9842c.matcher(str);
                    if (matcher.find()) {
                        String group = matcher.group(1);
                        Objects.requireNonNull(group);
                        j = Long.parseLong(group);
                    } else {
                        j = -1;
                    }
                    if (j != -1) {
                        this.f9833c = j;
                    }
                    if (!str.isEmpty()) {
                        return null;
                    }
                    if (this.f9833c > 0) {
                        this.f9832b = 3;
                        return null;
                    }
                    ImmutableList<String> r = ImmutableList.m9427r(this.f9831a);
                    this.f9831a.clear();
                    this.f9832b = 1;
                    this.f9833c = 0L;
                    return r;
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    /* compiled from: RtspMessageChannel.java */
    /* renamed from: tencent.g6.u$f */
    /* loaded from: classes.dex */
    public final class C2136f implements Loader.AbstractC6146e {

        /* renamed from: a */
        public final DataInputStream f9834a;

        /* renamed from: b */
        public final C2135e f9835b = new C2135e();

        /* renamed from: c */
        public volatile boolean f9836c;

        public C2136f(InputStream inputStream) {
            this.f9834a = new DataInputStream(inputStream);
        }

        @Override // tencent.p712w6.Loader.AbstractC6146e
        /* renamed from: a */
        public void mo321a() {
            String str;
            while (!this.f9836c) {
                byte readByte = this.f9834a.readByte();
                if (readByte == 36) {
                    int readUnsignedByte = this.f9834a.readUnsignedByte();
                    int readUnsignedShort = this.f9834a.readUnsignedShort();
                    byte[] bArr = new byte[readUnsignedShort];
                    this.f9834a.readFully(bArr, 0, readUnsignedShort);
                    AbstractC2132b bVar = RtspMessageChannel.this.f9827c.get(Integer.valueOf(readUnsignedByte));
                    if (bVar != null && !RtspMessageChannel.this.f9830f) {
                        bVar.mo8447l(bArr);
                    }
                } else if (!RtspMessageChannel.this.f9830f) {
                    AbstractC2134d dVar = RtspMessageChannel.this.f9825a;
                    C2135e eVar = this.f9835b;
                    DataInputStream dataInputStream = this.f9834a;
                    Objects.requireNonNull(eVar);
                    final ImmutableList<String> a = eVar.m8446a(C2135e.m8445b(readByte, dataInputStream));
                    while (a == null) {
                        if (eVar.f9832b == 3) {
                            long j = eVar.f9833c;
                            if (j > 0) {
                                int p = AnimatorSetCompat.m2324p(j);
                                C5817h0.m2426r(p != -1);
                                byte[] bArr2 = new byte[p];
                                dataInputStream.readFully(bArr2, 0, p);
                                C5817h0.m2426r(eVar.f9832b == 3);
                                if (p > 0) {
                                    int i = p - 1;
                                    if (bArr2[i] == 10) {
                                        if (p > 1) {
                                            int i2 = p - 2;
                                            if (bArr2[i2] == 13) {
                                                str = new String(bArr2, 0, i2, RtspMessageChannel.f9824g);
                                                eVar.f9831a.add(str);
                                                a = ImmutableList.m9427r(eVar.f9831a);
                                                eVar.f9831a.clear();
                                                eVar.f9832b = 1;
                                                eVar.f9833c = 0L;
                                            }
                                        }
                                        str = new String(bArr2, 0, i, RtspMessageChannel.f9824g);
                                        eVar.f9831a.add(str);
                                        a = ImmutableList.m9427r(eVar.f9831a);
                                        eVar.f9831a.clear();
                                        eVar.f9832b = 1;
                                        eVar.f9833c = 0L;
                                    }
                                }
                                throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
                            }
                            throw new IllegalStateException("Expects a greater than zero Content-Length.");
                        }
                        a = eVar.m8446a(C2135e.m8445b(dataInputStream.readByte(), dataInputStream));
                    }
                    final RtspClient.C2119c cVar = (RtspClient.C2119c) dVar;
                    cVar.f9788a.post(new Runnable() { // from class: tencent.g6.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            RtspSessionTiming yVar;
                            RtspSessionTiming yVar2;
                            List list;
                            RtspClient.C2119c cVar2 = RtspClient.C2119c.this;
                            List list2 = a;
                            Objects.requireNonNull(cVar2);
                            boolean z = false;
                            Matcher matcher = RtspMessageUtil.f9841b.matcher((CharSequence) list2.get(0));
                            C5817h0.m2460f(matcher.matches());
                            String group = matcher.group(1);
                            Objects.requireNonNull(group);
                            int parseInt = Integer.parseInt(group);
                            int indexOf = list2.indexOf("");
                            C5817h0.m2460f(indexOf > 0);
                            List subList = list2.subList(1, indexOf);
                            RtspHeaders.C2124b bVar2 = new RtspHeaders.C2124b();
                            for (int i3 = 0; i3 < subList.size(); i3++) {
                                String[] S = C6958m0.m634S((String) subList.get(i3), ":\\s?");
                                if (S.length == 2) {
                                    bVar2.m8456a(S[0], S[1]);
                                }
                            }
                            RtspHeaders rVar = new RtspHeaders(bVar2, null);
                            String str2 = RtspMessageUtil.f9847h;
                            Objects.requireNonNull(str2);
                            Iterator it = list2.subList(indexOf + 1, list2.size()).iterator();
                            StringBuilder sb = new StringBuilder();
                            try {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    Objects.requireNonNull(next);
                                    sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                                    while (it.hasNext()) {
                                        sb.append((CharSequence) str2);
                                        Object next2 = it.next();
                                        Objects.requireNonNull(next2);
                                        sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                                    }
                                }
                                String sb2 = sb.toString();
                                String a2 = rVar.m8457a("cseq");
                                Objects.requireNonNull(a2);
                                int parseInt2 = Integer.parseInt(a2);
                                RtspRequest xVar = RtspClient.this.f9777g.get(parseInt2);
                                if (xVar != null) {
                                    RtspClient.this.f9777g.remove(parseInt2);
                                    int i4 = xVar.f9854b;
                                    try {
                                        if (parseInt != 200) {
                                            if (parseInt == 401) {
                                                RtspClient qVar = RtspClient.this;
                                                if (qVar.f9774d != null && !qVar.f9784n) {
                                                    String a3 = rVar.m8457a("www-authenticate");
                                                    if (a3 != null) {
                                                        RtspClient.this.f9782l = RtspMessageUtil.m8440e(a3);
                                                        RtspClient.this.f9778h.m8459b();
                                                        RtspClient.this.f9784n = true;
                                                        return;
                                                    }
                                                    throw new ParserException("Missing WWW-Authenticate header in a 401 response.");
                                                }
                                            }
                                            RtspClient qVar2 = RtspClient.this;
                                            String f = RtspMessageUtil.m8439f(i4);
                                            StringBuilder sb3 = new StringBuilder(f.length() + 12);
                                            sb3.append(f);
                                            sb3.append(" ");
                                            sb3.append(parseInt);
                                            RtspClient.m8463q(qVar2, new RtspMediaSource.C0302b(sb3.toString()));
                                            return;
                                        }
                                        switch (i4) {
                                            case 1:
                                            case 3:
                                            case 7:
                                            case 8:
                                            case 9:
                                            case 11:
                                            case 12:
                                                return;
                                            case 2:
                                                SessionDescription b = SessionDescriptionParser.m8480b(sb2);
                                                String str3 = b.f9648a.get("range");
                                                try {
                                                    RtspClient.AbstractC2122f fVar = RtspClient.this.f9771a;
                                                    if (str3 != null) {
                                                        yVar = RtspSessionTiming.m8438a(str3);
                                                    } else {
                                                        yVar = RtspSessionTiming.f9857c;
                                                    }
                                                    ((RtspMediaPeriod.C2126b) fVar).m8452c(yVar, RtspClient.m8464b(b, RtspClient.this.f9773c));
                                                    RtspClient.this.f9783m = true;
                                                    return;
                                                } catch (ParserException e) {
                                                    ((RtspMediaPeriod.C2126b) RtspClient.this.f9771a).m8453b("SDP format error.", e);
                                                    return;
                                                }
                                            case 4:
                                                ImmutableList r = ImmutableList.m9427r(RtspMessageUtil.m8442c(rVar.m8457a("public")));
                                                if (RtspClient.this.f9781k == null) {
                                                    if (r.isEmpty() || r.contains(2)) {
                                                        z = true;
                                                    }
                                                    if (z) {
                                                        RtspClient qVar3 = RtspClient.this;
                                                        RtspClient.C2120d dVar2 = qVar3.f9778h;
                                                        dVar2.m8458c(dVar2.m8460a(2, qVar3.f9780j, RegularImmutableMap.f6714g, qVar3.f9773c));
                                                        return;
                                                    }
                                                    ((RtspMediaPeriod.C2126b) RtspClient.this.f9771a).m8453b("DESCRIBE not supported.", null);
                                                    return;
                                                }
                                                return;
                                            case 5:
                                                RtspClient qVar4 = RtspClient.this;
                                                long j2 = qVar4.f9785o;
                                                if (j2 != -9223372036854775807L) {
                                                    qVar4.m8465T(C.m2787c(j2));
                                                    return;
                                                }
                                                return;
                                            case 6:
                                                String a4 = rVar.m8457a("range");
                                                if (a4 == null) {
                                                    yVar2 = RtspSessionTiming.f9857c;
                                                } else {
                                                    yVar2 = RtspSessionTiming.m8438a(a4);
                                                }
                                                String a5 = rVar.m8457a("rtp-info");
                                                if (a5 == null) {
                                                    AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
                                                    list = RegularImmutableList.f6711e;
                                                } else {
                                                    list = RtspTrackTiming.m8437a(a5);
                                                }
                                                cVar2.m8461a(new RtspPlayResponse(parseInt, yVar2, list));
                                                return;
                                            case 10:
                                                String a6 = rVar.m8457a(UContent.f3519at);
                                                String a7 = rVar.m8457a("transport");
                                                if (a6 == null || a7 == null) {
                                                    throw new ParserException();
                                                }
                                                RtspMessageUtil.C2139b d = RtspMessageUtil.m8441d(a6);
                                                RtspClient qVar5 = RtspClient.this;
                                                qVar5.f9780j = d.f9850a;
                                                qVar5.m8462s();
                                                return;
                                            default:
                                                throw new IllegalStateException();
                                        }
                                    } catch (ParserException e2) {
                                        RtspClient.m8463q(RtspClient.this, new RtspMediaSource.C0302b(e2));
                                    }
                                }
                            } catch (IOException e3) {
                                throw new AssertionError(e3);
                            }
                        }
                    });
                } else {
                    continue;
                }
            }
        }

        @Override // tencent.p712w6.Loader.AbstractC6146e
        /* renamed from: b */
        public void mo320b() {
            this.f9836c = true;
        }
    }

    /* compiled from: RtspMessageChannel.java */
    /* renamed from: tencent.g6.u$g */
    /* loaded from: classes.dex */
    public final class C2137g implements Closeable {

        /* renamed from: a */
        public final OutputStream f9837a;

        /* renamed from: b */
        public final HandlerThread f9838b;

        /* renamed from: c */
        public final Handler f9839c;

        public C2137g(OutputStream outputStream) {
            this.f9837a = outputStream;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
            this.f9838b = handlerThread;
            handlerThread.start();
            this.f9839c = new Handler(handlerThread.getLooper());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Handler handler = this.f9839c;
            final HandlerThread handlerThread = this.f9838b;
            Objects.requireNonNull(handlerThread);
            handler.post(new Runnable() { // from class: tencent.g6.a
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quit();
                }
            });
            try {
                this.f9838b.join();
            } catch (InterruptedException unused) {
                this.f9838b.interrupt();
            }
        }
    }

    public RtspMessageChannel(AbstractC2134d dVar) {
        this.f9825a = dVar;
    }

    /* renamed from: b */
    public void m8448b(Socket socket) {
        this.f9829e = socket;
        this.f9828d = new C2137g(socket.getOutputStream());
        this.f9826b.m1847h(new C2136f(socket.getInputStream()), new C2133c(null), 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f9830f) {
            try {
                C2137g gVar = this.f9828d;
                if (gVar != null) {
                    gVar.close();
                }
                this.f9826b.m1848g(null);
                Socket socket = this.f9829e;
                if (socket != null) {
                    socket.close();
                }
            } finally {
                this.f9830f = true;
            }
        }
    }
}
