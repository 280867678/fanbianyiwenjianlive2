package com.bumptech.glide.integration.webp;

import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p285q.p286d.C3884x;
import com.bumptech.glide.p300t.C4029j;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.bumptech.glide.integration.webp.c */
/* loaded from: classes.dex */
public class C3525c {

    /* renamed from: a */
    public static final boolean f14073a = m15054f();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$a */
    /* loaded from: classes.dex */
    public static final class C3526a implements AbstractC3528c {

        /* renamed from: a */
        private final byte[] f14074a;

        /* renamed from: b */
        private final int f14075b;

        /* renamed from: c */
        private final int f14076c;

        /* renamed from: d */
        private int f14077d;

        C3526a(byte[] bArr, int i, int i2) {
            this.f14074a = bArr;
            this.f14075b = i;
            this.f14076c = i2;
            this.f14077d = i;
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        /* renamed from: a */
        public int mo15051a() {
            return ((mo15050b() << 8) & 65280) | (mo15050b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        /* renamed from: b */
        public int mo15050b() {
            int i = this.f14077d;
            if (i >= this.f14075b + this.f14076c) {
                return -1;
            }
            byte[] bArr = this.f14074a;
            this.f14077d = i + 1;
            return bArr[i];
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        public long skip(long j) {
            int min = (int) Math.min((this.f14075b + this.f14076c) - this.f14077d, j);
            this.f14077d += min;
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$b */
    /* loaded from: classes.dex */
    public static final class C3527b implements AbstractC3528c {

        /* renamed from: a */
        private final ByteBuffer f14078a;

        C3527b(ByteBuffer byteBuffer) {
            this.f14078a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        /* renamed from: a */
        public int mo15051a() {
            return ((mo15050b() << 8) & 65280) | (mo15050b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        /* renamed from: b */
        public int mo15050b() {
            if (this.f14078a.remaining() < 1) {
                return -1;
            }
            return this.f14078a.get();
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        public long skip(long j) {
            int min = (int) Math.min(this.f14078a.remaining(), j);
            ByteBuffer byteBuffer = this.f14078a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC3528c {
        /* renamed from: a */
        int mo15051a();

        /* renamed from: b */
        int mo15050b();

        long skip(long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$d */
    /* loaded from: classes.dex */
    public static final class C3529d implements AbstractC3528c {

        /* renamed from: a */
        private final InputStream f14079a;

        C3529d(InputStream inputStream) {
            this.f14079a = inputStream;
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        /* renamed from: a */
        public int mo15051a() {
            return ((this.f14079a.read() << 8) & 65280) | (this.f14079a.read() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        /* renamed from: b */
        public int mo15050b() {
            return this.f14079a.read();
        }

        @Override // com.bumptech.glide.integration.webp.C3525c.AbstractC3528c
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f14079a.skip(j2);
                if (skip <= 0) {
                    if (this.f14079a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.c$e */
    /* loaded from: classes.dex */
    public enum EnumC3530e {
        WEBP_SIMPLE(false, false),
        WEBP_LOSSLESS(false, false),
        WEBP_LOSSLESS_WITH_ALPHA(true, false),
        WEBP_EXTENDED(false, false),
        WEBP_EXTENDED_WITH_ALPHA(true, false),
        WEBP_EXTENDED_ANIMATED(false, true),
        NONE_WEBP(false, false);
        
        private final boolean hasAlpha;
        private final boolean hasAnimation;

        EnumC3530e(boolean z, boolean z2) {
            this.hasAlpha = z;
            this.hasAnimation = z2;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean hasAnimation() {
            return this.hasAnimation;
        }
    }

    /* renamed from: a */
    private static EnumC3530e m15059a(AbstractC3528c abstractC3528c) {
        if ((((abstractC3528c.mo15051a() << 16) & (-65536)) | (abstractC3528c.mo15051a() & 65535)) != 1380533830) {
            return EnumC3530e.NONE_WEBP;
        }
        abstractC3528c.skip(4L);
        if ((((abstractC3528c.mo15051a() << 16) & (-65536)) | (abstractC3528c.mo15051a() & 65535)) != 1464156752) {
            return EnumC3530e.NONE_WEBP;
        }
        int mo15051a = ((abstractC3528c.mo15051a() << 16) & (-65536)) | (abstractC3528c.mo15051a() & 65535);
        if (mo15051a == 1448097824) {
            return EnumC3530e.WEBP_SIMPLE;
        }
        if (mo15051a == 1448097868) {
            abstractC3528c.skip(4L);
            return (abstractC3528c.mo15050b() & 8) != 0 ? EnumC3530e.WEBP_LOSSLESS_WITH_ALPHA : EnumC3530e.WEBP_LOSSLESS;
        } else if (mo15051a != 1448097880) {
            return EnumC3530e.NONE_WEBP;
        } else {
            abstractC3528c.skip(4L);
            int mo15050b = abstractC3528c.mo15050b();
            return (mo15050b & 2) != 0 ? EnumC3530e.WEBP_EXTENDED_ANIMATED : (mo15050b & 16) != 0 ? EnumC3530e.WEBP_EXTENDED_WITH_ALPHA : EnumC3530e.WEBP_EXTENDED;
        }
    }

    /* renamed from: b */
    public static EnumC3530e m15058b(InputStream inputStream, AbstractC3627b abstractC3627b) {
        if (inputStream == null) {
            return EnumC3530e.NONE_WEBP;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3884x(inputStream, abstractC3627b);
        }
        inputStream.mark(21);
        try {
            return m15059a(new C3529d((InputStream) C4029j.m13872d(inputStream)));
        } finally {
            inputStream.reset();
        }
    }

    /* renamed from: c */
    public static EnumC3530e m15057c(ByteBuffer byteBuffer) {
        return byteBuffer == null ? EnumC3530e.NONE_WEBP : m15059a(new C3527b((ByteBuffer) C4029j.m13872d(byteBuffer)));
    }

    /* renamed from: d */
    public static EnumC3530e m15056d(byte[] bArr, int i, int i2) {
        return m15059a(new C3526a(bArr, i, i2));
    }

    /* renamed from: e */
    public static boolean m15055e(EnumC3530e enumC3530e) {
        return enumC3530e == EnumC3530e.WEBP_EXTENDED_ANIMATED;
    }

    /* renamed from: f */
    public static boolean m15054f() {
        int i = Build.VERSION.SDK_INT;
        if (i < 17) {
            return false;
        }
        if (i == 17) {
            byte[] decode = Base64.decode("UklGRkoAAABXRUJQVlA4WAoAAAAQAAAAAAAAAAAAQUxQSAwAAAARBxAR/Q9ERP8DAABWUDggGAAAABQBAJ0BKgEAAQAAAP4AAA3AAP7mtQAAAA==", 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
            if (options.outHeight != 1 || options.outWidth != 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m15053g(EnumC3530e enumC3530e) {
        return (enumC3530e == EnumC3530e.NONE_WEBP || enumC3530e == EnumC3530e.WEBP_SIMPLE) ? false : true;
    }

    /* renamed from: h */
    public static boolean m15052h(EnumC3530e enumC3530e) {
        return enumC3530e == EnumC3530e.WEBP_SIMPLE || enumC3530e == EnumC3530e.WEBP_LOSSLESS || enumC3530e == EnumC3530e.WEBP_LOSSLESS_WITH_ALPHA || enumC3530e == EnumC3530e.WEBP_EXTENDED || enumC3530e == EnumC3530e.WEBP_EXTENDED_WITH_ALPHA;
    }
}
