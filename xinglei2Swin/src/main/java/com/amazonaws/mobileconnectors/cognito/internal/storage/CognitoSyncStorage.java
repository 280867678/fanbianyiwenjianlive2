package com.amazonaws.mobileconnectors.cognito.internal.storage;

import android.util.Log;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobileconnectors.cognito.DatasetMetadata;
import com.amazonaws.mobileconnectors.cognito.Record;
import com.amazonaws.mobileconnectors.cognito.Record.Builder;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataAccessNotAuthorizedException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataConflictException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataLimitExceededException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DatasetNotFoundException;
import com.amazonaws.mobileconnectors.cognito.exceptions.NetworkException;
import com.amazonaws.mobileconnectors.cognito.exceptions.SubscribeFailedException;
import com.amazonaws.mobileconnectors.cognito.exceptions.UnsubscribeFailedException;
import com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage.DatasetUpdates;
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

public class CognitoSyncStorage implements RemoteDataStorage {
    private static final String TAG = "CognitoSyncStorage";
    private final AmazonCognitoSync client;
    private final String identityPoolId;
    private final CognitoCachingCredentialsProvider provider;
    private String userAgent = "";

    static class DatasetUpdatesImpl implements DatasetUpdates {
        private final String datasetName;
        private final boolean deleted;
        private final boolean exists;
        private final List<String> mergedDatasetNameList;
        private final List<Record> records;
        private final long syncCount;
        private final String syncSessionToken;

        static class Builder {
            private final String datasetName;
            private boolean deleted = false;
            private boolean exists = true;
            private final List<String> mergedDatasetNameList = new ArrayList();
            private final List<Record> records = new ArrayList();
            private long syncCount = 0;
            private String syncSessionToken;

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

            Builder addRecord(Record record) {
                this.records.add(record);
                return this;
            }

            Builder mergedDatasetNameList(List<String> list) {
                this.mergedDatasetNameList.addAll(list);
                return this;
            }

            DatasetUpdates build() {
                return new DatasetUpdatesImpl();
            }
        }

        public String getDatasetName() {
            return this.datasetName;
        }

        public List<Record> getRecords() {
            return this.records;
        }

        public long getSyncCount() {
            return this.syncCount;
        }

        public String getSyncSessionToken() {
            return this.syncSessionToken;
        }

        public boolean isExists() {
            return this.exists;
        }

        public boolean isDeleted() {
            return this.deleted;
        }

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
    }

    public CognitoSyncStorage(String str, AmazonCognitoSync amazonCognitoSync, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
        this.identityPoolId = str;
        this.client = amazonCognitoSync;
        this.provider = cognitoCachingCredentialsProvider;
    }

    @Deprecated
    public CognitoSyncStorage(String str, Regions regions, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
        this.identityPoolId = str;
        this.provider = cognitoCachingCredentialsProvider;
        this.client = new AmazonCognitoSyncClient((AWSCredentialsProvider) cognitoCachingCredentialsProvider);
        this.client.setRegion(Region.getRegion(regions));
    }

    public List<DatasetMetadata> getDatasets() {
        List<DatasetMetadata> arrayList = new ArrayList();
        String str = null;
        do {
            AmazonWebServiceRequest listDatasetsRequest = new ListDatasetsRequest();
            appendUserAgent(listDatasetsRequest, this.userAgent);
            listDatasetsRequest.setIdentityPoolId(this.identityPoolId);
            listDatasetsRequest.setMaxResults("64");
            listDatasetsRequest.setNextToken(str);
            try {
                listDatasetsRequest.setIdentityId(getIdentityId());
                ListDatasetsResult listDatasets = this.client.listDatasets(listDatasetsRequest);
                for (Dataset modelToDatasetMetadata : listDatasets.getDatasets()) {
                    arrayList.add(modelToDatasetMetadata(modelToDatasetMetadata));
                }
                str = listDatasets.getNextToken();
            } catch (AmazonClientException e) {
                throw handleException(e, "Failed to list dataset metadata");
            }
        } while (str != null);
        return arrayList;
    }

    public DatasetUpdates listUpdates(String str, long j) {
        Builder builder = new Builder(str);
        String str2 = null;
        do {
            AmazonWebServiceRequest listRecordsRequest = new ListRecordsRequest();
            appendUserAgent(listRecordsRequest, this.userAgent);
            listRecordsRequest.setIdentityPoolId(this.identityPoolId);
            listRecordsRequest.setDatasetName(str);
            listRecordsRequest.setLastSyncCount(String.valueOf(j));
            listRecordsRequest.setMaxResults("1024");
            listRecordsRequest.setNextToken(str2);
            try {
                listRecordsRequest.setIdentityId(getIdentityId());
                ListRecordsResult listRecords = this.client.listRecords(listRecordsRequest);
                for (com.amazonaws.services.cognitosync.model.Record modelToRecord : listRecords.getRecords()) {
                    builder.addRecord(modelToRecord(modelToRecord));
                }
                builder.syncSessionToken(listRecords.getSyncSessionToken()).syncCount(listRecords.getDatasetSyncCount().longValue()).exists(listRecords.isDatasetExists().booleanValue()).deleted(listRecords.isDatasetDeletedAfterRequestedSyncCount().booleanValue()).mergedDatasetNameList(listRecords.getMergedDatasetNames());
                str2 = listRecords.getNextToken();
            } catch (long j2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to list records in dataset: ");
                stringBuilder.append(str);
                throw handleException(j2, stringBuilder.toString());
            }
        } while (str2 != null);
        return builder.build();
    }

