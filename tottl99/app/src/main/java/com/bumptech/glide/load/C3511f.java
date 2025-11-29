package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p281q.p282d.C3793x;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.f */
/* loaded from: classes.dex */
public final class C3511f {

    /* renamed from: com.bumptech.glide.load.f$a */
    /* loaded from: classes.dex */
    class C3512a implements AbstractC3518g {

        /* renamed from: a */
        final /* synthetic */ InputStream f14073a;

        C3512a(InputStream inputStream) {
            this.f14073a = inputStream;
        }

        @Override // com.bumptech.glide.load.C3511f.AbstractC3518g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo12993a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo12939b(this.f14073a);
            } finally {
                this.f14073a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$b */
    /* loaded from: classes.dex */
    class C3513b implements AbstractC3518g {

        /* renamed from: a */
        final /* synthetic */ ByteBuffer f14074a;

        C3513b(ByteBuffer byteBuffer) {
            this.f14074a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C3511f.AbstractC3518g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo12993a(ImageHeaderParser imageHeaderParser) {
            return imageHeaderParser.mo12938a(this.f14074a);
        }
    }

    /* renamed from: com.bumptech.glide.load.f$c */
    /* loaded from: classes.dex */
    class C3514c implements AbstractC3518g {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f14075a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3536b f14076b;

        C3514c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3536b abstractC3536b) {
            this.f14075a = parcelFileDescriptorRewinder;
            this.f14076b = abstractC3536b;
        }

        @Override // com.bumptech.glide.load.C3511f.AbstractC3518g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo12993a(ImageHeaderParser imageHeaderParser) {
            C3793x c3793x = null;
            try {
                C3793x c3793x2 = new C3793x(new FileInputStream(this.f14075a.mo12942a().getFileDescriptor()), this.f14076b);
                try {
                    ImageHeaderParser.ImageType mo12939b = imageHeaderParser.mo12939b(c3793x2);
                    try {
                        c3793x2.close();
                    } catch (IOException unused) {
                    }
                    this.f14075a.mo12942a();
                    return mo12939b;
                } catch (Throwable th) {
                    th = th;
                    c3793x = c3793x2;
                    if (c3793x != null) {
                        try {
                            c3793x.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.f14075a.mo12942a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$d */
    /* loaded from: classes.dex */
    class C3515d implements AbstractC3517f {

        /* renamed from: a */
        final /* synthetic */ InputStream f14077a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3536b f14078b;

        C3515d(InputStream inputStream, AbstractC3536b abstractC3536b) {
            this.f14077a = inputStream;
            this.f14078b = abstractC3536b;
        }

        @Override // com.bumptech.glide.load.C3511f.AbstractC3517f
        /* renamed from: a */
        public int mo12994a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo12940c(this.f14077a, this.f14078b);
            } finally {
                this.f14077a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$e */
    /* loaded from: classes.dex */
    class C3516e implements AbstractC3517f {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f14079a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3536b f14080b;

        C3516e(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3536b abstractC3536b) {
            this.f14079a = parcelFileDescriptorRewinder;
            this.f14080b = abstractC3536b;
        }

        @Override // com.bumptech.glide.load.C3511f.AbstractC3517f
        /* renamed from: a */
        public int mo12994a(ImageHeaderParser imageHeaderParser) {
            C3793x c3793x = null;
            try {
                C3793x c3793x2 = new C3793x(new FileInputStream(this.f14079a.mo12942a().getFileDescriptor()), this.f14080b);
                try {
                    int mo12940c = imageHeaderParser.mo12940c(c3793x2, this.f14080b);
                    try {
                        c3793x2.close();
                    } catch (IOException unused) {
                    }
                    this.f14079a.mo12942a();
                    return mo12940c;
                } catch (Throwable th) {
                    th = th;
                    c3793x = c3793x2;
                    if (c3793x != null) {
                        try {
                            c3793x.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.f14079a.mo12942a();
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
    public interface AbstractC3517f {
        /* renamed from: a */
        int mo12994a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.f$g */
    /* loaded from: classes.dex */
    public interface AbstractC3518g {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo12993a(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: a */
    public static int m16007a(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3536b abstractC3536b) {
        return m16009c(list, new C3516e(parcelFileDescriptorRewinder, abstractC3536b));
    }

    /* renamed from: b */
    public static int m16008b(List<ImageHeaderParser> list, InputStream inputStream, AbstractC3536b abstractC3536b) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3793x(inputStream, abstractC3536b);
        }
        inputStream.mark(5242880);
        return m16009c(list, new C3515d(inputStream, abstractC3536b));
    }

    /* renamed from: c */
    private static int m16009c(List<ImageHeaderParser> list, AbstractC3517f abstractC3517f) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int mo12994a = abstractC3517f.mo12994a(list.get(i));
            if (mo12994a != -1) {
                return mo12994a;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static ImageHeaderParser.ImageType m16010d(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3536b abstractC3536b) {
        return m16013g(list, new C3514c(parcelFileDescriptorRewinder, abstractC3536b));
    }

    /* renamed from: e */
    public static ImageHeaderParser.ImageType m16011e(List<ImageHeaderParser> list, InputStream inputStream, AbstractC3536b abstractC3536b) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3793x(inputStream, abstractC3536b);
        }
        inputStream.mark(5242880);
        return m16013g(list, new C3512a(inputStream));
    }

    /* renamed from: f */
    public static ImageHeaderParser.ImageType m16012f(List<ImageHeaderParser> list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m16013g(list, new C3513b(byteBuffer));
    }

    /* renamed from: g */
    private static ImageHeaderParser.ImageType m16013g(List<ImageHeaderParser> list, AbstractC3518g abstractC3518g) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType mo12993a = abstractC3518g.mo12993a(list.get(i));
            if (mo12993a != ImageHeaderParser.ImageType.UNKNOWN) {
                return mo12993a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
