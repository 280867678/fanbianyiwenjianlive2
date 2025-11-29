package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import p067e.slzhibo.library.ui.view.widget.svga.utils.log.C5804c;
import p509g.C6223e;
import p509g.p513h.Closeable;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: SVGAParser.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromInputStream$1 */
/* loaded from: classes2.dex */
public final class SVGAParser$decodeFromInputStream$1 implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ SVGAParser f9392b;

    /* renamed from: c */
    public final /* synthetic */ InputStream f9393c;

    /* renamed from: d */
    public final /* synthetic */ String f9394d;

    /* renamed from: e */
    public final /* synthetic */ SVGAParser.AbstractC3036c f9395e;

    /* renamed from: f */
    public final /* synthetic */ boolean f9396f;

    public SVGAParser$decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.AbstractC3036c cVar, boolean z) {
        this.f9392b = sVGAParser;
        this.f9393c = inputStream;
        this.f9394d = str;
        this.f9395e = cVar;
        this.f9396f = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        if (r2 != false) goto L_0x0043;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte[] a;
        byte[] a2;
        int i;
        int i2;
        int i3;
        boolean z;
        try {
            try {
                a = this.f9392b.m13356a(this.f9393c);
                if (a == null) {
                    this.f9392b.m13352a(new Exception("readAsBytes(inputStream) cause exception"), this.f9395e);
                } else if (a.length > 4 && a[0] == 80 && a[1] == 75 && a[2] == 3 && a[3] == 4) {
                    C5804c.f19144a.m2733c("SVGAParser", "decode from zip file");
                    if (SVGACache.f9342c.m13392b(this.f9394d).exists()) {
                        z = p067e.slzhibo.library.ui.view.widget.svga.SVGAParser.f19088b;
                    }
                    i3 = p067e.slzhibo.library.ui.view.widget.svga.SVGAParser.f19087a;
                    synchronized (Integer.valueOf(i3)) {
                        if (!SVGACache.f9342c.m13392b(this.f9394d).exists()) {
                            p067e.slzhibo.library.ui.view.widget.svga.SVGAParser.f19088b = true;
                            C5804c.f19144a.m2733c("SVGAParser", "no cached, prepare to unzip");
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a);
                            this.f9392b.m13355a(byteArrayInputStream, this.f9394d);
                            p067e.slzhibo.library.ui.view.widget.svga.SVGAParser.f19088b = false;
                            C5804c.f19144a.m2733c("SVGAParser", "unzip success");
                            C6223e eVar = C6223e.f20863a;
                            Closeable.m385a(byteArrayInputStream, null);
                        }
                        C6223e eVar2 = C6223e.f20863a;
                    }
                    this.f9392b.m13344c(this.f9394d, this.f9395e);
                } else {
                    C5804c.f19144a.m2733c("SVGAParser", "decode from input stream, inflate start");
                    a2 = this.f9392b.m13349a(a);
                    if (a2 != null) {
                        MovieEntity decode = MovieEntity.ADAPTER.decode(a2);
                        Intrinsics.m377a((Object) decode, "MovieEntity.ADAPTER.decode(it)");
                        File file = new File(this.f9394d);
                        i = this.f9392b.f9367b;
                        i2 = this.f9392b.f9368c;
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, file, i, i2);
                        sVGAVideoEntity.m13334a(new C3042x384fd0b9(sVGAVideoEntity, this));
                    } else {
                        this.f9392b.m13352a(new Exception("inflate(bytes) cause exception"), this.f9395e);
                    }
                }
                if (!this.f9396f) {
                    return;
                }
            } catch (Exception e) {
                this.f9392b.m13352a(e, this.f9395e);
                if (!this.f9396f) {
                    return;
                }
            }
            this.f9393c.close();
        } catch (Throwable th) {
            if (this.f9396f) {
                this.f9393c.close();
            }
            throw th;
        }
    }
}
