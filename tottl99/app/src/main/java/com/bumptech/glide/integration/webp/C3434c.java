package com.bumptech.glide.integration.webp;

import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p281q.p282d.C3793x;
import com.bumptech.glide.p296t.C3938j;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.bumptech.glide.integration.webp.c */
/* loaded from: classes.dex */
public class C3434c {

    /* renamed from: a */
    public static final boolean f13894a = m15693f();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$a */
    /* loaded from: classes.dex */
    public static final class C3435a implements AbstractC3437c {

        /* renamed from: a */
        private final byte[] f13895a;

        /* renamed from: b */
        private final int f13896b;

        /* renamed from: c */
        private final int f13897c;

        /* renamed from: d */
        private int f13898d;

        C3435a(byte[] bArr, int i, int i2) {
            this.f13895a = bArr;
            this.f13896b = i;
            this.f13897c = i2;
            this.f13898d = i;
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        /* renamed from: a */
        public int mo12773a() {
            return ((mo12774b() << 8) & 65280) | (mo12774b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        /* renamed from: b */
        public int mo12774b() {
            int i = this.f13898d;
            if (i >= this.f13896b + this.f13897c) {
                return -1;
            }
            byte[] bArr = this.f13895a;
            this.f13898d = i + 1;
            return bArr[i];
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        public long skip(long j) {
            int min = (int) Math.min((this.f13896b + this.f13897c) - this.f13898d, j);
            this.f13898d += min;
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$b */
    /* loaded from: classes.dex */
    public static final class C3436b implements AbstractC3437c {

        /* renamed from: a */
        private final ByteBuffer f13899a;

        C3436b(ByteBuffer byteBuffer) {
            this.f13899a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        /* renamed from: a */
        public int mo12773a() {
            return ((mo12774b() << 8) & 65280) | (mo12774b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        /* renamed from: b */
        public int mo12774b() {
            if (this.f13899a.remaining() < 1) {
                return -1;
            }
            return this.f13899a.get();
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        public long skip(long j) {
            int min = (int) Math.min(this.f13899a.remaining(), j);
            ByteBuffer byteBuffer = this.f13899a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC3437c {
        /* renamed from: a */
        int mo12773a();

        /* renamed from: b */
        int mo12774b();

        long skip(long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$d */
    /* loaded from: classes.dex */
    public static final class C3438d implements AbstractC3437c {

        /* renamed from: a */
        private final InputStream f13900a;

        C3438d(InputStream inputStream) {
            this.f13900a = inputStream;
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        /* renamed from: a */
        public int mo12773a() {
            return ((this.f13900a.read() << 8) & 65280) | (this.f13900a.read() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        /* renamed from: b */
        public int mo12774b() {
            return this.f13900a.read();
        }

        @Override // com.bumptech.glide.integration.webp.C3434c.AbstractC3437c
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f13900a.skip(j2);
                if (skip <= 0) {
                    if (this.f13900a.read() == -1) {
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
    public enum EnumC3439e {
        WEBP_SIMPLE(false, false),
        WEBP_LOSSLESS(false, false),
        WEBP_LOSSLESS_WITH_ALPHA(true, false),
        WEBP_EXTENDED(false, false),
        WEBP_EXTENDED_WITH_ALPHA(true, false),
        WEBP_EXTENDED_ANIMATED(false, true),
        NONE_WEBP(false, false);
        
        private final boolean hasAlpha;
        private final boolean hasAnimation;

        EnumC3439e(boolean z, boolean z2) {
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
    private static EnumC3439e m15688a(AbstractC3437c abstractC3437c) {
        if ((((abstractC3437c.mo12773a() << 16) & (-65536)) | (abstractC3437c.mo12773a() & 65535)) != 1380533830) {
            return EnumC3439e.NONE_WEBP;
        }
        abstractC3437c.skip(4L);
        if ((((abstractC3437c.mo12773a() << 16) & (-65536)) | (abstractC3437c.mo12773a() & 65535)) != 1464156752) {
            return EnumC3439e.NONE_WEBP;
        }
        int mo12773a = ((abstractC3437c.mo12773a() << 16) & (-65536)) | (abstractC3437c.mo12773a() & 65535);
        if (mo12773a == 1448097824) {
            return EnumC3439e.WEBP_SIMPLE;
        }
        if (mo12773a == 1448097868) {
            abstractC3437c.skip(4L);
            return (abstractC3437c.mo12774b() & 8) != 0 ? EnumC3439e.WEBP_LOSSLESS_WITH_ALPHA : EnumC3439e.WEBP_LOSSLESS;
        } else if (mo12773a != 1448097880) {
            return EnumC3439e.NONE_WEBP;
        } else {
            abstractC3437c.skip(4L);
            int mo12774b = abstractC3437c.mo12774b();
            return (mo12774b & 2) != 0 ? EnumC3439e.WEBP_EXTENDED_ANIMATED : (mo12774b & 16) != 0 ? EnumC3439e.WEBP_EXTENDED_WITH_ALPHA : EnumC3439e.WEBP_EXTENDED;
        }
    }

    /* renamed from: b */
    public static EnumC3439e m15689b(InputStream inputStream, AbstractC3536b abstractC3536b) {
        if (inputStream == null) {
            return EnumC3439e.NONE_WEBP;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3793x(inputStream, abstractC3536b);
        }
        inputStream.mark(21);
        try {
            return m15688a(new C3438d((InputStream) C3938j.m17439d(inputStream)));
        } finally {
            inputStream.reset();
        }
    }

    /* renamed from: c */
    public static EnumC3439e m15690c(ByteBuffer byteBuffer) {
        return byteBuffer == null ? EnumC3439e.NONE_WEBP : m15688a(new C3436b((ByteBuffer) C3938j.m17439d(byteBuffer)));
    }

    /* renamed from: d */
    public static EnumC3439e m15691d(byte[] bArr, int i, int i2) {
        return m15688a(new C3435a(bArr, i, i2));
    }

    /* renamed from: e */
    public static boolean m15692e(EnumC3439e enumC3439e) {
        return enumC3439e == EnumC3439e.WEBP_EXTENDED_ANIMATED;
    }

    /* renamed from: f */
    public static boolean m15693f() {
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
    public static boolean m15694g(EnumC3439e enumC3439e) {
        return (enumC3439e == EnumC3439e.NONE_WEBP || enumC3439e == EnumC3439e.WEBP_SIMPLE) ? false : true;
    }

    /* renamed from: h */
    public static boolean m15695h(EnumC3439e enumC3439e) {
        return enumC3439e == EnumC3439e.WEBP_SIMPLE || enumC3439e == EnumC3439e.WEBP_LOSSLESS || enumC3439e == EnumC3439e.WEBP_LOSSLESS_WITH_ALPHA || enumC3439e == EnumC3439e.WEBP_EXTENDED || enumC3439e == EnumC3439e.WEBP_EXTENDED_WITH_ALPHA;
    }
}
