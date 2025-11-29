package javax.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

public class ServletResponseWrapper implements ServletResponse {
    private ServletResponse response;

    public ServletResponseWrapper(ServletResponse servletResponse) {
        if (servletResponse != null) {
            this.response = servletResponse;
            return;
        }
        throw new IllegalArgumentException("Response cannot be null");
    }

    public ServletResponse getResponse() {
        return this.response;
    }

    public void setResponse(ServletResponse servletResponse) {
        if (servletResponse != null) {
            this.response = servletResponse;
            return;
        }
        throw new IllegalArgumentException("Response cannot be null");
    }

    public void setCharacterEncoding(String str) {
        this.response.setCharacterEncoding(str);
    }

    public String getCharacterEncoding() {
        return this.response.getCharacterEncoding();
    }

    public ServletOutputStream getOutputStream() throws IOException {
        return this.response.getOutputStream();
    }

    public PrintWriter getWriter() throws IOException {
        return this.response.getWriter();
    }

    public void setContentLength(int i) {
        this.response.setContentLength(i);
    }

    public void setContentType(String str) {
        this.response.setContentType(str);
    }

    public String getContentType() {
        return this.response.getContentType();
    }

    public void setBufferSize(int i) {
        this.response.setBufferSize(i);
    }

    public int getBufferSize() {
        return this.response.getBufferSize();
    }

    public void flushBuffer() throws IOException {
        this.response.flushBuffer();
    }

    public boolean isCommitted() {
        return this.response.isCommitted();
    }

    public void reset() {
        this.response.reset();
    }

    public void resetBuffer() {
        this.response.resetBuffer();
    }

    public void setLocale(Locale locale) {
        this.response.setLocale(locale);
    }

    public Locale getLocale() {
        return this.response.getLocale();
    }

    public boolean isWrapperFor(ServletResponse servletResponse) {
        ServletResponse servletResponse2 = this.response;
        if (servletResponse2 == servletResponse) {
            return true;
        }
        return servletResponse2 instanceof ServletResponseWrapper ? ((ServletResponseWrapper) servletResponse2).isWrapperFor(servletResponse) : null;
    }

    public boolean isWrapperFor(Class cls) {
        Class cls2 = ServletResponse.class;
        if (!cls2.isAssignableFrom(cls)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Given class ");
            stringBuilder.append(cls.getName());
            stringBuilder.append(" not a subinterface of ");
            stringBuilder.append(cls2.getName());
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (cls.isAssignableFrom(this.response.getClass())) {
            return true;
        } else {
            ServletResponse servletResponse = this.response;
            return servletResponse instanceof ServletResponseWrapper ? ((ServletResponseWrapper) servletResponse).isWrapperFor(cls) : null;
        }
    }
}
