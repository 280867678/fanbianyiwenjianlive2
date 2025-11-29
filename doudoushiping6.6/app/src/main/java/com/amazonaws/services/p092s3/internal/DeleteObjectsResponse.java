package com.amazonaws.services.p092s3.internal;

import com.amazonaws.services.p092s3.model.DeleteObjectsResult;
import com.amazonaws.services.p092s3.model.MultiObjectDeleteException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.internal.DeleteObjectsResponse */
/* loaded from: classes2.dex */
public class DeleteObjectsResponse implements S3RequesterChargedResult {

    /* renamed from: a */
    private List<DeleteObjectsResult.DeletedObject> f8374a;

    /* renamed from: b */
    private List<MultiObjectDeleteException.DeleteError> f8375b;

    /* renamed from: c */
    private boolean f8376c;

    public DeleteObjectsResponse() {
        this(new ArrayList(), new ArrayList());
    }

    public DeleteObjectsResponse(List<DeleteObjectsResult.DeletedObject> list, List<MultiObjectDeleteException.DeleteError> list2) {
        this.f8374a = list;
        this.f8375b = list2;
    }

    /* renamed from: a */
    public List<DeleteObjectsResult.DeletedObject> m63326a() {
        return this.f8374a;
    }

    /* renamed from: a */
    public void m63325a(List<DeleteObjectsResult.DeletedObject> list) {
        this.f8374a = list;
    }

    /* renamed from: b */
    public List<MultiObjectDeleteException.DeleteError> m63324b() {
        return this.f8375b;
    }

    /* renamed from: b */
    public void m63323b(List<MultiObjectDeleteException.DeleteError> list) {
        this.f8375b = list;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
        return this.f8376c;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.f8376c = z;
    }
}
