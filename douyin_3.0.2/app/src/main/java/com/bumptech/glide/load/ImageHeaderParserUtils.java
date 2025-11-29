package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.p135a.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b */
/* loaded from: classes.dex */
public final class ImageHeaderParserUtils {

    /* renamed from: a */
    private static final int f11513a = 5242880;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1774a {
        /* renamed from: a */
        int mo25265a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParserUtils.java */
    /* renamed from: com.bumptech.glide.load.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1775b {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo25242a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    private ImageHeaderParserUtils() {
    }

    @NonNull
    /* renamed from: a */
    public static ImageHeaderParser.ImageType m25271a(@NonNull List<ImageHeaderParser> list, @Nullable final InputStream inputStream, @NonNull ArrayPool bVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, bVar);
        }
        inputStream.mark(f11513a);
        return m25272a(list, new AbstractC1775b() { // from class: com.bumptech.glide.load.b.1
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.AbstractC1775b
            /* renamed from: a */
            public ImageHeaderParser.ImageType mo25242a(ImageHeaderParser imageHeaderParser) throws IOException {
                try {
                    return imageHeaderParser.mo24637a(inputStream);
                } finally {
                    inputStream.reset();
                }
            }
        });
    }

    @NonNull
    /* renamed from: a */
    public static ImageHeaderParser.ImageType m25270a(@NonNull List<ImageHeaderParser> list, @Nullable final ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        return m25272a(list, new AbstractC1775b() { // from class: com.bumptech.glide.load.b.2
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.AbstractC1775b
            /* renamed from: a */
            public ImageHeaderParser.ImageType mo25242a(ImageHeaderParser imageHeaderParser) throws IOException {
                return imageHeaderParser.mo24635a(byteBuffer);
            }
        });
    }

    @NonNull
    @RequiresApi(21)
    /* renamed from: a */
    public static ImageHeaderParser.ImageType m25274a(@NonNull List<ImageHeaderParser> list, @NonNull final ParcelFileDescriptorRewinder mVar, @NonNull final ArrayPool bVar) throws IOException {
        return m25272a(list, new AbstractC1775b() { // from class: com.bumptech.glide.load.b.3
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.AbstractC1775b
            /* renamed from: a */
            public ImageHeaderParser.ImageType mo25242a(ImageHeaderParser imageHeaderParser) throws IOException {
                Throwable th;
                RecyclableBufferedInputStream zVar = null;
                try {
                    RecyclableBufferedInputStream zVar2 = new RecyclableBufferedInputStream(new FileInputStream(ParcelFileDescriptorRewinder.this.mo24785a().getFileDescriptor()), bVar);
                    try {
                        ImageHeaderParser.ImageType a = imageHeaderParser.mo24637a(zVar2);
                        try {
                            zVar2.close();
                        } catch (IOException unused) {
                        }
                        ParcelFileDescriptorRewinder.this.mo24785a();
                        return a;
                    } catch (Throwable th2) {
                        th = th2;
                        zVar = zVar2;
                        if (zVar != null) {
                            try {
                                zVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        ParcelFileDescriptorRewinder.this.mo24785a();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        });
    }

    @NonNull
    /* renamed from: a */
    private static ImageHeaderParser.ImageType m25272a(@NonNull List<ImageHeaderParser> list, AbstractC1775b bVar) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType a = bVar.mo25242a(list.get(i));
            if (a != ImageHeaderParser.ImageType.UNKNOWN) {
                return a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    /* renamed from: b */
    public static int m25268b(@NonNull List<ImageHeaderParser> list, @Nullable final InputStream inputStream, @NonNull final ArrayPool bVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, bVar);
        }
        inputStream.mark(f11513a);
        return m25273a(list, new AbstractC1774a() { // from class: com.bumptech.glide.load.b.4
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.AbstractC1774a
            /* renamed from: a */
            public int mo25265a(ImageHeaderParser imageHeaderParser) throws IOException {
                try {
                    return imageHeaderParser.mo24636a(inputStream, bVar);
                } finally {
                    inputStream.reset();
                }
            }
        });
    }

    @RequiresApi(21)
    /* renamed from: b */
    public static int m25269b(@NonNull List<ImageHeaderParser> list, @NonNull final ParcelFileDescriptorRewinder mVar, @NonNull final ArrayPool bVar) throws IOException {
        return m25273a(list, new AbstractC1774a() { // from class: com.bumptech.glide.load.b.5
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.AbstractC1774a
            /* renamed from: a */
            public int mo25265a(ImageHeaderParser imageHeaderParser) throws IOException {
                Throwable th;
                RecyclableBufferedInputStream zVar = null;
                try {
                    RecyclableBufferedInputStream zVar2 = new RecyclableBufferedInputStream(new FileInputStream(ParcelFileDescriptorRewinder.this.mo24785a().getFileDescriptor()), bVar);
                    try {
                        int a = imageHeaderParser.mo24636a(zVar2, bVar);
                        try {
                            zVar2.close();
                        } catch (IOException unused) {
                        }
                        ParcelFileDescriptorRewinder.this.mo24785a();
                        return a;
                    } catch (Throwable th2) {
                        th = th2;
                        zVar = zVar2;
                        if (zVar != null) {
                            try {
                                zVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        ParcelFileDescriptorRewinder.this.mo24785a();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        });
    }

    /* renamed from: a */
    private static int m25273a(@NonNull List<ImageHeaderParser> list, AbstractC1774a aVar) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int a = aVar.mo25265a(list.get(i));
            if (a != -1) {
                return a;
            }
        }
        return -1;
    }
}
