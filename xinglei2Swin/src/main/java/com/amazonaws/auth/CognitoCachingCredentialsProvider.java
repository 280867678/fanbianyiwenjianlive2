package com.amazonaws.auth;

import android.content.Context;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.util.VersionInfoUtils;
import java.util.Map;

public class CognitoCachingCredentialsProvider extends CognitoCredentialsProvider {
    private static final String AK_KEY = "accessKey";
    private static final String AWS_KEY_VALUE_STORE_NAMESPACE_IDENTIFIER = "com.amazonaws.android.auth";
    private static final String EXP_KEY = "expirationDate";
    private static final String ID_KEY = "identityId";
    private static final Log LOG;
    private static final String SK_KEY = "secretKey";
    private static final String ST_KEY = "sessionToken";
    private static final String USER_AGENT;
    AWSKeyValueStore awsKeyValueStore;
    private String identityId;
    private boolean isPersistenceEnabled = true;
    private final IdentityChangedListener listener = new IdentityChangedListener() {
        public void identityChanged(String str, String str2) {
            CognitoCachingCredentialsProvider.LOG.debug("Identity id is changed");
            CognitoCachingCredentialsProvider.this.saveIdentityId(str2);
            CognitoCachingCredentialsProvider.this.clearCredentials();
        }
    };
    volatile boolean needIdentityRefresh = null;

    static {
        Class cls = CognitoCachingCredentialsProvider.class;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(cls.getName());
        stringBuilder.append("/");
        stringBuilder.append(VersionInfoUtils.getVersion());
        USER_AGENT = stringBuilder.toString();
        LOG = LogFactory.getLog(cls);
    }

