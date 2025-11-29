package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.amazonaws.util.json.JsonUtils;
import java.io.IOException;
import java.io.StringWriter;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.PersistableUpload */
/* loaded from: classes2.dex */
public final class PersistableUpload extends PersistableTransfer {

    /* renamed from: a */
    static final String f7375a = "upload";

    /* renamed from: b */
    private final String f7376b;

    /* renamed from: c */
    private final String f7377c;

    /* renamed from: d */
    private final String f7378d;

    /* renamed from: e */
    private final String f7379e;

    /* renamed from: f */
    private final String f7380f;

    /* renamed from: g */
    private final long f7381g;

    /* renamed from: h */
    private final long f7382h;

    /* renamed from: g */
    String m64964g() {
        return f7375a;
    }

    @Deprecated
    public PersistableUpload() {
        this(null, null, null, null, -1L, -1L);
    }

    public PersistableUpload(String str, String str2, String str3, String str4, long j, long j2) {
        this.f7376b = f7375a;
        this.f7377c = str;
        this.f7378d = str2;
        this.f7379e = str3;
        this.f7380f = str4;
        this.f7381g = j;
        this.f7382h = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m64970a() {
        return this.f7377c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m64969b() {
        return this.f7378d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m64968c() {
        return this.f7380f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public long m64967d() {
        return this.f7381g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public long m64966e() {
        return this.f7382h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public String m64965f() {
        return this.f7379e;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.PersistableTransfer
    /* renamed from: i */
    public String mo64963i() {
        StringWriter stringWriter = new StringWriter();
        try {
            JsonUtils.m61772a(stringWriter).mo61780c().mo61786a("pauseType").mo61781b(f7375a).mo61786a("bucketName").mo61781b(this.f7377c).mo61786a(TransferTable.f7663g).mo61781b(this.f7378d).mo61786a("file").mo61781b(this.f7379e).mo61786a("multipartUploadId").mo61781b(this.f7380f).mo61786a("partSize").mo61788a(this.f7381g).mo61786a("mutlipartUploadThreshold").mo61788a(this.f7382h).mo61779d().mo61776g();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
