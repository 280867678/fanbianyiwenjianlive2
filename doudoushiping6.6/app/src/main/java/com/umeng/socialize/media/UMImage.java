package com.umeng.socialize.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.umeng.social.tool.C16266a;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p414a.p415a.C16287a;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class UMImage extends AbstractC16378c {

    /* renamed from: i */
    public static int f51164i = 768;

    /* renamed from: j */
    public static int f51165j = 1024;

    /* renamed from: k */
    public static int f51166k = 1;

    /* renamed from: l */
    public static int f51167l = 2;

    /* renamed from: m */
    public static int f51168m = 3;

    /* renamed from: n */
    public static int f51169n = 4;

    /* renamed from: o */
    public static int f51170o = 5;

    /* renamed from: q */
    private UMImage f51175q;

    /* renamed from: r */
    private C16266a f51176r;

    /* renamed from: t */
    private boolean f51178t;

    /* renamed from: p */
    private AbstractC16364c f51174p = null;

    /* renamed from: f */
    public boolean f51171f = true;

    /* renamed from: g */
    public CompressStyle f51172g = CompressStyle.SCALE;

    /* renamed from: h */
    public Bitmap.CompressFormat f51173h = Bitmap.CompressFormat.JPEG;

    /* renamed from: s */
    private int f51177s = 0;

    /* loaded from: classes5.dex */
    public enum CompressStyle {
        SCALE,
        QUALITY
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.media.UMImage$e */
    /* loaded from: classes5.dex */
    public interface AbstractC16366e {
        /* renamed from: a */
        File mo23094a();

        /* renamed from: b */
        String mo23093b();

        /* renamed from: c */
        byte[] mo23092c();

        /* renamed from: d */
        Bitmap mo23091d();
    }

    /* renamed from: a */
    private float m23109a(float f, float f2, float f3, float f4) {
        if (f <= f4 && f2 <= f4) {
            return -1.0f;
        }
        float f5 = f / f3;
        float f6 = f2 / f4;
        return f5 > f6 ? f5 : f6;
    }

    public UMImage(Context context, File file) {
        m23107a(context, file);
    }

    public UMImage(Context context, String str) {
        super(str);
        m23107a((Context) new WeakReference(context).get(), str);
    }

    public UMImage(Context context, int i) {
        m23107a(context, Integer.valueOf(i));
    }

    public UMImage(Context context, byte[] bArr) {
        m23107a(context, bArr);
    }

    public UMImage(Context context, Bitmap bitmap) {
        m23107a(context, bitmap);
    }

    public UMImage(Context context, Bitmap bitmap, C16266a aVar) {
        m23106a(context, bitmap, aVar);
    }

    public UMImage(Context context, int i, C16266a aVar) {
        m23106a(context, Integer.valueOf(i), aVar);
    }

    public UMImage(Context context, byte[] bArr, C16266a aVar) {
        m23106a(context, bArr, aVar);
    }

    /* renamed from: a */
    private void m23107a(Context context, Object obj) {
        m23106a(context, obj, null);
    }

    /* renamed from: a */
    private void m23106a(Context context, Object obj, C16266a aVar) {
        if (aVar != null) {
            this.f51178t = true;
            this.f51176r = aVar;
            this.f51176r.mo23401a(context);
        }
        if (C16502a.m22599a() == null) {
            C16502a.m22598a(context.getApplicationContext());
        }
        if (obj instanceof File) {
            this.f51177s = f51166k;
            this.f51174p = new C16365d((File) obj);
        } else if (obj instanceof String) {
            this.f51177s = f51167l;
            this.f51174p = new C16368g((String) obj);
        } else {
            Bitmap bitmap = null;
            if (obj instanceof Integer) {
                this.f51177s = f51168m;
                if (m23095n()) {
                    bitmap = m23108a(context, ((Integer) obj).intValue());
                }
                if (bitmap != null) {
                    this.f51174p = new C16363b(bitmap);
                } else {
                    this.f51174p = new C16367f(context.getApplicationContext(), ((Integer) obj).intValue());
                }
            } else if (obj instanceof byte[]) {
                this.f51177s = f51170o;
                if (m23095n()) {
                    bitmap = m23102a((byte[]) obj);
                }
                if (bitmap != null) {
                    this.f51174p = new C16363b(bitmap);
                } else {
                    this.f51174p = new C16362a((byte[]) obj);
                }
            } else if (obj instanceof Bitmap) {
                this.f51177s = f51169n;
                if (m23095n()) {
                    bitmap = m23104a((Bitmap) obj, true);
                }
                if (bitmap == null) {
                    bitmap = (Bitmap) obj;
                }
                this.f51174p = new C16363b(bitmap);
            } else {
                throw new RuntimeException(C16508g.f51778k);
            }
        }
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: f */
    public byte[] mo23014f() {
        return m23097l();
    }

    @Override // com.umeng.socialize.media.AbstractC16378c
    /* renamed from: a */
    public void mo23077a(UMImage uMImage) {
        this.f51175q = uMImage;
    }

    @Override // com.umeng.socialize.media.AbstractC16378c
    /* renamed from: c */
    public UMImage mo23018c() {
        return this.f51175q;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: g */
    public final Map<String, Object> mo23012g() {
        HashMap hashMap = new HashMap();
        if (mo23073d()) {
            hashMap.put(C16443b.f51511w, this.f51196b);
            hashMap.put(C16443b.f51512x, mo23010h());
        }
        return hashMap;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: h */
    public UMediaObject.MediaType mo23010h() {
        return UMediaObject.MediaType.IMAGE;
    }

    /* renamed from: i */
    public int m23100i() {
        return this.f51177s;
    }

    /* renamed from: j */
    public File m23099j() {
        AbstractC16364c cVar = this.f51174p;
        if (cVar == null) {
            return null;
        }
        return cVar.mo23094a();
    }

    /* renamed from: k */
    public String m23098k() {
        AbstractC16364c cVar = this.f51174p;
        if (cVar == null) {
            return null;
        }
        return cVar.mo23093b();
    }

    /* renamed from: l */
    public byte[] m23097l() {
        AbstractC16364c cVar = this.f51174p;
        if (cVar == null) {
            return null;
        }
        return cVar.mo23092c();
    }

    /* renamed from: m */
    public Bitmap m23096m() {
        AbstractC16364c cVar = this.f51174p;
        if (cVar == null) {
            return null;
        }
        return cVar.mo23091d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.media.UMImage$b */
    /* loaded from: classes5.dex */
    public class C16363b extends AbstractC16364c {

        /* renamed from: b */
        private Bitmap f51183b;

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: b */
        public String mo23093b() {
            return null;
        }

        public C16363b(Bitmap bitmap) {
            this.f51183b = bitmap;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: a */
        public File mo23094a() {
            byte[] a = C16287a.m23321a(this.f51183b, UMImage.this.f51173h);
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23306b(a);
            }
            return null;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: c */
        public byte[] mo23092c() {
            return C16287a.m23321a(this.f51183b, UMImage.this.f51173h);
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: d */
        public Bitmap mo23091d() {
            return this.f51183b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.media.UMImage$d */
    /* loaded from: classes5.dex */
    public class C16365d extends AbstractC16364c {

        /* renamed from: b */
        private File f51185b;

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: b */
        public String mo23093b() {
            return null;
        }

        public C16365d(File file) {
            this.f51185b = file;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: a */
        public File mo23094a() {
            return this.f51185b;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: c */
        public byte[] mo23092c() {
            return C16287a.m23314a(this.f51185b, UMImage.this.f51173h);
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: d */
        public Bitmap mo23091d() {
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23312a(UMImage.this.m23097l());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.media.UMImage$g */
    /* loaded from: classes5.dex */
    public class C16368g extends AbstractC16364c {

        /* renamed from: b */
        private String f51190b;

        public C16368g(String str) {
            this.f51190b = null;
            this.f51190b = str;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: a */
        public File mo23094a() {
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23306b(mo23092c());
            }
            return null;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: b */
        public String mo23093b() {
            return this.f51190b;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: c */
        public byte[] mo23092c() {
            return C16287a.m23313a(this.f51190b);
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: d */
        public Bitmap mo23091d() {
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23312a(mo23092c());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.media.UMImage$a */
    /* loaded from: classes5.dex */
    public class C16362a extends AbstractC16364c {

        /* renamed from: b */
        private byte[] f51181b;

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: b */
        public String mo23093b() {
            return null;
        }

        public C16362a(byte[] bArr) {
            this.f51181b = bArr;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: a */
        public File mo23094a() {
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23306b(mo23092c());
            }
            return null;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: c */
        public byte[] mo23092c() {
            return this.f51181b;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: d */
        public Bitmap mo23091d() {
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23312a(mo23092c());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.media.UMImage$f */
    /* loaded from: classes5.dex */
    public class C16367f extends AbstractC16364c {

        /* renamed from: b */
        private Context f51187b;

        /* renamed from: c */
        private int f51188c;

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: b */
        public String mo23093b() {
            return null;
        }

        public C16367f(Context context, int i) {
            this.f51188c = 0;
            this.f51187b = context;
            this.f51188c = i;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: a */
        public File mo23094a() {
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23306b(mo23092c());
            }
            return null;
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: c */
        public byte[] mo23092c() {
            return C16287a.m23323a(this.f51187b, this.f51188c, UMImage.this.f51171f, UMImage.this.f51173h);
        }

        @Override // com.umeng.socialize.media.UMImage.AbstractC16366e
        /* renamed from: d */
        public Bitmap mo23091d() {
            if (C16506e.m22535a(mo23092c())) {
                return C16287a.m23312a(mo23092c());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.media.UMImage$c */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC16364c implements AbstractC16366e {
        AbstractC16364c() {
        }
    }

    /* renamed from: a */
    private Bitmap m23104a(Bitmap bitmap, boolean z) {
        if (this.f51176r == null) {
            return bitmap;
        }
        if (bitmap == null) {
            return null;
        }
        if (z) {
            try {
                bitmap = m23105a(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return this.f51176r.mo23395b(bitmap);
    }

    /* renamed from: a */
    private Bitmap m23108a(Context context, int i) {
        Throwable th;
        InputStream inputStream;
        Exception e;
        InputStream inputStream2;
        InputStream openRawResource;
        if (!(i == 0 || context == null)) {
            try {
                if (this.f51176r != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        inputStream2 = context.getResources().openRawResource(i);
                        try {
                            BitmapFactory.decodeStream(inputStream2, null, options);
                            m23103a(inputStream2);
                            int a = (int) m23109a(options.outWidth, options.outHeight, f51164i, f51165j);
                            if (a > 0) {
                                options.inSampleSize = a;
                            }
                            options.inJustDecodeBounds = false;
                            openRawResource = context.getResources().openRawResource(i);
                        } catch (Exception e2) {
                            e = e2;
                        }
                        try {
                            Bitmap a2 = m23104a(BitmapFactory.decodeStream(openRawResource, null, options), false);
                            m23103a(openRawResource);
                            return a2;
                        } catch (Exception e3) {
                            e = e3;
                            inputStream2 = openRawResource;
                            e.printStackTrace();
                            m23103a(inputStream2);
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = openRawResource;
                            m23103a(inputStream);
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        inputStream2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = null;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m23103a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private Bitmap m23102a(byte[] bArr) {
        if (!(bArr == null || this.f51176r == null)) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                int a = (int) m23109a(options.outWidth, options.outHeight, f51164i, f51165j);
                if (a > 0) {
                    options.inSampleSize = a;
                }
                options.inJustDecodeBounds = false;
                return m23104a(BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options), false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    private Bitmap m23105a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float a = m23109a(width, height, f51164i, f51165j);
        if (a < 0.0f) {
            return bitmap;
        }
        float f = 1.0f / a;
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        m23101b(bitmap);
        return createBitmap;
    }

    /* renamed from: b */
    private void m23101b(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: n */
    public boolean m23095n() {
        return this.f51178t;
    }
}
