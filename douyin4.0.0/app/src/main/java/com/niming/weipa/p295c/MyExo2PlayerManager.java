package com.niming.weipa.p295c;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.blankj.utilcode.util.LogUtils;
import com.google.android.exoplayer2.video.DummySurface;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.shuyu.gsyvideoplayer.p321b.ICacheManager;
import com.shuyu.gsyvideoplayer.p323d.GSYModel;
import com.shuyu.gsyvideoplayer.p323d.VideoOptionModel;
import com.shuyu.gsyvideoplayer.p324e.IPlayerManager;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.niming.weipa.c.c */
/* loaded from: classes2.dex */
public class MyExo2PlayerManager implements IPlayerManager {

    /* renamed from: a */
    private MyIjkExo2MediaPlayer f29206a;

    /* renamed from: b */
    private Surface f29207b;

    /* renamed from: c */
    private DummySurface f29208c;

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: b */
    public void mo392b(float f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: p */
    public boolean mo378p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public IMediaPlayer mo399a() {
        return this.f29206a;
    }

    /* renamed from: q */
    private static String m11366q() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.SysBean sys;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (sys = config.getSys()) == null) {
            return "http://www.qq.com";
        }
        LogUtils.m31413b("getRequest_referer = " + sys.getRequest_referer());
        return TextUtils.isEmpty(sys.getRequest_referer()) ? "http://www.qq.com" : sys.getRequest_referer();
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo396a(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar) {
        this.f29206a = new MyIjkExo2MediaPlayer(context);
        this.f29206a.mo136c(3);
        boolean z = false;
        if (this.f29208c == null) {
            this.f29208c = DummySurface.m22688a(context, false);
        }
        GSYModel aVar = (GSYModel) message.obj;
        Map<String, String> b = aVar.m5572b();
        b.put("referer", m11366q());
        aVar.m5574a(b);
        try {
            this.f29206a.mo133d(aVar.m5570c());
            MyIjkExo2MediaPlayer fVar = this.f29206a;
            if (aVar.m5572b() != null && aVar.m5572b().size() > 0) {
                z = true;
            }
            fVar.m11345g(z);
            if (!aVar.m5568e() || bVar == null) {
                this.f29206a.m11344h(aVar.m5568e());
                this.f29206a.m11347a(aVar.m5567f());
                this.f29206a.mo150a(context, Uri.parse(aVar.m5578a()), aVar.m5572b());
            } else {
                bVar.mo374a(context, this.f29206a, aVar.m5578a(), aVar.m5572b(), aVar.m5567f());
            }
            if (aVar.m5569d() != 1.0f && aVar.m5569d() > 0.0f) {
                this.f29206a.m11349a(aVar.m5569d(), 1.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo395a(Message message) {
        if (this.f29206a != null) {
            if (message.obj == null) {
                this.f29206a.mo109a(this.f29208c);
                return;
            }
            Surface surface = (Surface) message.obj;
            this.f29207b = surface;
            this.f29206a.mo109a(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo398a(float f, boolean z) {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            try {
                fVar.m11349a(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo394a(boolean z) {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar == null) {
            return;
        }
        if (z) {
            fVar.setVolume(0.0f, 0.0f);
        } else {
            fVar.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: b */
    public void mo393b() {
        Surface surface = this.f29207b;
        if (surface != null) {
            surface.release();
            this.f29207b = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: c */
    public void mo391c() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            fVar.mo109a((Surface) null);
            this.f29206a.mo105p();
        }
        DummySurface dummySurface = this.f29208c;
        if (dummySurface != null) {
            dummySurface.release();
            this.f29208c = null;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: d */
    public int mo390d() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.m11336x();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: e */
    public long mo389e() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: f */
    public void mo388f() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            fVar.mo134d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: g */
    public void mo387g() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            fVar.mo132e();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: h */
    public void mo386h() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            fVar.mo130f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: i */
    public int mo385i() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.mo127h();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: j */
    public int mo384j() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.mo126i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: k */
    public boolean mo383k() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.isPlaying();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: a */
    public void mo397a(long j) {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            fVar.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: l */
    public long mo382l() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: m */
    public long mo381m() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: n */
    public int mo380n() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.mo125j();
        }
        return 1;
    }

    @Override // com.shuyu.gsyvideoplayer.p324e.IPlayerManager
    /* renamed from: o */
    public int mo379o() {
        MyIjkExo2MediaPlayer fVar = this.f29206a;
        if (fVar != null) {
            return fVar.mo124k();
        }
        return 1;
    }
}
