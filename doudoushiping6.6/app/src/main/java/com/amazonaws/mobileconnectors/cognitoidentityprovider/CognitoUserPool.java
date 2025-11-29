package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AnonymousAWSCredentials;
import com.amazonaws.cognito.clientcontext.data.UserContextDataProvider;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.SignUpHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoDeviceHelper;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoPinpointSharedContext;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoSecretHash;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProvider;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProviderClient;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.SignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SignUpResult;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class CognitoUserPool {

    /* renamed from: b */
    private static final Log f7172b = LogFactory.m65837a(CognitoUserPool.class);

    /* renamed from: l */
    private static final String f7173l = "CognitoIdentityProviderCache";

    /* renamed from: a */
    AWSKeyValueStore f7174a;

    /* renamed from: c */
    private final String f7175c;

    /* renamed from: d */
    private final String f7176d;

    /* renamed from: e */
    private final String f7177e;

    /* renamed from: f */
    private final Context f7178f;

    /* renamed from: g */
    private final AmazonCognitoIdentityProvider f7179g;

    /* renamed from: h */
    private String f7180h;

    /* renamed from: i */
    private String f7181i;

    /* renamed from: j */
    private boolean f7182j;

    /* renamed from: k */
    private boolean f7183k;

    @Deprecated
    public CognitoUserPool(Context context, String str, String str2, String str3, ClientConfiguration clientConfiguration) {
        this(context, str, str2, str3, clientConfiguration, Regions.US_EAST_1);
    }

    @Deprecated
    public CognitoUserPool(Context context, String str, String str2, String str3) {
        this(context, str, str2, str3, new ClientConfiguration(), Regions.US_EAST_1);
    }

    public CognitoUserPool(Context context, AWSConfiguration aWSConfiguration) {
        this.f7182j = true;
        this.f7183k = true;
        try {
            m65136a(context);
            JSONObject a = aWSConfiguration.m65304a("CognitoUserPool");
            this.f7178f = context;
            this.f7175c = a.getString("PoolId");
            this.f7176d = a.getString("AppClientId");
            this.f7177e = a.optString("AppClientSecret");
            this.f7181i = CognitoPinpointSharedContext.m64996a(context, a.optString("PinpointAppId"));
            ClientConfiguration clientConfiguration = new ClientConfiguration();
            clientConfiguration.m66393a(aWSConfiguration.m65307a());
            this.f7179g = new AmazonCognitoIdentityProviderClient(new AnonymousAWSCredentials(), clientConfiguration);
            this.f7179g.m64436a(Region.m64599a(Regions.fromName(a.getString("Region"))));
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to read PoolId, AppClientId, AppClientSecret, or Region from AWSConfiguration please check your setup or awsconfiguration.json file", e);
        }
    }

    public CognitoUserPool(Context context, String str, String str2, String str3, Regions regions) {
        this(context, str, str2, str3, new ClientConfiguration(), regions);
    }

    public CognitoUserPool(Context context, String str, String str2, String str3, Regions regions, String str4) {
        this(context, str, str2, str3, new ClientConfiguration(), regions, str4);
    }

    public CognitoUserPool(Context context, String str, String str2, String str3, ClientConfiguration clientConfiguration, Regions regions) {
        this(context, str, str2, str3, clientConfiguration, regions, null);
    }

    public CognitoUserPool(Context context, String str, String str2, String str3, ClientConfiguration clientConfiguration, Regions regions, String str4) {
        this.f7182j = true;
        this.f7183k = true;
        m65136a(context);
        this.f7178f = context;
        this.f7175c = str;
        this.f7176d = str2;
        this.f7177e = str3;
        this.f7179g = new AmazonCognitoIdentityProviderClient(new AnonymousAWSCredentials(), clientConfiguration);
        this.f7179g.m64436a(Region.m64599a(regions));
        this.f7181i = CognitoPinpointSharedContext.m64996a(context, str4);
    }

    public CognitoUserPool(Context context, String str, String str2, String str3, AmazonCognitoIdentityProvider amazonCognitoIdentityProvider) {
        this(context, str, str2, str3, amazonCognitoIdentityProvider, (String) null);
    }

    public CognitoUserPool(Context context, String str, String str2, String str3, AmazonCognitoIdentityProvider amazonCognitoIdentityProvider, String str4) {
        this.f7182j = true;
        this.f7183k = true;
        m65136a(context);
        this.f7178f = context;
        this.f7175c = str;
        this.f7176d = str2;
        this.f7177e = str3;
        this.f7179g = amazonCognitoIdentityProvider;
        this.f7181i = CognitoPinpointSharedContext.m64996a(context, str4);
    }

    /* renamed from: a */
    private void m65136a(Context context) {
        this.f7174a = new AWSKeyValueStore(context, f7173l, this.f7183k);
        CognitoDeviceHelper.m65024a(this.f7183k);
    }

    /* renamed from: a */
    public String m65137a() {
        return this.f7176d;
    }

    /* renamed from: b */
    public String m65129b() {
        return this.f7175c;
    }

    /* renamed from: a */
    public void m65130a(boolean z) {
        this.f7182j = z;
    }

    /* renamed from: b */
    public void m65126b(boolean z) {
        this.f7183k = z;
        this.f7174a.m65876a(this.f7183k);
        CognitoDeviceHelper.m65024a(z);
    }

    /* renamed from: a */
    public void m65131a(final String str, final String str2, final CognitoUserAttributes cognitoUserAttributes, final Map<String, String> map, final SignUpHandler signUpHandler) {
        new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserPool.1
            @Override // java.lang.Runnable
            public void run() {
                Runnable runnable;
                Handler handler = new Handler(CognitoUserPool.this.f7178f.getMainLooper());
                try {
                    final SignUpResult a = CognitoUserPool.this.m65132a(str, str2, cognitoUserAttributes, map);
                    final CognitoUser a2 = CognitoUserPool.this.m65133a(str);
                    runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserPool.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            signUpHandler.mo65043a(a2, a);
                        }
                    };
                } catch (Exception e) {
                    runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserPool.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            signUpHandler.mo65042a(e);
                        }
                    };
                }
                handler.post(runnable);
            }
        }).start();
    }

    /* renamed from: b */
    public void m65127b(String str, String str2, CognitoUserAttributes cognitoUserAttributes, Map<String, String> map, SignUpHandler signUpHandler) {
        try {
            signUpHandler.mo65043a(m65133a(str), m65132a(str, str2, cognitoUserAttributes, map));
        } catch (Exception e) {
            signUpHandler.mo65042a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public SignUpResult m65132a(String str, String str2, CognitoUserAttributes cognitoUserAttributes, Map<String, String> map) {
        ArrayList arrayList;
        if (map != null) {
            arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                AttributeType attributeType = new AttributeType();
                attributeType.setName(entry.getKey());
                attributeType.setValue(entry.getValue());
                arrayList.add(attributeType);
            }
        } else {
            arrayList = null;
        }
        this.f7180h = CognitoSecretHash.m64994a(str, this.f7176d, this.f7177e);
        SignUpRequest withUserContextData = new SignUpRequest().withUsername(str).withPassword(str2).withClientId(this.f7176d).withSecretHash(this.f7180h).withUserAttributes(cognitoUserAttributes.m65143b()).withValidationData(arrayList).withUserContextData(m65128b(str));
        String e = m65123e();
        if (e != null) {
            AnalyticsMetadataType analyticsMetadataType = new AnalyticsMetadataType();
            analyticsMetadataType.setAnalyticsEndpointId(e);
            withUserContextData.setAnalyticsMetadata(analyticsMetadataType);
        }
        return this.f7179g.mo64348a(withUserContextData);
    }

    /* renamed from: c */
    public CognitoUser m65125c() {
        String str = "CognitoIdentityProvider." + this.f7176d + ".LastAuthUser";
        if (this.f7174a.m65879a(str)) {
            return m65133a(this.f7174a.m65873b(str));
        }
        return m65124d();
    }

    /* renamed from: d */
    public CognitoUser m65124d() {
        return new CognitoUser(this, null, this.f7176d, this.f7177e, null, this.f7179g, this.f7178f);
    }

    /* renamed from: a */
    public CognitoUser m65133a(String str) {
        if (str == null) {
            return m65124d();
        }
        if (str.isEmpty()) {
            return m65124d();
        }
        String str2 = this.f7176d;
        String str3 = this.f7177e;
        return new CognitoUser(this, str, str2, str3, CognitoSecretHash.m64994a(str, str2, str3), this.f7179g, this.f7178f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public String m65123e() {
        return this.f7181i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public UserContextDataType m65128b(String str) {
        if (!this.f7182j) {
            return null;
        }
        String a = UserContextDataProvider.m66063a().m66062a(this.f7178f, str, m65129b(), this.f7176d);
        UserContextDataType userContextDataType = new UserContextDataType();
        userContextDataType.setEncodedData(a);
        return userContextDataType;
    }
}
