package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class PartListing implements S3RequesterChargedResult {
    private List<PartSummary> a;

    public void a(int i) {
        Integer.valueOf(i);
    }

    public void a(Owner owner) {
    }

    public void a(String str) {
    }

    public void a(boolean z) {
    }

    public void b(int i) {
        Integer.valueOf(i);
    }

    public void b(Owner owner) {
    }

    public void b(String str) {
    }

    public void c(int i) {
        Integer.valueOf(i);
    }

    public void c(String str) {
    }

    public void d(String str) {
    }

    public void e(String str) {
    }

    @Override // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    public List<PartSummary> a() {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        return this.a;
    }
}
