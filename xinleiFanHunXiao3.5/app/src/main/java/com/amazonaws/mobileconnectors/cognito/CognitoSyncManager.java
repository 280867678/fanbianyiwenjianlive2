package com.amazonaws.mobileconnectors.cognito;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.auth.IdentityChangedListener;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import com.amazonaws.mobileconnectors.cognito.exceptions.RegistrationFailedException;
import com.amazonaws.mobileconnectors.cognito.exceptions.UnsubscribeFailedException;
import com.amazonaws.mobileconnectors.cognito.internal.storage.CognitoSyncStorage;
import com.amazonaws.mobileconnectors.cognito.internal.storage.SQLiteLocalStorage;
import com.amazonaws.mobileconnectors.cognito.internal.util.DatasetUtils;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitosync.AmazonCognitoSyncClient;
import com.amazonaws.services.cognitosync.model.RegisterDeviceRequest;
import com.amazonaws.services.cognitosync.model.ResourceNotFoundException;
import com.amazonaws.util.VersionInfoUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class CognitoSyncManager {
    private static final String DATABASE_NAME = "cognito_dataset_cache.db";
    private static final String TAG = "CognitoSyncManager";
    private static final String USER_AGENT = CognitoSyncManager.class.getName() + "/" + VersionInfoUtils.getVersion();
    private static SQLiteLocalStorage local;
    private final Context context;
    private final String identityPoolId;
    private final CognitoCachingCredentialsProvider provider;
    private final CognitoSyncStorage remote;
    private final AmazonCognitoSyncClient syncClient;

    @Deprecated
    public CognitoSyncManager(Context context, String str, Regions regions, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
        this(context, regions, cognitoCachingCredentialsProvider);
    }

    public CognitoSyncManager(Context context, Regions regions, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
        if (context != null) {
            this.context = context;
            this.provider = cognitoCachingCredentialsProvider;
            this.identityPoolId = cognitoCachingCredentialsProvider.getIdentityPoolId();
            synchronized (CognitoSyncManager.class) {
                if (local == null) {
                    local = new SQLiteLocalStorage(context, DATABASE_NAME);
                }
            }
            this.syncClient = new AmazonCognitoSyncClient(cognitoCachingCredentialsProvider);
            this.syncClient.setRegion(Region.getRegion(regions));
            this.remote = new CognitoSyncStorage(this.identityPoolId, this.syncClient, cognitoCachingCredentialsProvider);
            this.remote.setUserAgent(USER_AGENT);
            cognitoCachingCredentialsProvider.registerIdentityChangedListener(new IdentityChangedListener() { // from class: com.amazonaws.mobileconnectors.cognito.CognitoSyncManager.1
                @Override // com.amazonaws.auth.IdentityChangedListener
                public void identityChanged(String str, String str2) {
                    Log.i(CognitoSyncManager.TAG, "identity change detected");
                    SQLiteLocalStorage sQLiteLocalStorage = CognitoSyncManager.local;
                    if (str == null) {
                        str = "unknown";
                    }
                    sQLiteLocalStorage.changeIdentityId(str, str2);
                }
            });
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public Dataset openOrCreateDataset(String str) {
        DatasetUtils.validateDatasetName(str);
        local.createDataset(getIdentityId(), str);
        return new DefaultDataset(this.context, str, this.provider, local, this.remote);
    }

    public List<DatasetMetadata> listDatasets() {
        return local.getDatasets(getIdentityId());
    }

    public void refreshDatasetMetadata() throws DataStorageException {
        local.updateDatasetMetadata(getIdentityId(), this.remote.getDatasets());
    }

    public void wipeData() {
        this.provider.clear();
        local.wipeData();
        Log.i(TAG, "All data has been wiped");
    }

    String getIdentityId() {
        return DatasetUtils.getIdentityId(this.provider);
    }

    public void registerDevice(String str, String str2) {
        SharedPreferences sharedPreferences = getSharedPreferences();
        if (isDeviceRegistered()) {
            Log.i(TAG, "Device is already registered");
            return;
        }
        try {
            String deviceId = this.syncClient.registerDevice(new RegisterDeviceRequest().withIdentityPoolId(this.provider.getIdentityPoolId()).withIdentityId(this.provider.getIdentityId()).withPlatform(str).withToken(str2)).getDeviceId();
            sharedPreferences.edit().putString("deviceId", deviceId).putString("platform", str).putString("token", str2).apply();
            Log.i(TAG, "Device is registered successfully: " + deviceId);
        } catch (AmazonClientException e) {
            Log.e(TAG, "Failed to register device", e);
            throw new RegistrationFailedException("Failed to register device", e);
        }
    }

    public boolean isDeviceRegistered() {
        SharedPreferences sharedPreferences = getSharedPreferences();
        return !sharedPreferences.getString("deviceId", "").isEmpty() && !sharedPreferences.getString("platform", "").isEmpty() && !sharedPreferences.getString("token", "").isEmpty();
    }

    public void unregisterDevice() {
        getSharedPreferences().edit().remove("deviceId").remove("platform").remove("token").apply();
    }

    public void subscribeAll() {
        ArrayList arrayList = new ArrayList();
        for (DatasetMetadata datasetMetadata : listDatasets()) {
            arrayList.add(datasetMetadata.getDatasetName());
        }
        subscribe(arrayList);
    }

    public void subscribe(List<String> list) {
        for (String str : list) {
            openOrCreateDataset(str).subscribe();
        }
    }

    public void unsubscribeAll() {
        ArrayList arrayList = new ArrayList();
        for (DatasetMetadata datasetMetadata : listDatasets()) {
            arrayList.add(datasetMetadata.getDatasetName());
        }
        unsubscribe(arrayList);
    }

    public void unsubscribe(List<String> list) {
        for (String str : list) {
            try {
                openOrCreateDataset(str).unsubscribe();
            } catch (UnsubscribeFailedException e) {
                if (e.getCause() instanceof ResourceNotFoundException) {
                    Log.w(TAG, "Unable to unsubscribe to dataset " + str + ", dataset not a subscription");
                } else {
                    throw e;
                }
            }
        }
    }

    public PushSyncUpdate getPushSyncUpdate(Intent intent) {
        return new PushSyncUpdate(intent);
    }

    private SharedPreferences getSharedPreferences() {
        return this.context.getSharedPreferences("com.amazonaws.mobileconnectors.cognito", 0);
    }

    void close() {
        local.close();
    }
}