    public List<Record> putRecords(String str, List<Record> list, String str2, String str3) {
        AmazonWebServiceRequest updateRecordsRequest = new UpdateRecordsRequest();
        appendUserAgent(updateRecordsRequest, this.userAgent);
        updateRecordsRequest.setDatasetName(str);
        updateRecordsRequest.setIdentityPoolId(this.identityPoolId);
        updateRecordsRequest.setDeviceId(str3);
        updateRecordsRequest.setSyncSessionToken(str2);
        str2 = new ArrayList();
        for (Record recordToPatch : list) {
            str2.add(recordToPatch(recordToPatch));
        }
        updateRecordsRequest.setRecordPatches(str2);
        list = new ArrayList();
        try {
            updateRecordsRequest.setIdentityId(getIdentityId());
            for (com.amazonaws.services.cognitosync.model.Record modelToRecord : this.client.updateRecords(updateRecordsRequest).getRecords()) {
                list.add(modelToRecord(modelToRecord));
            }
            return list;
        } catch (List<Record> list2) {
            str2 = new StringBuilder();
            str2.append("Failed to update records in dataset: ");
            str2.append(str);
            throw handleException(list2, str2.toString());
        }
    }

    public void deleteDataset(String str) {
        AmazonWebServiceRequest deleteDatasetRequest = new DeleteDatasetRequest();
        appendUserAgent(deleteDatasetRequest, this.userAgent);
        deleteDatasetRequest.setIdentityPoolId(this.identityPoolId);
        deleteDatasetRequest.setDatasetName(str);
        try {
            deleteDatasetRequest.setIdentityId(getIdentityId());
            this.client.deleteDataset(deleteDatasetRequest);
        } catch (AmazonClientException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to delete dataset: ");
            stringBuilder.append(str);
            throw handleException(e, stringBuilder.toString());
        }
    }

    RecordPatch recordToPatch(Record record) {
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

    Record modelToRecord(com.amazonaws.services.cognitosync.model.Record record) {
        return new Builder(record.getKey()).value(record.getValue()).syncCount(record.getSyncCount() == null ? 0 : record.getSyncCount().longValue()).lastModifiedBy(record.getLastModifiedBy()).lastModifiedDate(record.getLastModifiedDate() == null ? new Date(0) : record.getLastModifiedDate()).deviceLastModifiedDate(record.getDeviceLastModifiedDate() == null ? new Date(0) : record.getDeviceLastModifiedDate()).modified(false).build();
    }

    public DatasetMetadata getDatasetMetadata(String str) throws DataStorageException {
        AmazonWebServiceRequest describeDatasetRequest = new DescribeDatasetRequest();
        appendUserAgent(describeDatasetRequest, this.userAgent);
        describeDatasetRequest.setIdentityPoolId(this.identityPoolId);
        try {
            describeDatasetRequest.setIdentityId(getIdentityId());
            describeDatasetRequest.setDatasetName(str);
            str = modelToDatasetMetadata(this.client.describeDataset(describeDatasetRequest).getDataset());
            return str;
        } catch (AmazonClientException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to get metadata of dataset: ");
            stringBuilder.append(str);
            throw handleException(e, stringBuilder.toString());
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

    public void unsubscribeFromDataset(String str, String str2) {
        try {
            this.client.unsubscribeFromDataset(new UnsubscribeFromDatasetRequest().withIdentityPoolId(this.provider.getIdentityPoolId()).withIdentityId(this.provider.getIdentityId()).withDatasetName(str).withDeviceId(str2));
        } catch (String str3) {
            str2 = "Failed to unsubscribe from dataset";
            Log.e(TAG, str2, str3);
            throw new UnsubscribeFailedException(str2, str3);
        }
    }

    public void subscribeToDataset(String str, String str2) {
        try {
            this.client.subscribeToDataset(new SubscribeToDatasetRequest().withIdentityPoolId(this.provider.getIdentityPoolId()).withIdentityId(this.provider.getIdentityId()).withDatasetName(str).withDeviceId(str2));
        } catch (String str3) {
            str2 = "Failed to subscribe to dataset";
            Log.e(TAG, str2, str3);
            throw new SubscribeFailedException(str2, str3);
        }
    }

    private DatasetMetadata modelToDatasetMetadata(Dataset dataset) {
        return new DatasetMetadata.Builder(dataset.getDatasetName()).creationDate(dataset.getCreationDate()).lastModifiedDate(dataset.getLastModifiedDate()).lastModifiedBy(dataset.getLastModifiedBy()).storageSizeBytes(dataset.getDataStorage().longValue()).recordCount(dataset.getNumRecords().longValue()).build();
    }
}
