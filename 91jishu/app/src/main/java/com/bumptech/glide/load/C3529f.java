package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p280q.p281d.C3811x;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.f */
/* loaded from: classes.dex */
public final class C3529f {

    /* renamed from: com.bumptech.glide.load.f$a */
    /* loaded from: classes.dex */
    class C3530a implements AbstractC3536g {

        /* renamed from: a */
        final /* synthetic */ InputStream f14079a;

        C3530a(InputStream inputStream) {
            this.f14079a = inputStream;
        }

        @Override // com.bumptech.glide.load.C3529f.AbstractC3536g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo13934a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo13454b(this.f14079a);
            } finally {
                this.f14079a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$b */
    /* loaded from: classes.dex */
    class C3531b implements AbstractC3536g {

        /* renamed from: a */
        final /* synthetic */ ByteBuffer f14080a;

        C3531b(ByteBuffer byteBuffer) {
            this.f14080a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C3529f.AbstractC3536g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo13934a(ImageHeaderParser imageHeaderParser) {
            return imageHeaderParser.mo13455a(this.f14080a);
        }
    }

    /* renamed from: com.bumptech.glide.load.f$c */
    /* loaded from: classes.dex */
    class C3532c implements AbstractC3536g {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f14081a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3554b f14082b;

        C3532c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3554b abstractC3554b) {
            this.f14081a = parcelFileDescriptorRewinder;
            this.f14082b = abstractC3554b;
        }

        @Override // com.bumptech.glide.load.C3529f.AbstractC3536g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo13934a(ImageHeaderParser imageHeaderParser) {
            C3811x c3811x = null;
            try {
                C3811x c3811x2 = new C3811x(new FileInputStream(this.f14081a.mo13422a().getFileDescriptor()), this.f14082b);
                try {
                    ImageHeaderParser.ImageType mo13454b = imageHeaderParser.mo13454b(c3811x2);
                    try {
                        c3811x2.close();
                    } catch (IOException unused) {
                    }
                    this.f14081a.mo13422a();
                    return mo13454b;
                } catch (Throwable th) {
                    th = th;
                    c3811x = c3811x2;
                    if (c3811x != null) {
                        try {
                            c3811x.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.f14081a.mo13422a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$d */
    /* loaded from: classes.dex */
    class C3533d implements AbstractC3535f {

        /* renamed from: a */
        final /* synthetic */ InputStream f14083a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3554b f14084b;

        C3533d(InputStream inputStream, AbstractC3554b abstractC3554b) {
            this.f14083a = inputStream;
            this.f14084b = abstractC3554b;
        }

        @Override // com.bumptech.glide.load.C3529f.AbstractC3535f
        /* renamed from: a */
        public int mo13935a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo13453c(this.f14083a, this.f14084b);
            } finally {
                this.f14083a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$e */
    /* loaded from: classes.dex */
    class C3534e implements AbstractC3535f {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f14085a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3554b f14086b;

        C3534e(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3554b abstractC3554b) {
            this.f14085a = parcelFileDescriptorRewinder;
            this.f14086b = abstractC3554b;
        }

        @Override // com.bumptech.glide.load.C3529f.AbstractC3535f
        /* renamed from: a */
        public int mo13935a(ImageHeaderParser imageHeaderParser) {
            C3811x c3811x = null;
            try {
                C3811x c3811x2 = new C3811x(new FileInputStream(this.f14085a.mo13422a().getFileDescriptor()), this.f14086b);
                try {
                    int mo13453c = imageHeaderParser.mo13453c(c3811x2, this.f14086b);
                    try {
                        c3811x2.close();
                    } catch (IOException unused) {
                    }
                    this.f14085a.mo13422a();
                    return mo13453c;
                } catch (Throwable th) {
                    th = th;
                    c3811x = c3811x2;
                    if (c3811x != null) {
                        try {
                            c3811x.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.f14085a.mo13422a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.f$f */
    /* loaded from: classes.dex */
    public interface AbstractC3535f {
        /* renamed from: a */
        int mo13935a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.f$g */
    /* loaded from: classes.dex */
    public interface AbstractC3536g {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo13934a(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: a */
    public static int m13942a(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3554b abstractC3554b) {
        return m13940c(list, new C3534e(parcelFileDescriptorRewinder, abstractC3554b));
    }

    /* renamed from: b */
    public static int m13941b(List<ImageHeaderParser> list, InputStream inputStream, AbstractC3554b abstractC3554b) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3811x(inputStream, abstractC3554b);
        }
        inputStream.mark(5242880);
        return m13940c(list, new C3533d(inputStream, abstractC3554b));
    }

    /* renamed from: c */
    private static int m13940c(List<ImageHeaderParser> list, AbstractC3535f abstractC3535f) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int mo13935a = abstractC3535f.mo13935a(list.get(i));
            if (mo13935a != -1) {
                return mo13935a;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static ImageHeaderParser.ImageType m13939d(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3554b abstractC3554b) {
        return m13936g(list, new C3532c(parcelFileDescriptorRewinder, abstractC3554b));
    }

    /* renamed from: e */
    public static ImageHeaderParser.ImageType m13938e(List<ImageHeaderParser> list, InputStream inputStream, AbstractC3554b abstractC3554b) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3811x(inputStream, abstractC3554b);
        }
        inputStream.mark(5242880);
        return m13936g(list, new C3530a(inputStream));
    }

    /* renamed from: f */
    public static ImageHeaderParser.ImageType m13937f(List<ImageHeaderParser> list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m13936g(list, new C3531b(byteBuffer));
    }

    /* renamed from: g */
    private static ImageHeaderParser.ImageType m13936g(List<ImageHeaderParser> list, AbstractC3536g abstractC3536g) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType mo13934a = abstractC3536g.mo13934a(list.get(i));
            if (mo13934a != ImageHeaderParser.ImageType.UNKNOWN) {
                return mo13934a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
