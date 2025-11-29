package p067e.p068a.p069j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p067e.p068a.p073n.p074f.InternalConfig;

/* renamed from: e.a.j.v */
/* loaded from: classes.dex */
public final class SignerFactory {

    /* renamed from: a */
    public static final Map<String, Class<? extends Signer>> f11807a = new ConcurrentHashMap();

    static {
        f11807a.put("QueryStringSignerType", QueryStringSigner.class);
        f11807a.put("AWS3SignerType", AWS3Signer.class);
        f11807a.put("AWS4SignerType", AWS4Signer.class);
        f11807a.put("NoOpSignerType", NoOpSigner.class);
    }

    /* renamed from: a */
    public static void m10898a(String str, Class<? extends Signer> cls) {
        if (str == null) {
            throw new IllegalArgumentException("signerType cannot be null");
        } else if (cls != null) {
            f11807a.put(str, cls);
        } else {
            throw new IllegalArgumentException("signerClass cannot be null");
        }
    }

    /* renamed from: b */
    public static Signer m10896b(String str, String str2) {
        return m10894d(str, str2);
    }

    /* renamed from: c */
    public static Signer m10895c(String str, String str2) {
        return m10897a(str, str2);
    }

    /* renamed from: d */
    public static Signer m10894d(String str, String str2) {
        return m10897a(InternalConfig.C3920a.m10797a().m10804a(str, str2).m10796a(), str);
    }

    /* renamed from: a */
    public static Signer m10897a(String str, String str2) {
        Class<? extends Signer> cls = f11807a.get(str);
        if (cls != null) {
            try {
                Signer uVar = (Signer) cls.newInstance();
                if (uVar instanceof ServiceAwareSigner) {
                    ((ServiceAwareSigner) uVar).mo10899a(str2);
                }
                return uVar;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Cannot create an instance of " + cls.getName(), e);
            } catch (InstantiationException e2) {
                throw new IllegalStateException("Cannot create an instance of " + cls.getName(), e2);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }
}
