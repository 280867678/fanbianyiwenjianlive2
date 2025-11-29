package org.eclipse.jetty.client;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20597h;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.eclipse.jetty.client.f */
/* loaded from: classes.dex */
public class C20495f extends C20494e {
    private int _bufferSize = 4096;
    private String _encoding = "utf-8";
    private File _fileForUpload;
    private ByteArrayOutputStream _responseContent;

    public C20495f() {
        super(false);
    }

    public C20495f(boolean z) {
        super(z);
    }

    public synchronized String getResponseContent() throws UnsupportedEncodingException {
        if (this._responseContent == null) {
            return null;
        }
        return this._responseContent.toString(this._encoding);
    }

    public synchronized byte[] getResponseContentBytes() {
        if (this._responseContent == null) {
            return null;
        }
        return this._responseContent.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20494e, org.eclipse.jetty.client.C20504k
    public synchronized void onResponseStatus(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        if (this._responseContent != null) {
            this._responseContent.reset();
        }
        super.onResponseStatus(eVar, i, eVar2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20494e, org.eclipse.jetty.client.C20504k
    public synchronized void onResponseHeader(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
        String a;
        int indexOf;
        super.onResponseHeader(eVar, eVar2);
        int d = C20552k.f63577bt.m5423d(eVar);
        if (d == 12) {
            this._bufferSize = C20597h.m5417a(eVar2);
        } else if (d == 16 && (indexOf = (a = C20975u.m2973a(eVar2.toString())).indexOf("charset=")) > 0) {
            this._encoding = a.substring(indexOf + 8);
            int indexOf2 = this._encoding.indexOf(59);
            if (indexOf2 > 0) {
                this._encoding = this._encoding.substring(0, indexOf2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20504k
    public synchronized void onResponseContent(AbstractC20592e eVar) throws IOException {
        super.onResponseContent(eVar);
        if (this._responseContent == null) {
            this._responseContent = new ByteArrayOutputStream(this._bufferSize);
        }
        eVar.mo5406a(this._responseContent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20504k
    public synchronized void onRetry() throws IOException {
        if (this._fileForUpload != null) {
            setRequestContent(null);
            setRequestContentSource(getInputStream());
        } else {
            super.onRetry();
        }
    }

    private synchronized InputStream getInputStream() throws IOException {
        return new FileInputStream(this._fileForUpload);
    }

    public synchronized File getFileForUpload() {
        return this._fileForUpload;
    }

    public synchronized void setFileForUpload(File file) throws IOException {
        this._fileForUpload = file;
        setRequestContentSource(getInputStream());
    }
}
