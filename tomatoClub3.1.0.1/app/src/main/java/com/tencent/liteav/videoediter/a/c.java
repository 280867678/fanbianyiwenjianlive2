package com.tencent.liteav.videoediter.a;

import android.os.Handler;
import com.tencent.liteav.d.e;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: TXMultiMediaComposer.java */
/* loaded from: classes2.dex */
public class c implements Runnable {
    private a a;
    private Handler b;
    private List<String> c;
    private String d;
    private long e;
    private long f;
    private boolean g;
    private long h;
    private Runnable i;

    /* compiled from: TXMultiMediaComposer.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(float f);

        void a(int i, String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXMultiMediaComposer.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        final /* synthetic */ float a;

        b(float f) {
            this.a = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.a != null) {
                c.this.a.a(this.a);
            }
            c.this.i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXMultiMediaComposer.java */
    /* renamed from: com.tencent.liteav.videoediter.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0142c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;

        RunnableC0142c(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.a != null) {
                c.this.a.a(this.a, this.b);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g) {
            List<String> list = this.c;
            if (list == null || list.size() <= 0) {
                a(-1, "未设置视频源");
                return;
            }
            String str = this.d;
            if (str == null || str.isEmpty()) {
                a(-1, "未设置输出路径");
                return;
            }
            d dVar = new d();
            com.tencent.liteav.videoediter.a.a aVar = new com.tencent.liteav.videoediter.a.a();
            try {
                dVar.a(this.c);
                aVar.a(this.d);
                long c = dVar.c();
                dVar.f();
                com.tencent.liteav.videoediter.a.b bVar = new com.tencent.liteav.videoediter.a.b();
                bVar.a(this.c.get(0));
                if (bVar.a() != null) {
                    aVar.a(bVar.a());
                }
                if (bVar.b() != null) {
                    aVar.b(bVar.b());
                }
                bVar.e();
                int c2 = aVar.c();
                if (c2 < 0) {
                    a(-1, c2 != -8 ? c2 != -7 ? c2 != -6 ? c2 != -5 ? c2 != -4 ? "封装器启动失败" : "创建封装器失败" : "不支持的视频格式" : "封装器AddVideoTrack错误" : "不支持的音频格式" : "封装器AddAudioTrack错误");
                    return;
                }
                dVar.a(this.e);
                e eVar = new e();
                eVar.a(ByteBuffer.allocate(512000));
                do {
                    dVar.a(eVar);
                    if ((eVar.f() & 4) == 0) {
                        if (this.f > 0 && eVar.e() > this.f) {
                            break;
                        } else if (eVar.a().startsWith("video")) {
                            aVar.a(eVar.b(), eVar.o());
                            this.h++;
                            if (this.h >= 50) {
                                a(eVar.o().presentationTimeUs - this.e, this.f < 0 ? c : this.f - this.e);
                                this.h = 0L;
                            }
                        } else {
                            aVar.b(eVar.b(), eVar.o());
                        }
                    }
                    if (!this.g) {
                        break;
                    }
                } while ((eVar.f() & 4) == 0);
                if (aVar.d() < 0) {
                    a(-1, "停止封装器失败");
                } else if (this.g) {
                    a(0, "");
                }
            } catch (IOException e) {
                e.printStackTrace();
                a(-1, "获取数据格式失败");
            } finally {
                dVar.e();
                this.g = false;
            }
        }
    }

    private void a(long j, long j2) {
        if (this.i == null && this.a != null) {
            float f = 1.0f;
            if (j2 > 0 && j <= j2) {
                f = (((float) j) * 1.0f) / ((float) j2);
            }
            this.i = new b(f);
            this.b.post(this.i);
        }
    }

    private void a(int i, String str) {
        this.b.post(new RunnableC0142c(i, str));
    }
}
