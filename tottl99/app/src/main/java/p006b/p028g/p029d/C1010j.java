package p006b.p028g.p029d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.p005d.C0458c;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import p006b.p028g.p035i.C1026b;

/* renamed from: b.g.d.j */
/* loaded from: classes.dex */
public class C1010j {

    /* renamed from: a */
    private ConcurrentHashMap<Long, C0458c.C0460b> f5527a = new ConcurrentHashMap<>();

    /* renamed from: b.g.d.j$a */
    /* loaded from: classes.dex */
    public class C1011a implements AbstractC1013c<C1026b.C1032f> {
        C1011a() {
            C1010j.this = r1;
        }

        @Override // p006b.p028g.p029d.C1010j.AbstractC1013c
        /* renamed from: c */
        public int mo5830a(C1026b.C1032f c1032f) {
            return c1032f.mo5860d();
        }

        @Override // p006b.p028g.p029d.C1010j.AbstractC1013c
        /* renamed from: d */
        public boolean mo5831b(C1026b.C1032f c1032f) {
            return c1032f.mo5861e();
        }
    }

    /* renamed from: b.g.d.j$b */
    /* loaded from: classes.dex */
    public class C1012b implements AbstractC1013c<C0458c.C0461c> {
        C1012b() {
            C1010j.this = r1;
        }

        @Override // p006b.p028g.p029d.C1010j.AbstractC1013c
        /* renamed from: c */
        public int mo5830a(C0458c.C0461c c0461c) {
            return c0461c.mo2691e();
        }

        @Override // p006b.p028g.p029d.C1010j.AbstractC1013c
        /* renamed from: d */
        public boolean mo5831b(C0458c.C0461c c0461c) {
            return c0461c.mo2692f();
        }
    }

    /* renamed from: b.g.d.j$c */
    /* loaded from: classes.dex */
    public interface AbstractC1013c<T> {
        /* renamed from: a */
        int mo5830a(T t);

        /* renamed from: b */
        boolean mo5831b(T t);
    }

    /* renamed from: a */
    private void m5826a(Typeface typeface, C0458c.C0460b c0460b) {
        long m5829j = m5829j(typeface);
        if (m5829j != 0) {
            this.f5527a.put(Long.valueOf(m5829j), c0460b);
        }
    }

    /* renamed from: f */
    private C0458c.C0461c m5827f(C0458c.C0460b c0460b, int i) {
        return (C0458c.C0461c) m5828g(c0460b.mo2686a(), i, new C1012b());
    }

    /* renamed from: g */
    private static <T> T m5828g(T[] tArr, int i, AbstractC1013c<T> abstractC1013c) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        for (T t2 : tArr) {
            int abs = (Math.abs(abstractC1013c.mo5830a(t2) - i2) * 2) + (abstractC1013c.mo5831b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* renamed from: j */
    private static long m5829j(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    /* renamed from: b */
    public Typeface mo5816b(Context context, C0458c.C0460b c0460b, Resources resources, int i) {
        C0458c.C0461c m5827f = m5827f(c0460b, i);
        if (m5827f == null) {
            return null;
        }
        Typeface m5785d = C1004d.m5785d(context, resources, m5827f.mo2688b(), m5827f.mo2687a(), i);
        m5826a(m5785d, c0460b);
        return m5785d;
    }

    /* renamed from: c */
    public Typeface mo5817c(Context context, CancellationSignal cancellationSignal, C1026b.C1032f[] c1032fArr, int i) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (c1032fArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(mo5828h(c1032fArr, i).mo5859c());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Typeface mo5827d = mo5827d(context, inputStream);
            C1014k.m5846a(inputStream);
            return mo5827d;
        } catch (IOException unused2) {
            C1014k.m5846a(inputStream);
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = inputStream;
            C1014k.m5846a(inputStream2);
            throw th;
        }
    }

    /* renamed from: d */
    public Typeface mo5827d(Context context, InputStream inputStream) {
        File m5850e = C1014k.m5850e(context);
        if (m5850e == null) {
            return null;
        }
        try {
            if (C1014k.m5849d(m5850e, inputStream)) {
                return Typeface.createFromFile(m5850e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m5850e.delete();
        }
    }

    /* renamed from: e */
    public Typeface mo5819e(Context context, Resources resources, int i, String str, int i2) {
        File m5850e = C1014k.m5850e(context);
        if (m5850e == null) {
            return null;
        }
        try {
            if (C1014k.m5848c(m5850e, resources, i)) {
                return Typeface.createFromFile(m5850e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m5850e.delete();
        }
    }

    /* renamed from: h */
    public C1026b.C1032f mo5828h(C1026b.C1032f[] c1032fArr, int i) {
        return (C1026b.C1032f) m5828g(c1032fArr, i, new C1011a());
    }

    /* renamed from: i */
    public C0458c.C0460b mo5829i(Typeface typeface) {
        long m5829j = m5829j(typeface);
        if (m5829j == 0) {
            return null;
        }
        return this.f5527a.get(Long.valueOf(m5829j));
    }
}
