package com.amazonaws.services.s3.model;

import java.io.Serializable;

/* loaded from: classes.dex */
public class DeleteObjectsResult$DeletedObject implements Serializable {
    private boolean deleteMarker;
    private String deleteMarkerVersionId;
    private String key;
    private String versionId;

    public String getDeleteMarkerVersionId() {
        return this.deleteMarkerVersionId;
    }

    public String getKey() {
        return this.key;
    }

    public String getVersionId() {
        return this.versionId;
    }

    public boolean isDeleteMarker() {
        return this.deleteMarker;
    }

    public void setDeleteMarker(boolean z) {
        this.deleteMarker = z;
    }

    public void setDeleteMarkerVersionId(String str) {
        this.deleteMarkerVersionId = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setVersionId(String str) {
        this.versionId = str;
    }
}
