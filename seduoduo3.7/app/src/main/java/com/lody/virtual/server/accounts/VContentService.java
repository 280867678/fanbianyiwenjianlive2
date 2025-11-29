package com.lody.virtual.server.accounts;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.content.SyncAdapterType;
import android.content.SyncRequest;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.Xml;
import com.lody.virtual.server.accounts.VSyncRecord;
import com.lody.virtual.server.p371pm.VAppManagerService;
import com.lody.virtual.server.p371pm.VPackageManagerService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mirror.android.content.SyncAdapterTypeN;
import mirror.com.android.internal.R_Hide;

/* loaded from: classes2.dex */
public class VContentService {
    public Context mContext;
    public final SparseArray<Map<VSyncRecord.SyncRecordKey, VSyncRecord>> mRecords = new SparseArray<>();
    public final Map<String, SyncAdapterInfo> mAppSyncAdapterInfos = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SyncAdapterInfo {
        public SyncAdapterType adapterType;
        public ServiceInfo serviceInfo;

        public SyncAdapterInfo(SyncAdapterType syncAdapterType, ServiceInfo serviceInfo) {
            this.adapterType = syncAdapterType;
            this.serviceInfo = serviceInfo;
        }
    }

    private void generateServicesMap(List<ResolveInfo> list, Map<String, SyncAdapterInfo> map, RegisteredServicesParser registeredServicesParser) {
        SyncAdapterType parseSyncAdapterType;
        for (ResolveInfo resolveInfo : list) {
            XmlResourceParser parser = registeredServicesParser.getParser(this.mContext, resolveInfo.serviceInfo, "android.content.SyncAdapter");
            if (parser != null) {
                try {
                    AttributeSet asAttributeSet = Xml.asAttributeSet(parser);
                    while (true) {
                        int next = parser.next();
                        if (next == 1 || next == 2) {
                            break;
                        }
                    }
                    if ("sync-adapter".equals(parser.getName()) && (parseSyncAdapterType = parseSyncAdapterType(registeredServicesParser.getResources(this.mContext, resolveInfo.serviceInfo.applicationInfo), asAttributeSet)) != null) {
                        map.put(parseSyncAdapterType.accountType + "/" + parseSyncAdapterType.authority, new SyncAdapterInfo(parseSyncAdapterType, resolveInfo.serviceInfo));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private boolean isAccountExist(int i, Account account, String str) {
        boolean z;
        synchronized (this.mAppSyncAdapterInfos) {
            Map<String, SyncAdapterInfo> map = this.mAppSyncAdapterInfos;
            SyncAdapterInfo syncAdapterInfo = map.get(account.type + "/" + str);
            z = syncAdapterInfo != null && VAppManagerService.get().isAppInstalled(syncAdapterInfo.serviceInfo.packageName);
        }
        return z;
    }

    private SyncAdapterType parseSyncAdapterType(Resources resources, AttributeSet attributeSet) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, R_Hide.styleable.SyncAdapter.get());
        try {
            String string = obtainAttributes.getString(R_Hide.styleable.SyncAdapter_contentAuthority.get());
            String string2 = obtainAttributes.getString(R_Hide.styleable.SyncAdapter_accountType.get());
            if (!(string == null || string2 == null)) {
                boolean z = obtainAttributes.getBoolean(R_Hide.styleable.SyncAdapter_userVisible.get(), true);
                boolean z2 = obtainAttributes.getBoolean(R_Hide.styleable.SyncAdapter_supportsUploading.get(), true);
                boolean z3 = obtainAttributes.getBoolean(R_Hide.styleable.SyncAdapter_isAlwaysSyncable.get(), true);
                boolean z4 = obtainAttributes.getBoolean(R_Hide.styleable.SyncAdapter_allowParallelSyncs.get(), true);
                String string3 = obtainAttributes.getString(R_Hide.styleable.SyncAdapter_settingsActivity.get());
                if (SyncAdapterTypeN.ctor != null) {
                    SyncAdapterType newInstance = SyncAdapterTypeN.ctor.newInstance(string, string2, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), string3, null);
                    obtainAttributes.recycle();
                    return newInstance;
                }
                SyncAdapterType newInstance2 = mirror.android.content.SyncAdapterType.ctor.newInstance(string, string2, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), string3);
                obtainAttributes.recycle();
                return newInstance2;
            }
            obtainAttributes.recycle();
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public int getIsSyncableAsUser(Account account, String str, int i) {
        VSyncRecord.SyncRecordKey syncRecordKey = new VSyncRecord.SyncRecordKey(account, str);
        synchronized (this.mRecords) {
            Map<VSyncRecord.SyncRecordKey, VSyncRecord> map = this.mRecords.get(i);
            if (map == null) {
                return -1;
            }
            VSyncRecord vSyncRecord = map.get(syncRecordKey);
            if (vSyncRecord == null) {
                return -1;
            }
            return vSyncRecord.syncable;
        }
    }

    public void refreshServiceCache(String str) {
        Intent intent = new Intent("android.content.SyncAdapter");
        if (str != null) {
            intent.setPackage(str);
        }
        generateServicesMap(VPackageManagerService.get().queryIntentServices(intent, null, 128, 0), this.mAppSyncAdapterInfos, new RegisteredServicesParser());
    }

    public void syncAsUser(SyncRequest syncRequest, int i) {
        Account account = mirror.android.content.SyncRequest.mAccountToSync.get(syncRequest);
        String str = mirror.android.content.SyncRequest.mAuthority.get(syncRequest);
        Bundle bundle = mirror.android.content.SyncRequest.mExtras.get(syncRequest);
        boolean z = mirror.android.content.SyncRequest.mIsPeriodic.get(syncRequest);
        long j = mirror.android.content.SyncRequest.mSyncRunTimeSecs.get(syncRequest);
        if (isAccountExist(i, account, str)) {
            VSyncRecord.SyncRecordKey syncRecordKey = new VSyncRecord.SyncRecordKey(account, str);
            VSyncRecord.SyncExtras syncExtras = new VSyncRecord.SyncExtras(bundle);
            int isSyncableAsUser = getIsSyncableAsUser(account, str, i);
            synchronized (this.mRecords) {
                Map<VSyncRecord.SyncRecordKey, VSyncRecord> map = this.mRecords.get(i);
                if (map == null) {
                    map = new HashMap<>();
                    this.mRecords.put(i, map);
                }
                VSyncRecord vSyncRecord = map.get(syncRecordKey);
                if (vSyncRecord == null) {
                    vSyncRecord = new VSyncRecord(i, account, str);
                    map.put(syncRecordKey, vSyncRecord);
                }
                if (isSyncableAsUser < 0) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("initialize", true);
                    vSyncRecord.extras.add(new VSyncRecord.SyncExtras(bundle2));
                }
                if (z) {
                    vSyncRecord.configs.put(syncExtras, new VSyncRecord.PeriodicSyncConfig(j));
                } else {
                    vSyncRecord.extras.add(syncExtras);
                }
            }
        }
    }
}
