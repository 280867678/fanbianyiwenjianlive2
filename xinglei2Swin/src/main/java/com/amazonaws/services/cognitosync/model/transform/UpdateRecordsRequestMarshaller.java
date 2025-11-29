package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.internal.ListWithAutoConstructFlag;
import com.amazonaws.services.cognitosync.model.RecordPatch;
import com.amazonaws.services.cognitosync.model.UpdateRecordsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Iterator;

public class UpdateRecordsRequestMarshaller implements Marshaller<Request<UpdateRecordsRequest>, UpdateRecordsRequest> {
    public Request<UpdateRecordsRequest> marshall(UpdateRecordsRequest updateRecordsRequest) {
        if (updateRecordsRequest != null) {
            Request<UpdateRecordsRequest> defaultRequest = new DefaultRequest(updateRecordsRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.UpdateRecords");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            if (updateRecordsRequest.getClientContext() != null) {
                defaultRequest.addHeader("x-amz-Client-Context", StringUtils.fromString(updateRecordsRequest.getClientContext()));
            }
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identities/{IdentityId}/datasets/{DatasetName}".replace("{IdentityPoolId}", updateRecordsRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(updateRecordsRequest.getIdentityPoolId())).replace("{IdentityId}", updateRecordsRequest.getIdentityId() == null ? charSequence : StringUtils.fromString(updateRecordsRequest.getIdentityId()));
            if (updateRecordsRequest.getDatasetName() != null) {
                charSequence = StringUtils.fromString(updateRecordsRequest.getDatasetName());
            }
            replace = replace.replace("{DatasetName}", charSequence).replaceAll("//", "/");
            String str = "?";
            if (replace.contains(str)) {
                String substring = replace.substring(replace.indexOf(str) + 1);
                replace = replace.substring(0, replace.indexOf(str));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(replace);
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateRecordsRequest.getDeviceId() != null) {
                    jsonWriter.name(DataRecordKey.DEVICE_AGENT).value(updateRecordsRequest.getDeviceId());
                }
                ListWithAutoConstructFlag listWithAutoConstructFlag = (ListWithAutoConstructFlag) updateRecordsRequest.getRecordPatches();
                if (!(listWithAutoConstructFlag == null || (listWithAutoConstructFlag.isAutoConstruct() && listWithAutoConstructFlag.isEmpty()))) {
                    jsonWriter.name("RecordPatches");
                    jsonWriter.beginArray();
                    Iterator it = listWithAutoConstructFlag.iterator();
                    while (it.hasNext()) {
                        RecordPatch recordPatch = (RecordPatch) it.next();
                        if (recordPatch != null) {
                            jsonWriter.beginObject();
                            if (recordPatch.getOp() != null) {
                                jsonWriter.name("Op").value(recordPatch.getOp());
                            }
                            if (recordPatch.getKey() != null) {
                                jsonWriter.name("Key").value(recordPatch.getKey());
                            }
                            if (recordPatch.getValue() != null) {
                                jsonWriter.name("Value").value(recordPatch.getValue());
                            }
                            if (recordPatch.getSyncCount() != null) {
                                jsonWriter.name("SyncCount").value(recordPatch.getSyncCount());
                            }
                            if (recordPatch.getDeviceLastModifiedDate() != null) {
                                jsonWriter.name("DeviceLastModifiedDate").value(recordPatch.getDeviceLastModifiedDate());
                            }
                            jsonWriter.endObject();
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateRecordsRequest.getSyncSessionToken() != null) {
                    jsonWriter.name("SyncSessionToken").value(updateRecordsRequest.getSyncSessionToken());
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateRecordsRequest = stringWriter.toString();
                byte[] bytes = updateRecordsRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateRecordsRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
                return defaultRequest;
            } catch (UpdateRecordsRequest updateRecordsRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateRecordsRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateRecordsRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(...)");
        }
    }
}
