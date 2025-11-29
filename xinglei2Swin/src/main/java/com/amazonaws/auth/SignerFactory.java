package com.amazonaws.auth;

import com.amazonaws.internal.config.InternalConfig.Factory;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SignerFactory {
    private static final String NO_OP_SIGNER = "NoOpSignerType";
    private static final String QUERY_STRING_SIGNER = "QueryStringSignerType";
    private static final Map<String, Class<? extends Signer>> SIGNERS = new ConcurrentHashMap();
    private static final String VERSION_FOUR_SIGNER = "AWS4SignerType";
    private static final String VERSION_THREE_SIGNER = "AWS3SignerType";

    static {
        SIGNERS.put(QUERY_STRING_SIGNER, QueryStringSigner.class);
        SIGNERS.put(VERSION_THREE_SIGNER, AWS3Signer.class);
        SIGNERS.put(VERSION_FOUR_SIGNER, AWS4Signer.class);
        SIGNERS.put(NO_OP_SIGNER, NoOpSigner.class);
    }

    private SignerFactory() {
    }

    public static void registerSigner(String str, Class<? extends Signer> cls) {
        if (str == null) {
            throw new IllegalArgumentException("signerType cannot be null");
        } else if (cls != null) {
            SIGNERS.put(str, cls);
        } else {
            throw new IllegalArgumentException("signerClass cannot be null");
        }
    }

    public static Signer getSigner(String str, String str2) {
        return lookupAndCreateSigner(str, str2);
    }

    public static Signer getSignerByTypeAndService(String str, String str2) {
        return createSigner(str, str2);
    }

    private static Signer lookupAndCreateSigner(String str, String str2) {
        return createSigner(Factory.getInternalConfig().getSignerConfig(str, str2).getSignerType(), str);
    }

    private static Signer createSigner(String str, String str2) {
        StringBuilder stringBuilder;
        String str3 = "Cannot create an instance of ";
        Class cls = (Class) SIGNERS.get(str);
        if (cls != null) {
            try {
                Signer signer = (Signer) cls.newInstance();
                if ((signer instanceof ServiceAwareSigner) != null) {
                    ((ServiceAwareSigner) signer).setServiceName(str2);
                }
                return signer;
            } catch (String str22) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(cls.getName());
                throw new IllegalStateException(stringBuilder.toString(), str22);
            } catch (String str222) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(cls.getName());
                throw new IllegalStateException(stringBuilder.toString(), str222);
            }
        }
        throw new IllegalArgumentException();
    }
}
