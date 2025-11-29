package tencent.p216g6;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import tencent.p092c9.ImmutableCollection;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.ImmutableListMultimap;
import tencent.p092c9.ImmutableMap;
import tencent.p092c9.ImmutableSet;
import tencent.p092c9.RegularImmutableMap;
import tencent.p092c9.UnmodifiableIterator;
import tencent.p216g6.RtspHeaders;
import tencent.p216g6.RtspMediaPeriod;
import tencent.p216g6.RtspMessageChannel;
import tencent.p216g6.RtspMessageUtil;
import tencent.p679v4.C;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.q */
/* loaded from: classes.dex */
public final class RtspClient implements Closeable {

    /* renamed from: a */
    public final AbstractC2122f f9771a;

    /* renamed from: b */
    public final AbstractC2121e f9772b;

    /* renamed from: c */
    public final Uri f9773c;

    /* renamed from: d */
    public final RtspMessageUtil.C2138a f9774d;

    /* renamed from: e */
    public final String f9775e;

    /* renamed from: f */
    public final ArrayDeque<RtspMediaPeriod.C2128d> f9776f;

    /* renamed from: g */
    public final SparseArray<RtspRequest> f9777g;

    /* renamed from: h */
    public final C2120d f9778h;

    /* renamed from: i */
    public RtspMessageChannel f9779i;

    /* renamed from: j */
    public String f9780j;

    /* renamed from: k */
    public RunnableC2118b f9781k;

    /* renamed from: l */
    public RtspAuthenticationInfo f9782l;

    /* renamed from: m */
    public boolean f9783m;

    /* renamed from: n */
    public boolean f9784n;

    /* renamed from: o */
    public long f9785o;

    /* compiled from: RtspClient.java */
    /* renamed from: tencent.g6.q$b */
    /* loaded from: classes.dex */
    public final class RunnableC2118b implements Runnable, Closeable {

        /* renamed from: a */
        public final Handler f9786a = C6958m0.m617l();

        /* renamed from: b */
        public boolean f9787b;

        public RunnableC2118b(long j) {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f9787b = false;
            this.f9786a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            RtspClient qVar = RtspClient.this;
            C2120d dVar = qVar.f9778h;
            dVar.m8458c(dVar.m8460a(4, qVar.f9780j, RegularImmutableMap.f6714g, qVar.f9773c));
            this.f9786a.postDelayed(this, UMSysLocationCache.f4302d);
        }
    }

    /* compiled from: RtspClient.java */
    /* renamed from: tencent.g6.q$c */
    /* loaded from: classes.dex */
    public final class C2119c implements RtspMessageChannel.AbstractC2134d {

        /* renamed from: a */
        public final Handler f9788a = C6958m0.m617l();

        public C2119c() {
        }

