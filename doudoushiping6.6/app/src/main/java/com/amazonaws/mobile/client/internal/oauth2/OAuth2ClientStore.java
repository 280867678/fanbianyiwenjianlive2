package com.amazonaws.mobile.client.internal.oauth2;

import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.mobile.client.internal.oauth2.OAuth2Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class OAuth2ClientStore {

    /* renamed from: a */
    ReadWriteLock f6841a = new ReentrantReadWriteLock();

    /* renamed from: b */
    private final AWSKeyValueStore f6842b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OAuth2ClientStore(OAuth2Client oAuth2Client) {
        this.f6842b = new AWSKeyValueStore(oAuth2Client.f6822j, OAuth2Client.f6814c, oAuth2Client.f6823k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m65352a(OAuth2Tokens oAuth2Tokens) {
        try {
            this.f6841a.writeLock().lock();
            this.f6842b.m65878a(OAuth2Constants.TokenResponseFields.ACCESS_TOKEN.toString(), oAuth2Tokens.m65345a());
            this.f6842b.m65878a(OAuth2Constants.TokenResponseFields.ID_TOKEN.toString(), oAuth2Tokens.m65344b());
            this.f6842b.m65878a(OAuth2Constants.TokenResponseFields.REFRESH_TOKEN.toString(), oAuth2Tokens.m65343c());
            this.f6842b.m65878a(OAuth2Constants.TokenResponseFields.EXPIRES_IN.toString(), oAuth2Tokens.m65340f() == null ? null : oAuth2Tokens.m65340f().toString());
            this.f6842b.m65878a(OAuth2Client.f6816e, oAuth2Tokens.m65339g().toString());
        } finally {
            this.f6841a.writeLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public OAuth2Tokens m65353a() {
        try {
            this.f6841a.readLock().lock();
            String b = this.f6842b.m65873b(OAuth2Constants.TokenResponseFields.EXPIRES_IN.toString());
            return new OAuth2Tokens(this.f6842b.m65873b(OAuth2Constants.TokenResponseFields.ACCESS_TOKEN.toString()), this.f6842b.m65873b(OAuth2Constants.TokenResponseFields.ID_TOKEN.toString()), this.f6842b.m65873b(OAuth2Constants.TokenResponseFields.REFRESH_TOKEN.toString()), this.f6842b.m65873b(OAuth2Constants.TokenResponseFields.TOKEN_TYPE.toString()), b == null ? null : Long.decode(b), Long.valueOf(this.f6842b.m65873b(OAuth2Client.f6816e)), this.f6842b.m65873b(OAuth2Constants.TokenResponseFields.SCOPES.toString()));
        } finally {
            this.f6841a.readLock().unlock();
        }
    }

    /* renamed from: a */
    Map<String, String> m65347a(String... strArr) {
        try {
            this.f6841a.readLock().lock();
            HashMap hashMap = new HashMap();
            for (String str : strArr) {
                hashMap.put(str, this.f6842b.m65873b(str));
            }
            return hashMap;
        } finally {
            this.f6841a.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m65351a(String str) {
        try {
            this.f6841a.readLock().lock();
            return this.f6842b.m65873b(str);
        } finally {
            this.f6841a.readLock().unlock();
        }
    }

    /* renamed from: a */
    void m65349a(Map<String, String> map) {
        try {
            this.f6841a.writeLock().lock();
            for (String str : map.keySet()) {
                this.f6842b.m65878a(str, map.get(str));
            }
        } finally {
            this.f6841a.writeLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m65350a(String str, String str2) {
        try {
            this.f6841a.writeLock().lock();
            this.f6842b.m65878a(str, str2);
        } finally {
            this.f6841a.writeLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m65346b() {
        this.f6842b.m65880a();
    }

    /* renamed from: a */
    public void m65348a(boolean z) {
        this.f6842b.m65876a(z);
    }
}
