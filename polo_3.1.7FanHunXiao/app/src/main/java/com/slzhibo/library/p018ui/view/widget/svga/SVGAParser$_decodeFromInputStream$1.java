package com.slzhibo.library.p018ui.view.widget.svga;

import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.p018ui.view.widget.svga.proto.MovieEntity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.C5804c;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: SVGAParser.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$_decodeFromInputStream$1 */
/* loaded from: classes2.dex */
public final class SVGAParser$_decodeFromInputStream$1 implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ SVGAParser f9386b;

    /* renamed from: c */
    public final /* synthetic */ InputStream f9387c;

    /* renamed from: d */
    public final /* synthetic */ String f9388d;

    /* renamed from: e */
    public final /* synthetic */ SVGAParser.AbstractC3036c f9389e;

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$_decodeFromInputStream$1$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC3043a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ byte[] f9390b;

        /* renamed from: c */
        public final /* synthetic */ SVGAParser$_decodeFromInputStream$1 f9391c;

        public RunnableC3043a(byte[] bArr, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
            this.f9390b = bArr;
            this.f9391c = sVGAParser$_decodeFromInputStream$1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File d = SVGACache.f9342c.m13390d(this.f9391c.f9388d);
            File file = d.exists() ^ true ? d : null;
            if (file != null) {
                file.createNewFile();
            }
            new FileOutputStream(d).write(this.f9390b);
        }
    }

    public SVGAParser$_decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.AbstractC3036c cVar) {
        this.f9386b = sVGAParser;
        this.f9387c = inputStream;
        this.f9388d = str;
        this.f9389e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] a;
        byte[] a2;
        int i;
        int i2;
        try {
            try {
                C5804c.f19144a.m2733c("SVGAParser", "Input.binary change to entity");
                a = this.f9386b.m13356a(this.f9387c);
                if (a != null) {
                    SVGAParser.f9365g.m13340a().execute(new RunnableC3043a(a, this));
                    C5804c.f19144a.m2733c("SVGAParser", "Input.inflate start");
                    a2 = this.f9386b.m13349a(a);
                    if (a2 != null) {
                        C5804c.f19144a.m2733c("SVGAParser", "Input.inflate success");
                        MovieEntity decode = MovieEntity.ADAPTER.decode(a2);
                        Intrinsics.m377a((Object) decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                        File file = new File(this.f9388d);
                        i = this.f9386b.f9367b;
                        i2 = this.f9386b.f9368c;
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, file, i, i2);
                        sVGAVideoEntity.m13334a(new C3041x55c91f89(sVGAVideoEntity, this));
                    } else {
                        this.f9386b.m13343d("Input.inflate(bytes) cause exception", this.f9389e);
                    }
                } else {
                    this.f9386b.m13343d("Input.readAsBytes(inputStream) cause exception", this.f9389e);
                }
            } catch (Exception e) {
                this.f9386b.m13352a(e, this.f9389e);
            }
        } finally {
            this.f9387c.close();
        }
    }
}
