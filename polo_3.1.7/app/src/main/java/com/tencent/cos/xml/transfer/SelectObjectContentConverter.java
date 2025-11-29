package com.tencent.cos.xml.transfer;

import android.text.TextUtils;
import com.tencent.cos.xml.listener.SelectObjectContentListener;
import com.tencent.cos.xml.model.object.SelectObjectContentResult;
import com.tencent.cos.xml.model.tag.eventstreaming.MessageDecoder;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.http.ResponseBodyConverter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public class SelectObjectContentConverter<T> extends ResponseBodyConverter<T> {
    public SelectObjectContentListener contentListener;
    public String localPath;
    public MessageDecoder messageDecoder = new MessageDecoder();
    public SelectObjectContentResult selectObjectContentResult;

    public SelectObjectContentConverter(SelectObjectContentResult selectObjectContentResult, String str) {
        this.selectObjectContentResult = selectObjectContentResult;
        this.localPath = str;
    }

    private void closeFileOutputStream(FileOutputStream fileOutputStream) throws QCloudClientException {
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
                throw new QCloudClientException(e2);
            }
        }
    }

    private FileOutputStream newFileOutputStream(String str) throws QCloudClientException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            if (file.createNewFile()) {
                return new FileOutputStream(file);
            }
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            throw new QCloudClientException(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0017 A[Catch: IOException -> 0x0047, TryCatch #0 {IOException -> 0x0047, blocks: (B:3:0x0011, B:5:0x0017, B:7:0x0020, B:8:0x0023, B:9:0x0027, B:11:0x002d, B:13:0x003b, B:14:0x0041), top: B:20:0x0011 }] */
    @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public T convert(com.tencent.qcloud.core.http.HttpResponse<T> r6) throws com.tencent.qcloud.core.common.QCloudClientException, com.tencent.qcloud.core.common.QCloudServiceException {
        /*
            r5 = this;
            com.tencent.qcloud.core.http.HttpResponse.checkResponseSuccessful(r6)
            java.io.InputStream r6 = r6.byteStream()
            r0 = 256(0x100, float:3.59E-43)
            byte[] r0 = new byte[r0]
            java.lang.String r1 = r5.localPath
            java.io.FileOutputStream r1 = r5.newFileOutputStream(r1)
        L_0x0011:
            int r2 = r6.read(r0)     // Catch: IOException -> 0x0047
            if (r2 <= 0) goto L_0x0041
            com.tencent.cos.xml.model.tag.eventstreaming.MessageDecoder r3 = r5.messageDecoder     // Catch: IOException -> 0x0047
            r4 = 0
            java.util.List r3 = r3.feed(r0, r4, r2)     // Catch: IOException -> 0x0047
            if (r1 == 0) goto L_0x0023
            r1.write(r0, r4, r2)     // Catch: IOException -> 0x0047
        L_0x0023:
            java.util.Iterator r2 = r3.iterator()     // Catch: IOException -> 0x0047
        L_0x0027:
            boolean r3 = r2.hasNext()     // Catch: IOException -> 0x0047
            if (r3 == 0) goto L_0x0011
            java.lang.Object r3 = r2.next()     // Catch: IOException -> 0x0047
            com.tencent.cos.xml.model.tag.eventstreaming.Message r3 = (com.tencent.cos.xml.model.tag.eventstreaming.Message) r3     // Catch: IOException -> 0x0047
            com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEvent r3 = com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEventUnmarshaller.unmarshalMessage(r3)     // Catch: IOException -> 0x0047
            com.tencent.cos.xml.listener.SelectObjectContentListener r4 = r5.contentListener     // Catch: IOException -> 0x0047
            if (r4 == 0) goto L_0x0027
            com.tencent.cos.xml.listener.SelectObjectContentListener r4 = r5.contentListener     // Catch: IOException -> 0x0047
            r4.onProcess(r3)     // Catch: IOException -> 0x0047
            goto L_0x0027
        L_0x0041:
            r5.closeFileOutputStream(r1)     // Catch: IOException -> 0x0047
            com.tencent.cos.xml.model.object.SelectObjectContentResult r6 = r5.selectObjectContentResult
            return r6
        L_0x0047:
            r6 = move-exception
            r6.printStackTrace()
            com.tencent.qcloud.core.common.QCloudClientException r0 = new com.tencent.qcloud.core.common.QCloudClientException
            r0.<init>(r6)
            goto L_0x0052
        L_0x0051:
            throw r0
        L_0x0052:
            goto L_0x0051
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cos.xml.transfer.SelectObjectContentConverter.convert(com.tencent.qcloud.core.http.HttpResponse):java.lang.Object");
    }

    public void setContentListener(SelectObjectContentListener selectObjectContentListener) {
        this.contentListener = selectObjectContentListener;
    }
}
