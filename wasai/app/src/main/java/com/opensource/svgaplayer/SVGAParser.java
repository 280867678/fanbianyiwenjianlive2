package com.opensource.svgaplayer;

import android.content.Context;
import android.os.Handler;
import com.opensource.svgaplayer.p391a.MovieEntity;
import com.tencent.open.SocialConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;
import p044b.TypeCastException;
import p044b.Unit;
import p044b.p047c.p048a.Functions;
import p044b.p047c.p049b.Intrinsics;
import p044b.p047c.p049b.Lambda;
import p044b.p047c.p049b.PrimitiveCompanionObjects;
import p044b.p052f.C0823h;

/* renamed from: com.opensource.svgaplayer.h */
/* loaded from: classes.dex */
public final class SVGAParser {

    /* renamed from: a */
    private C3697a f17207a = new C3697a();

    /* renamed from: b */
    private final Context f17208b;

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.opensource.svgaplayer.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC3699b {
        /* renamed from: a */
        void mo4581a();

        /* renamed from: a */
        void mo4580a(SVGAVideoEntity nVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGAParser.kt */
    /* renamed from: com.opensource.svgaplayer.h$d */
    /* loaded from: classes.dex */
    public static final class C3701d extends Lambda implements Functions<InputStream, Unit> {

        /* renamed from: b */
        final /* synthetic */ URL f17216b;

        /* renamed from: c */
        final /* synthetic */ AbstractC3699b f17217c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C3701d(URL url, AbstractC3699b bVar) {
            super(1);
            this.f17216b = url;
            this.f17217c = bVar;
        }

        @Override // p044b.p047c.p048a.Functions
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Unit mo6853a(InputStream inputStream) {
            m6855a(inputStream);
            return Unit.f4363a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SVGAParser.kt */
        /* renamed from: com.opensource.svgaplayer.h$d$a */
        /* loaded from: classes.dex */
        public static final class RunnableC3703a implements Runnable {
            RunnableC3703a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C3701d.this.f17217c.mo4581a();
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public final void m6855a(InputStream inputStream) {
            Intrinsics.m21617b(inputStream, "it");
            SVGAParser hVar = SVGAParser.this;
            final SVGAVideoEntity a = hVar.m6866a(inputStream, hVar.m6862a(this.f17216b));
            if (a != null) {
                new Handler(SVGAParser.this.f17208b.getMainLooper()).post(new Runnable() { // from class: com.opensource.svgaplayer.h.d.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3701d.this.f17217c.mo4580a(a);
                    }
                });
                return;
            }
            Boolean valueOf = Boolean.valueOf(new Handler(SVGAParser.this.f17208b.getMainLooper()).post(new RunnableC3703a()));
            if (!(valueOf instanceof Unit)) {
                valueOf = null;
            }
            if (((Unit) valueOf) == null) {
                Unit cVar = Unit.f4363a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGAParser.kt */
    /* renamed from: com.opensource.svgaplayer.h$e */
    /* loaded from: classes.dex */
    public static final class C3704e extends Lambda implements Functions<Exception, Unit> {

        /* renamed from: b */
        final /* synthetic */ AbstractC3699b f17222b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C3704e(AbstractC3699b bVar) {
            super(1);
            this.f17222b = bVar;
        }

        @Override // p044b.p047c.p048a.Functions
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Unit mo6853a(Exception exc) {
            m6854a(exc);
            return Unit.f4363a;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public final void m6854a(Exception exc) {
            Intrinsics.m21617b(exc, "it");
            new Handler(SVGAParser.this.f17208b.getMainLooper()).post(new Runnable() { // from class: com.opensource.svgaplayer.h.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    C3704e.this.f17222b.mo4581a();
                }
            });
        }
    }

    public SVGAParser(Context context) {
        Intrinsics.m21617b(context, "context");
        this.f17208b = context;
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.opensource.svgaplayer.h$a */
    /* loaded from: classes.dex */
    public static class C3697a {
        /* renamed from: a */
        public void m6856a(URL url, Functions<? super InputStream, Unit> aVar, Functions<? super Exception, Unit> aVar2) {
            Intrinsics.m21617b(url, SocialConstants.PARAM_URL);
            Intrinsics.m21617b(aVar, "complete");
            Intrinsics.m21617b(aVar2, "failure");
            new Thread(new RunnableC3698a(url, aVar, aVar2)).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SVGAParser.kt */
        /* renamed from: com.opensource.svgaplayer.h$a$a */
        /* loaded from: classes.dex */
        public static final class RunnableC3698a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ URL f17209a;

            /* renamed from: b */
            final /* synthetic */ Functions f17210b;

            /* renamed from: c */
            final /* synthetic */ Functions f17211c;

            RunnableC3698a(URL url, Functions aVar, Functions aVar2) {
                this.f17209a = url;
                this.f17210b = aVar;
                this.f17211c = aVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    URLConnection openConnection = this.f17209a.openConnection();
                    if (!(openConnection instanceof HttpURLConnection)) {
                        openConnection = null;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                    if (httpURLConnection != null) {
                        HttpURLConnection httpURLConnection2 = httpURLConnection;
                        httpURLConnection2.setConnectTimeout(20000);
                        httpURLConnection2.setRequestMethod("GET");
                        httpURLConnection2.connect();
                        InputStream inputStream = httpURLConnection2.getInputStream();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int read = inputStream.read(bArr, 0, 4096);
                            if (read == -1) {
                                this.f17210b.mo6853a(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                                Unit cVar = Unit.f4363a;
                                return;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f17211c.mo6853a(e);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m6863a(String str, AbstractC3699b bVar) {
        Intrinsics.m21617b(str, "assetsName");
        Intrinsics.m21617b(bVar, "callback");
        try {
            InputStream open = this.f17208b.getAssets().open(str);
            if (open != null) {
                m6865a(open, m6858b("file:///assets/" + str), bVar);
                Unit cVar = Unit.f4363a;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m6861a(URL url, AbstractC3699b bVar) {
        SVGAVideoEntity a;
        Intrinsics.m21617b(url, SocialConstants.PARAM_URL);
        Intrinsics.m21617b(bVar, "callback");
        if (!m6857c(m6862a(url)).exists() || (a = m6864a(m6862a(url))) == null) {
            this.f17207a.m6856a(url, new C3701d(url, bVar), new C3704e(bVar));
        } else {
            new Handler(this.f17208b.getMainLooper()).post(new RunnableC3700c(a, this, bVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGAParser.kt */
    /* renamed from: com.opensource.svgaplayer.h$c */
    /* loaded from: classes.dex */
    public static final class RunnableC3700c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ SVGAVideoEntity f17212a;

        /* renamed from: b */
        final /* synthetic */ SVGAParser f17213b;

        /* renamed from: c */
        final /* synthetic */ AbstractC3699b f17214c;

        RunnableC3700c(SVGAVideoEntity nVar, SVGAParser hVar, AbstractC3699b bVar) {
            this.f17212a = nVar;
            this.f17213b = hVar;
            this.f17214c = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f17214c.mo4580a(this.f17212a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGAParser.kt */
    /* renamed from: com.opensource.svgaplayer.h$f */
    /* loaded from: classes.dex */
    public static final class RunnableC3706f implements Runnable {

        /* renamed from: b */
        final /* synthetic */ InputStream f17225b;

        /* renamed from: c */
        final /* synthetic */ String f17226c;

        /* renamed from: d */
        final /* synthetic */ AbstractC3699b f17227d;

        RunnableC3706f(InputStream inputStream, String str, AbstractC3699b bVar) {
            this.f17225b = inputStream;
            this.f17226c = str;
            this.f17227d = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final SVGAVideoEntity a = SVGAParser.this.m6866a(this.f17225b, this.f17226c);
            new Thread(new Runnable() { // from class: com.opensource.svgaplayer.h.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (a != null) {
                        new Handler(SVGAParser.this.f17208b.getMainLooper()).post(new Runnable() { // from class: com.opensource.svgaplayer.h.f.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                RunnableC3706f.this.f17227d.mo4580a(a);
                            }
                        });
                    } else {
                        new Handler(SVGAParser.this.f17208b.getMainLooper()).post(new Runnable() { // from class: com.opensource.svgaplayer.h.f.1.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                RunnableC3706f.this.f17227d.mo4581a();
                            }
                        });
                    }
                }
            }).start();
        }
    }

    /* renamed from: a */
    public final void m6865a(InputStream inputStream, String str, AbstractC3699b bVar) {
        Intrinsics.m21617b(inputStream, "inputStream");
        Intrinsics.m21617b(str, "cacheKey");
        Intrinsics.m21617b(bVar, "callback");
        new Thread(new RunnableC3706f(inputStream, str, bVar)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final SVGAVideoEntity m6866a(InputStream inputStream, String str) {
        int i;
        byte[] a = m6867a(inputStream);
        if (a.length > 4 && a[0] == 80 && a[1] == 75 && a[2] == 3 && a[3] == 4) {
            i = C3710i.f17232a;
            synchronized (Integer.valueOf(i)) {
                if (!m6857c(str).exists()) {
                    try {
                        m6859b(new ByteArrayInputStream(a), str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                Unit cVar = Unit.f4363a;
            }
            try {
                File file = new File(this.f17208b.getCacheDir().getAbsolutePath() + "/" + str + "/");
                File file2 = new File(file, "movie.binary");
                if (!file2.isFile()) {
                    file2 = null;
                }
                File file3 = file2;
                if (file3 != null) {
                    File file4 = file3;
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file4);
                        MovieEntity a2 = MovieEntity.f17033a.m10018a(fileInputStream);
                        Intrinsics.m21621a((Object) a2, "MovieEntity.ADAPTER.decode(it)");
                        SVGAVideoEntity nVar = new SVGAVideoEntity(a2, file);
                        fileInputStream.close();
                        return nVar;
                    } catch (Exception e2) {
                        file.delete();
                        file4.delete();
                        throw e2;
                    }
                } else {
                    File file5 = new File(file, "movie.spec");
                    if (!file5.isFile()) {
                        file5 = null;
                    }
                    File file6 = file5;
                    if (file6 != null) {
                        File file7 = file6;
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(file7);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int read = fileInputStream2.read(bArr, 0, bArr.length);
                                if (read == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                            String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                            if (byteArrayOutputStream2 != null) {
                                fileInputStream2.close();
                                return new SVGAVideoEntity(new JSONObject(byteArrayOutputStream2), file);
                            }
                            throw null;
                        } catch (Exception e3) {
                            file.delete();
                            file7.delete();
                            throw e3;
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            e4.printStackTrace();
        } else {
            try {
                byte[] a3 = m6860a(a);
                if (a3 != null) {
                    MovieEntity a4 = MovieEntity.f17033a.m10017a(a3);
                    Intrinsics.m21621a((Object) a4, "MovieEntity.ADAPTER.decode(it)");
                    return new SVGAVideoEntity(a4, new File(str));
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    private final SVGAVideoEntity m6864a(String str) {
        File file;
        File file2;
        try {
            file = new File(this.f17208b.getCacheDir().getAbsolutePath() + "/" + str + "/");
            File file3 = new File(file, "movie.binary");
            if (!file3.isFile()) {
                file3 = null;
            }
            file2 = file3;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (file2 != null) {
            File file4 = file2;
            try {
                FileInputStream fileInputStream = new FileInputStream(file4);
                MovieEntity a = MovieEntity.f17033a.m10018a(fileInputStream);
                Intrinsics.m21621a((Object) a, "MovieEntity.ADAPTER.decode(it)");
                SVGAVideoEntity nVar = new SVGAVideoEntity(a, file);
                fileInputStream.close();
                return nVar;
            } catch (Exception e2) {
                file.delete();
                file4.delete();
                throw e2;
            }
        } else {
            File file5 = new File(file, "movie.spec");
            if (!file5.isFile()) {
                file5 = null;
            }
            File file6 = file5;
            if (file6 != null) {
                File file7 = file6;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file7);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = fileInputStream2.read(bArr, 0, bArr.length);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                    if (byteArrayOutputStream2 != null) {
                        fileInputStream2.close();
                        return new SVGAVideoEntity(new JSONObject(byteArrayOutputStream2), file);
                    }
                    throw null;
                } catch (Exception e3) {
                    file.delete();
                    file7.delete();
                    throw e3;
                }
            }
            return null;
        }
        e.printStackTrace();
        return null;
    }

    /* renamed from: b */
    private final String m6858b(String str) {
        MessageDigest instance = MessageDigest.getInstance("MD5");
        Charset forName = Charset.forName("UTF-8");
        Intrinsics.m21621a((Object) forName, "Charset.forName(charsetName)");
        if (str != null) {
            byte[] bytes = str.getBytes(forName);
            Intrinsics.m21621a((Object) bytes, "(this as java.lang.String).getBytes(charset)");
            instance.update(bytes);
            byte[] digest = instance.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                PrimitiveCompanionObjects iVar = PrimitiveCompanionObjects.f4371a;
                Object[] objArr = {Byte.valueOf(b)};
                String format = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
                Intrinsics.m21621a((Object) format, "java.lang.String.format(format, *args)");
                stringBuffer.append(format);
            }
            String stringBuffer2 = stringBuffer.toString();
            Intrinsics.m21621a((Object) stringBuffer2, "sb.toString()");
            return stringBuffer2;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final String m6862a(URL url) {
        String url2 = url.toString();
        Intrinsics.m21621a((Object) url2, "url.toString()");
        return m6858b(url2);
    }

    /* renamed from: c */
    private final File m6857c(String str) {
        return new File(this.f17208b.getCacheDir().getAbsolutePath() + "/" + str + "/");
    }

    /* renamed from: a */
    private final byte[] m6867a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int read = inputStream.read(bArr, 0, 2048);
            if (read <= 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.m21621a((Object) byteArray, "byteArrayOutputStream.toByteArray()");
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: a */
    private final byte[] m6860a(byte[] bArr) {
        try {
            Inflater inflater = new Inflater();
            inflater.setInput(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[2048];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int inflate = inflater.inflate(bArr2, 0, 2048);
                if (inflate <= 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, inflate);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private final void m6859b(InputStream inputStream, String str) {
        File c = m6857c(str);
        c.mkdirs();
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(inputStream));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                return;
            } else if (!C0823h.m21587a((CharSequence) nextEntry.getName(), (CharSequence) "/", false, 2, (Object) null)) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(c, nextEntry.getName()));
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = zipInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                zipInputStream.closeEntry();
            }
        }
    }
}
