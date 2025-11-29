package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.google.android.exoplayer2.util.c50;
import com.google.android.exoplayer2.util.w50;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.util.u */
/* loaded from: classes3.dex */
public class C1911u implements ModelLoader<String, ByteBuffer> {
    public final c50.OooO00o OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.u$OooO00o */
    /* loaded from: classes3.dex */
    public static class OooO00o implements ModelLoaderFactory<String, ByteBuffer> {
        public static volatile c50.OooO00o OooO0O0;
        public final c50.OooO00o OooO00o;

        public OooO00o() {
            this(OooO00o());
        }

        public static c50.OooO00o OooO00o() {
            if (OooO0O0 == null) {
                synchronized (OooO00o.class) {
                    if (OooO0O0 == null) {
                        OooO0O0 = new w50.OooO0O0().OooO0O0();
                    }
                }
            }
            return OooO0O0;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader<String, ByteBuffer> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new C1911u(this.OooO00o);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        public OooO00o(c50.OooO00o oooO00o) {
            this.OooO00o = oooO00o;
        }
    }

    public C1911u(c50.OooO00o oooO00o) {
        this.OooO00o = oooO00o;
    }

    @Nullable
    /* renamed from: OooO00o */
    public ModelLoader.LoadData<ByteBuffer> buildLoadData(@NonNull String str, int i, int i2, @NonNull Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(str), new C1984w(this.OooO00o, str));
    }

    /* renamed from: OooO0O0 */
    public boolean handles(@NonNull String str) {
        return str.startsWith("LuSir") || str.startsWith("MhSp") || str.startsWith("HhLz") || str.startsWith("Lsj") || str.startsWith("Hjt") || str.startsWith("Zlt") || str.startsWith("SG") || str.startsWith("M91") || str.startsWith("FuLao2") || str.startsWith("Mt");
    }
}
