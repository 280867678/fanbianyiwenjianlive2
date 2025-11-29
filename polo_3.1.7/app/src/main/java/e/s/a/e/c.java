package e.s.a.e;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import e.g.a.b;
import e.g.a.g;
import e.g.a.r.f;
import e.s.a.e.b;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: ProxyCacheManager.java */
/* loaded from: classes.dex */
public class c implements b, b {

    /* renamed from: g  reason: collision with root package name */
    public static c f11681g;

    /* renamed from: b  reason: collision with root package name */
    public g f11682b;

    /* renamed from: c  reason: collision with root package name */
    public File f11683c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f11684d;

    /* renamed from: e  reason: collision with root package name */
    public b.a f11685e;

    /* renamed from: f  reason: collision with root package name */
    public d f11686f = new d();

    public static synchronized c a() {
        c cVar;
        synchronized (c.class) {
            if (f11681g == null) {
                f11681g = new c();
            }
            cVar = f11681g;
        }
        return cVar;
    }

    public static g b(Context context) {
        g gVar = a().f11682b;
        if (gVar != null) {
            return gVar;
        }
        c a2 = a();
        g a3 = a().a(context);
        a2.f11682b = a3;
        return a3;
    }

    @Override // e.s.a.e.b
    public boolean cachePreview(Context context, File file, String str) {
        g b2 = b(context.getApplicationContext(), file);
        if (b2 != null) {
            str = b2.d(str);
        }
        return !str.startsWith("http");
    }

    @Override // e.s.a.e.b
    public void clearCache(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        String a2 = new f().a(str);
        if (file != null) {
            String str2 = file.getAbsolutePath() + File.separator + a2 + ".download";
            CommonUtil.deleteFile(str2);
            CommonUtil.deleteFile(file.getAbsolutePath() + File.separator + a2);
            return;
        }
        String str3 = StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath() + File.separator + a2 + ".download";
        CommonUtil.deleteFile(str3);
        CommonUtil.deleteFile(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath() + File.separator + a2);
    }

    @Override // e.s.a.e.b
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        d.f11687a.clear();
        if (map != null) {
            d.f11687a.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            g b2 = b(context.getApplicationContext(), file);
            if (b2 != null) {
                String d2 = b2.d(str);
                this.f11684d = !d2.startsWith("http");
                if (!this.f11684d) {
                    b2.a(this, str);
                }
                str = d2;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f11684d = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.s.a.e.b
    public boolean hadCached() {
        return this.f11684d;
    }

    @Override // e.s.a.e.b
    public void release() {
        g gVar = this.f11682b;
        if (gVar != null) {
            try {
                gVar.a(this);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // e.s.a.e.b
    public void setCacheAvailableListener(b.a aVar) {
        this.f11685e = aVar;
    }

    public static g b(Context context, File file) {
        if (file == null) {
            return b(context);
        }
        if (a().f11683c == null || a().f11683c.getAbsolutePath().equals(file.getAbsolutePath())) {
            g gVar = a().f11682b;
            if (gVar != null) {
                return gVar;
            }
            c a2 = a();
            g a3 = a().a(context, file);
            a2.f11682b = a3;
            return a3;
        }
        g gVar2 = a().f11682b;
        if (gVar2 != null) {
            gVar2.c();
        }
        c a4 = a();
        g a5 = a().a(context, file);
        a4.f11682b = a5;
        return a5;
    }

    @Override // e.g.a.b
    public void a(File file, String str, int i2) {
        b.a aVar = this.f11685e;
        if (aVar != null) {
            aVar.a(file, str, i2);
        }
    }

    public g a(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        g.b bVar = new g.b(context);
        bVar.a(file);
        bVar.a(this.f11686f);
        this.f11683c = file;
        return bVar.a();
    }

    public g a(Context context) {
        g.b bVar = new g.b(context.getApplicationContext());
        bVar.a(this.f11686f);
        return bVar.a();
    }
}
