package com.amazonaws.auth;

import com.amazonaws.internal.config.InternalConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class SignerFactory {

    /* renamed from: a */
    private static final String f6078a = "QueryStringSignerType";

    /* renamed from: b */
    private static final String f6079b = "AWS3SignerType";

    /* renamed from: c */
    private static final String f6080c = "AWS4SignerType";

    /* renamed from: d */
    private static final String f6081d = "NoOpSignerType";

    /* renamed from: e */
    private static final Map<String, Class<? extends Signer>> f6082e = new ConcurrentHashMap();

    static {
        f6082e.put(f6078a, QueryStringSigner.class);
        f6082e.put(f6079b, AWS3Signer.class);
        f6082e.put(f6080c, AWS4Signer.class);
        f6082e.put(f6081d, NoOpSigner.class);
    }

    private SignerFactory() {
    }

    /* renamed from: a */
    public static void m66152a(String str, Class<? extends Signer> cls) {
        if (str == null) {
            throw new IllegalArgumentException("signerType cannot be null");
        } else if (cls != null) {
            f6082e.put(str, cls);
        } else {
            throw new IllegalArgumentException("signerClass cannot be null");
        }
    }

    /* renamed from: a */
    public static Signer m66151a(String str, String str2) {
        return m66149c(str, str2);
    }

    /* renamed from: b */
    public static Signer m66150b(String str, String str2) {
        return m66148d(str, str2);
    }

    /* renamed from: c */
    private static Signer m66149c(String str, String str2) {
        return m66148d(InternalConfig.Factory.m65882a().m65891a(str, str2).m65881a(), str);
    }

    /* renamed from: d */
    private static Signer m66148d(String str, String str2) {
        Class<? extends Signer> cls = f6082e.get(str);
        if (cls != null) {
            try {
                Signer newInstance = cls.newInstance();
                if (newInstance instanceof ServiceAwareSigner) {
                    ((ServiceAwareSigner) newInstance).mo66154a(str2);
                }
                return newInstance;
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
