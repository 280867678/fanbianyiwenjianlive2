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
import com.amazonaws.services.cognitoidentityprovider.model.GetUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutRequest;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthRequest;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthResult;
import com.amazonaws.services.cognitoidentityprovider.model.InvalidParameterException;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesResult;
import com.amazonaws.services.cognitoidentityprovider.model.NewDeviceMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.NotAuthorizedException;
import com.amazonaws.services.cognitoidentityprovider.model.ResendConfirmationCodeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ResendConfirmationCodeResult;
import com.amazonaws.services.cognitoidentityprovider.model.ResourceNotFoundException;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import com.amazonaws.services.cognitoidentityprovider.model.SMSMfaSettingsType;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserMFAPreferenceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserSettingsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaSettingsType;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesResult;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.services.cognitoidentityprovider.model.UserNotFoundException;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenRequest;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenResponseType;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenResult;
import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeResult;
import com.amazonaws.util.Base64;
import com.amazonaws.util.StringUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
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

/* loaded from: classes2.dex */
public class CognitoUser {

    /* renamed from: b */
    private static final int f6922b = 16;

    /* renamed from: c */
    private final Context f6924c;

    /* renamed from: d */
    private final AmazonCognitoIdentityProvider f6925d;

    /* renamed from: e */
    private final String f6926e;

    /* renamed from: f */
    private final String f6927f;

    /* renamed from: g */
    private String f6928g;

    /* renamed from: h */
    private String f6929h;

    /* renamed from: j */
    private final CognitoUserPool f6931j;

    /* renamed from: k */
    private String f6932k;

    /* renamed from: a */
    private static final Log f6921a = LogFactory.m65837a(CognitoUser.class);

    /* renamed from: m */
    private static final Object f6923m = new Object();

    /* renamed from: i */
    private String f6930i = null;

    /* renamed from: l */
    private CognitoUserSession f6933l = null;

    /* JADX INFO: Access modifiers changed from: protected */
    public CognitoUser(CognitoUserPool cognitoUserPool, String str, String str2, String str3, String str4, AmazonCognitoIdentityProvider amazonCognitoIdentityProvider, Context context) {
        this.f6931j = cognitoUserPool;
        this.f6924c = context;
        this.f6928g = str;
        this.f6925d = amazonCognitoIdentityProvider;
        this.f6926e = str2;
        this.f6927f = str3;
        this.f6932k = str4;
    }

    /* renamed from: a */
    public String m65271a() {
        return this.f6928g;
    }

    /* renamed from: b */
    public String m65207b() {
        return this.f6931j.m65129b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AmazonCognitoIdentityProvider m65180c() {
        return this.f6925d;
    }

    /* renamed from: a */
    public void m65212a(final String str, final boolean z, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65213a(str, z);
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65183b(String str, boolean z, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65213a(str, z);
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65213a(String str, boolean z) {
        ConfirmSignUpRequest withUserContextData = new ConfirmSignUpRequest().withClientId(this.f6926e).withSecretHash(this.f6932k).withUsername(this.f6928g).withConfirmationCode(str).withForceAliasCreation(Boolean.valueOf(z)).withUserContextData(m65151k());
        String e = this.f6931j.m65123e();
        if (e != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(e);
            withUserContextData.setAnalyticsMetadata(analyticsMetadataType);
        }
        this.f6925d.mo64401a(withUserContextData);
    }

    /* renamed from: a */
    public void m65235a(final VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.2
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        final ResendConfirmationCodeResult g = CognitoUser.this.m65158g();
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                verificationHandler.mo65039a(new CognitoUserCodeDeliveryDetails(g.getCodeDeliveryDetails()));
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                verificationHandler.mo65038a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65190b(VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            try {
                verificationHandler.mo65039a(new CognitoUserCodeDeliveryDetails(m65158g().getCodeDeliveryDetails()));
            } catch (Exception e) {
                verificationHandler.mo65038a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public ResendConfirmationCodeResult m65158g() {
        ResendConfirmationCodeRequest withSecretHash = new ResendConfirmationCodeRequest().withUsername(this.f6928g).withClientId(this.f6926e).withSecretHash(this.f6932k);
        String e = this.f6931j.m65123e();
        withSecretHash.setUserContextData(m65151k());
        if (e != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(e);
            withSecretHash.setAnalyticsMetadata(analyticsMetadataType);
        }
        return this.f6925d.mo64355a(withSecretHash);
    }

    /* renamed from: a */
    public void m65238a(final ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.3
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        final ForgotPasswordContinuation forgotPasswordContinuation = new ForgotPasswordContinuation(this, new CognitoUserCodeDeliveryDetails(CognitoUser.this.m65155h().getCodeDeliveryDetails()), true, forgotPasswordHandler);
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                forgotPasswordHandler.mo65052a(forgotPasswordContinuation);
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                forgotPasswordHandler.mo65051a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65193b(ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            try {
                forgotPasswordHandler.mo65052a(new ForgotPasswordContinuation(this, new CognitoUserCodeDeliveryDetails(m65155h().getCodeDeliveryDetails()), false, forgotPasswordHandler));
            } catch (Exception e) {
                forgotPasswordHandler.mo65051a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public ForgotPasswordResult m65155h() {
        ForgotPasswordRequest forgotPasswordRequest = new ForgotPasswordRequest();
        forgotPasswordRequest.setClientId(this.f6926e);
        forgotPasswordRequest.setSecretHash(this.f6932k);
        forgotPasswordRequest.setUsername(this.f6928g);
        forgotPasswordRequest.setUserContextData(m65151k());
        String e = this.f6931j.m65123e();
        if (e != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(e);
            forgotPasswordRequest.setAnalyticsMetadata(analyticsMetadataType);
        }
        return this.f6925d.mo64377a(forgotPasswordRequest);
    }

    /* renamed from: a */
    public void m65217a(final String str, final String str2, final ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.4
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65219a(str, str2);
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                forgotPasswordHandler.mo65053a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                forgotPasswordHandler.mo65051a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65186b(String str, String str2, ForgotPasswordHandler forgotPasswordHandler) {
        if (forgotPasswordHandler != null) {
            try {
                m65219a(str, str2);
                forgotPasswordHandler.mo65053a();
            } catch (Exception e) {
                forgotPasswordHandler.mo65051a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65219a(String str, String str2) {
        ConfirmForgotPasswordRequest confirmForgotPasswordRequest = new ConfirmForgotPasswordRequest();
        confirmForgotPasswordRequest.setUsername(this.f6928g);
        confirmForgotPasswordRequest.setClientId(this.f6926e);
        confirmForgotPasswordRequest.setSecretHash(this.f6932k);
        confirmForgotPasswordRequest.setConfirmationCode(str);
        confirmForgotPasswordRequest.setPassword(str2);
        confirmForgotPasswordRequest.setUserContextData(m65151k());
        String e = this.f6931j.m65123e();
        if (e != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(e);
            confirmForgotPasswordRequest.setAnalyticsMetadata(analyticsMetadataType);
        }
        this.f6925d.mo64402a(confirmForgotPasswordRequest);
    }

    /* renamed from: a */
    public void m65239a(final AuthenticationHandler authenticationHandler) {
        if (authenticationHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.5
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65172d();
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                authenticationHandler.mo65060a(CognitoUser.this.f6933l, (CognitoDevice) null);
                            }
                        };
                    } catch (CognitoNotAuthorizedException unused) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.5.2
                            @Override // java.lang.Runnable
                            public void run() {
                                authenticationHandler.mo65059a(new AuthenticationContinuation(this, CognitoUser.this.f6924c, true, authenticationHandler), this.m65271a());
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.5.3
                            @Override // java.lang.Runnable
                            public void run() {
                                authenticationHandler.mo65056a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65194b(AuthenticationHandler authenticationHandler) {
        if (authenticationHandler != null) {
            try {
                m65172d();
                authenticationHandler.mo65060a(this.f6933l, (CognitoDevice) null);
            } catch (CognitoNotAuthorizedException unused) {
                authenticationHandler.mo65059a(new AuthenticationContinuation(this, this.f6924c, false, authenticationHandler), m65271a());
            } catch (InvalidParameterException e) {
                authenticationHandler.mo65056a(e);
            } catch (Exception e2) {
                authenticationHandler.mo65056a(e2);
            }
        } else {
            throw new InvalidParameterException("callback is null");
        }
    }

    /* renamed from: a */
    public Runnable m65240a(AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        final Runnable b = m65195b(authenticationDetails, new AuthenticationHandler() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.6
            @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
            /* renamed from: a */
            public void mo65060a(final CognitoUserSession cognitoUserSession, final CognitoDevice cognitoDevice) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            authenticationHandler.mo65060a(cognitoUserSession, cognitoDevice);
                        }
                    });
                } else {
                    authenticationHandler.mo65060a(cognitoUserSession, cognitoDevice);
                }
            }

            @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
            /* renamed from: a */
            public void mo65059a(final AuthenticationContinuation authenticationContinuation, final String str) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.6.2
                        @Override // java.lang.Runnable
                        public void run() {
                            authenticationHandler.mo65059a(authenticationContinuation, str);
                        }
                    });
                } else {
                    authenticationHandler.mo65059a(authenticationContinuation, str);
                }
            }

            @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
            /* renamed from: a */
            public void mo65057a(final MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.6.3
                        @Override // java.lang.Runnable
                        public void run() {
                            authenticationHandler.mo65057a(multiFactorAuthenticationContinuation);
                        }
                    });
                } else {
                    authenticationHandler.mo65057a(multiFactorAuthenticationContinuation);
                }
            }

            @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
            /* renamed from: a */
            public void mo65058a(final ChallengeContinuation challengeContinuation) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.6.4
                        @Override // java.lang.Runnable
                        public void run() {
                            authenticationHandler.mo65058a(challengeContinuation);
                        }
                    });
                } else {
                    authenticationHandler.mo65058a(challengeContinuation);
                }
            }

