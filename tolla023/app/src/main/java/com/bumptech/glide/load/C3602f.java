package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p285q.p286d.C3884x;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.f */
/* loaded from: classes.dex */
public final class C3602f {

    /* renamed from: com.bumptech.glide.load.f$a */
    /* loaded from: classes.dex */
    class C3603a implements AbstractC3609g {

        /* renamed from: a */
        final /* synthetic */ InputStream f14252a;

        C3603a(InputStream inputStream) {
            this.f14252a = inputStream;
        }

        @Override // com.bumptech.glide.load.C3602f.AbstractC3609g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo14845a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo14365b(this.f14252a);
            } finally {
                this.f14252a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$b */
    /* loaded from: classes.dex */
    class C3604b implements AbstractC3609g {

        /* renamed from: a */
        final /* synthetic */ ByteBuffer f14253a;

        C3604b(ByteBuffer byteBuffer) {
            this.f14253a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C3602f.AbstractC3609g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo14845a(ImageHeaderParser imageHeaderParser) {
            return imageHeaderParser.mo14366a(this.f14253a);
        }
    }

    /* renamed from: com.bumptech.glide.load.f$c */
    /* loaded from: classes.dex */
    class C3605c implements AbstractC3609g {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f14254a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3627b f14255b;

        C3605c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3627b abstractC3627b) {
            this.f14254a = parcelFileDescriptorRewinder;
            this.f14255b = abstractC3627b;
        }

        @Override // com.bumptech.glide.load.C3602f.AbstractC3609g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo14845a(ImageHeaderParser imageHeaderParser) {
            C3884x c3884x = null;
            try {
                C3884x c3884x2 = new C3884x(new FileInputStream(this.f14254a.mo14333a().getFileDescriptor()), this.f14255b);
                try {
                    ImageHeaderParser.ImageType mo14365b = imageHeaderParser.mo14365b(c3884x2);
                    try {
                        c3884x2.close();
                    } catch (IOException unused) {
                    }
                    this.f14254a.mo14333a();
                    return mo14365b;
                } catch (Throwable th) {
                    th = th;
                    c3884x = c3884x2;
                    if (c3884x != null) {
                        try {
                            c3884x.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.f14254a.mo14333a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$d */
    /* loaded from: classes.dex */
    class C3606d implements AbstractC3608f {

        /* renamed from: a */
        final /* synthetic */ InputStream f14256a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3627b f14257b;

        C3606d(InputStream inputStream, AbstractC3627b abstractC3627b) {
            this.f14256a = inputStream;
            this.f14257b = abstractC3627b;
        }

        @Override // com.bumptech.glide.load.C3602f.AbstractC3608f
        /* renamed from: a */
        public int mo14846a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo14364c(this.f14256a, this.f14257b);
            } finally {
                this.f14256a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.f$e */
    /* loaded from: classes.dex */
    class C3607e implements AbstractC3608f {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f14258a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3627b f14259b;

        C3607e(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3627b abstractC3627b) {
            this.f14258a = parcelFileDescriptorRewinder;
            this.f14259b = abstractC3627b;
        }

        @Override // com.bumptech.glide.load.C3602f.AbstractC3608f
        /* renamed from: a */
        public int mo14846a(ImageHeaderParser imageHeaderParser) {
            C3884x c3884x = null;
            try {
                C3884x c3884x2 = new C3884x(new FileInputStream(this.f14258a.mo14333a().getFileDescriptor()), this.f14259b);
                try {
                    int mo14364c = imageHeaderParser.mo14364c(c3884x2, this.f14259b);
                    try {
                        c3884x2.close();
                    } catch (IOException unused) {
                    }
                    this.f14258a.mo14333a();
                    return mo14364c;
                } catch (Throwable th) {
                    th = th;
                    c3884x = c3884x2;
                    if (c3884x != null) {
                        try {
                            c3884x.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.f14258a.mo14333a();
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
    public interface AbstractC3608f {
        /* renamed from: a */
        int mo14846a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.f$g */
    /* loaded from: classes.dex */
    public interface AbstractC3609g {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo14845a(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: a */
    public static int m14853a(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3627b abstractC3627b) {
        return m14851c(list, new C3607e(parcelFileDescriptorRewinder, abstractC3627b));
    }

    /* renamed from: b */
    public static int m14852b(List<ImageHeaderParser> list, InputStream inputStream, AbstractC3627b abstractC3627b) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3884x(inputStream, abstractC3627b);
        }
        inputStream.mark(5242880);
        return m14851c(list, new C3606d(inputStream, abstractC3627b));
    }

    /* renamed from: c */
    private static int m14851c(List<ImageHeaderParser> list, AbstractC3608f abstractC3608f) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int mo14846a = abstractC3608f.mo14846a(list.get(i));
            if (mo14846a != -1) {
                return mo14846a;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static ImageHeaderParser.ImageType m14850d(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, AbstractC3627b abstractC3627b) {
        return m14847g(list, new C3605c(parcelFileDescriptorRewinder, abstractC3627b));
    }

    /* renamed from: e */
    public static ImageHeaderParser.ImageType m14849e(List<ImageHeaderParser> list, InputStream inputStream, AbstractC3627b abstractC3627b) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3884x(inputStream, abstractC3627b);
        }
        inputStream.mark(5242880);
        return m14847g(list, new C3603a(inputStream));
    }

    /* renamed from: f */
    public static ImageHeaderParser.ImageType m14848f(List<ImageHeaderParser> list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m14847g(list, new C3604b(byteBuffer));
    }

    /* renamed from: g */
    private static ImageHeaderParser.ImageType m14847g(List<ImageHeaderParser> list, AbstractC3609g abstractC3609g) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType mo14845a = abstractC3609g.mo14845a(list.get(i));
            if (mo14845a != ImageHeaderParser.ImageType.UNKNOWN) {
                return mo14845a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
