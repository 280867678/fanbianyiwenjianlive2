package com.shuyu.gsyvideoplayer.f;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.danikula.videocache.d;
import com.danikula.videocache.i;
import com.danikula.videocache.t.f;
import com.shuyu.gsyvideoplayer.f.b;
import com.shuyu.gsyvideoplayer.k.p;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* compiled from: ProxyCacheManager.java */
/* loaded from: classes2.dex */
public class c implements b, d {
    private static c t0;
    protected i o0;
    protected File p0;
    protected boolean q0;
    private b.a r0;
    protected d s0 = new d();

    public static synchronized c b() {
        c cVar;
        synchronized (c.class) {
            if (t0 == null) {
                t0 = new c();
            }
            cVar = t0;
        }
        return cVar;
    }

    @Override // com.danikula.videocache.d
    public void a(File file, String str, int i) {
        b.a aVar = this.r0;
        if (aVar != null) {
            aVar.a(file, str, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void release() {
        i iVar = this.o0;
        if (iVar != null) {
            try {
                iVar.a(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void a(Context context, tv.danmaku.ijk.media.player.d dVar, String str, Map<String, String> map, File file) {
        d.f9458a.clear();
        if (map != null) {
            d.f9458a.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            i b2 = b(context.getApplicationContext(), file);
            if (b2 != null) {
                String a2 = b2.a(str);
                this.q0 = !a2.startsWith("http");
                if (!this.q0) {
                    b2.a(this, str);
                }
                str = a2;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.q0 = true;
        }
        try {
            dVar.a(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public boolean b(Context context, File file, String str) {
        i b2 = b(context.getApplicationContext(), file);
        if (b2 != null) {
            str = b2.a(str);
        }
        return !str.startsWith("http");
    }

    protected static i b(Context context) {
        i iVar = b().o0;
        if (iVar != null) {
            return iVar;
        }
        c b2 = b();
        i a2 = b().a(context);
        b2.o0 = a2;
        return a2;
    }

    public static i b(Context context, File file) {
        if (file == null) {
            return b(context);
        }
        if (b().p0 == null || b().p0.getAbsolutePath().equals(file.getAbsolutePath())) {
            i iVar = b().o0;
            if (iVar != null) {
                return iVar;
            }
            c b2 = b();
            i a2 = b().a(context, file);
            b2.o0 = a2;
            return a2;
        }
        i iVar2 = b().o0;
        if (iVar2 != null) {
            iVar2.a();
        }
        c b3 = b();
        i a3 = b().a(context, file);
        b3.o0 = a3;
        return a3;
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void a(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            com.shuyu.gsyvideoplayer.k.d.a(new File(p.b(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        String a2 = new f().a(str);
        if (file != null) {
            String str2 = file.getAbsolutePath() + File.separator + a2 + ".download";
            com.shuyu.gsyvideoplayer.k.b.a(str2);
            com.shuyu.gsyvideoplayer.k.b.a(file.getAbsolutePath() + File.separator + a2);
            return;
        }
        String str3 = p.b(context.getApplicationContext()).getAbsolutePath() + File.separator + a2 + ".download";
        com.shuyu.gsyvideoplayer.k.b.a(str3);
        com.shuyu.gsyvideoplayer.k.b.a(p.b(context.getApplicationContext()).getAbsolutePath() + File.separator + a2);
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public boolean a() {
        return this.q0;
    }

    @Override // com.shuyu.gsyvideoplayer.f.b
    public void a(b.a aVar) {
        this.r0 = aVar;
    }

    public i a(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        i.b bVar = new i.b(context);
        bVar.a(file);
        bVar.a(this.s0);
        this.p0 = file;
        return bVar.a();
    }

    public void a(i iVar) {
        this.o0 = iVar;
    }

    public i a(Context context) {
        return new i.b(context.getApplicationContext()).a(this.s0).a();
    }
}