            @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
            /* renamed from: a */
            public void mo65056a(final Exception exc) {
                if (z) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.6.5
                        @Override // java.lang.Runnable
                        public void run() {
                            authenticationHandler.mo65056a(exc);
                        }
                    });
                } else {
                    authenticationHandler.mo65056a(exc);
                }
            }
        }, z);
        return z ? new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.7
            @Override // java.lang.Runnable
            public void run() {
                new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.run();
                    }
                }).start();
            }
        } : b;
    }

    /* renamed from: b */
    Runnable m65195b(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, boolean z) {
        if (CognitoServiceConstants.f7338i.equals(authenticationDetails.m65098d())) {
            return m65176c(authenticationDetails, authenticationHandler, z);
        }
        if (CognitoServiceConstants.f7339j.equals(authenticationDetails.m65098d())) {
            return m65168d(authenticationDetails, authenticationHandler, z);
        }
        if (CognitoServiceConstants.f7343n.equals(authenticationDetails.m65098d())) {
            return m65162e(authenticationDetails, authenticationHandler, z);
        }
        return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.8
            @Override // java.lang.Runnable
            public void run() {
                AuthenticationHandler authenticationHandler2 = authenticationHandler;
                authenticationHandler2.mo65056a(new CognitoParameterInvalidException("Unsupported authentication type " + authenticationDetails.m65098d()));
            }
        };
    }

    /* renamed from: a */
    public Runnable m65220a(String str, RespondToAuthChallengeResult respondToAuthChallengeResult, AuthenticationHandler authenticationHandler, boolean z) {
        RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
        HashMap hashMap = new HashMap();
        if ("SMS_MFA".equals(respondToAuthChallengeResult.getChallengeName())) {
            hashMap.put(CognitoServiceConstants.f7317J, str);
        } else if (CognitoServiceConstants.f7337h.equals(respondToAuthChallengeResult.getChallengeName())) {
            hashMap.put(CognitoServiceConstants.f7318K, str);
        }
        hashMap.put("USERNAME", this.f6929h);
        hashMap.put("DEVICE_KEY", this.f6930i);
        hashMap.put("SECRET_HASH", this.f6932k);
        respondToAuthChallengeRequest.setClientId(this.f6926e);
        respondToAuthChallengeRequest.setSession(respondToAuthChallengeResult.getSession());
        respondToAuthChallengeRequest.setChallengeName(respondToAuthChallengeResult.getChallengeName());
        respondToAuthChallengeRequest.setChallengeResponses(hashMap);
        respondToAuthChallengeRequest.setUserContextData(m65151k());
        return m65229a(respondToAuthChallengeRequest, authenticationHandler, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public CognitoUserSession m65172d() {
        synchronized (f6923m) {
            if (this.f6928g == null) {
                throw new CognitoNotAuthorizedException("User-ID is null");
            } else if (this.f6933l == null || !this.f6933l.m65118e()) {
                CognitoUserSession j = m65152j();
                if (j.m65118e()) {
                    this.f6933l = j;
                    return this.f6933l;
                } else if (j.m65120c() != null) {
                    try {
                        this.f6933l = m65159f(j);
                        m65248a(this.f6933l);
                        return this.f6933l;
                    } catch (NotAuthorizedException e) {
                        m65153i();
                        throw new CognitoNotAuthorizedException("User is not authenticated", e);
                    } catch (UserNotFoundException e2) {
                        m65153i();
                        throw new CognitoNotAuthorizedException("User does not exist", e2);
                    } catch (Exception e3) {
                        throw new CognitoInternalErrorException("Failed to authenticate user", e3);
                    }
                } else {
                    throw new CognitoNotAuthorizedException("User is not authenticated");
                }
            } else {
                return this.f6933l;
            }
        }
    }

    /* renamed from: a */
    public void m65216a(final String str, final String str2, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.9
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65218a(str, str2, this.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.9.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.9.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65185b(String str, String str2, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65218a(str, str2, m65172d());
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65218a(String str, String str2, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        ChangePasswordRequest changePasswordRequest = new ChangePasswordRequest();
        changePasswordRequest.setPreviousPassword(str);
        changePasswordRequest.setProposedPassword(str2);
        changePasswordRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        this.f6925d.mo64404a(changePasswordRequest);
    }

    /* renamed from: a */
    public void m65236a(final GetDetailsHandler getDetailsHandler) {
        if (getDetailsHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.10
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        final CognitoUserDetails b = CognitoUser.this.m65198b(this.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.10.1
                            @Override // java.lang.Runnable
                            public void run() {
                                getDetailsHandler.mo65048a(b);
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.10.2
                            @Override // java.lang.Runnable
                            public void run() {
                                getDetailsHandler.mo65047a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65191b(GetDetailsHandler getDetailsHandler) {
        if (getDetailsHandler != null) {
            try {
                getDetailsHandler.mo65048a(m65198b(m65172d()));
            } catch (Exception e) {
                getDetailsHandler.mo65047a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public CognitoUserDetails m65198b(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        GetUserRequest getUserRequest = new GetUserRequest();
        getUserRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        GetUserResult a = this.f6925d.mo64368a(getUserRequest);
        return new CognitoUserDetails(new CognitoUserAttributes(a.getUserAttributes()), new CognitoUserSettings(a.getMFAOptions()));
    }

    /* renamed from: a */
    public void m65221a(final String str, final VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.11
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        final GetUserAttributeVerificationCodeResult a = CognitoUser.this.m65223a(str, this.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.11.1
                            @Override // java.lang.Runnable
                            public void run() {
                                verificationHandler.mo65039a(new CognitoUserCodeDeliveryDetails(a.getCodeDeliveryDetails()));
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.11.2
                            @Override // java.lang.Runnable
                            public void run() {
                                verificationHandler.mo65038a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65188b(String str, VerificationHandler verificationHandler) {
        if (verificationHandler != null) {
            try {
                verificationHandler.mo65039a(new CognitoUserCodeDeliveryDetails(m65223a(str, m65172d()).getCodeDeliveryDetails()));
            } catch (Exception e) {
                verificationHandler.mo65038a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public GetUserAttributeVerificationCodeResult m65223a(String str, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        GetUserAttributeVerificationCodeRequest getUserAttributeVerificationCodeRequest = new GetUserAttributeVerificationCodeRequest();
        getUserAttributeVerificationCodeRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        getUserAttributeVerificationCodeRequest.setAttributeName(str);
        return this.f6925d.mo64370a(getUserAttributeVerificationCodeRequest);
    }

    /* renamed from: c */
    public void m65174c(final String str, final String str2, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.12
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65187b(str, str2, this.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.12.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: d */
    public void m65166d(String str, String str2, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65187b(str, str2, m65172d());
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public VerifyUserAttributeResult m65187b(String str, String str2, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        VerifyUserAttributeRequest verifyUserAttributeRequest = new VerifyUserAttributeRequest();
        verifyUserAttributeRequest.setAttributeName(str);
        verifyUserAttributeRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        verifyUserAttributeRequest.setCode(str2);
        return this.f6925d.mo64333a(verifyUserAttributeRequest);
    }

    /* renamed from: a */
    public void m65222a(final String str, final RegisterMfaHandler registerMfaHandler) {
        if (registerMfaHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.13
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    boolean z;
                    AssociateSoftwareTokenResult associateSoftwareTokenResult;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUserSession d = this.m65172d();
                        if (!StringUtils.m61905a((CharSequence) str)) {
                            associateSoftwareTokenResult = CognitoUser.this.m65224a(str);
                            z = true;
                        } else {
                            associateSoftwareTokenResult = CognitoUser.this.m65177c(d);
                            z = false;
                        }
                        final String session = associateSoftwareTokenResult.getSession();
                        final HashMap hashMap = new HashMap();
                        hashMap.put("type", CognitoServiceConstants.f7337h);
                        hashMap.put("secretKey", associateSoftwareTokenResult.getSecretCode());
                        if (z) {
                            runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.13.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    registerMfaHandler.m65046a(new VerifyMfaContinuation(CognitoUser.this.f6924c, CognitoUser.this.f6926e, this, registerMfaHandler, hashMap, true, session, true));
                                }
                            };
                        } else {
                            runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.13.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    registerMfaHandler.m65046a(new VerifyMfaContinuation(CognitoUser.this.f6924c, CognitoUser.this.f6926e, this, registerMfaHandler, hashMap, false, session, true));
                                }
                            };
                        }
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.13.3
                            @Override // java.lang.Runnable
                            public void run() {
                                registerMfaHandler.m65045a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65189b(String str, RegisterMfaHandler registerMfaHandler) {
        AssociateSoftwareTokenResult associateSoftwareTokenResult;
        boolean z;
        if (registerMfaHandler != null) {
            try {
                CognitoUserSession d = m65172d();
                if (!StringUtils.m61905a((CharSequence) str)) {
                    associateSoftwareTokenResult = m65224a(str);
                    z = true;
                } else {
                    associateSoftwareTokenResult = m65177c(d);
                    z = false;
                }
                String session = associateSoftwareTokenResult.getSession();
                HashMap hashMap = new HashMap();
                hashMap.put("type", CognitoServiceConstants.f7337h);
                hashMap.put("secretKey", associateSoftwareTokenResult.getSecretCode());
                registerMfaHandler.m65046a(new VerifyMfaContinuation(this.f6924c, this.f6926e, this, registerMfaHandler, hashMap, z, session, false));
            } catch (Exception e) {
                registerMfaHandler.m65045a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public AssociateSoftwareTokenResult m65177c(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        AssociateSoftwareTokenRequest associateSoftwareTokenRequest = new AssociateSoftwareTokenRequest();
        associateSoftwareTokenRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        return m65234a(associateSoftwareTokenRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public AssociateSoftwareTokenResult m65224a(String str) {
        if (str != null) {
            AssociateSoftwareTokenRequest associateSoftwareTokenRequest = new AssociateSoftwareTokenRequest();
            associateSoftwareTokenRequest.setSession(str);
            return m65234a(associateSoftwareTokenRequest);
        }
        throw new CognitoNotAuthorizedException("session token is invalid");
    }

    /* renamed from: a */
    private AssociateSoftwareTokenResult m65234a(AssociateSoftwareTokenRequest associateSoftwareTokenRequest) {
        return this.f6925d.mo64405a(associateSoftwareTokenRequest);
    }

    /* renamed from: a */
    public void m65214a(final String str, final String str2, final String str3, final RegisterMfaHandler registerMfaHandler) {
        if (registerMfaHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.14
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    boolean z;
                    VerifySoftwareTokenResult verifySoftwareTokenResult;
                    final String session;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUserSession d = this.m65172d();
                        if (!StringUtils.m61905a((CharSequence) str)) {
                            verifySoftwareTokenResult = CognitoUser.this.m65215a(str, str2, str3);
                            z = true;
                        } else {
                            verifySoftwareTokenResult = CognitoUser.this.m65246a(d, str2, str3);
                            z = false;
                        }
                        session = verifySoftwareTokenResult.getSession();
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.14.3
                            @Override // java.lang.Runnable
                            public void run() {
                                registerMfaHandler.m65045a(e);
                            }
                        };
                    }
                    if (!VerifySoftwareTokenResponseType.ERROR.equals(verifySoftwareTokenResult.getStatus())) {
                        if (z) {
                            runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.14.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    registerMfaHandler.m65044a(session);
                                }
                            };
                        } else {
                            runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.14.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    registerMfaHandler.m65044a((String) null);
                                }
                            };
                        }
                        handler.post(runnable);
                        return;
                    }
                    throw new CognitoInternalErrorException("verification failed");
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65184b(String str, String str2, String str3, RegisterMfaHandler registerMfaHandler) {
        boolean z;
        VerifySoftwareTokenResult verifySoftwareTokenResult;
        if (registerMfaHandler != null) {
            try {
                CognitoUserSession d = m65172d();
                if (!StringUtils.m61905a((CharSequence) str)) {
                    verifySoftwareTokenResult = m65215a(str, str2, str3);
                    z = true;
                } else {
                    verifySoftwareTokenResult = m65246a(d, str2, str3);
                    z = false;
                }
                String session = verifySoftwareTokenResult.getSession();
                if (VerifySoftwareTokenResponseType.ERROR.equals(verifySoftwareTokenResult.getStatus())) {
                    throw new CognitoInternalErrorException("verification failed");
                } else if (z) {
                    registerMfaHandler.m65044a(session);
                } else {
                    registerMfaHandler.m65044a((String) null);
                }
            } catch (Exception e) {
                registerMfaHandler.m65045a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public VerifySoftwareTokenResult m65246a(CognitoUserSession cognitoUserSession, String str, String str2) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        VerifySoftwareTokenRequest verifySoftwareTokenRequest = new VerifySoftwareTokenRequest();
        verifySoftwareTokenRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        verifySoftwareTokenRequest.setUserCode(str);
        verifySoftwareTokenRequest.setFriendlyDeviceName(str2);
        return m65225a(verifySoftwareTokenRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public VerifySoftwareTokenResult m65215a(String str, String str2, String str3) {
        if (str != null) {
            VerifySoftwareTokenRequest verifySoftwareTokenRequest = new VerifySoftwareTokenRequest();
            verifySoftwareTokenRequest.setSession(str);
            verifySoftwareTokenRequest.setUserCode(str2);
            verifySoftwareTokenRequest.setFriendlyDeviceName(str3);
            return m65225a(verifySoftwareTokenRequest);
        }
        throw new CognitoNotAuthorizedException("session token is invalid");
    }

    /* renamed from: a */
    private VerifySoftwareTokenResult m65225a(VerifySoftwareTokenRequest verifySoftwareTokenRequest) {
        return this.f6925d.mo64334a(verifySoftwareTokenRequest);
    }

    /* renamed from: a */
    public void m65249a(final CognitoUserAttributes cognitoUserAttributes, final UpdateAttributesHandler updateAttributesHandler) {
        if (updateAttributesHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.15
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        UpdateUserAttributesResult a = CognitoUser.this.m65250a(cognitoUserAttributes, this.m65172d());
                        final ArrayList arrayList = new ArrayList();
                        if (a.getCodeDeliveryDetailsList() != null) {
                            for (CodeDeliveryDetailsType codeDeliveryDetailsType : a.getCodeDeliveryDetailsList()) {
                                arrayList.add(new CognitoUserCodeDeliveryDetails(codeDeliveryDetailsType));
                            }
                        }
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.15.1
                            @Override // java.lang.Runnable
                            public void run() {
                                updateAttributesHandler.mo65040a(arrayList);
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.15.2
                            @Override // java.lang.Runnable
                            public void run() {
                                updateAttributesHandler.mo65041a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65199b(CognitoUserAttributes cognitoUserAttributes, UpdateAttributesHandler updateAttributesHandler) {
        if (updateAttributesHandler != null) {
            try {
                UpdateUserAttributesResult a = m65250a(cognitoUserAttributes, m65172d());
                ArrayList arrayList = new ArrayList();
                if (a.getCodeDeliveryDetailsList() != null) {
                    for (CodeDeliveryDetailsType codeDeliveryDetailsType : a.getCodeDeliveryDetailsList()) {
                        arrayList.add(new CognitoUserCodeDeliveryDetails(codeDeliveryDetailsType));
                    }
                }
                updateAttributesHandler.mo65040a(arrayList);
            } catch (Exception e) {
                updateAttributesHandler.mo65041a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public UpdateUserAttributesResult m65250a(CognitoUserAttributes cognitoUserAttributes, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
        UpdateUserAttributesRequest updateUserAttributesRequest = new UpdateUserAttributesRequest();
        updateUserAttributesRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        updateUserAttributesRequest.setUserAttributes(cognitoUserAttributes.m65143b());
        return this.f6925d.mo64338a(updateUserAttributesRequest);
    }

    /* renamed from: a */
    public void m65210a(final List<String> list, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.16
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65211a(list, this.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.16.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.16.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65181b(List<String> list, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65211a(list, m65172d());
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65211a(List<String> list, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (!cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (list != null && list.size() >= 1) {
            DeleteUserAttributesRequest deleteUserAttributesRequest = new DeleteUserAttributesRequest();
            deleteUserAttributesRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            deleteUserAttributesRequest.setUserAttributeNames(list);
            this.f6925d.mo64390a(deleteUserAttributesRequest);
        }
    }

    /* renamed from: e */
    public void m65165e() {
        this.f6933l = null;
        m65153i();
    }

    /* renamed from: a */
    public void m65237a(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.17
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65169d(this.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.17.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CognitoUser.this.m65165e();
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.17.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65192b(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65169d(m65172d());
                m65165e();
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m65169d(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (cognitoUserSession.m65119d()) {
            GlobalSignOutRequest globalSignOutRequest = new GlobalSignOutRequest();
            globalSignOutRequest.setAccessToken(m65172d().m65121b().m65037a());
            this.f6925d.mo64367a(globalSignOutRequest);
        } else {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
    }

    /* renamed from: c */
    public void m65175c(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.18
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65163e(this.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.18.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.18.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: d */
    public void m65167d(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65163e(m65172d());
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m65163e(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (cognitoUserSession.m65119d()) {
            DeleteUserRequest deleteUserRequest = new DeleteUserRequest();
            deleteUserRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            this.f6925d.mo64386a(deleteUserRequest);
        } else {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        }
    }

    /* renamed from: a */
    public void m65243a(final CognitoUserSettings cognitoUserSettings, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            final CognitoUserSession d = m65172d();
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.19
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65244a(cognitoUserSettings, d);
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.19.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.19.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65197b(CognitoUserSettings cognitoUserSettings, GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65244a(cognitoUserSettings, m65172d());
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65244a(CognitoUserSettings cognitoUserSettings, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (cognitoUserSettings != null) {
            SetUserSettingsRequest setUserSettingsRequest = new SetUserSettingsRequest();
            setUserSettingsRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            setUserSettingsRequest.setMFAOptions(cognitoUserSettings.m65116a());
            this.f6925d.mo64349a(setUserSettingsRequest);
        } else {
            throw new CognitoParameterInvalidException("user attributes is null");
        }
    }

    /* renamed from: c */
    public void m65173c(final List<CognitoMfaSettings> list, final GenericHandler genericHandler) {
        if (genericHandler != null) {
            final CognitoUserSession d = m65172d();
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.20
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        CognitoUser.this.m65182b(list, d);
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.20.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.20.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m65182b(List<CognitoMfaSettings> list, CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("user is not authenticated");
        } else if (list == null || list.size() < 1) {
            throw new CognitoParameterInvalidException("mfa settings are empty");
        } else {
            SetUserMFAPreferenceRequest setUserMFAPreferenceRequest = new SetUserMFAPreferenceRequest();
            setUserMFAPreferenceRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            for (CognitoMfaSettings cognitoMfaSettings : list) {
                if ("SMS_MFA".equals(cognitoMfaSettings.m65272c())) {
                    SMSMfaSettingsType sMSMfaSettingsType = new SMSMfaSettingsType();
                    sMSMfaSettingsType.setEnabled(Boolean.valueOf(cognitoMfaSettings.m65276a()));
                    sMSMfaSettingsType.setPreferredMfa(Boolean.valueOf(cognitoMfaSettings.m65274b()));
                    setUserMFAPreferenceRequest.setSMSMfaSettings(sMSMfaSettingsType);
                }
                if (CognitoMfaSettings.f6917b.equals(cognitoMfaSettings.m65272c())) {
                    SoftwareTokenMfaSettingsType softwareTokenMfaSettingsType = new SoftwareTokenMfaSettingsType();
                    softwareTokenMfaSettingsType.setEnabled(Boolean.valueOf(cognitoMfaSettings.m65276a()));
                    softwareTokenMfaSettingsType.setPreferredMfa(Boolean.valueOf(cognitoMfaSettings.m65274b()));
                    setUserMFAPreferenceRequest.setSoftwareTokenMfaSettings(softwareTokenMfaSettingsType);
                }
            }
            this.f6925d.mo64351a(setUserMFAPreferenceRequest);
        }
    }

    /* renamed from: i */
    private void m65153i() {
        try {
            String format = String.format("CognitoIdentityProvider.%s.%s.idToken", this.f6926e, this.f6928g);
            String format2 = String.format("CognitoIdentityProvider.%s.%s.accessToken", this.f6926e, this.f6928g);
            String format3 = String.format("CognitoIdentityProvider.%s.%s.refreshToken", this.f6926e, this.f6928g);
            this.f6931j.f7174a.m65870c(format);
            this.f6931j.f7174a.m65870c(format2);
            this.f6931j.f7174a.m65870c(format3);
        } catch (Exception e) {
            f6921a.mo65840e("Error while deleting from SharedPreferences", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a4 A[Catch: Exception -> 0x0103, TryCatch #0 {Exception -> 0x0103, blocks: (B:3:0x000a, B:6:0x0072, B:8:0x007c, B:9:0x0082, B:11:0x009a, B:13:0x00a4, B:15:0x00ae, B:16:0x00b4, B:18:0x00cc, B:20:0x00d6, B:22:0x00e0, B:23:0x00e6, B:24:0x00fd), top: B:28:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d6 A[Catch: Exception -> 0x0103, TryCatch #0 {Exception -> 0x0103, blocks: (B:3:0x000a, B:6:0x0072, B:8:0x007c, B:9:0x0082, B:11:0x009a, B:13:0x00a4, B:15:0x00ae, B:16:0x00b4, B:18:0x00cc, B:20:0x00d6, B:22:0x00e0, B:23:0x00e6, B:24:0x00fd), top: B:28:0x000a }] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession m65152j() {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.m65152j():com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession");
    }

    /* renamed from: a */
    void m65248a(CognitoUserSession cognitoUserSession) {
        try {
            String str = "CognitoIdentityProvider." + this.f6926e + "." + this.f6928g + ".idToken";
            String str2 = "CognitoIdentityProvider." + this.f6926e + "." + this.f6928g + ".accessToken";
            String str3 = "CognitoIdentityProvider." + this.f6926e + "." + this.f6928g + ".refreshToken";
            String str4 = "CognitoIdentityProvider." + this.f6926e + ".LastAuthUser";
            if (cognitoUserSession != null) {
                String str5 = null;
                this.f6931j.f7174a.m65878a(str, cognitoUserSession.m65122a() != null ? cognitoUserSession.m65122a().m65034a() : null);
                this.f6931j.f7174a.m65878a(str2, cognitoUserSession.m65121b() != null ? cognitoUserSession.m65121b().m65037a() : null);
                AWSKeyValueStore aWSKeyValueStore = this.f6931j.f7174a;
                if (cognitoUserSession.m65120c() != null) {
                    str5 = cognitoUserSession.m65120c().mo65030a_();
                }
                aWSKeyValueStore.m65878a(str3, str5);
            }
            this.f6931j.f7174a.m65878a(str4, this.f6928g);
        } catch (Exception e) {
            f6921a.mo65840e("Error while writing to SharedPreferences.", e);
        }
    }

    /* renamed from: a */
    private CognitoUserSession m65233a(AuthenticationResultType authenticationResultType) {
        return m65232a(authenticationResultType, (CognitoRefreshToken) null);
    }

    /* renamed from: a */
    private CognitoUserSession m65232a(AuthenticationResultType authenticationResultType, CognitoRefreshToken cognitoRefreshToken) {
        CognitoIdToken cognitoIdToken = new CognitoIdToken(authenticationResultType.getIdToken());
        CognitoAccessToken cognitoAccessToken = new CognitoAccessToken(authenticationResultType.getAccessToken());
        if (cognitoRefreshToken == null) {
            cognitoRefreshToken = new CognitoRefreshToken(authenticationResultType.getRefreshToken());
        }
        return new CognitoUserSession(cognitoIdToken, cognitoAccessToken, cognitoRefreshToken);
    }

    /* renamed from: f */
    private CognitoUserSession m65159f(CognitoUserSession cognitoUserSession) {
        InitiateAuthResult a = this.f6925d.mo64366a(m65156g(cognitoUserSession));
        if (a.getAuthenticationResult() != null) {
            return m65232a(a.getAuthenticationResult(), cognitoUserSession.m65120c());
        }
        throw new CognitoNotAuthorizedException("user is not authenticated");
    }

    /* renamed from: a */
    public Runnable m65229a(RespondToAuthChallengeRequest respondToAuthChallengeRequest, final AuthenticationHandler authenticationHandler, final boolean z) {
        if (respondToAuthChallengeRequest != null) {
            try {
                if (respondToAuthChallengeRequest.getChallengeResponses() != null) {
                    respondToAuthChallengeRequest.getChallengeResponses().put("DEVICE_KEY", this.f6930i);
                }
            } catch (ResourceNotFoundException e) {
                if (!e.getMessage().contains("Device")) {
                    return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.22
                        @Override // java.lang.Runnable
                        public void run() {
                            authenticationHandler.mo65056a(e);
                        }
                    };
                }
                CognitoDeviceHelper.m65017d(this.f6929h, this.f6931j.m65129b(), this.f6924c);
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.21
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65059a(new AuthenticationContinuation(this, CognitoUser.this.f6924c, z, authenticationHandler), this.m65271a());
                    }
                };
            } catch (Exception e2) {
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.23
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65056a(e2);
                    }
                };
            }
        }
        return m65228a(this.f6925d.mo64354a(respondToAuthChallengeRequest), (AuthenticationDetails) null, authenticationHandler, z);
    }

    /* renamed from: c */
    private Runnable m65176c(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.24
            @Override // java.lang.Runnable
            public void run() {
                AuthenticationHelper authenticationHelper = new AuthenticationHelper(CognitoUser.this.f6931j.m65129b());
                try {
                    InitiateAuthResult a = CognitoUser.this.f6925d.mo64366a(CognitoUser.this.m65241a(authenticationDetails, authenticationHelper));
                    CognitoUser.this.m65209a(a.getChallengeParameters());
                    if (!CognitoServiceConstants.f7338i.equals(a.getChallengeName())) {
                        CognitoUser.this.m65231a(a, authenticationDetails, authenticationHandler, z).run();
                    } else if (authenticationDetails.m65107a() != null) {
                        CognitoUser.this.m65229a(CognitoUser.this.m65208a(a.getChallengeParameters(), authenticationDetails.m65107a(), a.getChallengeName(), a.getSession(), authenticationHelper), authenticationHandler, z).run();
                    } else {
                        throw new IllegalStateException("Failed to find password in authentication details to response to PASSWORD_VERIFIER challenge");
                    }
                } catch (ResourceNotFoundException e) {
                    CognitoUser cognitoUser = CognitoUser.this;
                    if (e.getMessage().contains("Device")) {
                        CognitoDeviceHelper.m65017d(CognitoUser.this.f6929h, CognitoUser.this.f6931j.m65129b(), CognitoUser.this.f6924c);
                        authenticationHandler.mo65059a(new AuthenticationContinuation(cognitoUser, CognitoUser.this.f6924c, z, authenticationHandler), cognitoUser.m65271a());
                        return;
                    }
                    authenticationHandler.mo65056a(e);
                } catch (Exception e2) {
                    authenticationHandler.mo65056a(e2);
                }
            }
        };
    }

    /* renamed from: d */
    private Runnable m65168d(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.25
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AuthenticationHelper authenticationHelper = new AuthenticationHelper(CognitoUser.this.m65207b());
                    InitiateAuthResult a = CognitoUser.this.f6925d.mo64366a(CognitoUser.this.m65196b(authenticationDetails, authenticationHelper));
                    CognitoUser.this.m65209a(a.getChallengeParameters());
                    if (!CognitoServiceConstants.f7338i.equals(a.getChallengeName())) {
                        CognitoUser.this.m65231a(a, authenticationDetails, authenticationHandler, z).run();
                    } else if (authenticationDetails.m65107a() != null) {
                        CognitoUser.this.m65229a(CognitoUser.this.m65208a(a.getChallengeParameters(), authenticationDetails.m65107a(), a.getChallengeName(), a.getSession(), authenticationHelper), authenticationHandler, z).run();
                    } else {
                        throw new IllegalStateException("Failed to find password in authentication details to response to PASSWORD_VERIFIER challenge");
                    }
                } catch (Exception e) {
                    authenticationHandler.mo65056a(e);
                }
            }
        };
    }

    /* renamed from: a */
    private Runnable m65228a(RespondToAuthChallengeResult respondToAuthChallengeResult, AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, boolean z) {
        Runnable runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.26
            @Override // java.lang.Runnable
            public void run() {
                authenticationHandler.mo65056a(new CognitoInternalErrorException("Authentication failed due to an internal error"));
            }
        };
        if (respondToAuthChallengeResult == null) {
            return runnable;
        }
        m65209a(respondToAuthChallengeResult.getChallengeParameters());
        String challengeName = respondToAuthChallengeResult.getChallengeName();
        if (challengeName == null) {
            final CognitoUserSession a = m65233a(respondToAuthChallengeResult.getAuthenticationResult());
            m65248a(a);
            NewDeviceMetadataType newDeviceMetadata = respondToAuthChallengeResult.getAuthenticationResult().getNewDeviceMetadata();
            if (newDeviceMetadata == null) {
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.27
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65060a(a, (CognitoDevice) null);
                    }
                };
            }
            ConfirmDeviceResult a2 = m65230a(newDeviceMetadata);
            if (a2 == null || !a2.isUserConfirmationNecessary().booleanValue()) {
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.29
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65060a(a, (CognitoDevice) null);
                    }
                };
            }
            final CognitoDevice cognitoDevice = new CognitoDevice(newDeviceMetadata.getDeviceKey(), null, null, null, null, this, this.f6924c);
            return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.28
                @Override // java.lang.Runnable
                public void run() {
                    authenticationHandler.mo65060a(a, cognitoDevice);
                }
            };
        } else if (CognitoServiceConstants.f7338i.equals(challengeName)) {
            return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.30
                @Override // java.lang.Runnable
                public void run() {
                    authenticationHandler.mo65056a(new CognitoInternalErrorException("Authentication failed due to an internal error: PASSWORD_VERIFIER challenge encountered not at the start of authentication flow"));
                }
            };
        } else {
            if ("SMS_MFA".equals(challengeName) || CognitoServiceConstants.f7337h.equals(challengeName)) {
                final MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation = new MultiFactorAuthenticationContinuation(this, this.f6924c, respondToAuthChallengeResult, z, authenticationHandler);
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.31
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65057a(multiFactorAuthenticationContinuation);
                    }
                };
            } else if (CognitoServiceConstants.f7335f.equals(challengeName)) {
                final ChooseMfaContinuation chooseMfaContinuation = new ChooseMfaContinuation(this, this.f6924c, this.f6929h, this.f6926e, this.f6932k, respondToAuthChallengeResult, z, authenticationHandler);
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.32
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65058a(chooseMfaContinuation);
                    }
                };
            } else if (CognitoServiceConstants.f7334e.equals(challengeName)) {
                final RegisterMfaContinuation registerMfaContinuation = new RegisterMfaContinuation(this, this.f6924c, this.f6929h, this.f6926e, this.f6932k, respondToAuthChallengeResult, z, authenticationHandler);
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.33
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65058a(registerMfaContinuation);
                    }
                };
            } else if (CognitoServiceConstants.f7340k.equals(challengeName)) {
                return m65227a(respondToAuthChallengeResult, authenticationHandler, z);
            } else {
                if (CognitoServiceConstants.f7342m.equals(challengeName)) {
                    final NewPasswordContinuation newPasswordContinuation = new NewPasswordContinuation(this, this.f6924c, this.f6929h, this.f6926e, this.f6932k, respondToAuthChallengeResult, z, authenticationHandler);
                    return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.34
                        @Override // java.lang.Runnable
                        public void run() {
                            authenticationHandler.mo65058a(newPasswordContinuation);
                        }
                    };
                }
                Context context = this.f6924c;
                String str = this.f6929h;
                String str2 = this.f6926e;
                final ChallengeContinuation challengeContinuation = new ChallengeContinuation(this, context, str, str2, CognitoSecretHash.m64994a(str, str2, this.f6927f), respondToAuthChallengeResult, z, authenticationHandler);
                return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.35
                    @Override // java.lang.Runnable
                    public void run() {
                        authenticationHandler.mo65058a(challengeContinuation);
                    }
                };
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Runnable m65231a(InitiateAuthResult initiateAuthResult, AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, boolean z) {
        try {
            RespondToAuthChallengeResult respondToAuthChallengeResult = new RespondToAuthChallengeResult();
            respondToAuthChallengeResult.setChallengeName(initiateAuthResult.getChallengeName());
            respondToAuthChallengeResult.setSession(initiateAuthResult.getSession());
            respondToAuthChallengeResult.setAuthenticationResult(initiateAuthResult.getAuthenticationResult());
            respondToAuthChallengeResult.setChallengeParameters(initiateAuthResult.getChallengeParameters());
            return m65228a(respondToAuthChallengeResult, authenticationDetails, authenticationHandler, z);
        } catch (Exception e) {
            return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.36
                @Override // java.lang.Runnable
                public void run() {
                    authenticationHandler.mo65056a(e);
                }
            };
        }
    }

    /* renamed from: e */
    private Runnable m65162e(final AuthenticationDetails authenticationDetails, final AuthenticationHandler authenticationHandler, final boolean z) {
        return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.37
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InitiateAuthResult a = CognitoUser.this.f6925d.mo64366a(CognitoUser.this.m65242a(authenticationDetails));
                    CognitoUser.this.f6929h = a.getChallengeParameters().get(CognitoServiceConstants.f7313F);
                    CognitoUser.this.m65231a(a, authenticationDetails, authenticationHandler, z).run();
                } catch (Exception e) {
                    authenticationHandler.mo65056a(e);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public InitiateAuthRequest m65242a(AuthenticationDetails authenticationDetails) {
        if (StringUtils.m61905a((CharSequence) authenticationDetails.m65103b()) || StringUtils.m61905a((CharSequence) authenticationDetails.m65107a())) {
            throw new CognitoNotAuthorizedException("User name and password are required");
        }
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.f7333d);
        initiateAuthRequest.setClientId(this.f6926e);
        initiateAuthRequest.addAuthParametersEntry("USERNAME", authenticationDetails.m65103b());
        initiateAuthRequest.addAuthParametersEntry("PASSWORD", authenticationDetails.m65107a());
        initiateAuthRequest.addAuthParametersEntry("SECRET_HASH", CognitoSecretHash.m64994a(this.f6928g, this.f6926e, this.f6927f));
        if (authenticationDetails.m65100c() != null && authenticationDetails.m65100c().size() > 0) {
            HashMap hashMap = new HashMap();
            for (AttributeType attributeType : authenticationDetails.m65100c()) {
                hashMap.put(attributeType.getName(), attributeType.getValue());
            }
            initiateAuthRequest.setClientMetadata(hashMap);
        }
        return initiateAuthRequest;
    }

    /* renamed from: a */
    private Runnable m65227a(RespondToAuthChallengeResult respondToAuthChallengeResult, final AuthenticationHandler authenticationHandler, final boolean z) {
        String b = CognitoDeviceHelper.m65021b(this.f6929h, this.f6931j.m65129b(), this.f6924c);
        String c = CognitoDeviceHelper.m65019c(this.f6929h, this.f6931j.m65129b(), this.f6924c);
        AuthenticationHelper authenticationHelper = new AuthenticationHelper(c);
        try {
            RespondToAuthChallengeResult a = this.f6925d.mo64354a(m65269a(authenticationHelper));
            if (!CognitoServiceConstants.f7341l.equals(a.getChallengeName())) {
                return m65228a(a, (AuthenticationDetails) null, authenticationHandler, z);
            }
            return m65228a(this.f6925d.mo64354a(m65226a(a, b, c, authenticationHelper)), (AuthenticationDetails) null, authenticationHandler, z);
        } catch (NotAuthorizedException unused) {
            CognitoDeviceHelper.m65017d(this.f6929h, this.f6931j.m65129b(), this.f6924c);
            return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.38
                @Override // java.lang.Runnable
                public void run() {
                    authenticationHandler.mo65059a(new AuthenticationContinuation(this, CognitoUser.this.f6924c, z, authenticationHandler), this.m65271a());
                }
            };
        } catch (Exception e) {
            return new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.39
                @Override // java.lang.Runnable
                public void run() {
                    authenticationHandler.mo65056a(e);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public InitiateAuthRequest m65241a(AuthenticationDetails authenticationDetails, AuthenticationHelper authenticationHelper) {
        this.f6928g = authenticationDetails.m65103b();
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.f7330a);
        initiateAuthRequest.setClientId(this.f6926e);
        initiateAuthRequest.addAuthParametersEntry("SECRET_HASH", CognitoSecretHash.m64994a(this.f6928g, this.f6926e, this.f6927f));
        initiateAuthRequest.addAuthParametersEntry("USERNAME", authenticationDetails.m65103b());
        initiateAuthRequest.addAuthParametersEntry("SRP_A", authenticationHelper.m65148b().toString(16));
        String str = this.f6930i;
        if (str == null) {
            initiateAuthRequest.addAuthParametersEntry("DEVICE_KEY", CognitoDeviceHelper.m65026a(authenticationDetails.m65103b(), this.f6931j.m65129b(), this.f6924c));
        } else {
            initiateAuthRequest.addAuthParametersEntry("DEVICE_KEY", str);
        }
        if (authenticationDetails.m65100c() != null && authenticationDetails.m65100c().size() > 0) {
            HashMap hashMap = new HashMap();
            for (AttributeType attributeType : authenticationDetails.m65100c()) {
                hashMap.put(attributeType.getName(), attributeType.getValue());
            }
            initiateAuthRequest.setClientMetadata(hashMap);
        }
        String e = this.f6931j.m65123e();
        if (e != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(e);
            initiateAuthRequest.setAnalyticsMetadata(analyticsMetadataType);
        }
        initiateAuthRequest.setUserContextData(m65151k());
        return initiateAuthRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public InitiateAuthRequest m65196b(AuthenticationDetails authenticationDetails, AuthenticationHelper authenticationHelper) {
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.f7332c);
        initiateAuthRequest.setClientId(this.f6926e);
        Map<String, String> e = authenticationDetails.m65097e();
        if (this.f6927f != null && e.get("SECRET_HASH") == null) {
            this.f6932k = CognitoSecretHash.m64994a(authenticationDetails.m65103b(), this.f6926e, this.f6927f);
            e.put("SECRET_HASH", this.f6932k);
        }
        if ("SRP_A".equals(authenticationDetails.m65096f())) {
            e.put("SRP_A", authenticationHelper.m65148b().toString(16));
        }
        initiateAuthRequest.setAuthParameters(authenticationDetails.m65097e());
        if (authenticationDetails.m65100c() != null && authenticationDetails.m65100c().size() > 0) {
            HashMap hashMap = new HashMap();
            for (AttributeType attributeType : authenticationDetails.m65100c()) {
                hashMap.put(attributeType.getName(), attributeType.getValue());
            }
            initiateAuthRequest.setClientMetadata(hashMap);
        }
        initiateAuthRequest.setUserContextData(m65151k());
        return initiateAuthRequest;
    }

    /* renamed from: a */
    private RespondToAuthChallengeRequest m65269a(AuthenticationHelper authenticationHelper) {
        RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
        respondToAuthChallengeRequest.setClientId(this.f6926e);
        respondToAuthChallengeRequest.setChallengeName(CognitoServiceConstants.f7340k);
        respondToAuthChallengeRequest.addChallengeResponsesEntry("USERNAME", this.f6929h);
        respondToAuthChallengeRequest.addChallengeResponsesEntry("SRP_A", authenticationHelper.m65148b().toString(16));
        respondToAuthChallengeRequest.addChallengeResponsesEntry("DEVICE_KEY", this.f6930i);
        respondToAuthChallengeRequest.addChallengeResponsesEntry("SECRET_HASH", this.f6932k);
        respondToAuthChallengeRequest.setUserContextData(m65151k());
        return respondToAuthChallengeRequest;
    }

    /* renamed from: g */
    private InitiateAuthRequest m65156g(CognitoUserSession cognitoUserSession) {
        InitiateAuthRequest initiateAuthRequest = new InitiateAuthRequest();
        initiateAuthRequest.addAuthParametersEntry(CognitoServiceConstants.f7344o, cognitoUserSession.m65120c().mo65030a_());
        if (this.f6930i == null) {
            String str = this.f6929h;
            if (str != null) {
                this.f6930i = CognitoDeviceHelper.m65026a(str, this.f6931j.m65129b(), this.f6924c);
            } else {
                this.f6930i = CognitoDeviceHelper.m65026a(cognitoUserSession.m65117f(), this.f6931j.m65129b(), this.f6924c);
            }
        }
        initiateAuthRequest.addAuthParametersEntry("DEVICE_KEY", this.f6930i);
        initiateAuthRequest.addAuthParametersEntry("SECRET_HASH", this.f6927f);
        initiateAuthRequest.setClientId(this.f6926e);
        initiateAuthRequest.setAuthFlow(CognitoServiceConstants.f7331b);
        String e = this.f6931j.m65123e();
        if (e != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(e);
            initiateAuthRequest.setAnalyticsMetadata(analyticsMetadataType);
        }
        initiateAuthRequest.setUserContextData(m65151k());
        return initiateAuthRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public RespondToAuthChallengeRequest m65208a(Map<String, String> map, String str, String str2, String str3, AuthenticationHelper authenticationHelper) {
        String str4 = map.get(CognitoServiceConstants.f7313F);
        String str5 = map.get(CognitoServiceConstants.f7352w);
        String str6 = map.get(CognitoServiceConstants.f7354y);
        this.f6929h = map.get("USERNAME");
        this.f6930i = CognitoDeviceHelper.m65026a(this.f6929h, this.f6931j.m65129b(), this.f6924c);
        this.f6932k = CognitoSecretHash.m64994a(this.f6929h, this.f6926e, this.f6927f);
        BigInteger bigInteger = new BigInteger(map.get(CognitoServiceConstants.f7353x), 16);
        if (!bigInteger.mod(AuthenticationHelper.f7155e).equals(BigInteger.ZERO)) {
            byte[] a = authenticationHelper.m65149a(str4, str, bigInteger, new BigInteger(str5, 16));
            Date date = new Date();
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(new SecretKeySpec(a, "HmacSHA256"));
                mac.update(this.f6931j.m65129b().split(AbstractC17582d.f55805a, 2)[1].getBytes(StringUtils.f9201a));
                mac.update(str4.getBytes(StringUtils.f9201a));
                mac.update(Base64.decode(str6));
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE MMM d HH:mm:ss z yyyy", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                String format = simpleDateFormat.format(date);
                byte[] doFinal = mac.doFinal(format.getBytes(StringUtils.f9201a));
                HashMap hashMap = new HashMap();
                hashMap.put(CognitoServiceConstants.f7320M, str6);
                hashMap.put(CognitoServiceConstants.f7321N, new String(Base64.encode(doFinal), StringUtils.f9201a));
                hashMap.put(CognitoServiceConstants.f7319L, format);
                hashMap.put("USERNAME", this.f6929h);
                hashMap.put("DEVICE_KEY", this.f6930i);
                hashMap.put("SECRET_HASH", this.f6932k);
                RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
                respondToAuthChallengeRequest.setChallengeName(str2);
                respondToAuthChallengeRequest.setClientId(this.f6926e);
                respondToAuthChallengeRequest.setSession(str3);
                respondToAuthChallengeRequest.setChallengeResponses(hashMap);
                String e = this.f6931j.m65123e();
                if (e != null) {
                    AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
                    analyticsMetadataType.setAnalyticsEndpointId(e);
                    respondToAuthChallengeRequest.setAnalyticsMetadata(analyticsMetadataType);
                }
                respondToAuthChallengeRequest.setUserContextData(m65151k());
                return respondToAuthChallengeRequest;
            } catch (Exception e2) {
                throw new CognitoInternalErrorException("SRP error", e2);
            }
        } else {
            throw new CognitoInternalErrorException("SRP error, B cannot be zero");
        }
    }

    /* renamed from: a */
    public RespondToAuthChallengeRequest m65226a(RespondToAuthChallengeResult respondToAuthChallengeResult, String str, String str2, AuthenticationHelper authenticationHelper) {
        this.f6929h = respondToAuthChallengeResult.getChallengeParameters().get("USERNAME");
        BigInteger bigInteger = new BigInteger(respondToAuthChallengeResult.getChallengeParameters().get(CognitoServiceConstants.f7353x), 16);
        if (!bigInteger.mod(AuthenticationHelper.f7155e).equals(BigInteger.ZERO)) {
            byte[] a = authenticationHelper.m65149a(this.f6930i, str, bigInteger, new BigInteger(respondToAuthChallengeResult.getChallengeParameters().get(CognitoServiceConstants.f7352w), 16));
            Date date = new Date();
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(new SecretKeySpec(a, "HmacSHA256"));
                mac.update(str2.getBytes(StringUtils.f9201a));
                mac.update(this.f6930i.getBytes(StringUtils.f9201a));
                mac.update(Base64.decode(respondToAuthChallengeResult.getChallengeParameters().get(CognitoServiceConstants.f7354y)));
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE MMM d HH:mm:ss z yyyy", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                String format = simpleDateFormat.format(date);
                byte[] doFinal = mac.doFinal(format.getBytes(StringUtils.f9201a));
                this.f6932k = CognitoSecretHash.m64994a(this.f6929h, this.f6926e, this.f6927f);
                HashMap hashMap = new HashMap();
                hashMap.put(CognitoServiceConstants.f7320M, respondToAuthChallengeResult.getChallengeParameters().get(CognitoServiceConstants.f7354y));
                hashMap.put(CognitoServiceConstants.f7321N, new String(Base64.encode(doFinal), StringUtils.f9201a));
                hashMap.put(CognitoServiceConstants.f7319L, format);
                hashMap.put("USERNAME", this.f6929h);
                hashMap.put("DEVICE_KEY", this.f6930i);
                hashMap.put("SECRET_HASH", this.f6932k);
                RespondToAuthChallengeRequest respondToAuthChallengeRequest = new RespondToAuthChallengeRequest();
                respondToAuthChallengeRequest.setChallengeName(respondToAuthChallengeResult.getChallengeName());
                respondToAuthChallengeRequest.setClientId(this.f6926e);
                respondToAuthChallengeRequest.setSession(respondToAuthChallengeResult.getSession());
                respondToAuthChallengeRequest.setChallengeResponses(hashMap);
                respondToAuthChallengeRequest.setUserContextData(m65151k());
                return respondToAuthChallengeRequest;
            } catch (Exception e) {
                throw new CognitoInternalErrorException("SRP error", e);
            }
        } else {
            throw new CognitoInternalErrorException("SRP error, B cannot be zero");
        }
    }

    /* renamed from: a */
    public void m65270a(final int i, final String str, final DevicesHandler devicesHandler) {
        if (devicesHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.40
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoUser.this.f6924c.getMainLooper());
                    try {
                        ListDevicesResult a = CognitoUser.this.m65247a(this.m65172d(), i, str);
                        final ArrayList arrayList = new ArrayList();
                        for (DeviceType deviceType : a.getDevices()) {
                            arrayList.add(new CognitoDevice(deviceType, this, CognitoUser.this.f6924c));
                        }
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.40.1
                            @Override // java.lang.Runnable
                            public void run() {
                                devicesHandler.m65054a(arrayList);
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.40.2
                            @Override // java.lang.Runnable
                            public void run() {
                                devicesHandler.m65055a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65206b(int i, String str, DevicesHandler devicesHandler) {
        if (devicesHandler != null) {
            try {
                ListDevicesResult a = m65247a(m65172d(), i, str);
                ArrayList arrayList = new ArrayList();
                for (DeviceType deviceType : a.getDevices()) {
                    arrayList.add(new CognitoDevice(deviceType, this, this.f6924c));
                }
                devicesHandler.m65054a(arrayList);
            } catch (Exception e) {
                devicesHandler.m65055a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* renamed from: f */
    public CognitoDevice m65161f() {
        if (this.f6930i == null) {
            String str = this.f6929h;
            if (str != null) {
                this.f6930i = CognitoDeviceHelper.m65026a(str, this.f6931j.m65129b(), this.f6924c);
            } else {
                String str2 = this.f6928g;
                if (str2 != null) {
                    this.f6930i = CognitoDeviceHelper.m65026a(str2, this.f6931j.m65129b(), this.f6924c);
                    if (this.f6930i == null) {
                        this.f6930i = CognitoDeviceHelper.m65026a(m65152j().m65117f(), this.f6931j.m65129b(), this.f6924c);
                    }
                }
            }
        }
        String str3 = this.f6930i;
        if (str3 != null) {
            return new CognitoDevice(str3, null, null, null, null, this, this.f6924c);
        }
        return null;
    }

    /* renamed from: a */
    private ConfirmDeviceResult m65230a(NewDeviceMetadataType newDeviceMetadataType) {
        Map<String, String> a = CognitoDeviceHelper.m65027a(newDeviceMetadataType.getDeviceKey(), newDeviceMetadataType.getDeviceGroupKey());
        new ConfirmDeviceResult().setUserConfirmationNecessary(false);
        try {
            ConfirmDeviceResult a2 = m65245a(m65172d(), newDeviceMetadataType.getDeviceKey(), a.get("verifier"), a.get("salt"), CognitoDeviceHelper.m65029a());
            CognitoDeviceHelper.m65025a(this.f6929h, this.f6931j.m65129b(), newDeviceMetadataType.getDeviceKey(), this.f6924c);
            CognitoDeviceHelper.m65020b(this.f6929h, this.f6931j.m65129b(), a.get(C16041ao.f49884l), this.f6924c);
            CognitoDeviceHelper.m65018c(this.f6929h, this.f6931j.m65129b(), newDeviceMetadataType.getDeviceGroupKey(), this.f6924c);
            return a2;
        } catch (Exception e) {
            f6921a.mo65840e("Device confirmation failed: ", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ListDevicesResult m65247a(CognitoUserSession cognitoUserSession, int i, String str) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        }
        ListDevicesRequest listDevicesRequest = new ListDevicesRequest();
        if (i < 1) {
            listDevicesRequest.setLimit(10);
        } else {
            listDevicesRequest.setLimit(Integer.valueOf(i));
        }
        listDevicesRequest.setPaginationToken(str);
        listDevicesRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
        return this.f6925d.mo64365a(listDevicesRequest);
    }

    /* renamed from: a */
    private ConfirmDeviceResult m65245a(CognitoUserSession cognitoUserSession, String str, String str2, String str3, String str4) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (str != null && str4 != null) {
            DeviceSecretVerifierConfigType deviceSecretVerifierConfigType = new DeviceSecretVerifierConfigType();
            deviceSecretVerifierConfigType.setPasswordVerifier(str2);
            deviceSecretVerifierConfigType.setSalt(str3);
            ConfirmDeviceRequest confirmDeviceRequest = new ConfirmDeviceRequest();
            confirmDeviceRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            confirmDeviceRequest.setDeviceKey(str);
            confirmDeviceRequest.setDeviceName(str4);
            confirmDeviceRequest.setDeviceSecretVerifierConfig(deviceSecretVerifierConfigType);
            return this.f6925d.mo64403a(confirmDeviceRequest);
        } else if (str == null) {
            throw new CognitoParameterInvalidException("Device key is null");
        } else {
            throw new CognitoParameterInvalidException("Device name is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65209a(Map<String, String> map) {
        if (this.f6929h == null && map != null && map.containsKey("USERNAME")) {
            this.f6929h = map.get("USERNAME");
            this.f6930i = CognitoDeviceHelper.m65026a(this.f6929h, this.f6931j.m65129b(), this.f6924c);
            if (this.f6932k == null) {
                this.f6932k = CognitoSecretHash.m64994a(this.f6929h, this.f6926e, this.f6927f);
            }
        }
    }

    /* renamed from: k */
    private UserContextDataType m65151k() {
        return this.f6931j.m65128b(this.f6928g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class AuthenticationHelper {

        /* renamed from: g */
        private static final BigInteger f7157g;

        /* renamed from: h */
        private static final int f7158h = 1024;

        /* renamed from: i */
        private static final int f7159i = 16;

        /* renamed from: j */
        private static final String f7160j = "Caldera Derived Key";

        /* renamed from: l */
        private static final SecureRandom f7162l;

        /* renamed from: a */
        private BigInteger f7163a = new BigInteger(1024, f7162l).mod(f7155e);

        /* renamed from: b */
        private BigInteger f7164b = f7156f.modPow(this.f7163a, f7155e);

        /* renamed from: c */
        private String f7165c;

        /* renamed from: d */
        private static final String f7154d = "FFFFFFFFFFFFFFFFC90FDAA22168C234C4C6628B80DC1CD129024E088A67CC74020BBEA63B139B22514A08798E3404DDEF9519B3CD3A431B302B0A6DF25F14374FE1356D6D51C245E485B576625E7EC6F44C42E9A637ED6B0BFF5CB6F406B7EDEE386BFB5A899FA5AE9F24117C4B1FE649286651ECE45B3DC2007CB8A163BF0598DA48361C55D39A69163FA8FD24CF5F83655D23DCA3AD961C62F356208552BB9ED529077096966D670C354E4ABC9804F1746C08CA18217C32905E462E36CE3BE39E772C180E86039B2783A2EC07A28FB5C55DF06F4C52C9DE2BCBF6955817183995497CEA956AE515D2261898FA051015728E5A8AAAC42DAD33170D04507A33A85521ABDF1CBA64ECFB850458DBEF0A8AEA71575D060C7DB3970F85A6E1E4C7ABF5AE8CDB0933D71E8C94E04A25619DCEE3D2261AD2EE6BF12FFA06D98A0864D87602733EC86A64521F2B18177B200CBBE117577A615D6C770988C0BAD946E208E24FA074E5AB3143DB5BFCE0FD108E4B82D120A93AD2CAFFFFFFFFFFFFFFFF";

        /* renamed from: e */
        private static final BigInteger f7155e = new BigInteger(f7154d, 16);

        /* renamed from: f */
        private static final BigInteger f7156f = BigInteger.valueOf(2);

        /* renamed from: k */
        private static final ThreadLocal<MessageDigest> f7161k = new ThreadLocal<MessageDigest>() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser.AuthenticationHelper.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public MessageDigest initialValue() {
                try {
                    return MessageDigest.getInstance(CommonUtils.f55851b);
                } catch (NoSuchAlgorithmException e) {
                    throw new CognitoInternalErrorException("Exception in authentication", e);
                }
            }
        };

        public AuthenticationHelper(String str) {
            do {
            } while (this.f7164b.mod(f7155e).equals(BigInteger.ZERO));
            if (str.contains(AbstractC17582d.f55805a)) {
                this.f7165c = str.split(AbstractC17582d.f55805a, 2)[1];
            } else {
                this.f7165c = str;
            }
        }

        /* renamed from: a */
        public BigInteger m65150a() {
            return this.f7163a;
        }

        /* renamed from: b */
        public BigInteger m65148b() {
            return this.f7164b;
        }

        static {
            try {
                f7162l = SecureRandom.getInstance("SHA1PRNG");
                MessageDigest messageDigest = f7161k.get();
                messageDigest.reset();
                messageDigest.update(f7155e.toByteArray());
                f7157g = new BigInteger(1, messageDigest.digest(f7156f.toByteArray()));
            } catch (NoSuchAlgorithmException e) {
                throw new CognitoInternalErrorException(e.getMessage(), e);
            }
        }

        /* renamed from: a */
        public byte[] m65149a(String str, String str2, BigInteger bigInteger, BigInteger bigInteger2) {
            MessageDigest messageDigest = f7161k.get();
            messageDigest.reset();
            messageDigest.update(this.f7164b.toByteArray());
            BigInteger bigInteger3 = new BigInteger(1, messageDigest.digest(bigInteger.toByteArray()));
            if (!bigInteger3.equals(BigInteger.ZERO)) {
                messageDigest.reset();
                messageDigest.update(this.f7165c.getBytes(StringUtils.f9201a));
                messageDigest.update(str.getBytes(StringUtils.f9201a));
                messageDigest.update(C16737c.f52579I.getBytes(StringUtils.f9201a));
                byte[] digest = messageDigest.digest(str2.getBytes(StringUtils.f9201a));
                messageDigest.reset();
                messageDigest.update(bigInteger2.toByteArray());
                BigInteger bigInteger4 = new BigInteger(1, messageDigest.digest(digest));
                BigInteger mod = bigInteger.subtract(f7157g.multiply(f7156f.modPow(bigInteger4, f7155e))).modPow(this.f7163a.add(bigInteger3.multiply(bigInteger4)), f7155e).mod(f7155e);
                try {
                    Hkdf a = Hkdf.m64992a("HmacSHA256");
                    a.m64986a(mod.toByteArray(), bigInteger3.toByteArray());
                    return a.m64991a(f7160j, 16);
                } catch (NoSuchAlgorithmException e) {
                    throw new CognitoInternalErrorException(e.getMessage(), e);
                }
            } else {
                throw new CognitoInternalErrorException("Hash of A and B cannot be zero");
            }
        }
    }
}
