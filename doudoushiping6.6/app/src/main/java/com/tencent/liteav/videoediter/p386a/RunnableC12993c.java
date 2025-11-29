package com.tencent.liteav.videoediter.p386a;

import android.os.Handler;
import com.tencent.liteav.p373d.C12586e;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.tencent.liteav.videoediter.a.c */
/* loaded from: classes5.dex */
public class RunnableC12993c implements Runnable {

    /* renamed from: a */
    private AbstractC12996a f45458a;

    /* renamed from: b */
    private Handler f45459b;

    /* renamed from: c */
    private List<String> f45460c;

    /* renamed from: d */
    private String f45461d;

    /* renamed from: e */
    private long f45462e;

    /* renamed from: f */
    private long f45463f;

    /* renamed from: g */
    private boolean f45464g;

    /* renamed from: h */
    private long f45465h;

    /* renamed from: i */
    private Runnable f45466i;

    /* renamed from: com.tencent.liteav.videoediter.a.c$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12996a {
        /* renamed from: a */
        void m27564a(float f);

        /* renamed from: a */
        void m27563a(int i, String str);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f45464g) {
            List<String> list = this.f45460c;
            if (list == null || list.size() <= 0) {
                m27568a(-1, "未设置视频源");
                return;
            }
            String str = this.f45461d;
            if (str == null || str.isEmpty()) {
                m27568a(-1, "未设置输出路径");
                return;
            }
            C12997d dVar = new C12997d();
            C12990a aVar = new C12990a();
            try {
                dVar.m27560a(this.f45460c);
                aVar.m27587a(this.f45461d);
                long c = dVar.mo27559c();
                dVar.m27557f();
                C12992b bVar = new C12992b();
                bVar.m27572a(this.f45460c.get(0));
                if (bVar.m27573a() != null) {
                    aVar.m27588a(bVar.m27573a());
                }
                if (bVar.m27571b() != null) {
                    aVar.m27583b(bVar.m27571b());
                }
                bVar.mo27558e();
                int c2 = aVar.m27581c();
                if (c2 < 0) {
                    m27568a(-1, c2 != -8 ? c2 != -7 ? c2 != -6 ? c2 != -5 ? c2 != -4 ? "封装器启动失败" : "创建封装器失败" : "不支持的视频格式" : "封装器AddVideoTrack错误" : "不支持的音频格式" : "封装器AddAudioTrack错误");
                    return;
                }
                dVar.mo27562a(this.f45462e);
                C12586e eVar = new C12586e();
                eVar.m29343a(ByteBuffer.allocate(512000));
                do {
                    dVar.mo27561a(eVar);
                    if ((eVar.m29329f() & 4) == 0) {
                        if (this.f45463f > 0 && eVar.m29331e() > this.f45463f) {
                            break;
                        } else if (eVar.m29348a().startsWith("video")) {
                            aVar.m27586a(eVar.m29340b(), eVar.m29312o());
                            this.f45465h++;
                            if (this.f45465h >= 50) {
                                m27567a(eVar.m29312o().presentationTimeUs - this.f45462e, this.f45463f < 0 ? c : this.f45463f - this.f45462e);
                                this.f45465h = 0L;
                            }
                        } else {
                            aVar.m27582b(eVar.m29340b(), eVar.m29312o());
                        }
                    }
                    if (!this.f45464g) {
                        break;
                    }
                } while ((eVar.m29329f() & 4) == 0);
                if (aVar.m27579d() < 0) {
                    m27568a(-1, "停止封装器失败");
                } else if (this.f45464g) {
                    m27568a(0, "");
                }
            } catch (IOException e) {
                e.printStackTrace();
                m27568a(-1, "获取数据格式失败");
            } finally {
                dVar.mo27558e();
                this.f45464g = false;
            }
        }
    }

    /* renamed from: a */
    private void m27567a(long j, long j2) {
        if (this.f45466i == null && this.f45458a != null) {
            final float f = 1.0f;
            if (j2 > 0 && j <= j2) {
                f = (((float) j) * 1.0f) / ((float) j2);
            }
            this.f45466i = new Runnable() { // from class: com.tencent.liteav.videoediter.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (RunnableC12993c.this.f45458a != null) {
                        RunnableC12993c.this.f45458a.m27564a(f);
                    }
                    RunnableC12993c.this.f45466i = null;
                }
            };
            this.f45459b.post(this.f45466i);
        }
    }

    /* renamed from: a */
    private void m27568a(final int i, final String str) {
        this.f45459b.post(new Runnable() { // from class: com.tencent.liteav.videoediter.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                if (RunnableC12993c.this.f45458a != null) {
                    RunnableC12993c.this.f45458a.m27563a(i, str);
                }
            }
        });
    }
}
