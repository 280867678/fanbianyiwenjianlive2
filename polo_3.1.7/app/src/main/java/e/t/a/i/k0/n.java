package e.t.a.i.k0;

import android.content.Context;
import e.t.a.i.k0.n;
import e.t.a.i.p;
import e.t.a.i.r;
import f.a.a0.e;
import f.a.m;
import f.a.y.b;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: RTCController.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public RtcEngine f13996a;

    /* renamed from: b  reason: collision with root package name */
    public Context f13997b;

    /* renamed from: c  reason: collision with root package name */
    public e.t.a.h.d.n f13998c;

    /* renamed from: f  reason: collision with root package name */
    public b f14001f;

    /* renamed from: g  reason: collision with root package name */
    public b f14002g;

    /* renamed from: d  reason: collision with root package name */
    public List<Integer> f13999d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public int f14000e = -1;

    /* renamed from: h  reason: collision with root package name */
    public IRtcEngineEventHandler f14003h = new a();

    public n(Context context) {
        this.f13997b = context;
    }

    /* compiled from: RTCController.java */
    /* loaded from: classes2.dex */
    public class a extends IRtcEngineEventHandler {
        public a() {
        }

        public /* synthetic */ void a(Long l) throws Exception {
            if (n.this.f14001f != null && n.this.f13998c != null) {
                n.this.f13998c.b();
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onError(int i2) {
            super.onError(i2);
            p.b("rtc  onError ===> err = " + i2);
            if (i2 != 0 && n.this.f13998c != null) {
                n.this.f13998c.a(i2);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String str, int i2, int i3) {
            super.onJoinChannelSuccess(str, i2, i3);
            if (n.this.f13998c != null) {
                n.this.f13998c.a(str);
            }
            if (n.this.f14000e == 1) {
                n.this.f14001f = m.c(60L, TimeUnit.SECONDS, f.a.x.c.a.a()).b(new e() { // from class: e.t.a.i.k0.e
                    @Override // f.a.a0.e
                    public final void accept(Object obj) {
                        n.a.this.a((Long) obj);
                    }
                });
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserJoined(final int i2, int i3) {
            super.onUserJoined(i2, i3);
            if (n.this.f14000e == 1) {
                n.this.c();
                if (n.this.a(i2)) {
                    n.this.b();
                } else {
                    r.a().a(new r.a() { // from class: e.t.a.i.k0.c
                        @Override // e.t.a.i.r.a
                        public final void a() {
                            n.a.this.a(i2);
                        }
                    });
                }
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserOffline(final int i2, int i3) {
            super.onUserOffline(i2, i3);
            if (i3 != 0) {
                if (i3 == 1 && n.this.f14000e == 1) {
                    n.this.f13999d.add(Integer.valueOf(i2));
                    n.this.f14002g = m.c(60L, TimeUnit.SECONDS, f.a.x.c.a.a()).b(new e() { // from class: e.t.a.i.k0.d
                        @Override // f.a.a0.e
                        public final void accept(Object obj) {
                            n.a.this.a(i2, (Long) obj);
                        }
                    });
                }
            } else if (n.this.f13998c != null) {
                n.this.f13998c.b(i2);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onWarning(int i2) {
            super.onWarning(i2);
        }

        public /* synthetic */ void a(int i2) {
            VideoCanvas c2;
            if (n.this.f13998c != null && (c2 = n.this.f13998c.c(i2)) != null && n.this.f13996a != null) {
                n.this.f13996a.setupRemoteVideo(c2);
            }
        }

        public /* synthetic */ void a(int i2, Long l) throws Exception {
            if (n.this.f14002g != null && n.this.f13998c != null) {
                n.this.f13998c.d(i2);
            }
        }
    }

    public final void c() {
        b bVar = this.f14001f;
        if (bVar != null) {
            bVar.dispose();
            this.f14001f = null;
        }
    }

    public void b(boolean z) {
        RtcEngine rtcEngine = this.f13996a;
        if (rtcEngine != null) {
            rtcEngine.muteLocalAudioStream(z);
        }
    }

    public void a(e.t.a.h.d.n nVar) {
        this.f13998c = nVar;
    }

    public void a(final String str, final int i2, final String str2, final String str3, final int i3) {
        m.a(true).a(f.a.f0.b.b()).b(f.a.f0.b.b()).b(new e() { // from class: e.t.a.i.k0.g
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                n.this.a(str, i3, str3, str2, i2, (Boolean) obj);
            }
        });
    }

    public final void b() {
        b bVar = this.f14002g;
        if (bVar != null) {
            bVar.dispose();
            this.f14002g = null;
        }
    }

    public /* synthetic */ void a(String str, int i2, String str2, String str3, int i3, Boolean bool) throws Exception {
        if (this.f13996a == null) {
            try {
                this.f13996a = RtcEngine.create(this.f13997b.getApplicationContext(), str, this.f14003h);
                this.f13996a.setChannelProfile(1);
                this.f13996a.setClientRole(1);
                this.f14000e = i2;
                if (this.f14000e == 1) {
                    this.f13996a.enableVideo();
                    this.f13996a.enableLocalVideo(false);
                } else if (this.f14000e == 2) {
                    this.f13996a.disableVideo();
                }
                if (this.f13996a.joinChannel(str2, str3, "yy", i3) != 0) {
                    this.f13996a.leaveChannel();
                    throw new Exception("ERR_REFUSED");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                e.t.a.h.d.n nVar = this.f13998c;
                if (nVar != null) {
                    nVar.a();
                }
            }
        }
    }

    public void a(boolean z) {
        RtcEngine rtcEngine = this.f13996a;
        if (rtcEngine != null) {
            rtcEngine.muteAllRemoteAudioStreams(z);
            this.f13996a.muteAllRemoteVideoStreams(z);
        }
    }

    public void a() {
        m.a(true).a(f.a.f0.b.b()).b(f.a.f0.b.b()).b(new e() { // from class: e.t.a.i.k0.f
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                n.this.a((Boolean) obj);
            }
        });
    }

    public /* synthetic */ void a(Boolean bool) throws Exception {
        RtcEngine rtcEngine = this.f13996a;
        if (rtcEngine != null) {
            rtcEngine.leaveChannel();
        }
        RtcEngine.destroy();
        this.f13996a = null;
        this.f13998c = null;
    }

    public final boolean a(int i2) {
        List<Integer> list;
        return this.f14002g != null && (list = this.f13999d) != null && !list.isEmpty() && this.f13999d.get(0).intValue() == i2;
    }
}
