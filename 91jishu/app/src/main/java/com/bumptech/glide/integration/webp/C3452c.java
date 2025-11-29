package com.bumptech.glide.integration.webp;

import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p280q.p281d.C3811x;
import com.bumptech.glide.p295t.C3956j;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.bumptech.glide.integration.webp.c */
/* loaded from: classes.dex */
public class C3452c {

    /* renamed from: a */
    public static final boolean f13900a = m14143f();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$a */
    /* loaded from: classes.dex */
    public static final class C3453a implements AbstractC3455c {

        /* renamed from: a */
        private final byte[] f13901a;

        /* renamed from: b */
        private final int f13902b;

        /* renamed from: c */
        private final int f13903c;

        /* renamed from: d */
        private int f13904d;

        C3453a(byte[] bArr, int i, int i2) {
            this.f13901a = bArr;
            this.f13902b = i;
            this.f13903c = i2;
            this.f13904d = i;
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        /* renamed from: a */
        public int mo14140a() {
            return ((mo14139b() << 8) & 65280) | (mo14139b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        /* renamed from: b */
        public int mo14139b() {
            int i = this.f13904d;
            if (i >= this.f13902b + this.f13903c) {
                return -1;
            }
            byte[] bArr = this.f13901a;
            this.f13904d = i + 1;
            return bArr[i];
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        public long skip(long j) {
            int min = (int) Math.min((this.f13902b + this.f13903c) - this.f13904d, j);
            this.f13904d += min;
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$b */
    /* loaded from: classes.dex */
    public static final class C3454b implements AbstractC3455c {

        /* renamed from: a */
        private final ByteBuffer f13905a;

        C3454b(ByteBuffer byteBuffer) {
            this.f13905a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        /* renamed from: a */
        public int mo14140a() {
            return ((mo14139b() << 8) & 65280) | (mo14139b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        /* renamed from: b */
        public int mo14139b() {
            if (this.f13905a.remaining() < 1) {
                return -1;
            }
            return this.f13905a.get();
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        public long skip(long j) {
            int min = (int) Math.min(this.f13905a.remaining(), j);
            ByteBuffer byteBuffer = this.f13905a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC3455c {
        /* renamed from: a */
        int mo14140a();

        /* renamed from: b */
        int mo14139b();

        long skip(long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.integration.webp.c$d */
    /* loaded from: classes.dex */
    public static final class C3456d implements AbstractC3455c {

        /* renamed from: a */
        private final InputStream f13906a;

        C3456d(InputStream inputStream) {
            this.f13906a = inputStream;
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        /* renamed from: a */
        public int mo14140a() {
            return ((this.f13906a.read() << 8) & 65280) | (this.f13906a.read() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        /* renamed from: b */
        public int mo14139b() {
            return this.f13906a.read();
        }

        @Override // com.bumptech.glide.integration.webp.C3452c.AbstractC3455c
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f13906a.skip(j2);
                if (skip <= 0) {
                    if (this.f13906a.read() == -1) {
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
    public enum EnumC3457e {
        WEBP_SIMPLE(false, false),
        WEBP_LOSSLESS(false, false),
        WEBP_LOSSLESS_WITH_ALPHA(true, false),
        WEBP_EXTENDED(false, false),
        WEBP_EXTENDED_WITH_ALPHA(true, false),
        WEBP_EXTENDED_ANIMATED(false, true),
        NONE_WEBP(false, false);
        
        private final boolean hasAlpha;
        private final boolean hasAnimation;

        EnumC3457e(boolean z, boolean z2) {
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
    private static EnumC3457e m14148a(AbstractC3455c abstractC3455c) {
        if ((((abstractC3455c.mo14140a() << 16) & (-65536)) | (abstractC3455c.mo14140a() & 65535)) != 1380533830) {
            return EnumC3457e.NONE_WEBP;
        }
        abstractC3455c.skip(4L);
        if ((((abstractC3455c.mo14140a() << 16) & (-65536)) | (abstractC3455c.mo14140a() & 65535)) != 1464156752) {
            return EnumC3457e.NONE_WEBP;
        }
        int mo14140a = ((abstractC3455c.mo14140a() << 16) & (-65536)) | (abstractC3455c.mo14140a() & 65535);
        if (mo14140a == 1448097824) {
            return EnumC3457e.WEBP_SIMPLE;
        }
        if (mo14140a == 1448097868) {
            abstractC3455c.skip(4L);
            return (abstractC3455c.mo14139b() & 8) != 0 ? EnumC3457e.WEBP_LOSSLESS_WITH_ALPHA : EnumC3457e.WEBP_LOSSLESS;
        } else if (mo14140a != 1448097880) {
            return EnumC3457e.NONE_WEBP;
        } else {
            abstractC3455c.skip(4L);
            int mo14139b = abstractC3455c.mo14139b();
            return (mo14139b & 2) != 0 ? EnumC3457e.WEBP_EXTENDED_ANIMATED : (mo14139b & 16) != 0 ? EnumC3457e.WEBP_EXTENDED_WITH_ALPHA : EnumC3457e.WEBP_EXTENDED;
        }
    }

    /* renamed from: b */
    public static EnumC3457e m14147b(InputStream inputStream, AbstractC3554b abstractC3554b) {
        if (inputStream == null) {
            return EnumC3457e.NONE_WEBP;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3811x(inputStream, abstractC3554b);
        }
        inputStream.mark(21);
        try {
            return m14148a(new C3456d((InputStream) C3956j.m12961d(inputStream)));
        } finally {
            inputStream.reset();
        }
    }

    /* renamed from: c */
    public static EnumC3457e m14146c(ByteBuffer byteBuffer) {
        return byteBuffer == null ? EnumC3457e.NONE_WEBP : m14148a(new C3454b((ByteBuffer) C3956j.m12961d(byteBuffer)));
    }

    /* renamed from: d */
    public static EnumC3457e m14145d(byte[] bArr, int i, int i2) {
        return m14148a(new C3453a(bArr, i, i2));
    }

    /* renamed from: e */
    public static boolean m14144e(EnumC3457e enumC3457e) {
        return enumC3457e == EnumC3457e.WEBP_EXTENDED_ANIMATED;
    }

    /* renamed from: f */
    public static boolean m14143f() {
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
    public static boolean m14142g(EnumC3457e enumC3457e) {
        return (enumC3457e == EnumC3457e.NONE_WEBP || enumC3457e == EnumC3457e.WEBP_SIMPLE) ? false : true;
    }

    /* renamed from: h */
    public static boolean m14141h(EnumC3457e enumC3457e) {
        return enumC3457e == EnumC3457e.WEBP_SIMPLE || enumC3457e == EnumC3457e.WEBP_LOSSLESS || enumC3457e == EnumC3457e.WEBP_LOSSLESS_WITH_ALPHA || enumC3457e == EnumC3457e.WEBP_EXTENDED || enumC3457e == EnumC3457e.WEBP_EXTENDED_WITH_ALPHA;
    }
}
