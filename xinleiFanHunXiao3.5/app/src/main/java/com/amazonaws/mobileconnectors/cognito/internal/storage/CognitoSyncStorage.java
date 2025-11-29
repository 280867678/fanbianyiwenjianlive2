package com.amazonaws.mobileconnectors.cognito.internal.storage;

import android.util.Log;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobileconnectors.cognito.DatasetMetadata;
import com.amazonaws.mobileconnectors.cognito.Record;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataAccessNotAuthorizedException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataConflictException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataLimitExceededException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DatasetNotFoundException;
import com.amazonaws.mobileconnectors.cognito.exceptions.NetworkException;
import com.amazonaws.mobileconnectors.cognito.exceptions.SubscribeFailedException;
import com.amazonaws.mobileconnectors.cognito.exceptions.UnsubscribeFailedException;
import com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.model.NotAuthorizedException;
import com.amazonaws.services.cognitosync.AmazonCognitoSync;
import com.amazonaws.services.cognitosync.AmazonCognitoSyncClient;
import com.amazonaws.services.cognitosync.model.Dataset;
import com.amazonaws.services.cognitosync.model.DeleteDatasetRequest;
import com.amazonaws.services.cognitosync.model.DescribeDatasetRequest;
import com.amazonaws.services.cognitosync.model.LimitExceededException;
import com.amazonaws.services.cognitosync.model.ListDatasetsRequest;
import com.amazonaws.services.cognitosync.model.ListDatasetsResult;
import com.amazonaws.services.cognitosync.model.ListRecordsRequest;
import com.amazonaws.services.cognitosync.model.ListRecordsResult;
import com.amazonaws.services.cognitosync.model.Operation;
import com.amazonaws.services.cognitosync.model.Record;
import com.amazonaws.services.cognitosync.model.RecordPatch;
import com.amazonaws.services.cognitosync.model.ResourceConflictException;
import com.amazonaws.services.cognitosync.model.ResourceNotFoundException;
import com.amazonaws.services.cognitosync.model.SubscribeToDatasetRequest;
import com.amazonaws.services.cognitosync.model.UnsubscribeFromDatasetRequest;
import com.amazonaws.services.cognitosync.model.UpdateRecordsRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public class CognitoSyncStorage implements RemoteDataStorage {
    private static final String TAG = "CognitoSyncStorage";
    private final AmazonCognitoSync client;
    private final String identityPoolId;
    private final CognitoCachingCredentialsProvider provider;
    private String userAgent = "";

    public CognitoSyncStorage(String str, AmazonCognitoSync amazonCognitoSync, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
        this.identityPoolId = str;
        this.client = amazonCognitoSync;
        this.provider = cognitoCachingCredentialsProvider;
    }

    @Deprecated
    public CognitoSyncStorage(String str, Regions regions, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
        this.identityPoolId = str;
        this.provider = cognitoCachingCredentialsProvider;
        this.client = new AmazonCognitoSyncClient(cognitoCachingCredentialsProvider);
        this.client.setRegion(Region.getRegion(regions));
    }

    @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage
    public List<DatasetMetadata> getDatasets() {
        ArrayList arrayList = new ArrayList();
        String str = null;
        do {
            ListDatasetsRequest listDatasetsRequest = new ListDatasetsRequest();
            appendUserAgent(listDatasetsRequest, this.userAgent);
            listDatasetsRequest.setIdentityPoolId(this.identityPoolId);
            listDatasetsRequest.setMaxResults("64");
            listDatasetsRequest.setNextToken(str);
            try {
                listDatasetsRequest.setIdentityId(getIdentityId());
                ListDatasetsResult listDatasets = this.client.listDatasets(listDatasetsRequest);
                for (Dataset dataset : listDatasets.getDatasets()) {
                    arrayList.add(modelToDatasetMetadata(dataset));
                }
                str = listDatasets.getNextToken();
            } catch (AmazonClientException e) {
                throw handleException(e, "Failed to list dataset metadata");
            }
        } while (str != null);
        return arrayList;
    }

    @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage
    public RemoteDataStorage.DatasetUpdates listUpdates(String str, long j) {
        DatasetUpdatesImpl.Builder builder = new DatasetUpdatesImpl.Builder(str);
        String str2 = null;
        do {
            ListRecordsRequest listRecordsRequest = new ListRecordsRequest();
            appendUserAgent(listRecordsRequest, this.userAgent);
            listRecordsRequest.setIdentityPoolId(this.identityPoolId);
            listRecordsRequest.setDatasetName(str);
            listRecordsRequest.setLastSyncCount(String.valueOf(j));
            listRecordsRequest.setMaxResults("1024");
            listRecordsRequest.setNextToken(str2);
            try {
                listRecordsRequest.setIdentityId(getIdentityId());
                ListRecordsResult listRecords = this.client.listRecords(listRecordsRequest);
                for (Record record : listRecords.getRecords()) {
                    builder.addRecord(modelToRecord(record));
                }
                builder.syncSessionToken(listRecords.getSyncSessionToken()).syncCount(listRecords.getDatasetSyncCount().longValue()).exists(listRecords.isDatasetExists().booleanValue()).deleted(listRecords.isDatasetDeletedAfterRequestedSyncCount().booleanValue()).mergedDatasetNameList(listRecords.getMergedDatasetNames());
                str2 = listRecords.getNextToken();
            } catch (AmazonClientException e) {
                throw handleException(e, "Failed to list records in dataset: " + str);
            }
        } while (str2 != null);
        return builder.build();
    }

    @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage
    public List<com.amazonaws.mobileconnectors.cognito.Record> putRecords(String str, List<com.amazonaws.mobileconnectors.cognito.Record> list, String str2, String str3) {
        UpdateRecordsRequest updateRecordsRequest = new UpdateRecordsRequest();
        appendUserAgent(updateRecordsRequest, this.userAgent);
        updateRecordsRequest.setDatasetName(str);
        updateRecordsRequest.setIdentityPoolId(this.identityPoolId);
        updateRecordsRequest.setDeviceId(str3);
        updateRecordsRequest.setSyncSessionToken(str2);
        ArrayList arrayList = new ArrayList();
        for (com.amazonaws.mobileconnectors.cognito.Record record : list) {
            arrayList.add(recordToPatch(record));
        }
        updateRecordsRequest.setRecordPatches(arrayList);
        ArrayList arrayList2 = new ArrayList();
        try {
            updateRecordsRequest.setIdentityId(getIdentityId());
            for (Record record2 : this.client.updateRecords(updateRecordsRequest).getRecords()) {
                arrayList2.add(modelToRecord(record2));
            }
            return arrayList2;
        } catch (AmazonClientException e) {
            throw handleException(e, "Failed to update records in dataset: " + str);
        }
    }

    @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage
    public void deleteDataset(String str) {
        DeleteDatasetRequest deleteDatasetRequest = new DeleteDatasetRequest();
        appendUserAgent(deleteDatasetRequest, this.userAgent);
        deleteDatasetRequest.setIdentityPoolId(this.identityPoolId);
        deleteDatasetRequest.setDatasetName(str);
        try {
            deleteDatasetRequest.setIdentityId(getIdentityId());
            this.client.deleteDataset(deleteDatasetRequest);
        } catch (AmazonClientException e) {
            throw handleException(e, "Failed to delete dataset: " + str);
        }
    }

    RecordPatch recordToPatch(com.amazonaws.mobileconnectors.cognito.Record record) {
        RecordPatch recordPatch = new RecordPatch();
        recordPatch.setKey(record.getKey());
        recordPatch.setValue(record.getValue());
        recordPatch.setSyncCount(Long.valueOf(record.getSyncCount()));
        recordPatch.setOp(record.getValue() == null ? Operation.Remove : Operation.Replace);
        if (record.getDeviceLastModifiedDate() != null) {
            recordPatch.setDeviceLastModifiedDate(record.getDeviceLastModifiedDate());
        }
        return recordPatch;
    }

    com.amazonaws.mobileconnectors.cognito.Record modelToRecord(Record record) {
        return new Record.Builder(record.getKey()).value(record.getValue()).syncCount(record.getSyncCount() == null ? 0L : record.getSyncCount().longValue()).lastModifiedBy(record.getLastModifiedBy()).lastModifiedDate(record.getLastModifiedDate() == null ? new Date(0L) : record.getLastModifiedDate()).deviceLastModifiedDate(record.getDeviceLastModifiedDate() == null ? new Date(0L) : record.getDeviceLastModifiedDate()).modified(false).build();
    }

    @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage
    public DatasetMetadata getDatasetMetadata(String str) throws DataStorageException {
        DescribeDatasetRequest describeDatasetRequest = new DescribeDatasetRequest();
        appendUserAgent(describeDatasetRequest, this.userAgent);
        describeDatasetRequest.setIdentityPoolId(this.identityPoolId);
        try {
            describeDatasetRequest.setIdentityId(getIdentityId());
            describeDatasetRequest.setDatasetName(str);
            return modelToDatasetMetadata(this.client.describeDataset(describeDatasetRequest).getDataset());
        } catch (AmazonClientException e) {
            throw handleException(e, "Failed to get metadata of dataset: " + str);
        }
    }

    DataStorageException handleException(AmazonClientException amazonClientException, String str) {
        if (amazonClientException instanceof ResourceNotFoundException) {
            return new DatasetNotFoundException(str);
        }
        if (amazonClientException instanceof ResourceConflictException) {
            return new DataConflictException(str);
        }
        if (amazonClientException instanceof LimitExceededException) {
            return new DataLimitExceededException(str);
        }
        if (amazonClientException instanceof NotAuthorizedException) {
            return new DataAccessNotAuthorizedException(str);
        }
        if (isNetworkException(amazonClientException)) {
            return new NetworkException(str);
        }
        return new DataStorageException(str, amazonClientException);
    }

    String getIdentityId() throws AmazonClientException, NotAuthorizedException {
        return this.provider.getIdentityId();
    }

    boolean isNetworkException(AmazonClientException amazonClientException) {
        return amazonClientException.getCause() instanceof IOException;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }

    void appendUserAgent(AmazonWebServiceRequest amazonWebServiceRequest, String str) {
        amazonWebServiceRequest.getRequestClientOptions().appendUserAgent(str);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage
    public void unsubscribeFromDataset(String str, String str2) {
        try {
            this.client.unsubscribeFromDataset(new UnsubscribeFromDatasetRequest().withIdentityPoolId(this.provider.getIdentityPoolId()).withIdentityId(this.provider.getIdentityId()).withDatasetName(str).withDeviceId(str2));
        } catch (AmazonClientException e) {
            Log.e(TAG, "Failed to unsubscribe from dataset", e);
            throw new UnsubscribeFailedException("Failed to unsubscribe from dataset", e);
        }
    }

    @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage
    public void subscribeToDataset(String str, String str2) {
        try {
            this.client.subscribeToDataset(new SubscribeToDatasetRequest().withIdentityPoolId(this.provider.getIdentityPoolId()).withIdentityId(this.provider.getIdentityId()).withDatasetName(str).withDeviceId(str2));
        } catch (AmazonClientException e) {
            Log.e(TAG, "Failed to subscribe to dataset", e);
            throw new SubscribeFailedException("Failed to subscribe to dataset", e);
        }
    }

    private DatasetMetadata modelToDatasetMetadata(Dataset dataset) {
        return new DatasetMetadata.Builder(dataset.getDatasetName()).creationDate(dataset.getCreationDate()).lastModifiedDate(dataset.getLastModifiedDate()).lastModifiedBy(dataset.getLastModifiedBy()).storageSizeBytes(dataset.getDataStorage().longValue()).recordCount(dataset.getNumRecords().longValue()).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class DatasetUpdatesImpl implements RemoteDataStorage.DatasetUpdates {
        private final String datasetName;
        private final boolean deleted;
        private final boolean exists;
        private final List<String> mergedDatasetNameList;
        private final List<com.amazonaws.mobileconnectors.cognito.Record> records;
        private final long syncCount;
        private final String syncSessionToken;

        @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates
        public String getDatasetName() {
            return this.datasetName;
        }

        @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates
        public List<com.amazonaws.mobileconnectors.cognito.Record> getRecords() {
            return this.records;
        }

        @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates
        public long getSyncCount() {
            return this.syncCount;
        }

        @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates
        public String getSyncSessionToken() {
            return this.syncSessionToken;
        }

        @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates
        public boolean isExists() {
            return this.exists;
        }

        @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates
        public boolean isDeleted() {
            return this.deleted;
        }

        @Override // com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates
        public List<String> getMergedDatasetNameList() {
            return this.mergedDatasetNameList;
        }

        private DatasetUpdatesImpl(Builder builder) {
            this.datasetName = builder.datasetName;
            this.records = builder.records;
            this.syncCount = builder.syncCount;
            this.syncSessionToken = builder.syncSessionToken;
            this.exists = builder.exists;
            this.deleted = builder.deleted;
            this.mergedDatasetNameList = builder.mergedDatasetNameList;
        }

        /* loaded from: classes.dex */
        static class Builder {
            private final String datasetName;
            private String syncSessionToken;
            private final List<com.amazonaws.mobileconnectors.cognito.Record> records = new ArrayList();
            private long syncCount = 0;
            private boolean exists = true;
            private boolean deleted = false;
            private final List<String> mergedDatasetNameList = new ArrayList();

            Builder(String str) {
                this.datasetName = str;
            }

            Builder syncSessionToken(String str) {
                this.syncSessionToken = str;
                return this;
            }

            Builder syncCount(long j) {
                this.syncCount = j;
                return this;
            }

            Builder exists(boolean z) {
                this.exists = z;
                return this;
            }

            Builder deleted(boolean z) {
                this.deleted = z;
                return this;
            }

            Builder addRecord(com.amazonaws.mobileconnectors.cognito.Record record) {
                this.records.add(record);
                return this;
            }

            Builder mergedDatasetNameList(List<String> list) {
                this.mergedDatasetNameList.addAll(list);
                return this;
            }

            RemoteDataStorage.DatasetUpdates build() {
                return new DatasetUpdatesImpl(this);
            }
        }
    }
}
