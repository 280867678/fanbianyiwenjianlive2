package com.amazonaws.services.p092s3.model;

import com.amazonaws.services.p092s3.model.DeleteObjectsResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.MultiObjectDeleteException */
/* loaded from: classes2.dex */
public class MultiObjectDeleteException extends AmazonS3Exception {
    private static final long serialVersionUID = -2004213552302446866L;
    private final List<DeleteError> errors = new ArrayList();
    private final List<DeleteObjectsResult.DeletedObject> deletedObjects = new ArrayList();

    public MultiObjectDeleteException(Collection<DeleteError> collection, Collection<DeleteObjectsResult.DeletedObject> collection2) {
        super("One or more objects could not be deleted");
        this.deletedObjects.addAll(collection2);
        this.errors.addAll(collection);
    }

    @Override // com.amazonaws.AmazonServiceException
    public String getErrorCode() {
        return super.getErrorCode();
    }

    public List<DeleteObjectsResult.DeletedObject> getDeletedObjects() {
        return this.deletedObjects;
    }

    public List<DeleteError> getErrors() {
        return this.errors;
    }

    /* renamed from: com.amazonaws.services.s3.model.MultiObjectDeleteException$DeleteError */
    /* loaded from: classes2.dex */
    public static class DeleteError {

        /* renamed from: a */
        private String f8696a;

        /* renamed from: b */
        private String f8697b;

        /* renamed from: c */
        private String f8698c;

        /* renamed from: d */
        private String f8699d;

        /* renamed from: a */
        public String m62729a() {
            return this.f8696a;
        }

        /* renamed from: a */
        public void m62728a(String str) {
            this.f8696a = str;
        }

        /* renamed from: b */
        public String m62727b() {
            return this.f8697b;
        }

        /* renamed from: b */
        public void m62726b(String str) {
            this.f8697b = str;
        }

        /* renamed from: c */
        public String m62725c() {
            return this.f8698c;
        }

        /* renamed from: c */
        public void m62724c(String str) {
            this.f8698c = str;
        }

        /* renamed from: d */
        public String m62723d() {
            return this.f8699d;
        }

        /* renamed from: d */
        public void m62722d(String str) {
            this.f8699d = str;
        }
    }
}
