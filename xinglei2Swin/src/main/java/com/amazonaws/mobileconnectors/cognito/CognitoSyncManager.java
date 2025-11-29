package com.amazonaws.mobileconnectors.cognito;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.auth.IdentityChangedListener;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import com.amazonaws.mobileconnectors.cognito.exceptions.RegistrationFailedException;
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

public class CognitoSyncManager {
    private static final String DATABASE_NAME = "cognito_dataset_cache.db";
    private static final String TAG = "CognitoSyncManager";
    private static final String USER_AGENT;
    private static SQLiteLocalStorage local;
    private final Context context;
    private final String identityPoolId;
    private final CognitoCachingCredentialsProvider provider;
    private final CognitoSyncStorage remote;
    private final AmazonCognitoSyncClient syncClient;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(CognitoSyncManager.class.getName());
        stringBuilder.append("/");
        stringBuilder.append(VersionInfoUtils.getVersion());
        USER_AGENT = stringBuilder.toString();
    }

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
            this.syncClient = new AmazonCognitoSyncClient((AWSCredentialsProvider) cognitoCachingCredentialsProvider);
            this.syncClient.setRegion(Region.getRegion(regions));
            this.remote = new CognitoSyncStorage(this.identityPoolId, this.syncClient, cognitoCachingCredentialsProvider);
            this.remote.setUserAgent(USER_AGENT);
            cognitoCachingCredentialsProvider.registerIdentityChangedListener(new IdentityChangedListener() {
                public void identityChanged(String str, String str2) {
                    Log.i(CognitoSyncManager.TAG, "identity change detected");
                    SQLiteLocalStorage access$000 = CognitoSyncManager.local;
                    if (str == null) {
                        str = "unknown";
                    }
                    access$000.changeIdentityId(str, str2);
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
        boolean isDeviceRegistered = isDeviceRegistered();
        String str3 = TAG;
        if (isDeviceRegistered) {
            Log.i(str3, "Device is already registered");
            return;
        }
        try {
            String deviceId = this.syncClient.registerDevice(new RegisterDeviceRequest().withIdentityPoolId(this.provider.getIdentityPoolId()).withIdentityId(this.provider.getIdentityId()).withPlatform(str).withToken(str2)).getDeviceId();
            sharedPreferences.edit().putString("deviceId", deviceId).putString("platform", str).putString("token", str2).apply();
            str = new StringBuilder();
            str.append("Device is registered successfully: ");
            str.append(deviceId);
            Log.i(str3, str.toString());
        } catch (String str4) {
            str2 = "Failed to register device";
            Log.e(str3, str2, str4);
            throw new RegistrationFailedException(str2, str4);
        }
    }

    public boolean isDeviceRegistered() {
        SharedPreferences sharedPreferences = getSharedPreferences();
        String str = "";
        return (sharedPreferences.getString("deviceId", str).isEmpty() || sharedPreferences.getString("platform", str).isEmpty() || sharedPreferences.getString("token", str).isEmpty()) ? false : true;
    }

    public void unregisterDevice() {
        getSharedPreferences().edit().remove("deviceId").remove("platform").remove("token").apply();
    }

    public void subscribeAll() {
        List arrayList = new ArrayList();
        for (DatasetMetadata datasetName : listDatasets()) {
            arrayList.add(datasetName.getDatasetName());
        }
        subscribe(arrayList);
    }

    public void subscribe(List<String> list) {
        for (String openOrCreateDataset : list) {
            openOrCreateDataset(openOrCreateDataset).subscribe();
        }
    }

    public void unsubscribeAll() {
        List arrayList = new ArrayList();
        for (DatasetMetadata datasetName : listDatasets()) {
            arrayList.add(datasetName.getDatasetName());
        }
        unsubscribe(arrayList);
    }

    public void unsubscribe(List<String> list) {
        for (String str : list) {
            try {
                openOrCreateDataset(str).unsubscribe();
            } catch (RuntimeException e) {
                if (e.getCause() instanceof ResourceNotFoundException) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to unsubscribe to dataset ");
                    stringBuilder.append(str);
                    stringBuilder.append(", dataset not a subscription");
                    Log.w(TAG, stringBuilder.toString());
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
