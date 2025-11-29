package android.support.p025v4.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.support.p025v4.content.p030a.FontResourcesParserCompat;
import android.support.p025v4.p031d.FontsContractCompat;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import com.zhihu.matisse.filter.Filter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.graphics.h */
/* loaded from: classes.dex */
public class TypefaceCompatBaseImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* renamed from: android.support.v4.graphics.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC0369a<T> {
        /* renamed from: a */
        boolean mo24140a(T t);

        /* renamed from: b */
        int mo24139b(T t);
    }

    /* renamed from: a */
    private static <T> T m24145a(T[] tArr, int i, AbstractC0369a<T> aVar) {
        int i2 = (i & 1) == 0 ? TIMGroupMemberRoleType.ROLE_TYPE_OWNER : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Filter.MAX;
        for (T t2 : tArr) {
            int abs = (Math.abs(aVar.mo24139b(t2) - i2) * 2) + (aVar.mo24140a(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public FontsContractCompat.C0335b m24146a(FontsContractCompat.C0335b[] bVarArr, int i) {
        return (FontsContractCompat.C0335b) m24145a(bVarArr, i, new AbstractC0369a<FontsContractCompat.C0335b>() { // from class: android.support.v4.graphics.h.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo24139b(FontsContractCompat.C0335b bVar) {
                return bVar.m24358c();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo24140a(FontsContractCompat.C0335b bVar) {
                return bVar.m24357d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Typeface m24148a(Context context, InputStream inputStream) {
        File a = TypefaceCompatUtil.m24138a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m24132a(a, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(a.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a.delete();
        }
    }

    /* renamed from: a */
    public Typeface mo24150a(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C0335b[] bVarArr, int i) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (bVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(m24146a(bVarArr, i).m24360a());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Typeface a = m24148a(context, inputStream);
            TypefaceCompatUtil.m24135a(inputStream);
            return a;
        } catch (IOException unused2) {
            TypefaceCompatUtil.m24135a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            TypefaceCompatUtil.m24135a(inputStream2);
            throw th;
        }
    }

    /* renamed from: a */
    private FontResourcesParserCompat.C0313c m24147a(FontResourcesParserCompat.C0312b bVar, int i) {
        return (FontResourcesParserCompat.C0313c) m24145a(bVar.m24440a(), i, new AbstractC0369a<FontResourcesParserCompat.C0313c>() { // from class: android.support.v4.graphics.h.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo24139b(FontResourcesParserCompat.C0313c cVar) {
                return cVar.m24438b();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo24140a(FontResourcesParserCompat.C0313c cVar) {
                return cVar.m24437c();
            }
        });
    }

    /* renamed from: a */
    public Typeface mo24149a(Context context, FontResourcesParserCompat.C0312b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0313c a = m24147a(bVar, i);
        if (a == null) {
            return null;
        }
        return TypefaceCompat.m24214a(context, resources, a.m24434f(), a.m24439a(), i);
    }

    /* renamed from: a */
    public Typeface mo24151a(Context context, Resources resources, int i, String str, int i2) {
        File a = TypefaceCompatUtil.m24138a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m24133a(a, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(a.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a.delete();
        }
    }
}