    public CognitoCachingCredentialsProvider(Context context, String str, String str2, String str3, String str4, Regions regions) {
        super(str, str2, str3, str4, regions);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, String str2, String str3, String str4, Regions regions, ClientConfiguration clientConfiguration) {
        super(str, str2, str3, str4, regions, clientConfiguration);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, Regions regions) {
        super(str, regions);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSConfiguration aWSConfiguration) {
        super(aWSConfiguration);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, Regions regions, ClientConfiguration clientConfiguration) {
        super(str, regions, clientConfiguration);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, String str2, String str3, String str4, AmazonCognitoIdentityClient amazonCognitoIdentityClient, AWSSecurityTokenService aWSSecurityTokenService) {
        super(str, str2, str3, str4, amazonCognitoIdentityClient, aWSSecurityTokenService);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, String str, String str2) {
        super(aWSCognitoIdentityProvider, str, str2);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, String str, String str2, AWSSecurityTokenService aWSSecurityTokenService) {
        super(aWSCognitoIdentityProvider, str, str2, aWSSecurityTokenService);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, Regions regions) {
        super(aWSCognitoIdentityProvider, regions);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, Regions regions, ClientConfiguration clientConfiguration) {
        super(aWSCognitoIdentityProvider, regions, clientConfiguration);
        if (context != null) {
            initialize(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    private void initialize(Context context) {
        this.awsKeyValueStore = new AWSKeyValueStore(context, AWS_KEY_VALUE_STORE_NAMESPACE_IDENTIFIER, this.isPersistenceEnabled);
        checkUpgrade();
        this.identityId = getCachedIdentityId();
        loadCachedCredentials();
        registerIdentityChangedListener(this.listener);
    }

    public String getIdentityId() {
        if (this.needIdentityRefresh) {
            this.needIdentityRefresh = false;
            refresh();
            this.identityId = super.getIdentityId();
            saveIdentityId(this.identityId);
        }
        this.identityId = getCachedIdentityId();
        if (this.identityId == null) {
            this.identityId = super.getIdentityId();
            saveIdentityId(this.identityId);
        }
        return this.identityId;
    }

    public AWSSessionCredentials getCredentials() {
        this.credentialsLock.writeLock().lock();
        AWSSessionCredentials aWSSessionCredentials;
        try {
            if (this.sessionCredentials == null) {
                loadCachedCredentials();
            }
            if (this.sessionCredentialsExpiration == null || needsNewSession()) {
                LOG.debug("Making a network call to fetch credentials.");
                super.getCredentials();
                if (this.sessionCredentialsExpiration != null) {
                    saveCredentials(this.sessionCredentials, this.sessionCredentialsExpiration.getTime());
                }
                aWSSessionCredentials = this.sessionCredentials;
                this.credentialsLock.writeLock().unlock();
                return aWSSessionCredentials;
            }
            aWSSessionCredentials = this.sessionCredentials;
            this.credentialsLock.writeLock().unlock();
            return aWSSessionCredentials;
        } catch (Throwable e) {
            LOG.error("Failure to get credentials", e);
            if (getLogins() != null) {
                super.setIdentityId(null);
                super.getCredentials();
                aWSSessionCredentials = this.sessionCredentials;
            } else {
                throw e;
            }
        } catch (Throwable th) {
            this.credentialsLock.writeLock().unlock();
        }
    }

    public void refresh() {
        this.credentialsLock.writeLock().lock();
        try {
            super.refresh();
            if (this.sessionCredentialsExpiration != null) {
                saveCredentials(this.sessionCredentials, this.sessionCredentialsExpiration.getTime());
            }
            this.credentialsLock.writeLock().unlock();
        } catch (Throwable th) {
            this.credentialsLock.writeLock().unlock();
        }
    }

    public void setLogins(Map<String, String> map) {
        this.credentialsLock.writeLock().lock();
        try {
            super.setLogins(map);
            this.needIdentityRefresh = true;
            clearCredentials();
        } finally {
            this.credentialsLock.writeLock().unlock();
        }
    }

    public void clear() {
        super.clear();
        AWSKeyValueStore aWSKeyValueStore = this.awsKeyValueStore;
        if (aWSKeyValueStore != null) {
            aWSKeyValueStore.clear();
        }
    }

    public void clearCredentials() {
        this.credentialsLock.writeLock().lock();
        try {
            super.clearCredentials();
            LOG.debug("Clearing credentials from SharedPreferences");
            this.awsKeyValueStore.remove(namespace(AK_KEY));
            this.awsKeyValueStore.remove(namespace(SK_KEY));
            this.awsKeyValueStore.remove(namespace(ST_KEY));
            this.awsKeyValueStore.remove(namespace(EXP_KEY));
        } finally {
            this.credentialsLock.writeLock().unlock();
        }
    }

    public String getCachedIdentityId() {
        String str = this.awsKeyValueStore.get(namespace(ID_KEY));
        if (str != null && this.identityId == null) {
            super.setIdentityId(str);
        }
        return str;
    }

    private void loadCachedCredentials() {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = LOG;
        r1 = "Loading credentials from SharedPreferences";
        r0.debug(r1);
        r0 = r5.awsKeyValueStore;
        r1 = EXP_KEY;
        r1 = r5.namespace(r1);
        r0 = r0.get(r1);
        r1 = 0;
        if (r0 == 0) goto L_0x006a;
    L_0x0016:
        r2 = java.lang.Long.parseLong(r0);	 Catch:{ NumberFormatException -> 0x0067 }
        r0 = new java.util.Date;	 Catch:{ NumberFormatException -> 0x0067 }
        r0.<init>(r2);	 Catch:{ NumberFormatException -> 0x0067 }
        r5.sessionCredentialsExpiration = r0;	 Catch:{ NumberFormatException -> 0x0067 }
        r0 = r5.hasCredentials();
        if (r0 != 0) goto L_0x002a;
    L_0x0027:
        r5.sessionCredentialsExpiration = r1;
        return;
    L_0x002a:
        r0 = r5.awsKeyValueStore;
        r2 = AK_KEY;
        r2 = r5.namespace(r2);
        r0 = r0.get(r2);
        r2 = r5.awsKeyValueStore;
        r3 = SK_KEY;
        r3 = r5.namespace(r3);
        r2 = r2.get(r3);
        r3 = r5.awsKeyValueStore;
        r4 = ST_KEY;
        r4 = r5.namespace(r4);
        r3 = r3.get(r4);
        if (r0 == 0) goto L_0x005d;
    L_0x0050:
        if (r2 == 0) goto L_0x005d;
    L_0x0052:
        if (r3 != 0) goto L_0x0055;
    L_0x0054:
        goto L_0x005d;
    L_0x0055:
        r1 = new com.amazonaws.auth.BasicSessionCredentials;
        r1.<init>(r0, r2, r3);
        r5.sessionCredentials = r1;
        return;
    L_0x005d:
        r0 = LOG;
        r2 = "No valid credentials found in SharedPreferences";
        r0.debug(r2);
        r5.sessionCredentialsExpiration = r1;
        return;
    L_0x0067:
        r5.sessionCredentialsExpiration = r1;
        return;
    L_0x006a:
        r5.sessionCredentialsExpiration = r1;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.auth.CognitoCachingCredentialsProvider.loadCachedCredentials():void");
    }

    private boolean hasCredentials() {
        boolean contains = this.awsKeyValueStore.contains(namespace(AK_KEY));
        boolean contains2 = this.awsKeyValueStore.contains(namespace(SK_KEY));
        boolean contains3 = this.awsKeyValueStore.contains(namespace(ST_KEY));
        if (!(contains || contains2)) {
            if (!contains3) {
                return false;
            }
        }
        LOG.debug("No valid credentials found in SharedPreferences");
        return true;
    }

    private void saveCredentials(AWSSessionCredentials aWSSessionCredentials, long j) {
        LOG.debug("Saving credentials to SharedPreferences");
        if (aWSSessionCredentials != null) {
            this.awsKeyValueStore.put(namespace(AK_KEY), aWSSessionCredentials.getAWSAccessKeyId());
            this.awsKeyValueStore.put(namespace(SK_KEY), aWSSessionCredentials.getAWSSecretKey());
            this.awsKeyValueStore.put(namespace(ST_KEY), aWSSessionCredentials.getSessionToken());
            this.awsKeyValueStore.put(namespace(EXP_KEY), String.valueOf(j));
        }
    }

    private void saveIdentityId(String str) {
        LOG.debug("Saving identity id to SharedPreferences");
        this.identityId = str;
        this.awsKeyValueStore.put(namespace(ID_KEY), str);
    }

    protected String getUserAgent() {
        return USER_AGENT;
    }

    private void checkUpgrade() {
        if (this.awsKeyValueStore.contains(ID_KEY)) {
            LOG.info("Identity id without namespace is detected. It will be saved under new namespace.");
            String str = this.awsKeyValueStore.get(ID_KEY);
            this.awsKeyValueStore.clear();
            this.awsKeyValueStore.put(namespace(ID_KEY), str);
        }
    }

    private String namespace(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getIdentityPoolId());
        stringBuilder.append(".");
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public void setPersistenceEnabled(boolean z) {
        this.isPersistenceEnabled = z;
        this.awsKeyValueStore.setPersistenceEnabled(z);
    }
}
