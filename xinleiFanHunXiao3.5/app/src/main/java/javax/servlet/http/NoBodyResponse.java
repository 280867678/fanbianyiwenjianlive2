package javax.servlet.http;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ResourceBundle;
import javax.servlet.ServletOutputStream;

/* loaded from: classes11.dex */
class NoBodyResponse extends HttpServletResponseWrapper {
    private static final ResourceBundle lStrings = ResourceBundle.getBundle("javax.servlet.http.LocalStrings");
    private boolean didSetContentLength;
    private NoBodyOutputStream noBody = new NoBodyOutputStream();
    private boolean usingOutputStream;
    private PrintWriter writer;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NoBodyResponse(HttpServletResponse httpServletResponse) {
        super(httpServletResponse);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setContentLength() {
        if (!this.didSetContentLength) {
            PrintWriter printWriter = this.writer;
            if (printWriter != null) {
                printWriter.flush();
            }
            setContentLength(this.noBody.getContentLength());
        }
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    public void setContentLength(int i) {
        super.setContentLength(i);
        this.didSetContentLength = true;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    public ServletOutputStream getOutputStream() throws IOException {
        if (this.writer == null) {
            this.usingOutputStream = true;
            return this.noBody;
        }
        throw new IllegalStateException(lStrings.getString("err.ise.getOutputStream"));
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    public PrintWriter getWriter() throws UnsupportedEncodingException {
        if (!this.usingOutputStream) {
            if (this.writer == null) {
                this.writer = new PrintWriter(new OutputStreamWriter(this.noBody, getCharacterEncoding()));
            }
            return this.writer;
        }
        throw new IllegalStateException(lStrings.getString("err.ise.getWriter"));
    }
}
