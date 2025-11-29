package okhttp3.internal;

import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.AbstractC19999e;
import okhttp3.C19967a;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C19982af;
import okhttp3.C20133k;
import okhttp3.C20135l;
import okhttp3.C20154u;
import okhttp3.C20164z;
import okhttp3.internal.connection.C20034c;
import okhttp3.internal.connection.C20036d;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.p527b.AbstractC20025f;

/* renamed from: okhttp3.internal.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20008a {

    /* renamed from: a */
    public static AbstractC20008a f61594a;

    /* renamed from: a */
    public abstract int mo7567a(C19977ad.C19978a aVar);

    @Nullable
    /* renamed from: a */
    public abstract IOException mo7565a(AbstractC19999e eVar, @Nullable IOException iOException);

    /* renamed from: a */
    public abstract Socket mo7563a(C20133k kVar, C19967a aVar, C20039f fVar);

    /* renamed from: a */
    public abstract AbstractC19999e mo7556a(C20164z zVar, C19971ab abVar);

    /* renamed from: a */
    public abstract C20034c mo7562a(C20133k kVar, C19967a aVar, C20039f fVar, C19982af afVar);

    /* renamed from: a */
    public abstract C20036d mo7564a(C20133k kVar);

    /* renamed from: a */
    public abstract C20039f mo7566a(AbstractC19999e eVar);

    /* renamed from: a */
    public abstract void mo7560a(C20135l lVar, SSLSocket sSLSocket, boolean z);

    /* renamed from: a */
    public abstract void mo7559a(C20154u.C20155a aVar, String str);

    /* renamed from: a */
    public abstract void mo7558a(C20154u.C20155a aVar, String str, String str2);

    /* renamed from: a */
    public abstract void mo7557a(C20164z.C20166a aVar, AbstractC20025f fVar);

    /* renamed from: a */
    public abstract boolean mo7569a(IllegalArgumentException illegalArgumentException);

    /* renamed from: a */
    public abstract boolean mo7568a(C19967a aVar, C19967a aVar2);

    /* renamed from: a */
    public abstract boolean mo7561a(C20133k kVar, C20034c cVar);

    /* renamed from: b */
    public abstract void mo7555b(C20133k kVar, C20034c cVar);

    /* renamed from: a */
    public static void m8402a() {
        new C20164z();
    }
}
