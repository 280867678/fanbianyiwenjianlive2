package androidx.versionedparcelable;

import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import java.io.InputStream;
import java.io.OutputStream;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.versionedparcelable.c */
/* loaded from: classes2.dex */
public class C0992c {
    private C0992c() {
    }

    /* renamed from: a */
    public static Parcelable m70436a(AbstractC0998g gVar) {
        return new ParcelImpl(gVar);
    }

    /* renamed from: a */
    public static <T extends AbstractC0998g> T m70437a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).m70523a();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    /* renamed from: a */
    public static void m70435a(AbstractC0998g gVar, OutputStream outputStream) {
        C0995f fVar = new C0995f(null, outputStream);
        fVar.m70506a(gVar);
        fVar.mo70416b();
    }

    /* renamed from: a */
    public static <T extends AbstractC0998g> T m70434a(InputStream inputStream) {
        return (T) new C0995f(inputStream, null).m70441t();
    }
}
