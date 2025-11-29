package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.amazonaws.services.p092s3.model.ResponseHeaderOverrides;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.JsonUtils;
import com.one.cucumber.utils.C10723w;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.PersistableTransfer */
/* loaded from: classes2.dex */
public abstract class PersistableTransfer {
    /* renamed from: i */
    public abstract String mo64963i();

    /* renamed from: a */
    public final void m64972a(OutputStream outputStream) throws IOException {
        outputStream.write(mo64963i().getBytes(StringUtils.f9201a));
        outputStream.flush();
    }

    /* renamed from: a */
    public static <T extends PersistableTransfer> T m64973a(InputStream inputStream) {
        AwsJsonReader a = JsonUtils.m61773a(new BufferedReader(new InputStreamReader(inputStream, StringUtils.f9201a)));
        try {
            a.mo61801c();
            long j = -1;
            String str = null;
            long j2 = -1;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            long[] jArr = null;
            ResponseHeaderOverrides responseHeaderOverrides = null;
            boolean z = false;
            while (a.mo61798f()) {
                String g = a.mo61797g();
                if (g.equals("pauseType")) {
                    str = a.mo61796h();
                } else if (g.equals("bucketName")) {
                    str4 = a.mo61796h();
                } else if (g.equals(TransferTable.f7663g)) {
                    str5 = a.mo61796h();
                } else if (g.equals("file")) {
                    str2 = a.mo61796h();
                } else if (g.equals("multipartUploadId")) {
                    str3 = a.mo61796h();
                } else if (g.equals("partSize")) {
                    j = Long.parseLong(a.mo61796h());
                } else if (g.equals("mutlipartUploadThreshold")) {
                    j2 = Long.parseLong(a.mo61796h());
                } else if (g.equals("versionId")) {
                    str6 = a.mo61796h();
                } else if (g.equals("range")) {
                    a.mo61804a();
                    long[] jArr2 = {Long.parseLong(a.mo61796h()), Long.parseLong(a.mo61796h())};
                    a.mo61802b();
                    jArr = jArr2;
                } else if (g.equals("responseHeaders")) {
                    ResponseHeaderOverrides responseHeaderOverrides2 = new ResponseHeaderOverrides();
                    a.mo61801c();
                    while (a.mo61798f()) {
                        String g2 = a.mo61797g();
                        if (g2.equals("contentType")) {
                            responseHeaderOverrides2.m62577a(a.mo61796h());
                        } else if (g2.equals("contentLanguage")) {
                            responseHeaderOverrides2.m62573c(a.mo61796h());
                        } else if (g2.equals("expires")) {
                            responseHeaderOverrides2.m62569e(a.mo61796h());
                        } else if (g2.equals("cacheControl")) {
                            responseHeaderOverrides2.m62566g(a.mo61796h());
                        } else if (g2.equals("contentDisposition")) {
                            responseHeaderOverrides2.m62564i(a.mo61796h());
                        } else if (g2.equals("contentEncoding")) {
                            responseHeaderOverrides2.m62562k(a.mo61796h());
                        } else {
                            a.mo61794j();
                        }
                    }
                    a.mo61800d();
                    responseHeaderOverrides = responseHeaderOverrides2;
                } else if (g.equals("isRequesterPays")) {
                    z = Boolean.parseBoolean(a.mo61796h());
                } else {
                    a.mo61794j();
                }
            }
            a.mo61800d();
            if (C10723w.f36409h.equals(str)) {
                return new PersistableDownload(str4, str5, str6, jArr, responseHeaderOverrides, z, str2);
            }
            if ("upload".equals(str)) {
                return new PersistableUpload(str4, str5, str2, str3, j, j2);
            }
            throw new UnsupportedOperationException("Unsupported paused transfer type: " + str);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public static <T extends PersistableTransfer> T m64971a(String str) {
        if (str == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes(StringUtils.f9201a));
        try {
            return (T) m64973a(byteArrayInputStream);
        } finally {
            try {
                byteArrayInputStream.close();
            } catch (IOException unused) {
            }
        }
    }
}
