package com.bumptech.glide.load.p279p;

import android.util.Log;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;
import com.bumptech.glide.p296t.C3924a;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.d */
/* loaded from: classes.dex */
public class C3659d implements AbstractC3689n<File, ByteBuffer> {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.d$a */
    /* loaded from: classes.dex */
    public static final class C3660a implements AbstractC3485d<ByteBuffer> {

        /* renamed from: a */
        private final File f14420a;

        C3660a(File file) {
            this.f14420a = file;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<ByteBuffer> mo12949a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super ByteBuffer> abstractC3486a) {
            try {
                abstractC3486a.mo12966d(C3924a.m17405a(this.f14420a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                abstractC3486a.mo12965c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return EnumC3477a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.d$b */
    /* loaded from: classes.dex */
    public static class C3661b implements AbstractC3691o<File, ByteBuffer> {
        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<File, ByteBuffer> mo13260b(C3697r c3697r) {
            return new C3659d();
        }
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<ByteBuffer> mo13256b(File file, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(file), new C3660a(file));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(File file) {
        return true;
    }
}
