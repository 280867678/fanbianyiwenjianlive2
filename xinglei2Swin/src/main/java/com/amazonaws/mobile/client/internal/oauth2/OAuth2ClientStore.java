package com.amazonaws.mobile.client.internal.oauth2;

import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class OAuth2ClientStore {
    private final AWSKeyValueStore mKeyValueStore;
    ReadWriteLock mReadWriteLock = new ReentrantReadWriteLock();

    OAuth2ClientStore(OAuth2Client oAuth2Client) {
        this.mKeyValueStore = new AWSKeyValueStore(oAuth2Client.mContext, OAuth2Client.SHARED_PREFERENCES_KEY, oAuth2Client.mIsPersistenceEnabled);
    }

    void set(OAuth2Tokens oAuth2Tokens) {
        try {
            String str;
            this.mReadWriteLock.writeLock().lock();
            this.mKeyValueStore.put(TokenResponseFields.ACCESS_TOKEN.toString(), oAuth2Tokens.getAccessToken());
            this.mKeyValueStore.put(TokenResponseFields.ID_TOKEN.toString(), oAuth2Tokens.getIdToken());
            this.mKeyValueStore.put(TokenResponseFields.REFRESH_TOKEN.toString(), oAuth2Tokens.getRefreshToken());
            AWSKeyValueStore aWSKeyValueStore = this.mKeyValueStore;
            String tokenResponseFields = TokenResponseFields.EXPIRES_IN.toString();
            if (oAuth2Tokens.getExpiresIn() == null) {
                str = null;
            } else {
                str = oAuth2Tokens.getExpiresIn().toString();
            }
            aWSKeyValueStore.put(tokenResponseFields, str);
            this.mKeyValueStore.put(OAuth2Client.CREATE_DATE, oAuth2Tokens.getCreateDate().toString());
        } finally {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    OAuth2Tokens getTokens() {
        try {
            Long l;
            this.mReadWriteLock.readLock().lock();
            String str = this.mKeyValueStore.get(TokenResponseFields.EXPIRES_IN.toString());
            if (str == null) {
                l = null;
            } else {
                l = Long.decode(str);
            }
            OAuth2Tokens oAuth2Tokens = new OAuth2Tokens(this.mKeyValueStore.get(TokenResponseFields.ACCESS_TOKEN.toString()), this.mKeyValueStore.get(TokenResponseFields.ID_TOKEN.toString()), this.mKeyValueStore.get(TokenResponseFields.REFRESH_TOKEN.toString()), this.mKeyValueStore.get(TokenResponseFields.TOKEN_TYPE.toString()), l, Long.valueOf(this.mKeyValueStore.get(OAuth2Client.CREATE_DATE)), this.mKeyValueStore.get(TokenResponseFields.SCOPES.toString()));
            return oAuth2Tokens;
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    Map<String, String> get(String... strArr) {
        Map<String, String> hashMap;
        try {
            this.mReadWriteLock.readLock().lock();
            hashMap = new HashMap();
            for (String str : strArr) {
                hashMap.put(str, this.mKeyValueStore.get(str));
            }
            return hashMap;
        } finally {
            hashMap = this.mReadWriteLock.readLock();
            hashMap.unlock();
        }
    }

    String get(String str) {
        try {
            this.mReadWriteLock.readLock().lock();
            str = this.mKeyValueStore.get(str);
            return str;
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    void set(Map<String, String> map) {
        try {
            this.mReadWriteLock.writeLock().lock();
            for (String str : map.keySet()) {
                this.mKeyValueStore.put(str, (String) map.get(str));
            }
        } finally {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    void set(String str, String str2) {
        try {
            this.mReadWriteLock.writeLock().lock();
            this.mKeyValueStore.put(str, str2);
        } finally {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    void clear() {
        this.mKeyValueStore.clear();
    }

    public void setPersistenceEnabled(boolean z) {
        this.mKeyValueStore.setPersistenceEnabled(z);
    }
}
