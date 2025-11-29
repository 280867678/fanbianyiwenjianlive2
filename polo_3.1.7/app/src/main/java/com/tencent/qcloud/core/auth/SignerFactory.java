package com.tencent.qcloud.core.auth;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class SignerFactory {
    public static final String COS_XML_SIGNER = "CosXmlSigner";
    public static final Map<String, Class<? extends QCloudSigner>> SIGNERS = new ConcurrentHashMap(5);
    public static final Map<String, QCloudSigner> SIGNER_INSTANCES = new ConcurrentHashMap(5);

    static {
        SIGNERS.put(COS_XML_SIGNER, COSXmlSigner.class);
    }

    public static QCloudSigner createSigner(String str) {
        Class<? extends QCloudSigner> cls = SIGNERS.get(str);
        if (cls == null) {
            return null;
        }
        try {
            QCloudSigner qCloudSigner = (QCloudSigner) cls.newInstance();
            SIGNER_INSTANCES.put(str, qCloudSigner);
            return qCloudSigner;
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Cannot create an instance of " + cls.getName(), e2);
        } catch (InstantiationException e3) {
            throw new IllegalStateException("Cannot create an instance of " + cls.getName(), e3);
        }
    }

    public static QCloudSigner getSigner(String str) {
        return lookupAndCreateSigner(str);
    }

    public static QCloudSigner lookupAndCreateSigner(String str) {
        if (SIGNER_INSTANCES.containsKey(str)) {
            return SIGNER_INSTANCES.get(str);
        }
        return createSigner(str);
    }

    public static void registerSigner(String str, Class<? extends QCloudSigner> cls) {
        if (str == null) {
            throw new IllegalArgumentException("signerType cannot be null");
        } else if (cls != null) {
            SIGNERS.put(str, cls);
        } else {
            throw new IllegalArgumentException("signerClass cannot be null");
        }
    }

    public static <T extends QCloudSigner> void registerSigner(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("signerType cannot be null");
        } else if (t != null) {
            SIGNER_INSTANCES.put(str, t);
        } else {
            throw new IllegalArgumentException("signer instance cannot be null");
        }
    }
}
