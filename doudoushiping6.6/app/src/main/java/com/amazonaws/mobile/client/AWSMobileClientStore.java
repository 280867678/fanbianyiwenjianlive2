package com.amazonaws.mobile.client;

import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class AWSMobileClientStore {

    /* renamed from: a */
    AWSKeyValueStore f6743a;

    /* renamed from: b */
    private ReadWriteLock f6744b = new ReentrantReadWriteLock();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AWSMobileClientStore(AWSMobileClient aWSMobileClient) {
        this.f6743a = new AWSKeyValueStore(aWSMobileClient.f6608o, "com.amazonaws.mobile.client", aWSMobileClient.f6619z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Map<String, String> m65491a(String... strArr) {
        try {
            this.f6744b.readLock().lock();
            HashMap hashMap = new HashMap();
            for (String str : strArr) {
                hashMap.put(str, this.f6743a.m65873b(str));
            }
            return hashMap;
        } finally {
            this.f6744b.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m65494a(String str) {
        try {
            this.f6744b.readLock().lock();
            return this.f6743a.m65873b(str);
        } finally {
            this.f6744b.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m65492a(Map<String, String> map) {
        try {
            this.f6744b.writeLock().lock();
            for (String str : map.keySet()) {
                this.f6743a.m65878a(str, map.get(str));
            }
        } finally {
            this.f6744b.writeLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m65493a(String str, String str2) {
        try {
            this.f6744b.writeLock().lock();
            this.f6743a.m65878a(str, str2);
        } finally {
            this.f6744b.writeLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m65495a() {
        this.f6743a.m65880a();
    }
}
