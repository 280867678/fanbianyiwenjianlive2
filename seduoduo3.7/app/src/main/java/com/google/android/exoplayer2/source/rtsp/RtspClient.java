package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.RtspClient;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.android.exoplayer2.source.rtsp.RtspMediaPeriod;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.source.rtsp.RtspMessageUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;

/* loaded from: classes.dex */
public final class RtspClient implements Closeable {

    /* renamed from: a */
    public final SessionInfoListener f17719a;

    /* renamed from: b */
    public final PlaybackEventListener f17720b;

    /* renamed from: c */
    public final Uri f17721c;
    @Nullable

    /* renamed from: d */
    public final RtspMessageUtil.RtspAuthUserInfo f17722d;

    /* renamed from: e */
    public final String f17723e;
    @Nullable

    /* renamed from: j */
    public String f17728j;
    @Nullable

    /* renamed from: k */
    public KeepAliveMonitor f17729k;
    @Nullable

    /* renamed from: l */
    public RtspAuthenticationInfo f17730l;

    /* renamed from: m */
    public boolean f17731m;

    /* renamed from: n */
    public boolean f17732n;

    /* renamed from: f */
    public final ArrayDeque<RtspMediaPeriod.RtpLoadInfo> f17724f = new ArrayDeque<>();

    /* renamed from: g */
    public final SparseArray<RtspRequest> f17725g = new SparseArray<>();

    /* renamed from: h */
    public final MessageSender f17726h = new MessageSender();

    /* renamed from: o */
    public long f17733o = -9223372036854775807L;

