package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationDetails;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChooseMfaContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ForgotPasswordContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.MultiFactorAuthenticationContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.NewPasswordContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.RegisterMfaContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.VerifyMfaContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoInternalErrorException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoNotAuthorizedException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.DevicesHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GetDetailsHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.RegisterMfaHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.UpdateAttributesHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoAccessToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoIdToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoRefreshToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoDeviceHelper;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoSecretHash;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.Hkdf;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProvider;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.AssociateSoftwareTokenRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AssociateSoftwareTokenResult;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.AuthenticationResultType;
import com.amazonaws.services.cognitoidentityprovider.model.ChangePasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CodeDeliveryDetailsType;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmDeviceResult;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmForgotPasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmSignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceSecretVerifierConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceType;
import com.amazonaws.services.cognitoidentityprovider.model.ForgotPasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ForgotPasswordResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserAttributeVerificationCodeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserAttributeVerificationCodeResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutRequest;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthRequest;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesResult;
import com.amazonaws.services.cognitoidentityprovider.model.NewDeviceMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.ResendConfirmationCodeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ResendConfirmationCodeResult;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import com.amazonaws.services.cognitoidentityprovider.model.SMSMfaSettingsType;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserMFAPreferenceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserSettingsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaSettingsType;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesResult;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenRequest;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenResponseType;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenResult;
import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeResult;
import com.amazonaws.util.Base64;
import com.amazonaws.util.StringUtils;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class CognitoUser {
    private static final Object GET_CACHED_SESSION_LOCK = new Object();
    private static final Log LOGGER = LogFactory.getLog(CognitoUser.class);
    private static final int SRP_RADIX = 16;
    private CognitoUserSession cipSession = null;
    private final String clientId;
    private final String clientSecret;
    private final AmazonCognitoIdentityProvider cognitoIdentityProviderClient;
    private final Context context;
    private String deviceKey = null;
    private final CognitoUserPool pool;
    private String secretHash;
    private String userId;
    private String usernameInternal;

    private static class AuthenticationHelper {
        private static final String DERIVED_KEY_INFO = "Caldera Derived Key";
        private static final int DERIVED_KEY_SIZE = 16;
        private static final int EPHEMERAL_KEY_LENGTH = 1024;
        private static final BigInteger GG = BigInteger.valueOf(2);
        private static final String HEX_N = "FFFFFFFFFFFFFFFFC90FDAA22168C234C4C6628B80DC1CD129024E088A67CC74020BBEA63B139B22514A08798E3404DDEF9519B3CD3A431B302B0A6DF25F14374FE1356D6D51C245E485B576625E7EC6F44C42E9A637ED6B0BFF5CB6F406B7EDEE386BFB5A899FA5AE9F24117C4B1FE649286651ECE45B3DC2007CB8A163BF0598DA48361C55D39A69163FA8FD24CF5F83655D23DCA3AD961C62F356208552BB9ED529077096966D670C354E4ABC9804F1746C08CA18217C32905E462E36CE3BE39E772C180E86039B2783A2EC07A28FB5C55DF06F4C52C9DE2BCBF6955817183995497CEA956AE515D2261898FA051015728E5A8AAAC42DAD33170D04507A33A85521ABDF1CBA64ECFB850458DBEF0A8AEA71575D060C7DB3970F85A6E1E4C7ABF5AE8CDB0933D71E8C94E04A25619DCEE3D2261AD2EE6BF12FFA06D98A0864D87602733EC86A64521F2B18177B200CBBE117577A615D6C770988C0BAD946E208E24FA074E5AB3143DB5BFCE0FD108E4B82D120A93AD2CAFFFFFFFFFFFFFFFF";
        private static final BigInteger KK;
        private static final BigInteger N = new BigInteger(HEX_N, 16);
        private static final SecureRandom SECURE_RANDOM;
        private static final ThreadLocal<MessageDigest> THREAD_MESSAGE_DIGEST = new ThreadLocal<MessageDigest>() {
            protected MessageDigest initialValue() {
                try {
                    return MessageDigest.getInstance("SHA-256");
                } catch (Throwable e) {
                    throw new CognitoInternalErrorException("Exception in authentication", e);
                }
            }
        };
        private BigInteger A;
        private BigInteger a;
        private String poolName;

        public AuthenticationHelper(String str) {
            do {
                this.a = new BigInteger(1024, SECURE_RANDOM).mod(N);
                this.A = GG.modPow(this.a, N);
            } while (this.A.mod(N).equals(BigInteger.ZERO));
            Object obj = "_";
            if (str.contains(obj)) {
                this.poolName = str.split(obj, 2)[1];
            } else {
                this.poolName = str;
            }
        }

        public BigInteger geta() {
            return this.a;
        }

        public BigInteger getA() {
            return this.A;
        }

        static {
            try {
                SECURE_RANDOM = SecureRandom.getInstance("SHA1PRNG");
                MessageDigest messageDigest = (MessageDigest) THREAD_MESSAGE_DIGEST.get();
                messageDigest.reset();
                messageDigest.update(N.toByteArray());
                KK = new BigInteger(1, messageDigest.digest(GG.toByteArray()));
            } catch (Throwable e) {
                throw new CognitoInternalErrorException(e.getMessage(), e);
            }
        }

        public byte[] getPasswordAuthenticationKey(String str, String str2, BigInteger bigInteger, BigInteger bigInteger2) {
            MessageDigest messageDigest = (MessageDigest) THREAD_MESSAGE_DIGEST.get();
            messageDigest.reset();
            messageDigest.update(this.A.toByteArray());
            BigInteger bigInteger3 = new BigInteger(1, messageDigest.digest(bigInteger.toByteArray()));
            if (bigInteger3.equals(BigInteger.ZERO)) {
                throw new CognitoInternalErrorException("Hash of A and B cannot be zero");
            }
            messageDigest.reset();
            messageDigest.update(this.poolName.getBytes(StringUtils.UTF8));
            messageDigest.update(str.getBytes(StringUtils.UTF8));
            messageDigest.update(":".getBytes(StringUtils.UTF8));
            str = messageDigest.digest(str2.getBytes(StringUtils.UTF8));
            messageDigest.reset();
            messageDigest.update(bigInteger2.toByteArray());
            str2 = new BigInteger(1, messageDigest.digest(str));
            str = bigInteger.subtract(KK.multiply(GG.modPow(str2, N))).modPow(this.a.add(bigInteger3.multiply(str2)), N).mod(N);
            try {
                str2 = Hkdf.getInstance("HmacSHA256");
                str2.init(str.toByteArray(), bigInteger3.toByteArray());
                return str2.deriveKey(DERIVED_KEY_INFO, 16);
            } catch (String str3) {
                throw new CognitoInternalErrorException(str3.getMessage(), str3);
            }
        }
    }

    protected CognitoUser(CognitoUserPool cognitoUserPool, String str, String str2, String str3, String str4, AmazonCognitoIdentityProvider amazonCognitoIdentityProvider, Context context) {
        this.pool = cognitoUserPool;
        this.context = context;
        this.userId = str;
        this.cognitoIdentityProviderClient = amazonCognitoIdentityProvider;
        this.clientId = str2;
        this.clientSecret = str3;
        this.secretHash = str4;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserPoolId() {
        return this.pool.getUserPoolId();
    }

    protected AmazonCognitoIdentityProvider getCognitoIdentityProviderClient() {
        return this.cognitoIdentityProviderClient;
    }

    public void confirmSignUpInBackground(final String str, final boolean z, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.confirmSignUpInternal(str, z);
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void confirmSignUp(String str, boolean z, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                confirmSignUpInternal(str, z);
                genericHandler.onSuccess();
                return;
            } catch (String str2) {
                genericHandler.onFailure(str2);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void confirmSignUpInternal(String str, boolean z) {
        str = new ConfirmSignUpRequest().withClientId(this.clientId).withSecretHash(this.secretHash).withUsername(this.userId).withConfirmationCode(str).withForceAliasCreation(Boolean.valueOf(z)).withUserContextData(getUserContextData());
        z = this.pool.getPinpointEndpointId();
        if (z) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(z);
            str.setAnalyticsMetadata(analyticsMetadataType);
        }
        this.cognitoIdentityProviderClient.confirmSignUp(str);
    }

    public void resendConfirmationCodeInBackground(final VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        final ResendConfirmationCodeResult access$200 = CognitoUser.this.resendConfirmationCodeInternal();
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                verificationHandler.onSuccess(new CognitoUserCodeDeliveryDetails(access$200.getCodeDeliveryDetails()));
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                verificationHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void resendConfirmationCode(VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            try {
                verificationHandler.onSuccess(new CognitoUserCodeDeliveryDetails(resendConfirmationCodeInternal().getCodeDeliveryDetails()));
                return;
            } catch (Exception e) {
                verificationHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private ResendConfirmationCodeResult resendConfirmationCodeInternal() {
        ResendConfirmationCodeRequest withSecretHash = new ResendConfirmationCodeRequest().withUsername(this.userId).withClientId(this.clientId).withSecretHash(this.secretHash);
        String pinpointEndpointId = this.pool.getPinpointEndpointId();
        withSecretHash.setUserContextData(getUserContextData());
        if (pinpointEndpointId != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(pinpointEndpointId);
            withSecretHash.setAnalyticsMetadata(analyticsMetadataType);
        }
        return this.cognitoIdentityProviderClient.resendConfirmationCode(withSecretHash);
    }

    public void forgotPasswordInBackground(final ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        final ForgotPasswordContinuation forgotPasswordContinuation = new ForgotPasswordContinuation(this, new CognitoUserCodeDeliveryDetails(CognitoUser.this.forgotPasswordInternal().getCodeDeliveryDetails()), true, forgotPasswordHandler);
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                forgotPasswordHandler.getResetCode(forgotPasswordContinuation);
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                forgotPasswordHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void forgotPassword(ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            try {
                forgotPasswordHandler.getResetCode(new ForgotPasswordContinuation(this, new CognitoUserCodeDeliveryDetails(forgotPasswordInternal().getCodeDeliveryDetails()), false, forgotPasswordHandler));
                return;
            } catch (Exception e) {
                forgotPasswordHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private ForgotPasswordResult forgotPasswordInternal() {
        ForgotPasswordRequest forgotPasswordRequest = new ForgotPasswordRequest();
        forgotPasswordRequest.setClientId(this.clientId);
        forgotPasswordRequest.setSecretHash(this.secretHash);
        forgotPasswordRequest.setUsername(this.userId);
        forgotPasswordRequest.setUserContextData(getUserContextData());
        String pinpointEndpointId = this.pool.getPinpointEndpointId();
        if (pinpointEndpointId != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(pinpointEndpointId);
            forgotPasswordRequest.setAnalyticsMetadata(analyticsMetadataType);
        }
        return this.cognitoIdentityProviderClient.forgotPassword(forgotPasswordRequest);
    }

    public void confirmPasswordInBackground(final String str, final String str2, final ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.confirmPasswordInternal(str, str2);
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                forgotPasswordHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                forgotPasswordHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void confirmPassword(String str, String str2, ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            try {
                confirmPasswordInternal(str, str2);
                forgotPasswordHandler.onSuccess();
                return;
            } catch (String str3) {
                forgotPasswordHandler.onFailure(str3);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void confirmPasswordInternal(String str, String str2) {
        ConfirmForgotPasswordRequest confirmForgotPasswordRequest = new ConfirmForgotPasswordRequest();
        confirmForgotPasswordRequest.setUsername(this.userId);
        confirmForgotPasswordRequest.setClientId(this.clientId);
        confirmForgotPasswordRequest.setSecretHash(this.secretHash);
        confirmForgotPasswordRequest.setConfirmationCode(str);
        confirmForgotPasswordRequest.setPassword(str2);
        confirmForgotPasswordRequest.setUserContextData(getUserContextData());
        str = this.pool.getPinpointEndpointId();
        if (str != null) {
            str2 = new AnalyticsMetadataType();
            str2.setAnalyticsEndpointId(str);
            confirmForgotPasswordRequest.setAnalyticsMetadata(str2);
        }
        this.cognitoIdentityProviderClient.confirmForgotPassword(confirmForgotPasswordRequest);
    }

    public void getSessionInBackground(final AuthenticationHandler authenticationHandler) {
        if (authenticationHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                    /*
                    r3 = this;
                    r0 = new android.os.Handler;
                    r1 = com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.this;
                    r1 = r1.context;
                    r1 = r1.getMainLooper();
                    r0.<init>(r1);
                    r1 = com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.this;	 Catch:{ CognitoNotAuthorizedException -> 0x0022, Exception -> 0x001a }
                    r1.getCachedSession();	 Catch:{ CognitoNotAuthorizedException -> 0x0022, Exception -> 0x001a }
                    r1 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser$5$1;	 Catch:{ CognitoNotAuthorizedException -> 0x0022, Exception -> 0x001a }
                    r1.<init>();	 Catch:{ CognitoNotAuthorizedException -> 0x0022, Exception -> 0x001a }
                    goto L_0x0027;
                L_0x001a:
                    r1 = move-exception;
                    r2 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser$5$3;
                    r2.<init>(r1);
                    r1 = r2;
                    goto L_0x0027;
                L_0x0022:
                    r1 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser$5$2;
                    r1.<init>();
                L_0x0027:
                    r0.post(r1);
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.5.run():void");
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void getSession(com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        if (r4 == 0) goto L_0x0026;
    L_0x0002:
        r3.getCachedSession();	 Catch:{ InvalidParameterException -> 0x0021, CognitoNotAuthorizedException -> 0x0011, Exception -> 0x000c }
        r0 = r3.cipSession;	 Catch:{ InvalidParameterException -> 0x0021, CognitoNotAuthorizedException -> 0x0011, Exception -> 0x000c }
        r1 = 0;	 Catch:{ InvalidParameterException -> 0x0021, CognitoNotAuthorizedException -> 0x0011, Exception -> 0x000c }
        r4.onSuccess(r0, r1);	 Catch:{ InvalidParameterException -> 0x0021, CognitoNotAuthorizedException -> 0x0011, Exception -> 0x000c }
        goto L_0x0025;
    L_0x000c:
        r0 = move-exception;
        r4.onFailure(r0);
        goto L_0x0025;
    L_0x0011:
        r0 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation;
        r1 = r3.context;
        r2 = 0;
        r0.<init>(r3, r1, r2, r4);
        r1 = r3.getUserId();
        r4.getAuthenticationDetails(r0, r1);
        goto L_0x0025;
    L_0x0021:
        r0 = move-exception;
        r4.onFailure(r0);
    L_0x0025:
        return;
    L_0x0026:
        r4 = new com.amazonaws.services.cognitoidentityprovider.model.InvalidParameterException;
        r0 = "callback is null";
        r4.<init>(r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.getSession(com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler):void");
    }

    public Runnable initiateUserAuthentication(AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        authenticationDetails = _initiateUserAuthentication(authenticationDetails, new AuthenticationHandler() {
            public void onSuccess(final CognitoUserSession cognitoUserSession, final CognitoDevice cognitoDevice) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            authenticationHandler.onSuccess(cognitoUserSession, cognitoDevice);
                        }
                    });
                } else {
                    authenticationHandler.onSuccess(cognitoUserSession, cognitoDevice);
                }
            }

            public void getAuthenticationDetails(final AuthenticationContinuation authenticationContinuation, final String str) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            authenticationHandler.getAuthenticationDetails(authenticationContinuation, str);
                        }
                    });
                } else {
                    authenticationHandler.getAuthenticationDetails(authenticationContinuation, str);
                }
            }

            public void getMFACode(final MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            authenticationHandler.getMFACode(multiFactorAuthenticationContinuation);
                        }
                    });
                } else {
                    authenticationHandler.getMFACode(multiFactorAuthenticationContinuation);
                }
            }

            public void authenticationChallenge(final ChallengeContinuation challengeContinuation) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            authenticationHandler.authenticationChallenge(challengeContinuation);
                        }
                    });
                } else {
                    authenticationHandler.authenticationChallenge(challengeContinuation);
                }
            }

            public void onFailure(final Exception exception) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            authenticationHandler.onFailure(exception);
                        }
                    });
                } else {
                    authenticationHandler.onFailure(exception);
                }
            }
        }, z);
        return z ? new Runnable() {
            public void run() {
                new Thread(new Runnable() {
                    public void run() {
                        authenticationDetails.run();
                    }
                }).start();
            }
        } : authenticationDetails;
    }

    Runnable _initiateUserAuthentication(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, boolean z) {
        if (CognitoServiceConstants.CHLG_TYPE_USER_PASSWORD_VERIFIER.equals(authenticationDetails.getAuthenticationType())) {
            return startWithUserSrpAuth(authenticationDetails, authenticationHandler, z);
        }
        if (CognitoServiceConstants.CHLG_TYPE_CUSTOM_CHALLENGE.equals(authenticationDetails.getAuthenticationType())) {
            return startWithCustomAuth(authenticationDetails, authenticationHandler, z);
        }
        if (CognitoServiceConstants.CHLG_TYPE_USER_PASSWORD.equals(authenticationDetails.getAuthenticationType())) {
            return startWithUserPasswordAuth(authenticationDetails, authenticationHandler, z);
        }
        return new Runnable() {
            public void run() {
                AuthenticationHandler authenticationHandler = authenticationHandler;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unsupported authentication type ");
                stringBuilder.append(authenticationDetails.getAuthenticationType());
                authenticationHandler.onFailure(new CognitoParameterInvalidException(stringBuilder.toString()));
            }
        };
    }

    public Runnable respondToMfaChallenge(String str, RespondToAuthChallengeResult respondToAuthChallengeResult, AuthenticationHandler authenticationHandler, boolean z) {
        RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
        Map hashMap = new HashMap();
        if ("SMS_MFA".equals(respondToAuthChallengeResult.getChallengeName())) {
            hashMap.put(CognitoServiceConstants.CHLG_RESP_SMS_MFA_CODE, str);
        } else {
            if (CognitoServiceConstants.CHLG_TYPE_SOFTWARE_TOKEN_MFA.equals(respondToAuthChallengeResult.getChallengeName())) {
                hashMap.put(CognitoServiceConstants.CHLG_RESP_SOFTWARE_TOKEN_MFA_CODE, str);
            }
        }
        hashMap.put("USERNAME", this.usernameInternal);
        hashMap.put("DEVICE_KEY", this.deviceKey);
        hashMap.put("SECRET_HASH", this.secretHash);
        respondToAuthChallengeRequest.setClientId(this.clientId);
        respondToAuthChallengeRequest.setSession(respondToAuthChallengeResult.getSession());
        respondToAuthChallengeRequest.setChallengeName(respondToAuthChallengeResult.getChallengeName());
        respondToAuthChallengeRequest.setChallengeResponses(hashMap);
        respondToAuthChallengeRequest.setUserContextData(getUserContextData());
        return respondToChallenge(respondToAuthChallengeRequest, authenticationHandler, z);
    }

    protected CognitoUserSession getCachedSession() {
        synchronized (GET_CACHED_SESSION_LOCK) {
            if (this.userId == null) {
                throw new CognitoNotAuthorizedException("User-ID is null");
            } else if (this.cipSession == null || !this.cipSession.isValidForThreshold()) {
                r1 = readCachedTokens();
                if (r1.isValidForThreshold()) {
                    this.cipSession = r1;
                    r1 = this.cipSession;
                    return r1;
                } else if (r1.getRefreshToken() != null) {
                    try {
                        this.cipSession = refreshSession(r1);
                        cacheTokens(this.cipSession);
                        r1 = this.cipSession;
                        return r1;
                    } catch (Throwable e) {
                        clearCachedTokens();
                        throw new CognitoNotAuthorizedException("User is not authenticated", e);
                    } catch (Throwable e2) {
                        clearCachedTokens();
                        throw new CognitoNotAuthorizedException("User does not exist", e2);
                    } catch (Throwable e22) {
                        throw new CognitoInternalErrorException("Failed to authenticate user", e22);
                    }
                } else {
                    throw new CognitoNotAuthorizedException("User is not authenticated");
                }
            } else {
                r1 = this.cipSession;
                return r1;
            }
        }
    }

    public void changePasswordInBackground(String str, String str2, GenericHandler genericHandler) {
        if (genericHandler != null) {
            final CognitoUser cognitoUser = this;
            final String str3 = str;
            final String str4 = str2;
            final GenericHandler genericHandler2 = genericHandler;
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.changePasswordInternal(str3, str4, cognitoUser.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler2.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler2.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void changePassword(String str, String str2, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                changePasswordInternal(str, str2, getCachedSession());
                genericHandler.onSuccess();
                return;
            } catch (String str3) {
                genericHandler.onFailure(str3);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void changePasswordInternal(String str, String str2, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        ChangePasswordRequest changePasswordRequest = new ChangePasswordRequest();
        changePasswordRequest.setPreviousPassword(str);
        changePasswordRequest.setProposedPassword(str2);
        changePasswordRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        this.cognitoIdentityProviderClient.changePassword(changePasswordRequest);
    }

    public void getDetailsInBackground(final GetDetailsHandler getDetailsHandler) {
        if (getDetailsHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        final CognitoUserDetails access$700 = CognitoUser.this.getUserDetailsInternal(this.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                getDetailsHandler.onSuccess(access$700);
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                getDetailsHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void getDetails(GetDetailsHandler getDetailsHandler) {
        if (getDetailsHandler != null) {
            try {
                getDetailsHandler.onSuccess(getUserDetailsInternal(getCachedSession()));
                return;
            } catch (Exception e) {
                getDetailsHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private CognitoUserDetails getUserDetailsInternal(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        GetUserRequest getUserRequest = new GetUserRequest();
        getUserRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        cognitoUserSession = this.cognitoIdentityProviderClient.getUser(getUserRequest);
        return new CognitoUserDetails(new CognitoUserAttributes(cognitoUserSession.getUserAttributes()), new CognitoUserSettings(cognitoUserSession.getMFAOptions()));
    }

    public void getAttributeVerificationCodeInBackground(final String str, final VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        final GetUserAttributeVerificationCodeResult access$800 = CognitoUser.this.getAttributeVerificationCodeInternal(str, this.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                verificationHandler.onSuccess(new CognitoUserCodeDeliveryDetails(access$800.getCodeDeliveryDetails()));
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                verificationHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void getAttributeVerificationCode(String str, VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            try {
                verificationHandler.onSuccess(new CognitoUserCodeDeliveryDetails(getAttributeVerificationCodeInternal(str, getCachedSession()).getCodeDeliveryDetails()));
                return;
            } catch (String str2) {
                verificationHandler.onFailure(str2);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private GetUserAttributeVerificationCodeResult getAttributeVerificationCodeInternal(String str, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        GetUserAttributeVerificationCodeRequest getUserAttributeVerificationCodeRequest = new GetUserAttributeVerificationCodeRequest();
        getUserAttributeVerificationCodeRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        getUserAttributeVerificationCodeRequest.setAttributeName(str);
        return this.cognitoIdentityProviderClient.getUserAttributeVerificationCode(getUserAttributeVerificationCodeRequest);
    }

    public void verifyAttributeInBackground(String str, String str2, GenericHandler genericHandler) {
        if (genericHandler != null) {
            final CognitoUser cognitoUser = this;
            final String str3 = str;
            final String str4 = str2;
            final GenericHandler genericHandler2 = genericHandler;
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.verifyAttributeInternal(str3, str4, cognitoUser.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler2.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler2.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void verifyAttribute(String str, String str2, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                verifyAttributeInternal(str, str2, getCachedSession());
                genericHandler.onSuccess();
                return;
            } catch (String str3) {
                genericHandler.onFailure(str3);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private VerifyUserAttributeResult verifyAttributeInternal(String str, String str2, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        VerifyUserAttributeRequest verifyUserAttributeRequest = new VerifyUserAttributeRequest();
        verifyUserAttributeRequest.setAttributeName(str);
        verifyUserAttributeRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        verifyUserAttributeRequest.setCode(str2);
        return this.cognitoIdentityProviderClient.verifyUserAttribute(verifyUserAttributeRequest);
    }

    public void associateSoftwareTokenInBackground(final String str, final RegisterMfaHandler registerMfaHandler) {
        if (registerMfaHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        AssociateSoftwareTokenResult access$1100;
                        Object obj;
                        CognitoUserSession cachedSession = this.getCachedSession();
                        if (StringUtils.isBlank(str)) {
                            access$1100 = CognitoUser.this.associateTotpMfaInternalWithTokens(cachedSession);
                            obj = null;
                        } else {
                            access$1100 = CognitoUser.this.associateTotpMfaInternalWithSession(str);
                            obj = 1;
                        }
                        final String session = access$1100.getSession();
                        final Map hashMap = new HashMap();
                        hashMap.put("type", CognitoServiceConstants.CHLG_TYPE_SOFTWARE_TOKEN_MFA);
                        hashMap.put("secretKey", access$1100.getSecretCode());
                        if (obj != null) {
                            anonymousClass1 = new Runnable() {
                                public void run() {
                                    AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                                    RegisterMfaHandler registerMfaHandler = registerMfaHandler;
                                    Context access$000 = CognitoUser.this.context;
                                    String access$1200 = CognitoUser.this.clientId;
                                    anonymousClass13 = AnonymousClass13.this;
                                    registerMfaHandler.onVerify(new VerifyMfaContinuation(access$000, access$1200, this, registerMfaHandler, hashMap, true, session, true));
                                }
                            };
                        } else {
                            anonymousClass1 = new Runnable() {
                                public void run() {
                                    AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                                    RegisterMfaHandler registerMfaHandler = registerMfaHandler;
                                    Context access$000 = CognitoUser.this.context;
                                    String access$1200 = CognitoUser.this.clientId;
                                    anonymousClass13 = AnonymousClass13.this;
                                    registerMfaHandler.onVerify(new VerifyMfaContinuation(access$000, access$1200, this, registerMfaHandler, hashMap, false, session, true));
                                }
                            };
                        }
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                registerMfaHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void associateSoftwareToken(String str, RegisterMfaHandler registerMfaHandler) {
        if (registerMfaHandler != null) {
            try {
                boolean z;
                CognitoUserSession cachedSession = getCachedSession();
                if (StringUtils.isBlank(str)) {
                    str = associateTotpMfaInternalWithTokens(cachedSession);
                    z = false;
                } else {
                    str = associateTotpMfaInternalWithSession(str);
                    z = true;
                }
                String session = str.getSession();
                Map hashMap = new HashMap();
                hashMap.put("type", CognitoServiceConstants.CHLG_TYPE_SOFTWARE_TOKEN_MFA);
                hashMap.put("secretKey", str.getSecretCode());
                registerMfaHandler.onVerify(new VerifyMfaContinuation(this.context, this.clientId, this, registerMfaHandler, hashMap, z, session, false));
                return;
            } catch (String str2) {
                registerMfaHandler.onFailure(str2);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private AssociateSoftwareTokenResult associateTotpMfaInternalWithTokens(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        AssociateSoftwareTokenRequest associateSoftwareTokenRequest = new AssociateSoftwareTokenRequest();
        associateSoftwareTokenRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        return associateTotpMfaInternal(associateSoftwareTokenRequest);
    }

    private AssociateSoftwareTokenResult associateTotpMfaInternalWithSession(String str) {
        if (str != null) {
            AssociateSoftwareTokenRequest associateSoftwareTokenRequest = new AssociateSoftwareTokenRequest();
            associateSoftwareTokenRequest.setSession(str);
            return associateTotpMfaInternal(associateSoftwareTokenRequest);
        }
        throw new CognitoNotAuthorizedException("session token is invalid");
    }

    private AssociateSoftwareTokenResult associateTotpMfaInternal(AssociateSoftwareTokenRequest associateSoftwareTokenRequest) {
        return this.cognitoIdentityProviderClient.associateSoftwareToken(associateSoftwareTokenRequest);
    }

    public void verifySoftwareTokenInBackground(String str, String str2, String str3, RegisterMfaHandler registerMfaHandler) {
        if (registerMfaHandler != null) {
            final CognitoUser cognitoUser = this;
            final String str4 = str;
            final String str5 = str2;
            final String str6 = str3;
            final RegisterMfaHandler registerMfaHandler2 = registerMfaHandler;
            new Thread(new Runnable() {
                public void run() {
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    Runnable anonymousClass1;
                    try {
                        VerifySoftwareTokenResult access$1400;
                        Object obj;
                        CognitoUserSession cachedSession = cognitoUser.getCachedSession();
                        if (StringUtils.isBlank(str4)) {
                            access$1400 = CognitoUser.this.verifyTotpAssociationWithTokens(cachedSession, str5, str6);
                            obj = null;
                        } else {
                            access$1400 = CognitoUser.this.verifyTotpAssociationWithSession(str4, str5, str6);
                            obj = 1;
                        }
                        final String session = access$1400.getSession();
                        if (VerifySoftwareTokenResponseType.ERROR.equals(access$1400.getStatus())) {
                            throw new CognitoInternalErrorException("verification failed");
                        }
                        if (obj != null) {
                            anonymousClass1 = new Runnable() {
                                public void run() {
                                    registerMfaHandler2.onSuccess(session);
                                }
                            };
                        } else {
                            anonymousClass1 = new Runnable() {
                                public void run() {
                                    registerMfaHandler2.onSuccess(null);
                                }
                            };
                        }
                        handler.post(anonymousClass1);
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                registerMfaHandler2.onFailure(e);
                            }
                        };
                    }
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void verifySoftwareToken(String str, String str2, String str3, RegisterMfaHandler registerMfaHandler) {
        if (registerMfaHandler != null) {
            try {
                CognitoUserSession cachedSession = getCachedSession();
                if (StringUtils.isBlank(str)) {
                    str = verifyTotpAssociationWithTokens(cachedSession, str2, str3);
                    str2 = null;
                } else {
                    str = verifyTotpAssociationWithSession(str, str2, str3);
                    str2 = true;
                }
                str3 = str.getSession();
                if (VerifySoftwareTokenResponseType.ERROR.equals(str.getStatus()) != null) {
                    throw new CognitoInternalErrorException("verification failed");
                } else if (str2 != null) {
                    registerMfaHandler.onSuccess(str3);
                    return;
                } else {
                    registerMfaHandler.onSuccess(null);
                    return;
                }
            } catch (String str4) {
                registerMfaHandler.onFailure(str4);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private VerifySoftwareTokenResult verifyTotpAssociationWithTokens(CognitoUserSession cognitoUserSession, String str, String str2) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        VerifySoftwareTokenRequest verifySoftwareTokenRequest = new VerifySoftwareTokenRequest();
        verifySoftwareTokenRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        verifySoftwareTokenRequest.setUserCode(str);
        verifySoftwareTokenRequest.setFriendlyDeviceName(str2);
        return verifyTotpAssociationInternal(verifySoftwareTokenRequest);
    }

    private VerifySoftwareTokenResult verifyTotpAssociationWithSession(String str, String str2, String str3) {
        if (str != null) {
            VerifySoftwareTokenRequest verifySoftwareTokenRequest = new VerifySoftwareTokenRequest();
            verifySoftwareTokenRequest.setSession(str);
            verifySoftwareTokenRequest.setUserCode(str2);
            verifySoftwareTokenRequest.setFriendlyDeviceName(str3);
            return verifyTotpAssociationInternal(verifySoftwareTokenRequest);
        }
        throw new CognitoNotAuthorizedException("session token is invalid");
    }

    private VerifySoftwareTokenResult verifyTotpAssociationInternal(VerifySoftwareTokenRequest verifySoftwareTokenRequest) {
        return this.cognitoIdentityProviderClient.verifySoftwareToken(verifySoftwareTokenRequest);
    }

    public void updateAttributesInBackground(final CognitoUserAttributes cognitoUserAttributes, final UpdateAttributesHandler updateAttributesHandler) {
        if (updateAttributesHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        UpdateUserAttributesResult access$1500 = CognitoUser.this.updateAttributesInternal(cognitoUserAttributes, this.getCachedSession());
                        final List arrayList = new ArrayList();
                        if (access$1500.getCodeDeliveryDetailsList() != null) {
                            for (CodeDeliveryDetailsType cognitoUserCodeDeliveryDetails : access$1500.getCodeDeliveryDetailsList()) {
                                arrayList.add(new CognitoUserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails));
                            }
                        }
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                updateAttributesHandler.onSuccess(arrayList);
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                updateAttributesHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void updateAttributes(CognitoUserAttributes cognitoUserAttributes, UpdateAttributesHandler updateAttributesHandler) {
        if (updateAttributesHandler != null) {
            try {
                cognitoUserAttributes = updateAttributesInternal(cognitoUserAttributes, getCachedSession());
                List arrayList = new ArrayList();
                if (cognitoUserAttributes.getCodeDeliveryDetailsList() != null) {
                    for (CodeDeliveryDetailsType cognitoUserCodeDeliveryDetails : cognitoUserAttributes.getCodeDeliveryDetailsList()) {
                        arrayList.add(new CognitoUserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails));
                    }
                }
                updateAttributesHandler.onSuccess(arrayList);
                return;
            } catch (CognitoUserAttributes cognitoUserAttributes2) {
                updateAttributesHandler.onFailure(cognitoUserAttributes2);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private UpdateUserAttributesResult updateAttributesInternal(CognitoUserAttributes cognitoUserAttributes, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        UpdateUserAttributesRequest updateUserAttributesRequest = new UpdateUserAttributesRequest();
        updateUserAttributesRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        updateUserAttributesRequest.setUserAttributes(cognitoUserAttributes.getAttributesList());
        return this.cognitoIdentityProviderClient.updateUserAttributes(updateUserAttributesRequest);
    }

    public void deleteAttributesInBackground(final List<String> list, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.deleteAttributesInternal(list, this.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void deleteAttributes(List<String> list, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                deleteAttributesInternal(list, getCachedSession());
                genericHandler.onSuccess();
                return;
            } catch (List<String> list2) {
                genericHandler.onFailure(list2);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void deleteAttributesInternal(List<String> list, CognitoUserSession cognitoUserSession) {
        String str = "user is not authenticated";
        if (cognitoUserSession == null) {
            throw new CognitoNotAuthorizedException(str);
        } else if (!cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException(str);
        } else if (list != null && list.size() >= 1) {
            DeleteUserAttributesRequest deleteUserAttributesRequest = new DeleteUserAttributesRequest();
            deleteUserAttributesRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            deleteUserAttributesRequest.setUserAttributeNames(list);
            this.cognitoIdentityProviderClient.deleteUserAttributes(deleteUserAttributesRequest);
        }
    }

    public void signOut() {
        this.cipSession = null;
        clearCachedTokens();
    }

    public void globalSignOutInBackground(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.globalSignOutInternal(this.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                CognitoUser.this.signOut();
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void globalSignOut(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                globalSignOutInternal(getCachedSession());
                signOut();
                genericHandler.onSuccess();
                return;
            } catch (Exception e) {
                genericHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void globalSignOutInternal(CognitoUserSession cognitoUserSession) {
        String str = "user is not authenticated";
        if (cognitoUserSession == null) {
            throw new CognitoNotAuthorizedException(str);
        } else if (cognitoUserSession.isValid() != null) {
            cognitoUserSession = new GlobalSignOutRequest();
            cognitoUserSession.setAccessToken(getCachedSession().getAccessToken().getJWTToken());
            this.cognitoIdentityProviderClient.globalSignOut(cognitoUserSession);
        } else {
            throw new CognitoNotAuthorizedException(str);
        }
    }

    public void deleteUserInBackground(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.deleteUserInternal(this.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void deleteUser(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                deleteUserInternal(getCachedSession());
                genericHandler.onSuccess();
                return;
            } catch (Exception e) {
                genericHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void deleteUserInternal(CognitoUserSession cognitoUserSession) {
        String str = "user is not authenticated";
        if (cognitoUserSession == null) {
            throw new CognitoNotAuthorizedException(str);
        } else if (cognitoUserSession.isValid()) {
            DeleteUserRequest deleteUserRequest = new DeleteUserRequest();
            deleteUserRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            this.cognitoIdentityProviderClient.deleteUser(deleteUserRequest);
        } else {
            throw new CognitoNotAuthorizedException(str);
        }
    }

    public void setUserSettingsInBackground(final CognitoUserSettings cognitoUserSettings, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            final CognitoUserSession cachedSession = getCachedSession();
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.setUserSettingsInternal(cognitoUserSettings, cachedSession);
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void setUserSettings(CognitoUserSettings cognitoUserSettings, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                setUserSettingsInternal(cognitoUserSettings, getCachedSession());
                return;
            } catch (CognitoUserSettings cognitoUserSettings2) {
                genericHandler.onFailure(cognitoUserSettings2);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void setUserSettingsInternal(CognitoUserSettings cognitoUserSettings, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (cognitoUserSettings != null) {
            SetUserSettingsRequest setUserSettingsRequest = new SetUserSettingsRequest();
            setUserSettingsRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            setUserSettingsRequest.setMFAOptions(cognitoUserSettings.getSettingsList());
            this.cognitoIdentityProviderClient.setUserSettings(setUserSettingsRequest);
        } else {
            throw new CognitoParameterInvalidException("user attributes is null");
        }
    }

    public void setUserMfaSettingsInBackground(final List<CognitoMfaSettings> list, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            final CognitoUserSession cachedSession = getCachedSession();
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        CognitoUser.this.setUserMfaSettingsInternal(list, cachedSession);
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void setUserMfaSettingsInternal(List<CognitoMfaSettings> list, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (list == null || list.size() < 1) {
            throw new CognitoParameterInvalidException("mfa settings are empty");
        } else {
            SetUserMFAPreferenceRequest setUserMFAPreferenceRequest = new SetUserMFAPreferenceRequest();
            setUserMFAPreferenceRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            for (CognitoMfaSettings cognitoMfaSettings : list) {
                if ("SMS_MFA".equals(cognitoMfaSettings.getMfaName())) {
                    SMSMfaSettingsType sMSMfaSettingsType = new SMSMfaSettingsType();
                    sMSMfaSettingsType.setEnabled(Boolean.valueOf(cognitoMfaSettings.isEnabled()));
                    sMSMfaSettingsType.setPreferredMfa(Boolean.valueOf(cognitoMfaSettings.isPreferred()));
                    setUserMFAPreferenceRequest.setSMSMfaSettings(sMSMfaSettingsType);
                }
                if (CognitoMfaSettings.TOTP_MFA.equals(cognitoMfaSettings.getMfaName())) {
                    SoftwareTokenMfaSettingsType softwareTokenMfaSettingsType = new SoftwareTokenMfaSettingsType();
                    softwareTokenMfaSettingsType.setEnabled(Boolean.valueOf(cognitoMfaSettings.isEnabled()));
                    softwareTokenMfaSettingsType.setPreferredMfa(Boolean.valueOf(cognitoMfaSettings.isPreferred()));
                    setUserMFAPreferenceRequest.setSoftwareTokenMfaSettings(softwareTokenMfaSettingsType);
                }
            }
            this.cognitoIdentityProviderClient.setUserMFAPreference(setUserMFAPreferenceRequest);
        }
    }

    private void clearCachedTokens() {
        try {
            String format = String.format("CognitoIdentityProvider.%s.%s.idToken", new Object[]{this.clientId, this.userId});
            String format2 = String.format("CognitoIdentityProvider.%s.%s.accessToken", new Object[]{this.clientId, this.userId});
            String format3 = String.format("CognitoIdentityProvider.%s.%s.refreshToken", new Object[]{this.clientId, this.userId});
            this.pool.awsKeyValueStore.remove(format);
            this.pool.awsKeyValueStore.remove(format2);
            this.pool.awsKeyValueStore.remove(format3);
        } catch (Throwable e) {
            LOGGER.error("Error while deleting from SharedPreferences", e);
        }
    }

    private CognitoUserSession readCachedTokens() {
        String str = ".";
        String str2 = "CognitoIdentityProvider.";
        CognitoRefreshToken cognitoRefreshToken = null;
        CognitoUserSession cognitoUserSession = new CognitoUserSession(null, null, null);
        try {
            CognitoIdToken cognitoIdToken;
            CognitoAccessToken cognitoAccessToken;
            Log log;
            StringBuilder stringBuilder;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str2);
            stringBuilder2.append(this.clientId);
            stringBuilder2.append(str);
            stringBuilder2.append(this.userId);
            stringBuilder2.append(".idToken");
            String stringBuilder3 = stringBuilder2.toString();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(str2);
            stringBuilder4.append(this.clientId);
            stringBuilder4.append(str);
            stringBuilder4.append(this.userId);
            stringBuilder4.append(".accessToken");
            String stringBuilder5 = stringBuilder4.toString();
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(str2);
            stringBuilder6.append(this.clientId);
            stringBuilder6.append(str);
            stringBuilder6.append(this.userId);
            stringBuilder6.append(".refreshToken");
            str = stringBuilder6.toString();
            String str3 = " is null.";
            String str4 = "IdToken for ";
            if (this.pool.awsKeyValueStore.contains(stringBuilder3)) {
                str2 = this.pool.awsKeyValueStore.get(stringBuilder3);
                if (str2 != null) {
                    cognitoIdToken = new CognitoIdToken(str2);
                    if (this.pool.awsKeyValueStore.contains(stringBuilder5)) {
                        str2 = this.pool.awsKeyValueStore.get(stringBuilder5);
                        if (str2 == null) {
                            cognitoAccessToken = new CognitoAccessToken(str2);
                            if (this.pool.awsKeyValueStore.contains(str)) {
                                str2 = this.pool.awsKeyValueStore.get(str);
                                if (str2 == null) {
                                    cognitoRefreshToken = new CognitoRefreshToken(str2);
                                } else {
                                    log = LOGGER;
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str4);
                                    stringBuilder.append(str);
                                    stringBuilder.append(str3);
                                    log.warn(stringBuilder.toString());
                                }
                            }
                            return new CognitoUserSession(cognitoIdToken, cognitoAccessToken, cognitoRefreshToken);
                        }
                        log = LOGGER;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str4);
                        stringBuilder.append(stringBuilder5);
                        stringBuilder.append(str3);
                        log.warn(stringBuilder.toString());
                    }
                    cognitoAccessToken = null;
                    if (this.pool.awsKeyValueStore.contains(str)) {
                        str2 = this.pool.awsKeyValueStore.get(str);
                        if (str2 == null) {
                            log = LOGGER;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str4);
                            stringBuilder.append(str);
                            stringBuilder.append(str3);
                            log.warn(stringBuilder.toString());
                        } else {
                            cognitoRefreshToken = new CognitoRefreshToken(str2);
                        }
                    }
                    return new CognitoUserSession(cognitoIdToken, cognitoAccessToken, cognitoRefreshToken);
                }
                log = LOGGER;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str4);
                stringBuilder.append(stringBuilder3);
                stringBuilder.append(str3);
                log.warn(stringBuilder.toString());
            }
            cognitoIdToken = null;
            if (this.pool.awsKeyValueStore.contains(stringBuilder5)) {
                str2 = this.pool.awsKeyValueStore.get(stringBuilder5);
                if (str2 == null) {
                    log = LOGGER;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str4);
                    stringBuilder.append(stringBuilder5);
                    stringBuilder.append(str3);
                    log.warn(stringBuilder.toString());
                } else {
                    cognitoAccessToken = new CognitoAccessToken(str2);
                    if (this.pool.awsKeyValueStore.contains(str)) {
                        str2 = this.pool.awsKeyValueStore.get(str);
                        if (str2 == null) {
                            cognitoRefreshToken = new CognitoRefreshToken(str2);
                        } else {
                            log = LOGGER;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str4);
                            stringBuilder.append(str);
                            stringBuilder.append(str3);
                            log.warn(stringBuilder.toString());
                        }
                    }
                    return new CognitoUserSession(cognitoIdToken, cognitoAccessToken, cognitoRefreshToken);
                }
            }
            cognitoAccessToken = null;
            if (this.pool.awsKeyValueStore.contains(str)) {
                str2 = this.pool.awsKeyValueStore.get(str);
                if (str2 == null) {
                    log = LOGGER;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str4);
                    stringBuilder.append(str);
                    stringBuilder.append(str3);
                    log.warn(stringBuilder.toString());
                } else {
                    cognitoRefreshToken = new CognitoRefreshToken(str2);
                }
            }
            return new CognitoUserSession(cognitoIdToken, cognitoAccessToken, cognitoRefreshToken);
        } catch (Throwable e) {
            LOGGER.error("Error while reading the tokens from the persistent store.", e);
            return cognitoUserSession;
        }
    }

    void cacheTokens(CognitoUserSession cognitoUserSession) {
        String str = ".";
        String str2 = "CognitoIdentityProvider.";
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(this.clientId);
            stringBuilder.append(str);
            stringBuilder.append(this.userId);
            stringBuilder.append(".idToken");
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str2);
            stringBuilder3.append(this.clientId);
            stringBuilder3.append(str);
            stringBuilder3.append(this.userId);
            stringBuilder3.append(".accessToken");
            String stringBuilder4 = stringBuilder3.toString();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(str2);
            stringBuilder5.append(this.clientId);
            stringBuilder5.append(str);
            stringBuilder5.append(this.userId);
            stringBuilder5.append(".refreshToken");
            str = stringBuilder5.toString();
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append(str2);
            stringBuilder5.append(this.clientId);
            stringBuilder5.append(".LastAuthUser");
            str2 = stringBuilder5.toString();
            if (cognitoUserSession != null) {
                String str3 = null;
                this.pool.awsKeyValueStore.put(stringBuilder2, cognitoUserSession.getIdToken() != null ? cognitoUserSession.getIdToken().getJWTToken() : null);
                this.pool.awsKeyValueStore.put(stringBuilder4, cognitoUserSession.getAccessToken() != null ? cognitoUserSession.getAccessToken().getJWTToken() : null);
                AWSKeyValueStore aWSKeyValueStore = this.pool.awsKeyValueStore;
                if (cognitoUserSession.getRefreshToken() != null) {
                    str3 = cognitoUserSession.getRefreshToken().getToken();
                }
                aWSKeyValueStore.put(str, str3);
            }
            this.pool.awsKeyValueStore.put(str2, this.userId);
        } catch (CognitoUserSession cognitoUserSession2) {
            LOGGER.error("Error while writing to SharedPreferences.", cognitoUserSession2);
        }
    }

    private CognitoUserSession getCognitoUserSession(AuthenticationResultType authenticationResultType) {
        return getCognitoUserSession(authenticationResultType, null);
    }

    private CognitoUserSession getCognitoUserSession(AuthenticationResultType authenticationResultType, CognitoRefreshToken cognitoRefreshToken) {
        CognitoIdToken cognitoIdToken = new CognitoIdToken(authenticationResultType.getIdToken());
        CognitoAccessToken cognitoAccessToken = new CognitoAccessToken(authenticationResultType.getAccessToken());
        if (cognitoRefreshToken == null) {
            cognitoRefreshToken = new CognitoRefreshToken(authenticationResultType.getRefreshToken());
        }
        return new CognitoUserSession(cognitoIdToken, cognitoAccessToken, cognitoRefreshToken);
    }

    private CognitoUserSession refreshSession(CognitoUserSession cognitoUserSession) {
        InitiateAuthResult initiateAuth = this.cognitoIdentityProviderClient.initiateAuth(initiateRefreshTokenAuthRequest(cognitoUserSession));
        if (initiateAuth.getAuthenticationResult() != null) {
            return getCognitoUserSession(initiateAuth.getAuthenticationResult(), cognitoUserSession.getRefreshToken());
        }
        throw new CognitoNotAuthorizedException("user is not authenticated");
    }

    public Runnable respondToChallenge(RespondToAuthChallengeRequest respondToAuthChallengeRequest, final AuthenticationHandler authenticationHandler, final boolean z) {
        if (respondToAuthChallengeRequest != null) {
            try {
                if (respondToAuthChallengeRequest.getChallengeResponses() != null) {
                    respondToAuthChallengeRequest.getChallengeResponses().put("DEVICE_KEY", this.deviceKey);
                }
            } catch (final RespondToAuthChallengeRequest respondToAuthChallengeRequest2) {
                if (!respondToAuthChallengeRequest2.getMessage().contains("Device")) {
                    return new Runnable() {
                        public void run() {
                            authenticationHandler.onFailure(respondToAuthChallengeRequest2);
                        }
                    };
                }
                CognitoDeviceHelper.clearCachedDevice(this.usernameInternal, this.pool.getUserPoolId(), this.context);
                return new Runnable() {
                    public void run() {
                        authenticationHandler.getAuthenticationDetails(new AuthenticationContinuation(this, CognitoUser.this.context, z, authenticationHandler), this.getUserId());
                    }
                };
            } catch (final RespondToAuthChallengeRequest respondToAuthChallengeRequest22) {
                return new Runnable() {
                    public void run() {
                        authenticationHandler.onFailure(respondToAuthChallengeRequest22);
                    }
                };
            }
        }
        return handleChallenge(this.cognitoIdentityProviderClient.respondToAuthChallenge(respondToAuthChallengeRequest22), null, authenticationHandler, z);
    }

    private Runnable startWithUserSrpAuth(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        return new Runnable() {
            public void run() {
                AuthenticationHelper authenticationHelper = new AuthenticationHelper(CognitoUser.this.pool.getUserPoolId());
                try {
                    InitiateAuthResult initiateAuth = CognitoUser.this.cognitoIdentityProviderClient.initiateAuth(CognitoUser.this.initiateUserSrpAuthRequest(authenticationDetails, authenticationHelper));
                    CognitoUser.this.updateInternalUsername(initiateAuth.getChallengeParameters());
                    if (!CognitoServiceConstants.CHLG_TYPE_USER_PASSWORD_VERIFIER.equals(initiateAuth.getChallengeName())) {
                        CognitoUser.this.handleChallenge(initiateAuth, authenticationDetails, authenticationHandler, z).run();
                    } else if (authenticationDetails.getPassword() != null) {
                        CognitoUser.this.respondToChallenge(CognitoUser.this.userSrpAuthRequest(initiateAuth.getChallengeParameters(), authenticationDetails.getPassword(), initiateAuth.getChallengeName(), initiateAuth.getSession(), authenticationHelper), authenticationHandler, z).run();
                    } else {
                        throw new IllegalStateException("Failed to find password in authentication details to response to PASSWORD_VERIFIER challenge");
                    }
                } catch (Exception e) {
                    CognitoUser cognitoUser = CognitoUser.this;
                    if (e.getMessage().contains("Device")) {
                        CognitoDeviceHelper.clearCachedDevice(CognitoUser.this.usernameInternal, CognitoUser.this.pool.getUserPoolId(), CognitoUser.this.context);
                        authenticationHandler.getAuthenticationDetails(new AuthenticationContinuation(cognitoUser, CognitoUser.this.context, z, authenticationHandler), cognitoUser.getUserId());
                        return;
                    }
                    authenticationHandler.onFailure(e);
                } catch (Exception e2) {
                    authenticationHandler.onFailure(e2);
                }
            }
        };
    }

    private Runnable startWithCustomAuth(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        return new Runnable() {
            public void run() {
                try {
                    AuthenticationHelper authenticationHelper = new AuthenticationHelper(CognitoUser.this.getUserPoolId());
                    InitiateAuthResult initiateAuth = CognitoUser.this.cognitoIdentityProviderClient.initiateAuth(CognitoUser.this.initiateCustomAuthRequest(authenticationDetails, authenticationHelper));
                    CognitoUser.this.updateInternalUsername(initiateAuth.getChallengeParameters());
                    if (!CognitoServiceConstants.CHLG_TYPE_USER_PASSWORD_VERIFIER.equals(initiateAuth.getChallengeName())) {
                        CognitoUser.this.handleChallenge(initiateAuth, authenticationDetails, authenticationHandler, z).run();
                    } else if (authenticationDetails.getPassword() != null) {
                        CognitoUser.this.respondToChallenge(CognitoUser.this.userSrpAuthRequest(initiateAuth.getChallengeParameters(), authenticationDetails.getPassword(), initiateAuth.getChallengeName(), initiateAuth.getSession(), authenticationHelper), authenticationHandler, z).run();
                    } else {
                        throw new IllegalStateException("Failed to find password in authentication details to response to PASSWORD_VERIFIER challenge");
                    }
                } catch (Exception e) {
                    authenticationHandler.onFailure(e);
                }
            }
        };
    }

    private Runnable handleChallenge(RespondToAuthChallengeResult respondToAuthChallengeResult, AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, boolean z) {
        authenticationDetails = new Runnable() {
            public void run() {
                authenticationHandler.onFailure(new CognitoInternalErrorException("Authentication failed due to an internal error"));
            }
        };
        if (respondToAuthChallengeResult == null) {
            return authenticationDetails;
        }
        updateInternalUsername(respondToAuthChallengeResult.getChallengeParameters());
        authenticationDetails = respondToAuthChallengeResult.getChallengeName();
        if (authenticationDetails == null) {
            authenticationDetails = getCognitoUserSession(respondToAuthChallengeResult.getAuthenticationResult());
            cacheTokens(authenticationDetails);
            respondToAuthChallengeResult = respondToAuthChallengeResult.getAuthenticationResult().getNewDeviceMetadata();
            if (respondToAuthChallengeResult == null) {
                respondToAuthChallengeResult = new Runnable() {
                    public void run() {
                        authenticationHandler.onSuccess(authenticationDetails, null);
                    }
                };
            } else {
                z = confirmDevice(respondToAuthChallengeResult);
                if (z && z.isUserConfirmationNecessary().booleanValue()) {
                    final CognitoDevice cognitoDevice = new CognitoDevice(respondToAuthChallengeResult.getDeviceKey(), null, null, null, null, this, this.context);
                    respondToAuthChallengeResult = new Runnable() {
                        public void run() {
                            authenticationHandler.onSuccess(authenticationDetails, cognitoDevice);
                        }
                    };
                } else {
                    respondToAuthChallengeResult = new Runnable() {
                        public void run() {
                            authenticationHandler.onSuccess(authenticationDetails, null);
                        }
                    };
                }
            }
        } else if (CognitoServiceConstants.CHLG_TYPE_USER_PASSWORD_VERIFIER.equals(authenticationDetails)) {
            return new Runnable() {
                public void run() {
                    authenticationHandler.onFailure(new CognitoInternalErrorException("Authentication failed due to an internal error: PASSWORD_VERIFIER challenge encountered not at the start of authentication flow"));
                }
            };
        } else {
            final AuthenticationDetails newPasswordContinuation;
            if (!"SMS_MFA".equals(authenticationDetails)) {
                if (!CognitoServiceConstants.CHLG_TYPE_SOFTWARE_TOKEN_MFA.equals(authenticationDetails)) {
                    final AuthenticationDetails chooseMfaContinuation;
                    if (CognitoServiceConstants.CHLG_TYPE_SELECT_MFA_TYPE.equals(authenticationDetails)) {
                        chooseMfaContinuation = new ChooseMfaContinuation(this, this.context, this.usernameInternal, this.clientId, this.secretHash, respondToAuthChallengeResult, z, authenticationHandler);
                        respondToAuthChallengeResult = new Runnable() {
                            public void run() {
                                authenticationHandler.authenticationChallenge(chooseMfaContinuation);
                            }
                        };
                    } else if (CognitoServiceConstants.CHLG_TYPE_MFA_SETUP.equals(authenticationDetails)) {
                        chooseMfaContinuation = new RegisterMfaContinuation(this, this.context, this.usernameInternal, this.clientId, this.secretHash, respondToAuthChallengeResult, z, authenticationHandler);
                        respondToAuthChallengeResult = new Runnable() {
                            public void run() {
                                authenticationHandler.authenticationChallenge(chooseMfaContinuation);
                            }
                        };
                    } else if (CognitoServiceConstants.CHLG_TYPE_DEVICE_SRP_AUTH.equals(authenticationDetails)) {
                        respondToAuthChallengeResult = deviceSrpAuthentication(respondToAuthChallengeResult, authenticationHandler, z);
                    } else if (CognitoServiceConstants.CHLG_TYPE_NEW_PASSWORD_REQUIRED.equals(authenticationDetails) != null) {
                        newPasswordContinuation = new NewPasswordContinuation(this, this.context, this.usernameInternal, this.clientId, this.secretHash, respondToAuthChallengeResult, z, authenticationHandler);
                        respondToAuthChallengeResult = new Runnable() {
                            public void run() {
                                authenticationHandler.authenticationChallenge(newPasswordContinuation);
                            }
                        };
                    } else {
                        Context context = this.context;
                        String str = this.usernameInternal;
                        String str2 = this.clientId;
                        newPasswordContinuation = new ChallengeContinuation(this, context, str, str2, CognitoSecretHash.getSecretHash(str, str2, this.clientSecret), respondToAuthChallengeResult, z, authenticationHandler);
                        respondToAuthChallengeResult = new Runnable() {
                            public void run() {
                                authenticationHandler.authenticationChallenge(newPasswordContinuation);
                            }
                        };
                    }
                }
            }
            newPasswordContinuation = new MultiFactorAuthenticationContinuation(this, this.context, respondToAuthChallengeResult, z, authenticationHandler);
            respondToAuthChallengeResult = new Runnable() {
                public void run() {
                    authenticationHandler.getMFACode(newPasswordContinuation);
                }
            };
        }
        return respondToAuthChallengeResult;
    }

    private Runnable handleChallenge(InitiateAuthResult initiateAuthResult, AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, boolean z) {
        try {
            RespondToAuthChallengeResult respondToAuthChallengeResult = new RespondToAuthChallengeResult();
            respondToAuthChallengeResult.setChallengeName(initiateAuthResult.getChallengeName());
            respondToAuthChallengeResult.setSession(initiateAuthResult.getSession());
            respondToAuthChallengeResult.setAuthenticationResult(initiateAuthResult.getAuthenticationResult());
            respondToAuthChallengeResult.setChallengeParameters(initiateAuthResult.getChallengeParameters());
            return handleChallenge(respondToAuthChallengeResult, authenticationDetails, authenticationHandler, z);
        } catch (final InitiateAuthResult initiateAuthResult2) {
            return new Runnable() {
                public void run() {
                    authenticationHandler.onFailure(initiateAuthResult2);
                }
            };
        }
    }

    private Runnable startWithUserPasswordAuth(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        return new Runnable() {
            public void run() {
                try {
                    InitiateAuthResult initiateAuth = CognitoUser.this.cognitoIdentityProviderClient.initiateAuth(CognitoUser.this.initiateUserPasswordAuthRequest(authenticationDetails));
                    CognitoUser.this.usernameInternal = (String) initiateAuth.getChallengeParameters().get(CognitoServiceConstants.CHLG_PARAM_USER_ID_FOR_SRP);
                    CognitoUser.this.handleChallenge(initiateAuth, authenticationDetails, authenticationHandler, z).run();
                } catch (Exception e) {
                    authenticationHandler.onFailure(e);
                }
            }
        };
    }

    private InitiateAuthRequest initiateUserPasswordAuthRequest(AuthenticationDetails authenticationDetails) {
        if (StringUtils.isBlank(authenticationDetails.getUserId()) || StringUtils.isBlank(authenticationDetails.getPassword())) {
            throw new CognitoNotAuthorizedException("User name and password are required");
        }
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.AUTH_TYPE_INIT_USER_PASSWORD);
        initiateAuthRequest.setClientId(this.clientId);
        initiateAuthRequest.addAuthParametersEntry("USERNAME", authenticationDetails.getUserId());
        initiateAuthRequest.addAuthParametersEntry("PASSWORD", authenticationDetails.getPassword());
        initiateAuthRequest.addAuthParametersEntry("SECRET_HASH", CognitoSecretHash.getSecretHash(this.userId, this.clientId, this.clientSecret));
        if (authenticationDetails.getValidationData() != null && authenticationDetails.getValidationData().size() > 0) {
            Map hashMap = new HashMap();
            for (AttributeType attributeType : authenticationDetails.getValidationData()) {
                hashMap.put(attributeType.getName(), attributeType.getValue());
            }
            initiateAuthRequest.setClientMetadata(hashMap);
        }
        return initiateAuthRequest;
    }

    private java.lang.Runnable deviceSrpAuthentication(com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult r6, final com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler r7, final boolean r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r6 = r5.usernameInternal;
        r0 = r5.pool;
        r0 = r0.getUserPoolId();
        r1 = r5.context;
        r6 = com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoDeviceHelper.getDeviceSecret(r6, r0, r1);
        r0 = r5.usernameInternal;
        r1 = r5.pool;
        r1 = r1.getUserPoolId();
        r2 = r5.context;
        r0 = com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoDeviceHelper.getDeviceGroupKey(r0, r1, r2);
        r1 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser$AuthenticationHelper;
        r1.<init>(r0);
        r2 = r5.initiateDevicesAuthRequest(r1);
        r3 = r5.cognitoIdentityProviderClient;	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r2 = r3.respondToAuthChallenge(r2);	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r3 = "DEVICE_PASSWORD_VERIFIER";	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r4 = r2.getChallengeName();	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r3 = r3.equals(r4);	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r4 = 0;	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        if (r3 == 0) goto L_0x0047;	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
    L_0x0038:
        r6 = r5.deviceSrpAuthRequest(r2, r6, r0, r1);	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r0 = r5.cognitoIdentityProviderClient;	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r6 = r0.respondToAuthChallenge(r6);	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        r6 = r5.handleChallenge(r6, r4, r7, r8);	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        return r6;	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
    L_0x0047:
        r6 = r5.handleChallenge(r2, r4, r7, r8);	 Catch:{ NotAuthorizedException -> 0x0053, Exception -> 0x004c }
        return r6;
    L_0x004c:
        r6 = move-exception;
        r8 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser$39;
        r8.<init>(r7, r6);
        return r8;
    L_0x0053:
        r6 = r5.usernameInternal;
        r0 = r5.pool;
        r0 = r0.getUserPoolId();
        r1 = r5.context;
        com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoDeviceHelper.clearCachedDevice(r6, r0, r1);
        r6 = new com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser$38;
        r6.<init>(r5, r8, r7);
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.deviceSrpAuthentication(com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult, com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler, boolean):java.lang.Runnable");
    }

    private InitiateAuthRequest initiateUserSrpAuthRequest(AuthenticationDetails authenticationDetails, AuthenticationHelper authenticationHelper) {
        this.userId = authenticationDetails.getUserId();
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.AUTH_TYPE_INIT_USER_SRP);
        initiateAuthRequest.setClientId(this.clientId);
        initiateAuthRequest.addAuthParametersEntry("SECRET_HASH", CognitoSecretHash.getSecretHash(this.userId, this.clientId, this.clientSecret));
        initiateAuthRequest.addAuthParametersEntry("USERNAME", authenticationDetails.getUserId());
        initiateAuthRequest.addAuthParametersEntry("SRP_A", authenticationHelper.getA().toString(16));
        authenticationHelper = this.deviceKey;
        String str = "DEVICE_KEY";
        if (authenticationHelper == null) {
            initiateAuthRequest.addAuthParametersEntry(str, CognitoDeviceHelper.getDeviceKey(authenticationDetails.getUserId(), this.pool.getUserPoolId(), this.context));
        } else {
            initiateAuthRequest.addAuthParametersEntry(str, authenticationHelper);
        }
        if (authenticationDetails.getValidationData() != null && authenticationDetails.getValidationData().size() > null) {
            authenticationHelper = new HashMap();
            for (AttributeType attributeType : authenticationDetails.getValidationData()) {
                authenticationHelper.put(attributeType.getName(), attributeType.getValue());
            }
            initiateAuthRequest.setClientMetadata(authenticationHelper);
        }
        authenticationDetails = this.pool.getPinpointEndpointId();
        if (authenticationDetails != null) {
            authenticationHelper = new AnalyticsMetadataType();
            authenticationHelper.setAnalyticsEndpointId(authenticationDetails);
            initiateAuthRequest.setAnalyticsMetadata(authenticationHelper);
        }
        initiateAuthRequest.setUserContextData(getUserContextData());
        return initiateAuthRequest;
    }

    private InitiateAuthRequest initiateCustomAuthRequest(AuthenticationDetails authenticationDetails, AuthenticationHelper authenticationHelper) {
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.AUTH_TYPE_INIT_CUSTOM_AUTH);
        initiateAuthRequest.setClientId(this.clientId);
        Map authenticationParameters = authenticationDetails.getAuthenticationParameters();
        if (this.clientSecret != null) {
            String str = "SECRET_HASH";
            if (authenticationParameters.get(str) == null) {
                this.secretHash = CognitoSecretHash.getSecretHash(authenticationDetails.getUserId(), this.clientId, this.clientSecret);
                authenticationParameters.put(str, this.secretHash);
            }
        }
        String str2 = "SRP_A";
        if (str2.equals(authenticationDetails.getCustomChallenge())) {
            authenticationParameters.put(str2, authenticationHelper.getA().toString(16));
        }
        initiateAuthRequest.setAuthParameters(authenticationDetails.getAuthenticationParameters());
        if (authenticationDetails.getValidationData() != null && authenticationDetails.getValidationData().size() > null) {
            authenticationHelper = new HashMap();
            for (AttributeType attributeType : authenticationDetails.getValidationData()) {
                authenticationHelper.put(attributeType.getName(), attributeType.getValue());
            }
            initiateAuthRequest.setClientMetadata(authenticationHelper);
        }
        initiateAuthRequest.setUserContextData(getUserContextData());
        return initiateAuthRequest;
    }

    private RespondToAuthChallengeRequest initiateDevicesAuthRequest(AuthenticationHelper authenticationHelper) {
        RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
        respondToAuthChallengeRequest.setClientId(this.clientId);
        respondToAuthChallengeRequest.setChallengeName(CognitoServiceConstants.CHLG_TYPE_DEVICE_SRP_AUTH);
        respondToAuthChallengeRequest.addChallengeResponsesEntry("USERNAME", this.usernameInternal);
        respondToAuthChallengeRequest.addChallengeResponsesEntry("SRP_A", authenticationHelper.getA().toString(16));
        respondToAuthChallengeRequest.addChallengeResponsesEntry("DEVICE_KEY", this.deviceKey);
        respondToAuthChallengeRequest.addChallengeResponsesEntry("SECRET_HASH", this.secretHash);
        respondToAuthChallengeRequest.setUserContextData(getUserContextData());
        return respondToAuthChallengeRequest;
    }

    private InitiateAuthRequest initiateRefreshTokenAuthRequest(CognitoUserSession cognitoUserSession) {
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.addAuthParametersEntry(CognitoServiceConstants.AUTH_PARAM_REFRESH_TOKEN, cognitoUserSession.getRefreshToken().getToken());
        if (this.deviceKey == null) {
            String str = this.usernameInternal;
            if (str != null) {
                this.deviceKey = CognitoDeviceHelper.getDeviceKey(str, this.pool.getUserPoolId(), this.context);
            } else {
                this.deviceKey = CognitoDeviceHelper.getDeviceKey(cognitoUserSession.getUsername(), this.pool.getUserPoolId(), this.context);
            }
        }
        initiateAuthRequest.addAuthParametersEntry("DEVICE_KEY", this.deviceKey);
        initiateAuthRequest.addAuthParametersEntry("SECRET_HASH", this.clientSecret);
        initiateAuthRequest.setClientId(this.clientId);
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.AUTH_TYPE_REFRESH_TOKEN);
        cognitoUserSession = this.pool.getPinpointEndpointId();
        if (cognitoUserSession != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(cognitoUserSession);
            initiateAuthRequest.setAnalyticsMetadata(analyticsMetadataType);
        }
        initiateAuthRequest.setUserContextData(getUserContextData());
        return initiateAuthRequest;
    }

    private RespondToAuthChallengeRequest userSrpAuthRequest(Map<String, String> map, String str, String str2, String str3, AuthenticationHelper authenticationHelper) {
        String str4 = "HmacSHA256";
        String str5 = "USERNAME";
        String str6 = (String) map.get(str5);
        String str7 = (String) map.get(CognitoServiceConstants.CHLG_PARAM_USER_ID_FOR_SRP);
        String str8 = (String) map.get(CognitoServiceConstants.CHLG_PARAM_SRP_B);
        String str9 = (String) map.get(CognitoServiceConstants.CHLG_PARAM_SALT);
        String str10 = (String) map.get(CognitoServiceConstants.CHLG_PARAM_SECRET_BLOCK);
        this.usernameInternal = str6;
        this.deviceKey = CognitoDeviceHelper.getDeviceKey(this.usernameInternal, this.pool.getUserPoolId(), this.context);
        this.secretHash = CognitoSecretHash.getSecretHash(this.usernameInternal, this.clientId, this.clientSecret);
        BigInteger bigInteger = new BigInteger(str8, 16);
        if (bigInteger.mod(AuthenticationHelper.N).equals(BigInteger.ZERO)) {
            throw new CognitoInternalErrorException("SRP error, B cannot be zero");
        }
        str = authenticationHelper.getPasswordAuthenticationKey(str7, str, bigInteger, new BigInteger(str9, 16));
        authenticationHelper = new Date();
        try {
            Mac instance = Mac.getInstance(str4);
            instance.init(new SecretKeySpec(str, str4));
            instance.update(this.pool.getUserPoolId().split("_", 2)[1].getBytes(StringUtils.UTF8));
            instance.update(str7.getBytes(StringUtils.UTF8));
            instance.update(Base64.decode(str10));
            str = new SimpleDateFormat("EEE MMM d HH:mm:ss z yyyy", Locale.US);
            str.setTimeZone(TimeZone.getTimeZone("UTC"));
            str = str.format(authenticationHelper);
            authenticationHelper = instance.doFinal(str.getBytes(StringUtils.UTF8));
            Map hashMap = new HashMap();
            hashMap.put(CognitoServiceConstants.CHLG_RESP_PASSWORD_CLAIM_SECRET_BLOCK, str10);
            hashMap.put(CognitoServiceConstants.CHLG_RESP_PASSWORD_CLAIM_SIGNATURE, new String(Base64.encode(authenticationHelper), StringUtils.UTF8));
            hashMap.put(CognitoServiceConstants.CHLG_RESP_TIMESTAMP, str);
            hashMap.put(str5, this.usernameInternal);
            hashMap.put("DEVICE_KEY", this.deviceKey);
            hashMap.put("SECRET_HASH", this.secretHash);
            map = new RespondToAuthChallengeRequest();
            map.setChallengeName(str2);
            map.setClientId(this.clientId);
            map.setSession(str3);
            map.setChallengeResponses(hashMap);
            str = this.pool.getPinpointEndpointId();
            if (str != null) {
                str2 = new AnalyticsMetadataType();
                str2.setAnalyticsEndpointId(str);
                map.setAnalyticsMetadata(str2);
            }
            map.setUserContextData(getUserContextData());
            return map;
        } catch (Map<String, String> map2) {
            throw new CognitoInternalErrorException("SRP error", map2);
        }
    }

    public RespondToAuthChallengeRequest deviceSrpAuthRequest(RespondToAuthChallengeResult respondToAuthChallengeResult, String str, String str2, AuthenticationHelper authenticationHelper) {
        String str3 = CognitoServiceConstants.CHLG_PARAM_SECRET_BLOCK;
        String str4 = "HmacSHA256";
        String str5 = "USERNAME";
        this.usernameInternal = (String) respondToAuthChallengeResult.getChallengeParameters().get(str5);
        BigInteger bigInteger = new BigInteger((String) respondToAuthChallengeResult.getChallengeParameters().get(CognitoServiceConstants.CHLG_PARAM_SRP_B), 16);
        if (bigInteger.mod(AuthenticationHelper.N).equals(BigInteger.ZERO)) {
            throw new CognitoInternalErrorException("SRP error, B cannot be zero");
        }
        str = authenticationHelper.getPasswordAuthenticationKey(this.deviceKey, str, bigInteger, new BigInteger((String) respondToAuthChallengeResult.getChallengeParameters().get(CognitoServiceConstants.CHLG_PARAM_SALT), 16));
        authenticationHelper = new Date();
        try {
            Mac instance = Mac.getInstance(str4);
            instance.init(new SecretKeySpec(str, str4));
            instance.update(str2.getBytes(StringUtils.UTF8));
            instance.update(this.deviceKey.getBytes(StringUtils.UTF8));
            instance.update(Base64.decode((String) respondToAuthChallengeResult.getChallengeParameters().get(str3)));
            str = new SimpleDateFormat("EEE MMM d HH:mm:ss z yyyy", Locale.US);
            str.setTimeZone(TimeZone.getTimeZone("UTC"));
            str = str.format(authenticationHelper);
            str2 = instance.doFinal(str.getBytes(StringUtils.UTF8));
            this.secretHash = CognitoSecretHash.getSecretHash(this.usernameInternal, this.clientId, this.clientSecret);
            authenticationHelper = new HashMap();
            authenticationHelper.put(CognitoServiceConstants.CHLG_RESP_PASSWORD_CLAIM_SECRET_BLOCK, respondToAuthChallengeResult.getChallengeParameters().get(str3));
            authenticationHelper.put(CognitoServiceConstants.CHLG_RESP_PASSWORD_CLAIM_SIGNATURE, new String(Base64.encode(str2), StringUtils.UTF8));
            authenticationHelper.put(CognitoServiceConstants.CHLG_RESP_TIMESTAMP, str);
            authenticationHelper.put(str5, this.usernameInternal);
            authenticationHelper.put("DEVICE_KEY", this.deviceKey);
            authenticationHelper.put("SECRET_HASH", this.secretHash);
            str = new RespondToAuthChallengeRequest();
            str.setChallengeName(respondToAuthChallengeResult.getChallengeName());
            str.setClientId(this.clientId);
            str.setSession(respondToAuthChallengeResult.getSession());
            str.setChallengeResponses(authenticationHelper);
            str.setUserContextData(getUserContextData());
            return str;
        } catch (RespondToAuthChallengeResult respondToAuthChallengeResult2) {
            throw new CognitoInternalErrorException("SRP error", respondToAuthChallengeResult2);
        }
    }

    public void listDevicesInBackground(int i, String str, DevicesHandler devicesHandler) {
        if (devicesHandler != null) {
            final CognitoUser cognitoUser = this;
            final int i2 = i;
            final String str2 = str;
            final DevicesHandler devicesHandler2 = devicesHandler;
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoUser.this.context.getMainLooper());
                    try {
                        ListDevicesResult access$3100 = CognitoUser.this.listDevicesInternal(cognitoUser.getCachedSession(), i2, str2);
                        final List arrayList = new ArrayList();
                        for (DeviceType cognitoDevice : access$3100.getDevices()) {
                            arrayList.add(new CognitoDevice(cognitoDevice, cognitoUser, CognitoUser.this.context));
                        }
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                devicesHandler2.onSuccess(arrayList);
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                devicesHandler2.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void listDevices(int i, String str, DevicesHandler devicesHandler) {
        if (devicesHandler != null) {
            try {
                i = listDevicesInternal(getCachedSession(), i, str);
                str = new ArrayList();
                for (DeviceType cognitoDevice : i.getDevices()) {
                    str.add(new CognitoDevice(cognitoDevice, this, this.context));
                }
                devicesHandler.onSuccess(str);
                return;
            } catch (int i2) {
                devicesHandler.onFailure(i2);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public CognitoDevice thisDevice() {
        if (this.deviceKey == null) {
            String str = this.usernameInternal;
            if (str != null) {
                this.deviceKey = CognitoDeviceHelper.getDeviceKey(str, this.pool.getUserPoolId(), this.context);
            } else {
                str = this.userId;
                if (str != null) {
                    this.deviceKey = CognitoDeviceHelper.getDeviceKey(str, this.pool.getUserPoolId(), this.context);
                    if (this.deviceKey == null) {
                        this.deviceKey = CognitoDeviceHelper.getDeviceKey(readCachedTokens().getUsername(), this.pool.getUserPoolId(), this.context);
                    }
                }
            }
        }
        String str2 = this.deviceKey;
        return str2 != null ? new CognitoDevice(str2, null, null, null, null, this, this.context) : null;
    }

    private ConfirmDeviceResult confirmDevice(NewDeviceMetadataType newDeviceMetadataType) {
        Map generateVerificationParameters = CognitoDeviceHelper.generateVerificationParameters(newDeviceMetadataType.getDeviceKey(), newDeviceMetadataType.getDeviceGroupKey());
        new ConfirmDeviceResult().setUserConfirmationNecessary(Boolean.valueOf(false));
        try {
            ConfirmDeviceResult confirmDeviceInternal = confirmDeviceInternal(getCachedSession(), newDeviceMetadataType.getDeviceKey(), (String) generateVerificationParameters.get("verifier"), (String) generateVerificationParameters.get("salt"), CognitoDeviceHelper.getDeviceName());
            CognitoDeviceHelper.cacheDeviceKey(this.usernameInternal, this.pool.getUserPoolId(), newDeviceMetadataType.getDeviceKey(), this.context);
            CognitoDeviceHelper.cacheDeviceVerifier(this.usernameInternal, this.pool.getUserPoolId(), (String) generateVerificationParameters.get("secret"), this.context);
            CognitoDeviceHelper.cacheDeviceGroupKey(this.usernameInternal, this.pool.getUserPoolId(), newDeviceMetadataType.getDeviceGroupKey(), this.context);
            return confirmDeviceInternal;
        } catch (NewDeviceMetadataType newDeviceMetadataType2) {
            LOGGER.error("Device confirmation failed: ", newDeviceMetadataType2);
            return null;
        }
    }

    private ListDevicesResult listDevicesInternal(CognitoUserSession cognitoUserSession, int i, String str) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        }
        ListDevicesRequest listDevicesRequest = new ListDevicesRequest();
        if (i < 1) {
            listDevicesRequest.setLimit(Integer.valueOf(10));
        } else {
            listDevicesRequest.setLimit(Integer.valueOf(i));
        }
        listDevicesRequest.setPaginationToken(str);
        listDevicesRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
        return this.cognitoIdentityProviderClient.listDevices(listDevicesRequest);
    }

    private ConfirmDeviceResult confirmDeviceInternal(CognitoUserSession cognitoUserSession, String str, String str2, String str3, String str4) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (str != null && str4 != null) {
            DeviceSecretVerifierConfigType deviceSecretVerifierConfigType = new DeviceSecretVerifierConfigType();
            deviceSecretVerifierConfigType.setPasswordVerifier(str2);
            deviceSecretVerifierConfigType.setSalt(str3);
            str2 = new ConfirmDeviceRequest();
            str2.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            str2.setDeviceKey(str);
            str2.setDeviceName(str4);
            str2.setDeviceSecretVerifierConfig(deviceSecretVerifierConfigType);
            return this.cognitoIdentityProviderClient.confirmDevice(str2);
        } else if (str == null) {
            throw new CognitoParameterInvalidException("Device key is null");
        } else {
            throw new CognitoParameterInvalidException("Device name is null");
        }
    }

    private void updateInternalUsername(Map<String, String> map) {
        if (this.usernameInternal == null && map != null) {
            String str = "USERNAME";
            if (map.containsKey(str)) {
                this.usernameInternal = (String) map.get(str);
                this.deviceKey = CognitoDeviceHelper.getDeviceKey(this.usernameInternal, this.pool.getUserPoolId(), this.context);
                if (this.secretHash == null) {
                    this.secretHash = CognitoSecretHash.getSecretHash(this.usernameInternal, this.clientId, this.clientSecret);
                }
            }
        }
    }

    private UserContextDataType getUserContextData() {
        return this.pool.getUserContextData(this.userId);
    }
}
