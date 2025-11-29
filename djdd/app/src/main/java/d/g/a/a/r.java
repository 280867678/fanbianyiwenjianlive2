package d.g.a.a;

import android.util.Log;
import com.heytap.mcssdk.n.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.methods.HttpUriRequest;

/* compiled from: RangeFileAsyncHttpResponseHandler.java */
/* loaded from: classes.dex */
public abstract class r extends j {
    private static final String t = "RangeFileAsyncHttpResponseHandler";
    private long r = 0;
    private boolean s = false;

    public r(File file) {
        super(file);
    }

    @Override // d.g.a.a.c, d.g.a.a.u
    public void a(HttpResponse httpResponse) throws IOException {
        if (!Thread.currentThread().isInterrupted()) {
            StatusLine statusLine = httpResponse.getStatusLine();
            if (statusLine.getStatusCode() == 416) {
                if (!Thread.currentThread().isInterrupted()) {
                    a(statusLine.getStatusCode(), httpResponse.getAllHeaders(), (byte[]) null);
                }
            } else if (statusLine.getStatusCode() >= 300) {
                if (!Thread.currentThread().isInterrupted()) {
                    a(statusLine.getStatusCode(), httpResponse.getAllHeaders(), (byte[]) null, (Throwable) new HttpResponseException(statusLine.getStatusCode(), statusLine.getReasonPhrase()));
                }
            } else if (!Thread.currentThread().isInterrupted()) {
                Header firstHeader = httpResponse.getFirstHeader("Content-Range");
                if (firstHeader == null) {
                    this.s = false;
                    this.r = 0L;
                } else {
                    Log.v(t, "Content-Range: " + firstHeader.getValue());
                }
                a(statusLine.getStatusCode(), httpResponse.getAllHeaders(), a(httpResponse.getEntity()));
            }
        }
    }

    @Override // d.g.a.a.j, d.g.a.a.c
    protected byte[] a(HttpEntity httpEntity) throws IOException {
        int read;
        if (httpEntity == null) {
            return null;
        }
        InputStream content = httpEntity.getContent();
        long contentLength = httpEntity.getContentLength() + this.r;
        FileOutputStream fileOutputStream = new FileOutputStream(l(), this.s);
        if (content == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[d.MESSAGE_BASE];
            while (this.r < contentLength && (read = content.read(bArr)) != -1 && !Thread.currentThread().isInterrupted()) {
                this.r += read;
                fileOutputStream.write(bArr, 0, read);
                a((int) this.r, (int) contentLength);
            }
            return null;
        } finally {
            content.close();
            fileOutputStream.flush();
            fileOutputStream.close();
        }
    }

    public void a(HttpUriRequest httpUriRequest) {
        if (this.o.exists() && this.o.canWrite()) {
            this.r = this.o.length();
        }
        if (this.r > 0) {
            this.s = true;
            httpUriRequest.setHeader("Range", "bytes=" + this.r + "-");
        }
    }
}
