package p067e.p068a.p089u.p090a.p093f;

import com.amazonaws.services.p010s3.model.ObjectMetadata;
import java.util.Date;
import p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult;
import p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult;
import p067e.p068a.p089u.p090a.p091d.S3VersionResult;
import p067e.p068a.p089u.p090a.p091d.SSEResultBase;

/* renamed from: e.a.u.a.f.j */
/* loaded from: classes.dex */
public class PutObjectResult extends SSEResultBase implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {
    /* renamed from: a */
    public void m10559a(ObjectMetadata objectMetadata) {
    }

    /* renamed from: a */
    public void m10558a(String str) {
    }

    public void setETag(String str) {
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult
    public void setExpirationTime(Date date) {
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult
    public void setExpirationTimeRuleId(String str) {
    }

    @Override // p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    @Override // p067e.p068a.p089u.p090a.p091d.S3VersionResult
    public void setVersionId(String str) {
    }
}
