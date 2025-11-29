package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.model.DeleteObjectsResult.DeletedObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class MultiObjectDeleteException extends AmazonS3Exception {
    private static final long serialVersionUID = -2004213552302446866L;
    private final List<DeletedObject> deletedObjects = new ArrayList();
    private final List<MultiObjectDeleteException$DeleteError> errors = new ArrayList();

    public MultiObjectDeleteException(Collection<MultiObjectDeleteException$DeleteError> collection, Collection<DeletedObject> collection2) {
        super("One or more objects could not be deleted");
        this.deletedObjects.addAll(collection2);
        this.errors.addAll(collection);
    }

    public String getErrorCode() {
        return super.getErrorCode();
    }

    public List<DeletedObject> getDeletedObjects() {
        return this.deletedObjects;
    }

    public List<MultiObjectDeleteException$DeleteError> getErrors() {
        return this.errors;
    }
}
