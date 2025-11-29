package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.amazonaws.services.p092s3.model.ResponseHeaderOverrides;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.IOException;
import java.io.StringWriter;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.PersistableDownload */
/* loaded from: classes2.dex */
public final class PersistableDownload extends PersistableTransfer {

    /* renamed from: a */
    static final String f7366a = "download";

    /* renamed from: b */
    private final String f7367b;

    /* renamed from: c */
    private final String f7368c;

    /* renamed from: d */
    private final String f7369d;

    /* renamed from: e */
    private final String f7370e;

    /* renamed from: f */
    private final long[] f7371f;

    /* renamed from: g */
    private final ResponseHeaderOverrides f7372g;

    /* renamed from: h */
    private final boolean f7373h;

    /* renamed from: i */
    private final String f7374i;

    /* renamed from: h */
    String m64974h() {
        return "download";
    }

    @Deprecated
    public PersistableDownload() {
        this(null, null, null, null, null, false, null);
    }

    public PersistableDownload(String str, String str2, String str3, long[] jArr, ResponseHeaderOverrides responseHeaderOverrides, boolean z, String str4) {
        this.f7367b = "download";
        this.f7368c = str;
        this.f7369d = str2;
        this.f7370e = str3;
        this.f7371f = jArr == null ? null : (long[]) jArr.clone();
        this.f7372g = responseHeaderOverrides;
        this.f7373h = z;
        this.f7374i = str4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m64981a() {
        return this.f7368c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m64980b() {
        return this.f7369d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m64979c() {
        return this.f7370e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public long[] m64978d() {
        long[] jArr = this.f7371f;
        if (jArr == null) {
            return null;
        }
        return (long[]) jArr.clone();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public ResponseHeaderOverrides m64977e() {
        return this.f7372g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m64976f() {
        return this.f7373h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public String m64975g() {
        return this.f7374i;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.PersistableTransfer
    /* renamed from: i */
    public String mo64963i() {
        StringWriter stringWriter = new StringWriter();
        AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
        try {
            a.mo61780c().mo61786a("pauseType").mo61781b("download").mo61786a("bucketName").mo61781b(this.f7368c).mo61786a(TransferTable.f7663g).mo61781b(this.f7369d).mo61786a("file").mo61781b(this.f7374i).mo61786a("versionId").mo61781b(this.f7370e).mo61786a("isRequesterPays").mo61783a(this.f7373h);
            if (this.f7371f != null) {
                a.mo61786a("range").mo61790a();
                for (long j : this.f7371f) {
                    a.mo61788a(j);
                }
                a.mo61782b();
            }
            if (this.f7372g != null) {
                a.mo61786a("responseHeaders").mo61780c().mo61786a("contentType").mo61781b(this.f7372g.m62578a()).mo61786a("contentLanguage").mo61781b(this.f7372g.m62576b()).mo61786a("expires").mo61781b(this.f7372g.m62574c()).mo61786a("cacheControl").mo61781b(this.f7372g.m62572d()).mo61786a("contentDisposition").mo61781b(this.f7372g.m62570e()).mo61786a("contentEncoding").mo61781b(this.f7372g.m62568f()).mo61779d();
            }
            a.mo61779d().mo61776g();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
