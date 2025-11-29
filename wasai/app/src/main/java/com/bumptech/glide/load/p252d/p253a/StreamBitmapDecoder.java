package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p253a.Downsampler;
import com.bumptech.glide.p241g.ExceptionCatchingInputStream;
import com.bumptech.glide.p241g.MarkEnforcingInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.d.a.v */
/* loaded from: classes.dex */
public class StreamBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    private final Downsampler f14255a;

    /* renamed from: b */
    private final ArrayPool f14256b;

    public StreamBitmapDecoder(Downsampler lVar, ArrayPool bVar) {
        this.f14255a = lVar;
        this.f14256b = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(InputStream inputStream, Options jVar) {
        return this.f14255a.m10656a(inputStream);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo10475a(InputStream inputStream, int i, int i2, Options jVar) throws IOException {
        RecyclableBufferedInputStream sVar;
        boolean z;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            sVar = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            sVar = new RecyclableBufferedInputStream(inputStream, this.f14256b);
            z = true;
        }
        ExceptionCatchingInputStream a = ExceptionCatchingInputStream.m11231a(sVar);
        try {
            return this.f14255a.m10654a(new MarkEnforcingInputStream(a), i, i2, jVar, new C2882a(sVar, a));
        } finally {
            a.m11230b();
            if (z) {
                sVar.m10627b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamBitmapDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.a.v$a */
    /* loaded from: classes.dex */
    public static class C2882a implements Downsampler.AbstractC2879a {

        /* renamed from: a */
        private final RecyclableBufferedInputStream f14257a;

        /* renamed from: b */
        private final ExceptionCatchingInputStream f14258b;

        C2882a(RecyclableBufferedInputStream sVar, ExceptionCatchingInputStream dVar) {
            this.f14257a = sVar;
            this.f14258b = dVar;
        }

        @Override // com.bumptech.glide.load.p252d.p253a.Downsampler.AbstractC2879a
        /* renamed from: a */
        public void mo10621a() {
            this.f14257a.m10629a();
        }

        @Override // com.bumptech.glide.load.p252d.p253a.Downsampler.AbstractC2879a
        /* renamed from: a */
        public void mo10620a(BitmapPool eVar, Bitmap bitmap) throws IOException {
            IOException a = this.f14258b.m11232a();
            if (a != null) {
                if (bitmap != null) {
                    eVar.mo10640a(bitmap);
                }
                throw a;
            }
        }
    }
}
