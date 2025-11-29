package com.bumptech.glide.load.p278p;

import android.util.Log;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p294s.C3941d;
import com.bumptech.glide.p295t.C3942a;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.d */
/* loaded from: classes.dex */
public class C3677d implements AbstractC3707n<File, ByteBuffer> {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.d$a */
    /* loaded from: classes.dex */
    public static final class C3678a implements AbstractC3503d<ByteBuffer> {

        /* renamed from: a */
        private final File f14426a;

        C3678a(File file) {
            this.f14426a = file;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: a */
        public Class<ByteBuffer> mo7547a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: b */
        public void mo7546b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: e */
        public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super ByteBuffer> abstractC3504a) {
            try {
                abstractC3504a.mo13591d(C3942a.m12995a(this.f14426a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                abstractC3504a.mo13592c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public EnumC3495a getDataSource() {
            return EnumC3495a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.d$b */
    /* loaded from: classes.dex */
    public static class C3679b implements AbstractC3709o<File, ByteBuffer> {
        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<File, ByteBuffer> mo7540b(C3715r c3715r) {
            return new C3677d();
        }
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<ByteBuffer> mo7543b(File file, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(file), new C3678a(file));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(File file) {
        return true;
    }
}
