package com.bumptech.glide.load.p283p;

import android.util.Log;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;
import com.bumptech.glide.p300t.C4015a;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.d */
/* loaded from: classes.dex */
public class C3750d implements AbstractC3780n<File, ByteBuffer> {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.d$a */
    /* loaded from: classes.dex */
    public static final class C3751a implements AbstractC3576d<ByteBuffer> {

        /* renamed from: a */
        private final File f14599a;

        C3751a(File file) {
            this.f14599a = file;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<ByteBuffer> mo8356a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super ByteBuffer> abstractC3577a) {
            try {
                abstractC3577a.mo14502d(C4015a.m13906a(this.f14599a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                abstractC3577a.mo14503c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return EnumC3568a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.d$b */
    /* loaded from: classes.dex */
    public static class C3752b implements AbstractC3782o<File, ByteBuffer> {
        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<File, ByteBuffer> mo8349b(C3788r c3788r) {
            return new C3750d();
        }
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<ByteBuffer> mo8352b(File file, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(file), new C3751a(file));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(File file) {
        return true;
    }
}
