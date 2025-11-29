package com.tencent.cos.xml.transfer;

import android.text.TextUtils;
import com.tencent.cos.xml.listener.SelectObjectContentListener;
import com.tencent.cos.xml.model.object.SelectObjectContentResult;
import com.tencent.cos.xml.model.tag.eventstreaming.Message;
import com.tencent.cos.xml.model.tag.eventstreaming.MessageDecoder;
import com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEvent;
import com.tencent.cos.xml.model.tag.eventstreaming.SelectObjectContentEventUnmarshaller;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpResponse;
import com.tencent.qcloud.core.http.ResponseBodyConverter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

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
            } catch (IOException e) {
                e.printStackTrace();
                throw new QCloudClientException(e);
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
        } catch (IOException e) {
            e.printStackTrace();
            throw new QCloudClientException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0017 A[Catch: IOException -> 0x0047, TryCatch #0 {IOException -> 0x0047, blocks: (B:3:0x0011, B:5:0x0017, B:7:0x0020, B:8:0x0023, B:9:0x0027, B:11:0x002d, B:13:0x003b, B:14:0x0041), top: B:20:0x0011 }] */
    @Override // com.tencent.qcloud.core.http.ResponseBodyConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T convert(HttpResponse<T> httpResponse) throws QCloudClientException, QCloudServiceException {
        HttpResponse.checkResponseSuccessful(httpResponse);
        InputStream byteStream = httpResponse.byteStream();
        byte[] bArr = new byte[256];
        FileOutputStream newFileOutputStream = newFileOutputStream(this.localPath);
        while (true) {
            try {
                int read = byteStream.read(bArr);
                if (read <= 0) {
                    List<Message> feed = this.messageDecoder.feed(bArr, 0, read);
                    if (newFileOutputStream != null) {
                        newFileOutputStream.write(bArr, 0, read);
                    }
                    Iterator<Message> it = feed.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            SelectObjectContentEvent unmarshalMessage = SelectObjectContentEventUnmarshaller.unmarshalMessage(it.next());
                            if (this.contentListener != null) {
                                this.contentListener.onProcess(unmarshalMessage);
                            }
                        }
                    }
                    int read2 = byteStream.read(bArr);
                    if (read2 <= 0) {
                        closeFileOutputStream(newFileOutputStream);
                        return (T) this.selectObjectContentResult;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                throw new QCloudClientException(e);
            }
        }
    }

    public void setContentListener(SelectObjectContentListener selectObjectContentListener) {
        this.contentListener = selectObjectContentListener;
    }
}
