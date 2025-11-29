package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amazonaws.services.s3.model.PutInstructionFileRequest */
/* loaded from: classes2.dex */
public final class PutInstructionFileRequest extends AmazonWebServiceRequest implements EncryptionMaterialsFactory, MaterialsDescriptionProvider {

    /* renamed from: a */
    private final S3ObjectId f8741a;

    /* renamed from: b */
    private final EncryptionMaterials f8742b;

    /* renamed from: c */
    private final Map<String, String> f8743c;

    /* renamed from: d */
    private final String f8744d;

    /* renamed from: e */
    private CannedAccessControlList f8745e;

    /* renamed from: f */
    private AccessControlList f8746f;

    /* renamed from: g */
    private String f8747g;

    /* renamed from: h */
    private String f8748h;

    public PutInstructionFileRequest(S3ObjectId s3ObjectId, Map<String, String> map, String str) {
        Map<String, String> map2;
        if (s3ObjectId == null || (s3ObjectId instanceof InstructionFileId)) {
            throw new IllegalArgumentException("Invalid s3 object id");
        } else if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("suffix must be specified");
        } else {
            this.f8741a = s3ObjectId;
            if (map == null) {
                map2 = Collections.EMPTY_MAP;
            } else {
                map2 = Collections.unmodifiableMap(new HashMap(map));
            }
            this.f8743c = map2;
            this.f8744d = str;
            this.f8742b = null;
        }
    }

    public PutInstructionFileRequest(S3ObjectId s3ObjectId, EncryptionMaterials encryptionMaterials, String str) {
        if (s3ObjectId == null || (s3ObjectId instanceof InstructionFileId)) {
            throw new IllegalArgumentException("Invalid s3 object id");
        } else if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("suffix must be specified");
        } else if (encryptionMaterials != null) {
            this.f8741a = s3ObjectId;
            this.f8744d = str;
            this.f8742b = encryptionMaterials;
            this.f8743c = null;
        } else {
            throw new IllegalArgumentException("encryption materials must be specified");
        }
    }

    /* renamed from: b */
    public S3ObjectId m62633b() {
        return this.f8741a;
    }

    @Override // com.amazonaws.services.p092s3.model.MaterialsDescriptionProvider
    public Map<String, String> getMaterialsDescription() {
        Map<String, String> map = this.f8743c;
        return map == null ? this.f8742b.getMaterialsDescription() : map;
    }

    @Override // com.amazonaws.services.p092s3.model.EncryptionMaterialsFactory
    /* renamed from: a */
    public EncryptionMaterials mo62639a() {
        return this.f8742b;
    }

    /* renamed from: c */
    public String m62628c() {
        return this.f8744d;
    }

    /* renamed from: d */
    public CannedAccessControlList m62626d() {
        return this.f8745e;
    }

    /* renamed from: a */
    public void m62637a(CannedAccessControlList cannedAccessControlList) {
        this.f8745e = cannedAccessControlList;
    }

    /* renamed from: b */
    public PutInstructionFileRequest m62631b(CannedAccessControlList cannedAccessControlList) {
        m62637a(cannedAccessControlList);
        return this;
    }

    /* renamed from: e */
    public AccessControlList m62624e() {
        return this.f8746f;
    }

    /* renamed from: a */
    public void m62638a(AccessControlList accessControlList) {
        this.f8746f = accessControlList;
    }

    /* renamed from: b */
    public PutInstructionFileRequest m62632b(AccessControlList accessControlList) {
        m62638a(accessControlList);
        return this;
    }

    /* renamed from: f */
    public String m62623f() {
        return this.f8747g;
    }

    /* renamed from: a */
    public void m62634a(String str) {
        this.f8747g = str;
    }

    /* renamed from: b */
    public PutInstructionFileRequest m62629b(String str) {
        this.f8747g = str;
        return this;
    }

    /* renamed from: g */
    public String m62622g() {
        return this.f8748h;
    }

    /* renamed from: c */
    public void m62627c(String str) {
        this.f8748h = str;
    }

    /* renamed from: d */
    public PutInstructionFileRequest m62625d(String str) {
        m62627c(str);
        return this;
    }

    /* renamed from: a */
    public void m62635a(StorageClass storageClass) {
        this.f8748h = storageClass.toString();
    }

    /* renamed from: b */
    public PutInstructionFileRequest m62630b(StorageClass storageClass) {
        m62635a(storageClass);
        return this;
    }

    /* renamed from: a */
    public PutObjectRequest m62636a(S3Object s3Object) {
        if (!s3Object.getBucketName().equals(this.f8741a.getBucket()) || !s3Object.getKey().equals(this.f8741a.getKey())) {
            throw new IllegalArgumentException("s3Object passed inconsistent with the instruction file being created");
        }
        InstructionFileId instructionFileId = this.f8741a.instructionFileId(this.f8744d);
        return (PutObjectRequest) new PutObjectRequest(instructionFileId.getBucket(), instructionFileId.getKey(), this.f8747g).withAccessControlList(this.f8746f).withCannedAcl(this.f8745e).withStorageClass(this.f8748h).withGeneralProgressListener(getGeneralProgressListener()).withRequestMetricCollector(getRequestMetricCollector());
    }
}
