package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.services.s3.model.ResponseHeaderOverrides;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.JsonUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

@Deprecated
public abstract class PersistableTransfer {
    public abstract String serialize();

    public final void serialize(OutputStream outputStream) throws IOException {
        outputStream.write(serialize().getBytes(StringUtils.UTF8));
        outputStream.flush();
    }

    public static <T extends PersistableTransfer> T deserializeFrom(InputStream inputStream) {
        AwsJsonReader jsonReader = JsonUtils.getJsonReader(new BufferedReader(new InputStreamReader(inputStream, StringUtils.UTF8)));
        try {
            jsonReader.beginObject();
            String str = null;
            long j = -1;
            long j2 = j;
            String str2 = null;
            String str3 = str2;
            String str4 = str3;
            String str5 = str4;
            String str6 = str5;
            long[] jArr = str6;
            ResponseHeaderOverrides responseHeaderOverrides = jArr;
            boolean z = false;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName.equals("pauseType")) {
                    str = jsonReader.nextString();
                } else if (nextName.equals("bucketName")) {
                    str4 = jsonReader.nextString();
                } else if (nextName.equals("key")) {
                    str5 = jsonReader.nextString();
                } else if (nextName.equals("file")) {
                    str2 = jsonReader.nextString();
                } else if (nextName.equals("multipartUploadId")) {
                    str3 = jsonReader.nextString();
                } else if (nextName.equals("partSize")) {
                    j = Long.parseLong(jsonReader.nextString());
                } else if (nextName.equals("mutlipartUploadThreshold")) {
                    j2 = Long.parseLong(jsonReader.nextString());
                } else if (nextName.equals("versionId")) {
                    str6 = jsonReader.nextString();
                } else if (nextName.equals("range")) {
                    jsonReader.beginArray();
                    long[] jArr2 = new long[]{Long.parseLong(jsonReader.nextString()), Long.parseLong(jsonReader.nextString())};
                    jsonReader.endArray();
                    jArr = jArr2;
                } else if (nextName.equals("responseHeaders")) {
                    ResponseHeaderOverrides responseHeaderOverrides2 = new ResponseHeaderOverrides();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        nextName = jsonReader.nextName();
                        if (nextName.equals(CMSAttributeTableGenerator.CONTENT_TYPE)) {
                            responseHeaderOverrides2.setContentType(jsonReader.nextString());
                        } else if (nextName.equals("contentLanguage")) {
                            responseHeaderOverrides2.setContentLanguage(jsonReader.nextString());
                        } else if (nextName.equals("expires")) {
                            responseHeaderOverrides2.setExpires(jsonReader.nextString());
                        } else if (nextName.equals("cacheControl")) {
                            responseHeaderOverrides2.setCacheControl(jsonReader.nextString());
                        } else if (nextName.equals("contentDisposition")) {
                            responseHeaderOverrides2.setContentDisposition(jsonReader.nextString());
                        } else if (nextName.equals("contentEncoding")) {
                            responseHeaderOverrides2.setContentEncoding(jsonReader.nextString());
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    responseHeaderOverrides = responseHeaderOverrides2;
                } else if (nextName.equals("isRequesterPays")) {
                    z = Boolean.parseBoolean(jsonReader.nextString());
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if ("download".equals(str)) {
                return new PersistableDownload(str4, str5, str6, jArr, responseHeaderOverrides, z, str2);
            }
            if ("upload".equals(str)) {
                return new PersistableUpload(str4, str5, str2, str3, j, j2);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported paused transfer type: ");
            stringBuilder.append(str);
            throw new UnsupportedOperationException(stringBuilder.toString());
        } catch (Throwable e) {
            throw new IllegalStateException(e);
        }
    }

    public static <T extends com.amazonaws.mobileconnectors.s3.transfermanager.PersistableTransfer> T deserializeFrom(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r2 != 0) goto L_0x0004;
    L_0x0002:
        r2 = 0;
        return r2;
    L_0x0004:
        r0 = new java.io.ByteArrayInputStream;
        r1 = com.amazonaws.util.StringUtils.UTF8;
        r2 = r2.getBytes(r1);
        r0.<init>(r2);
        r2 = deserializeFrom(r0);	 Catch:{ all -> 0x0017 }
        r0.close();	 Catch:{ IOException -> 0x0016 }
    L_0x0016:
        return r2;
    L_0x0017:
        r2 = move-exception;
        r0.close();	 Catch:{ IOException -> 0x001b }
    L_0x001b:
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transfermanager.PersistableTransfer.deserializeFrom(java.lang.String):T");
    }
}
