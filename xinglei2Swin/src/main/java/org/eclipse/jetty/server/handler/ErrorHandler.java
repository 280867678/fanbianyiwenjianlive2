package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import kotlin.text.Typography;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.http.HttpStatus;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.ByteArrayISO8859Writer;

public class ErrorHandler extends AbstractHandler {
    String _cacheControl = "must-revalidate,no-cache,no-store";
    boolean _showMessageInTitle = true;
    boolean _showStacks = true;

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        str = AbstractHttpConnection.getCurrentConnection();
        str.getRequest().setHandled(true);
        request = httpServletRequest.getMethod();
        if (request.equals(HttpMethods.GET) || request.equals(HttpMethods.POST) || request.equals("HEAD") != null) {
            httpServletResponse.setContentType(MimeTypes.TEXT_HTML_8859_1);
            request = this._cacheControl;
            if (request != null) {
                httpServletResponse.setHeader("Cache-Control", request);
            }
            request = new ByteArrayISO8859Writer(4096);
            handleErrorPage(httpServletRequest, request, str.getResponse().getStatus(), str.getResponse().getReason());
            request.flush();
            httpServletResponse.setContentLength(request.size());
            request.writeTo(httpServletResponse.getOutputStream());
            request.destroy();
        }
    }

    protected void handleErrorPage(HttpServletRequest httpServletRequest, Writer writer, int i, String str) throws IOException {
        writeErrorPage(httpServletRequest, writer, i, str, this._showStacks);
    }

    protected void writeErrorPage(HttpServletRequest httpServletRequest, Writer writer, int i, String str, boolean z) throws IOException {
        if (str == null) {
            str = HttpStatus.getMessage(i);
        }
        String str2 = str;
        writer.write("<html>\n<head>\n");
        writeErrorPageHead(httpServletRequest, writer, i, str2);
        writer.write("</head>\n<body>");
        writeErrorPageBody(httpServletRequest, writer, i, str2, z);
        writer.write("\n</body>\n</html>\n");
    }

    protected void writeErrorPageHead(HttpServletRequest httpServletRequest, Writer writer, int i, String str) throws IOException {
        writer.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=ISO-8859-1\"/>\n");
        writer.write("<title>Error ");
        writer.write(Integer.toString(i));
        if (this._showMessageInTitle != null) {
            writer.write(32);
            write(writer, str);
        }
        writer.write("</title>\n");
    }

    protected void writeErrorPageBody(HttpServletRequest httpServletRequest, Writer writer, int i, String str, boolean z) throws IOException {
        writeErrorPageMessage(httpServletRequest, writer, i, str, httpServletRequest.getRequestURI());
        if (z) {
            writeErrorPageStacks(httpServletRequest, writer);
        }
        writer.write("<hr /><i><small>Powered by Jetty://</small></i>");
        for (httpServletRequest = null; httpServletRequest < 20; httpServletRequest++) {
            writer.write("<br/>                                                \n");
        }
    }

    protected void writeErrorPageMessage(HttpServletRequest httpServletRequest, Writer writer, int i, String str, String str2) throws IOException {
        writer.write("<h2>HTTP ERROR ");
        writer.write(Integer.toString(i));
        writer.write("</h2>\n<p>Problem accessing ");
        write(writer, str2);
        writer.write(". Reason:\n<pre>    ");
        write(writer, str);
        writer.write("</pre></p>");
    }

    protected void writeErrorPageStacks(HttpServletRequest httpServletRequest, Writer writer) throws IOException {
        for (httpServletRequest = (Throwable) httpServletRequest.getAttribute(RequestDispatcher.ERROR_EXCEPTION); httpServletRequest != null; httpServletRequest = httpServletRequest.getCause()) {
            writer.write("<h3>Caused by:</h3><pre>");
            Writer stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            httpServletRequest.printStackTrace(printWriter);
            printWriter.flush();
            write(writer, stringWriter.getBuffer().toString());
            writer.write("</pre>\n");
        }
    }

    public String getCacheControl() {
        return this._cacheControl;
    }

    public void setCacheControl(String str) {
        this._cacheControl = str;
    }

    public boolean isShowStacks() {
        return this._showStacks;
    }

    public void setShowStacks(boolean z) {
        this._showStacks = z;
    }

    public void setShowMessageInTitle(boolean z) {
        this._showMessageInTitle = z;
    }

    public boolean getShowMessageInTitle() {
        return this._showMessageInTitle;
    }

    protected void write(Writer writer, String str) throws IOException {
        if (str != null) {
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt == Typography.amp) {
                    writer.write("&amp;");
                } else if (charAt == Typography.less) {
                    writer.write("&lt;");
                } else if (charAt == Typography.greater) {
                    writer.write("&gt;");
                } else if (!Character.isISOControl(charAt) || Character.isWhitespace(charAt)) {
                    writer.write(charAt);
                } else {
                    writer.write(63);
                }
            }
        }
    }
}
