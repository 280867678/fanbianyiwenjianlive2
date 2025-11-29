package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.ListNextBatchOfVersionsRequest */
/* loaded from: classes2.dex */
public class ListNextBatchOfVersionsRequest extends AmazonWebServiceRequest implements Serializable {
    private VersionListing previousVersionListing;

    public ListNextBatchOfVersionsRequest(VersionListing versionListing) {
        setPreviousVersionListing(versionListing);
    }

    public VersionListing getPreviousVersionListing() {
        return this.previousVersionListing;
    }

    public void setPreviousVersionListing(VersionListing versionListing) {
        if (versionListing != null) {
            this.previousVersionListing = versionListing;
            return;
        }
        throw new IllegalArgumentException("The parameter previousVersionListing must be specified.");
    }

    public ListNextBatchOfVersionsRequest withPreviousVersionListing(VersionListing versionListing) {
        setPreviousVersionListing(versionListing);
        return this;
    }

    public ListVersionsRequest toListVersionsRequest() {
        return new ListVersionsRequest(this.previousVersionListing.m62394c(), this.previousVersionListing.m62392d(), this.previousVersionListing.m62382i(), this.previousVersionListing.m62381j(), this.previousVersionListing.m62384h(), Integer.valueOf(this.previousVersionListing.m62386g())).m62736l(this.previousVersionListing.m62379l());
    }
}