        /* renamed from: a */
        public final void m8461a(RtspPlayResponse wVar) {
            RtpDataLoadable kVar;
            RtspClient qVar = RtspClient.this;
            if (qVar.f9781k == null) {
                qVar.f9781k = new RunnableC2118b(UMSysLocationCache.f4302d);
                RunnableC2118b bVar = RtspClient.this.f9781k;
                if (!bVar.f9787b) {
                    bVar.f9787b = true;
                    bVar.f9786a.postDelayed(bVar, UMSysLocationCache.f4302d);
                }
            }
            AbstractC2121e eVar = RtspClient.this.f9772b;
            long b = C.m2788b(wVar.f9851a.f9859a);
            ImmutableList<RtspTrackTiming> rVar = wVar.f9852b;
            RtspMediaPeriod.C2126b bVar2 = (RtspMediaPeriod.C2126b) eVar;
            Objects.requireNonNull(bVar2);
            ArrayList arrayList = new ArrayList(rVar.size());
            for (int i = 0; i < rVar.size(); i++) {
                arrayList.add(rVar.get(i).f9863c);
            }
            int i2 = 0;
            while (true) {
                if (i2 < RtspMediaPeriod.this.f9798f.size()) {
                    RtspMediaPeriod.C2128d dVar = RtspMediaPeriod.this.f9798f.get(i2);
                    if (!arrayList.contains(dVar.m8451a())) {
                        RtspMediaPeriod sVar = RtspMediaPeriod.this;
                        String valueOf = String.valueOf(dVar.m8451a());
                        StringBuilder sb = new StringBuilder(valueOf.length() + 40);
                        sb.append("Server did not provide timing for track ");
                        sb.append(valueOf);
                        sVar.f9804l = new RtspMediaSource.C0302b(sb.toString());
                        break;
                    }
                    i2++;
                } else {
                    for (int i3 = 0; i3 < rVar.size(); i3++) {
                        RtspTrackTiming zVar = rVar.get(i3);
                        RtspMediaPeriod sVar2 = RtspMediaPeriod.this;
                        Uri uri = zVar.f9863c;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= sVar2.f9797e.size()) {
                                kVar = null;
                                break;
                            }
                            if (!sVar2.f9797e.get(i4).f9819d) {
                                RtspMediaPeriod.C2128d dVar2 = sVar2.f9797e.get(i4).f9816a;
                                if (dVar2.m8451a().equals(uri)) {
                                    kVar = dVar2.f9814b;
                                    break;
                                }
                            }
                            i4++;
                        }
                        if (kVar != null) {
                            long j = zVar.f9861a;
                            if (j != -9223372036854775807L) {
                                RtpExtractor lVar = kVar.f9724g;
                                Objects.requireNonNull(lVar);
                                if (!lVar.f9735h) {
                                    kVar.f9724g.f9736i = j;
                                }
                            }
                            int i5 = zVar.f9862b;
                            RtpExtractor lVar2 = kVar.f9724g;
                            Objects.requireNonNull(lVar2);
                            if (!lVar2.f9735h) {
                                kVar.f9724g.f9737j = i5;
                            }
                            if (RtspMediaPeriod.this.m8455a()) {
                                long j2 = zVar.f9861a;
                                kVar.f9726i = b;
                                kVar.f9727j = j2;
                            }
                        }
                    }
                    if (RtspMediaPeriod.this.m8455a()) {
                        RtspMediaPeriod.this.f9806n = -9223372036854775807L;
                    }
                }
            }
            RtspClient.this.f9785o = -9223372036854775807L;
        }
    }

    /* compiled from: RtspClient.java */
    /* renamed from: tencent.g6.q$d */
    /* loaded from: classes.dex */
    public final class C2120d {

        /* renamed from: a */
        public int f9789a;

        /* renamed from: b */
        public RtspRequest f9790b;

        public C2120d(C2117a aVar) {
        }

        /* renamed from: a */
        public final RtspRequest m8460a(int i, String str, Map<String, String> map, Uri uri) {
            RtspHeaders.C2124b bVar = new RtspHeaders.C2124b();
            int i2 = this.f9789a;
            this.f9789a = i2 + 1;
            bVar.m8456a("cseq", String.valueOf(i2));
            bVar.m8456a("user-agent", RtspClient.this.f9775e);
            if (str != null) {
                bVar.m8456a(UContent.f3519at, str);
            }
            RtspClient qVar = RtspClient.this;
            if (qVar.f9782l != null) {
                C5817h0.m2418v(qVar.f9774d);
                try {
                    RtspClient qVar2 = RtspClient.this;
                    bVar.m8456a("authorization", qVar2.f9782l.m8468a(qVar2.f9774d, uri, i));
                } catch (ParserException e) {
                    RtspClient.m8463q(RtspClient.this, new RtspMediaSource.C0302b(e));
                }
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bVar.m8456a(entry.getKey(), entry.getValue());
            }
            return new RtspRequest(uri, i, new RtspHeaders(bVar, null), "");
        }

        /* renamed from: b */
        public void m8459b() {
            C5817h0.m2418v(this.f9790b);
            ImmutableListMultimap<String, String> sVar = this.f9790b.f9855c.f9791a;
            HashMap hashMap = new HashMap();
            ImmutableMap<String, ? extends ImmutableCollection<String>> tVar = sVar.f6759d;
            ImmutableSet wVar = tVar.f6749b;
            ImmutableSet wVar2 = wVar;
            if (wVar == null) {
                ImmutableSet c = tVar.mo9409c();
                tVar.f6749b = c;
                wVar2 = c;
            }
            for (String str : wVar2) {
                if (!str.equals("cseq") && !str.equals("user-agent") && !str.equals(UContent.f3519at) && !str.equals("authorization")) {
                    hashMap.put(str, (String) AnimatorSetCompat.m2361T(sVar.m9414g(str)));
                }
            }
            RtspRequest xVar = this.f9790b;
            m8458c(m8460a(xVar.f9854b, RtspClient.this.f9780j, hashMap, xVar.f9853a));
        }

        /* renamed from: c */
        public final void m8458c(RtspRequest xVar) {
            String a = xVar.f9855c.m8457a("cseq");
            Objects.requireNonNull(a);
            int parseInt = Integer.parseInt(a);
            C5817h0.m2426r(RtspClient.this.f9777g.get(parseInt) == null);
            RtspClient.this.f9777g.append(parseInt, xVar);
            RtspMessageChannel uVar = RtspClient.this.f9779i;
            Pattern pattern = RtspMessageUtil.f9840a;
            ImmutableList.C1320a aVar = new ImmutableList.C1320a();
            aVar.m9421b(C6958m0.m615n("%s %s %s", RtspMessageUtil.m8439f(xVar.f9854b), xVar.f9853a, "RTSP/1.0"));
            ImmutableListMultimap<String, String> sVar = xVar.f9855c.f9791a;
            ImmutableMap<String, ? extends ImmutableCollection<String>> tVar = sVar.f6759d;
            ImmutableSet wVar = tVar.f6749b;
            ImmutableSet wVar2 = wVar;
            if (wVar == null) {
                ImmutableSet c = tVar.mo9409c();
                tVar.f6749b = c;
                wVar2 = c;
            }
            UnmodifiableIterator<String> m = wVar2.iterator();
            while (m.hasNext()) {
                String next = m.next();
                ImmutableList<String> g = sVar.m9414g(next);
                for (int i = 0; i < g.size(); i++) {
                    aVar.m9421b(C6958m0.m615n("%s: %s", next, g.get(i)));
                }
            }
            aVar.m9421b("");
            aVar.m9421b(xVar.f9856d);
            final ImmutableList c2 = aVar.m9420c();
            C5817h0.m2418v(uVar.f9828d);
            final RtspMessageChannel.C2137g gVar = uVar.f9828d;
            Objects.requireNonNull(gVar);
            String str = RtspMessageUtil.f9847h;
            Objects.requireNonNull(str);
            Iterator<E> it = c2.iterator();
            StringBuilder sb = new StringBuilder();
            try {
                if (it.hasNext()) {
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                    while (it.hasNext()) {
                        sb.append((CharSequence) str);
                        Object next3 = it.next();
                        Objects.requireNonNull(next3);
                        sb.append(next3 instanceof CharSequence ? (CharSequence) next3 : next3.toString());
                    }
                }
                final byte[] bytes = sb.toString().getBytes(RtspMessageChannel.f9824g);
                gVar.f9839c.post(new Runnable() { // from class: tencent.g6.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        RtspMessageChannel.C2137g gVar2 = RtspMessageChannel.C2137g.this;
                        byte[] bArr = bytes;
                        Objects.requireNonNull(gVar2);
                        try {
                            gVar2.f9837a.write(bArr);
                        } catch (Exception unused) {
                            if (!RtspMessageChannel.this.f9830f) {
                                Objects.requireNonNull(RtspMessageChannel.this.f9825a);
                            }
                        }
                    }
                });
                this.f9790b = xVar;
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* compiled from: RtspClient.java */
    /* renamed from: tencent.g6.q$e */
    /* loaded from: classes.dex */
    public interface AbstractC2121e {
    }

    /* compiled from: RtspClient.java */
    /* renamed from: tencent.g6.q$f */
    /* loaded from: classes.dex */
    public interface AbstractC2122f {
    }

    public RtspClient(AbstractC2122f fVar, AbstractC2121e eVar, String str, Uri uri) {
        Uri uri2;
        RtspMessageUtil.C2138a aVar;
        this.f9771a = fVar;
        this.f9772b = eVar;
        Pattern pattern = RtspMessageUtil.f9840a;
        if (uri.getUserInfo() == null) {
            uri2 = uri;
        } else {
            String authority = uri.getAuthority();
            Objects.requireNonNull(authority);
            C5817h0.m2460f(authority.contains("@"));
            int i = C6958m0.f26345a;
            uri2 = uri.buildUpon().encodedAuthority(authority.split("@", -1)[1]).build();
        }
        this.f9773c = uri2;
        String userInfo = uri.getUserInfo();
        if (userInfo != null && userInfo.contains(":")) {
            int i2 = C6958m0.f26345a;
            String[] split = userInfo.split(":", 2);
            aVar = new RtspMessageUtil.C2138a(split[0], split[1]);
        } else {
            aVar = null;
        }
        this.f9774d = aVar;
        this.f9775e = str;
        this.f9776f = new ArrayDeque<>();
        this.f9777g = new SparseArray<>();
        this.f9778h = new C2120d(null);
        this.f9785o = -9223372036854775807L;
        this.f9779i = new RtspMessageChannel(new C2119c());
    }

    /* renamed from: Q */
    public static Socket m8467Q(Uri uri) {
        C5817h0.m2460f(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        SocketFactory socketFactory = SocketFactory.getDefault();
        String host = uri.getHost();
        Objects.requireNonNull(host);
        return socketFactory.createSocket(host, port);
    }

    /* renamed from: b */
    public static ImmutableList m8464b(SessionDescription a0Var, Uri uri) {
        AnimatorSetCompat.m2334k(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        for (int i2 = 0; i2 < a0Var.f9649b.size(); i2++) {
            MediaDescription iVar = a0Var.f9649b.get(i2);
            String x0 = AnimatorSetCompat.m2307x0(iVar.f9704j.f9715b);
            x0.hashCode();
            char c = 65535;
            boolean z = true;
            switch (x0.hashCode()) {
                case -1922091719:
                    if (x0.equals("MPEG4-GENERIC")) {
                        c = 0;
                        break;
                    }
                    break;
                case 64593:
                    if (x0.equals("AC3")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2194728:
                    if (x0.equals("H264")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                RtspMediaTrack tVar = new RtspMediaTrack(iVar, uri);
                int i3 = i + 1;
                if (objArr.length < i3) {
                    objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i3));
                }
                objArr[i] = tVar;
                i = i3;
            }
        }
        return ImmutableList.m9429p(objArr, i);
    }

    /* renamed from: q */
    public static void m8463q(RtspClient qVar, Throwable th) {
        Objects.requireNonNull(qVar);
        RtspMediaSource.C0302b bVar = (RtspMediaSource.C0302b) th;
        if (qVar.f9783m) {
            RtspMediaPeriod.this.f9804l = bVar;
            return;
        }
        ((RtspMediaPeriod.C2126b) qVar.f9771a).m8453b(AnimatorSetCompat.m2337i0(th.getMessage()), th);
    }

    /* renamed from: S */
    public void m8466S() {
        try {
            this.f9779i.m8448b(m8467Q(this.f9773c));
            C2120d dVar = this.f9778h;
            dVar.m8458c(dVar.m8460a(4, this.f9780j, RegularImmutableMap.f6714g, this.f9773c));
        } catch (IOException e) {
            RtspMessageChannel uVar = this.f9779i;
            int i = C6958m0.f26345a;
            if (uVar != null) {
                try {
                    uVar.close();
                } catch (IOException unused) {
                }
            }
            throw e;
        }
    }

    /* renamed from: T */
    public void m8465T(long j) {
        C2120d dVar = this.f9778h;
        Uri uri = this.f9773c;
        String str = this.f9780j;
        Objects.requireNonNull(str);
        Objects.requireNonNull(dVar);
        RtspSessionTiming yVar = RtspSessionTiming.f9857c;
        String n = C6958m0.m615n("npt=%.3f-", Double.valueOf(j / 1000.0d));
        AnimatorSetCompat.m2336j("range", n);
        dVar.m8458c(dVar.m8460a(6, str, RegularImmutableMap.m9439h(1, new Object[]{"range", n}), uri));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        RunnableC2118b bVar = this.f9781k;
        if (bVar != null) {
            bVar.close();
            this.f9781k = null;
            C2120d dVar = this.f9778h;
            Uri uri = this.f9773c;
            String str = this.f9780j;
            Objects.requireNonNull(str);
            dVar.m8458c(dVar.m8460a(12, str, RegularImmutableMap.f6714g, uri));
        }
        this.f9779i.close();
    }

    /* renamed from: s */
    public final void m8462s() {
        RtspMediaPeriod.C2128d pollFirst = this.f9776f.pollFirst();
        if (pollFirst == null) {
            RtspMediaPeriod.this.f9796d.m8465T(0L);
            return;
        }
        C2120d dVar = this.f9778h;
        Uri a = pollFirst.m8451a();
        C5817h0.m2418v(pollFirst.f9815c);
        String str = pollFirst.f9815c;
        String str2 = this.f9780j;
        Objects.requireNonNull(dVar);
        AnimatorSetCompat.m2336j("transport", str);
        dVar.m8458c(dVar.m8460a(10, str2, RegularImmutableMap.m9439h(1, new Object[]{"transport", str}), a));
    }
}
