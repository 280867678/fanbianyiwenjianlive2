package com.amazonaws.services.p010s3.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.MultiObjectDeleteException */
/* loaded from: classes.dex */
public class MultiObjectDeleteException extends AmazonS3Exception {
    public static final long serialVersionUID = -2004213552302446866L;
    public final List<Object> errors = new ArrayList();
    public final List<Object> deletedObjects = new ArrayList();

    public MultiObjectDeleteException(Collection<Object> collection, Collection<Object> collection2) {
        super("One or more objects could not be deleted");
        this.deletedObjects.addAll(collection2);
        this.errors.addAll(collection);
    }

    public List<Object> getDeletedObjects() {
        return this.deletedObjects;
    }

    @Override // com.amazonaws.AmazonServiceException
    public String getErrorCode() {
        return super.getErrorCode();
    }

    public List<Object> getErrors() {
        return this.errors;
    }
}