    /* renamed from: i */
    public RtspMessageChannel f17727i = new RtspMessageChannel(new MessageListener());

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class KeepAliveMonitor implements Runnable, Closeable {

        /* renamed from: a */
        public final Handler f17734a = Util.m25365a();

        /* renamed from: b */
        public final long f17735b;

        /* renamed from: c */
        public boolean f17736c;

        public KeepAliveMonitor(long j) {
            this.f17735b = j;
        }

        /* renamed from: a */
        public void m27244a() {
            if (!this.f17736c) {
                this.f17736c = true;
                this.f17734a.postDelayed(this, this.f17735b);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f17736c = false;
            this.f17734a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            RtspClient.this.f17726h.m27230b(RtspClient.this.f17721c, RtspClient.this.f17728j);
            this.f17734a.postDelayed(this, this.f17735b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class MessageListener implements RtspMessageChannel.MessageListener {

        /* renamed from: a */
        public final Handler f17737a = Util.m25365a();

        public MessageListener() {
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        /* renamed from: a */
        public /* synthetic */ void mo27135a(Exception exc) {
            p013c.p017b.p018a.p019a.p040j.p046e.RtspMessageChannel.m35949a(this, exc);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        /* renamed from: a */
        public void mo27134a(final List<String> list) {
            this.f17737a.post(new Runnable() { // from class: c.b.a.a.j.e.c
                @Override // java.lang.Runnable
                public final void run() {
                    RtspClient.MessageListener.this.m27237c(list);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        /* renamed from: a */
        public /* synthetic */ void mo27133a(List<String> list, Exception exc) {
            p013c.p017b.p018a.p019a.p040j.p046e.RtspMessageChannel.m35948a(this, list, exc);
        }

        /* renamed from: b */
        public final void m27237c(List<String> list) {
            RtspSessionTiming rtspSessionTiming;
            ImmutableList<RtspTrackTiming> immutableList;
            RtspResponse b = RtspMessageUtil.m27116b(list);
            String a = b.f17824b.m27226a("cseq");
            Assertions.m25717a(a);
            int parseInt = Integer.parseInt(a);
            RtspRequest rtspRequest = (RtspRequest) RtspClient.this.f17725g.get(parseInt);
            if (rtspRequest != null) {
                RtspClient.this.f17725g.remove(parseInt);
                int i = rtspRequest.f17820b;
                try {
                    int i2 = b.f17823a;
                    if (i2 != 200) {
                        if (i2 == 401 && RtspClient.this.f17722d != null && !RtspClient.this.f17732n) {
                            String a2 = b.f17824b.m27226a("www-authenticate");
                            if (a2 != null) {
                                RtspClient.this.f17730l = RtspMessageUtil.m27110h(a2);
                                RtspClient.this.f17726h.m27236a();
                                RtspClient.this.f17732n = true;
                                return;
                            }
                            throw new ParserException("Missing WWW-Authenticate header in a 401 response.");
                        }
                        RtspClient rtspClient = RtspClient.this;
                        String a3 = RtspMessageUtil.m27123a(i);
                        int i3 = b.f17823a;
                        StringBuilder sb = new StringBuilder(String.valueOf(a3).length() + 12);
                        sb.append(a3);
                        sb.append(" ");
                        sb.append(i3);
                        rtspClient.m27266a(new RtspMediaSource.RtspPlaybackException(sb.toString()));
                        return;
                    }
                    switch (i) {
                        case 1:
                        case 3:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                            return;
                        case 2:
                            m27242a(new RtspDescribeResponse(b.f17823a, SessionDescriptionParser.m27077a(b.f17825c)));
                            return;
                        case 4:
                            m27241a(new RtspOptionsResponse(b.f17823a, RtspMessageUtil.m27112f(b.f17824b.m27226a("public"))));
                            return;
                        case 5:
                            m27243a();
                            return;
                        case 6:
                            String a4 = b.f17824b.m27226a("range");
                            if (a4 == null) {
                                rtspSessionTiming = RtspSessionTiming.f17826a;
                            } else {
                                rtspSessionTiming = RtspSessionTiming.m27106a(a4);
                            }
                            String a5 = b.f17824b.m27226a("rtp-info");
                            if (a5 == null) {
                                immutableList = ImmutableList.m18412o();
                            } else {
                                immutableList = RtspTrackTiming.m27104a(a5);
                            }
                            m27240a(new RtspPlayResponse(b.f17823a, rtspSessionTiming, immutableList));
                            return;
                        case 10:
                            String a6 = b.f17824b.m27226a("session");
                            String a7 = b.f17824b.m27226a("transport");
                            if (a6 == null || a7 == null) {
                                throw new ParserException();
                            }
                            m27239a(new RtspSetupResponse(b.f17823a, RtspMessageUtil.m27111g(a6), a7));
                            return;
                        default:
                            throw new IllegalStateException();
                    }
                } catch (ParserException e) {
                    RtspClient.this.m27266a(new RtspMediaSource.RtspPlaybackException(e));
                }
            }
        }

        /* renamed from: a */
        public final void m27241a(RtspOptionsResponse rtspOptionsResponse) {
            if (RtspClient.this.f17729k == null) {
                if (RtspClient.m27259b(rtspOptionsResponse.f17815b)) {
                    RtspClient.this.f17726h.m27233a(RtspClient.this.f17721c, RtspClient.this.f17728j);
                } else {
                    RtspClient.this.f17719a.mo27175a("DESCRIBE not supported.", (Throwable) null);
                }
            }
        }

        /* renamed from: a */
        public final void m27242a(RtspDescribeResponse rtspDescribeResponse) {
            RtspSessionTiming rtspSessionTiming;
            String str = rtspDescribeResponse.f17741b.f17836a.get("range");
            try {
                SessionInfoListener sessionInfoListener = RtspClient.this.f17719a;
                if (str != null) {
                    rtspSessionTiming = RtspSessionTiming.m27106a(str);
                } else {
                    rtspSessionTiming = RtspSessionTiming.f17826a;
                }
                sessionInfoListener.mo27176a(rtspSessionTiming, RtspClient.m27260b(rtspDescribeResponse.f17741b, RtspClient.this.f17721c));
                RtspClient.this.f17731m = true;
            } catch (ParserException e) {
                RtspClient.this.f17719a.mo27175a("SDP format error.", e);
            }
        }

        /* renamed from: a */
        public final void m27239a(RtspSetupResponse rtspSetupResponse) {
            RtspClient.this.f17728j = rtspSetupResponse.f17831b.f17812a;
            RtspClient.this.m27278a();
        }

        /* renamed from: a */
        public final void m27240a(RtspPlayResponse rtspPlayResponse) {
            if (RtspClient.this.f17729k == null) {
                RtspClient rtspClient = RtspClient.this;
                rtspClient.f17729k = new KeepAliveMonitor(30000L);
                RtspClient.this.f17729k.m27244a();
            }
            RtspClient.this.f17720b.mo27184a(C2980C.m30775a(rtspPlayResponse.f17817b.f17828c), rtspPlayResponse.f17818c);
            RtspClient.this.f17733o = -9223372036854775807L;
        }

        /* renamed from: a */
        public final void m27243a() {
            if (RtspClient.this.f17733o != -9223372036854775807L) {
                RtspClient rtspClient = RtspClient.this;
                rtspClient.m27263b(C2980C.m30773b(rtspClient.f17733o));
            }
        }
    }

    /* loaded from: classes.dex */
    public interface PlaybackEventListener {
        /* renamed from: a */
        void mo27184a(long j, ImmutableList<RtspTrackTiming> immutableList);

        /* renamed from: a */
        void mo27177a(RtspMediaSource.RtspPlaybackException rtspPlaybackException);

        /* renamed from: b */
        void mo27174b();
    }

    /* loaded from: classes.dex */
    public interface SessionInfoListener {
        /* renamed from: a */
        void mo27176a(RtspSessionTiming rtspSessionTiming, ImmutableList<RtspMediaTrack> immutableList);

        /* renamed from: a */
        void mo27175a(String str, @Nullable Throwable th);
    }

    public RtspClient(SessionInfoListener sessionInfoListener, PlaybackEventListener playbackEventListener, String str, Uri uri) {
        this.f17719a = sessionInfoListener;
        this.f17720b = playbackEventListener;
        this.f17721c = RtspMessageUtil.m27118b(uri);
        this.f17722d = RtspMessageUtil.m27122a(uri);
        this.f17723e = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        KeepAliveMonitor keepAliveMonitor = this.f17729k;
        if (keepAliveMonitor != null) {
            keepAliveMonitor.close();
            this.f17729k = null;
            MessageSender messageSender = this.f17726h;
            Uri uri = this.f17721c;
            String str = this.f17728j;
            Assertions.m25717a(str);
            messageSender.m27228d(uri, str);
        }
        this.f17727i.close();
    }

    /* renamed from: c */
    public void m27258c() throws IOException {
        try {
            this.f17727i.m27140b(m27275a(this.f17721c));
            this.f17726h.m27230b(this.f17721c, this.f17728j);
        } catch (IOException e) {
            Util.m25338a((Closeable) this.f17727i);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class MessageSender {

        /* renamed from: a */
        public int f17738a;

        /* renamed from: b */
        public RtspRequest f17739b;

        public MessageSender() {
        }

        /* renamed from: a */
        public void m27233a(Uri uri, @Nullable String str) {
            m27231a(m27235a(2, str, ImmutableMap.m18396j(), uri));
        }

        /* renamed from: b */
        public void m27230b(Uri uri, @Nullable String str) {
            m27231a(m27235a(4, str, ImmutableMap.m18396j(), uri));
        }

        /* renamed from: c */
        public void m27229c(Uri uri, String str) {
            m27231a(m27235a(5, str, ImmutableMap.m18396j(), uri));
        }

        /* renamed from: d */
        public void m27228d(Uri uri, String str) {
            m27231a(m27235a(12, str, ImmutableMap.m18396j(), uri));
        }

        /* renamed from: a */
        public void m27232a(Uri uri, String str, @Nullable String str2) {
            m27231a(m27235a(10, str2, ImmutableMap.m18402a("transport", str), uri));
        }

        /* renamed from: a */
        public void m27234a(Uri uri, long j, String str) {
            m27231a(m27235a(6, str, ImmutableMap.m18402a("range", RtspSessionTiming.m27107a(j)), uri));
        }

        /* renamed from: a */
        public void m27236a() {
            Assertions.m25712b(this.f17739b);
            ImmutableListMultimap<String, String> a = this.f17739b.f17821c.m27227a();
            HashMap hashMap = new HashMap();
            for (String str : a.keySet()) {
                if (!str.equals("cseq") && !str.equals("user-agent") && !str.equals("session") && !str.equals("authorization")) {
                    hashMap.put(str, (String) Iterables.m18298b(a.get((ImmutableListMultimap<String, String>) str)));
                }
            }
            m27231a(m27235a(this.f17739b.f17820b, RtspClient.this.f17728j, hashMap, this.f17739b.f17819a));
        }

        /* renamed from: a */
        public final RtspRequest m27235a(int i, @Nullable String str, Map<String, String> map, Uri uri) {
            RtspHeaders.Builder builder = new RtspHeaders.Builder();
            int i2 = this.f17738a;
            this.f17738a = i2 + 1;
            builder.m27222a("cseq", String.valueOf(i2));
            builder.m27222a("user-agent", RtspClient.this.f17723e);
            if (str != null) {
                builder.m27222a("session", str);
            }
            if (RtspClient.this.f17730l != null) {
                Assertions.m25712b(RtspClient.this.f17722d);
                try {
                    builder.m27222a("authorization", RtspClient.this.f17730l.m27280a(RtspClient.this.f17722d, uri, i));
                } catch (ParserException e) {
                    RtspClient.this.m27266a(new RtspMediaSource.RtspPlaybackException(e));
                }
            }
            builder.m27220a(map);
            return new RtspRequest(uri, i, builder.m27224a(), "");
        }

        /* renamed from: a */
        public final void m27231a(RtspRequest rtspRequest) {
            String a = rtspRequest.f17821c.m27226a("cseq");
            Assertions.m25717a(a);
            int parseInt = Integer.parseInt(a);
            Assertions.m25710b(RtspClient.this.f17725g.get(parseInt) == null);
            RtspClient.this.f17725g.append(parseInt, rtspRequest);
            RtspClient.this.f17727i.m27142a(RtspMessageUtil.m27121a(rtspRequest));
            this.f17739b = rtspRequest;
        }
    }

    /* renamed from: b */
    public void m27263b(long j) {
        MessageSender messageSender = this.f17726h;
        Uri uri = this.f17721c;
        String str = this.f17728j;
        Assertions.m25717a(str);
        messageSender.m27234a(uri, j, str);
    }

    /* renamed from: b */
    public void m27264b() {
        try {
            close();
            this.f17727i = new RtspMessageChannel(new MessageListener());
            this.f17727i.m27140b(m27275a(this.f17721c));
            this.f17728j = null;
            this.f17732n = false;
            this.f17730l = null;
        } catch (IOException e) {
            this.f17720b.mo27177a(new RtspMediaSource.RtspPlaybackException(e));
        }
    }

    /* renamed from: c */
    public void m27256c(List<RtspMediaPeriod.RtpLoadInfo> list) {
        this.f17724f.addAll(list);
        m27278a();
    }

    /* renamed from: a */
    public void m27276a(long j) {
        MessageSender messageSender = this.f17726h;
        Uri uri = this.f17721c;
        String str = this.f17728j;
        Assertions.m25717a(str);
        messageSender.m27229c(uri, str);
        this.f17733o = j;
    }

    /* renamed from: b */
    public static boolean m27259b(List<Integer> list) {
        return list.isEmpty() || list.contains(2);
    }

    /* renamed from: b */
    public static ImmutableList<RtspMediaTrack> m27260b(SessionDescription sessionDescription, Uri uri) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i = 0; i < sessionDescription.f17837b.size(); i++) {
            MediaDescription mediaDescription = sessionDescription.f17837b.get(i);
            if (RtpPayloadFormat.m27284a(mediaDescription)) {
                builder.mo18319a((ImmutableList.Builder) new RtspMediaTrack(mediaDescription, uri));
            }
        }
        return builder.m18411a();
    }

    /* renamed from: a */
    public void m27277a(int i, RtspMessageChannel.InterleavedBinaryDataListener interleavedBinaryDataListener) {
        this.f17727i.m27144a(i, interleavedBinaryDataListener);
    }

    /* renamed from: a */
    public final void m27278a() {
        RtspMediaPeriod.RtpLoadInfo pollFirst = this.f17724f.pollFirst();
        if (pollFirst == null) {
            this.f17720b.mo27174b();
        } else {
            this.f17726h.m27232a(pollFirst.m27172a(), pollFirst.m27169b(), this.f17728j);
        }
    }

    /* renamed from: a */
    public static Socket m27275a(Uri uri) throws IOException {
        Assertions.m25714a(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        SocketFactory socketFactory = SocketFactory.getDefault();
        String host = uri.getHost();
        Assertions.m25717a(host);
        return socketFactory.createSocket(host, port);
    }

    /* renamed from: a */
    public final void m27266a(Throwable th) {
        RtspMediaSource.RtspPlaybackException rtspPlaybackException;
        if (th instanceof RtspMediaSource.RtspPlaybackException) {
            rtspPlaybackException = (RtspMediaSource.RtspPlaybackException) th;
        } else {
            rtspPlaybackException = new RtspMediaSource.RtspPlaybackException(th);
        }
        if (this.f17731m) {
            this.f17720b.mo27177a(rtspPlaybackException);
        } else {
            this.f17719a.mo27175a(Strings.m18959a(th.getMessage()), th);
        }
    }
}
