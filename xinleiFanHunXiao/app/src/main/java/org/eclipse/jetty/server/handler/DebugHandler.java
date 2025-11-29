package org.eclipse.jetty.server.handler;

import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Locale;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.util.DateCache;
import org.eclipse.jetty.util.RolloverFileOutputStream;

/* loaded from: classes10.dex */
public class DebugHandler extends HandlerWrapper {
    private DateCache _date = new DateCache(DateUtils.C_DATE_PATTON_DATE_CHINA_12, Locale.US);
    private OutputStream _out;
    private PrintStream _print;

    /* JADX WARN: Removed duplicated region for block: B:87:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026a  */
    @Override // org.eclipse.jetty.server.handler.HandlerWrapper, org.eclipse.jetty.server.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        boolean z;
        String str2;
        String str3;
        Throwable th;
        IOException e;
        ServletException e2;
        RuntimeException e3;
        Error e4;
        String str4 = "";
        Response response = request.getResponse();
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        String str5 = (String) httpServletRequest.getAttribute("org.eclipse.jetty.thread.name");
        if (str5 == null) {
            str5 = name + ":" + request.getScheme() + "://" + request.getLocalAddr() + ":" + request.getLocalPort() + request.getUri();
            z = false;
        } else {
            z = true;
        }
        try {
            try {
                String now = this._date.now();
                int lastMs = this._date.lastMs();
                try {
                    if (z) {
                        PrintStream printStream = this._print;
                        str2 = ".";
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append(now);
                            str4 = str4;
                            try {
                                sb.append(lastMs > 99 ? str2 : lastMs > 9 ? ".0" : ".00");
                                sb.append(lastMs);
                                sb.append(":");
                                sb.append(str5);
                                sb.append(" RETRY");
                                printStream.println(sb.toString());
                            } catch (Throwable th2) {
                                th = th2;
                                str3 = null;
                                str4 = str4;
                                currentThread.setName(name);
                                String now2 = this._date.now();
                                int lastMs2 = this._date.lastMs();
                                if (!request.getAsyncContinuation().isSuspended()) {
                                }
                                throw th;
                            }
                        } catch (IOException e5) {
                            e = e5;
                            e.toString();
                            throw e;
                        } catch (Error e6) {
                            e4 = e6;
                            e4.toString();
                            throw e4;
                        } catch (RuntimeException e7) {
                            e3 = e7;
                            e3.toString();
                            throw e3;
                        } catch (ServletException e8) {
                            e2 = e8;
                            String str6 = e2.toString() + ":" + e2.getCause();
                            throw e2;
                        }
                    } else {
                        str4 = str4;
                        str2 = ".";
                        try {
                            PrintStream printStream2 = this._print;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(now);
                            sb2.append(lastMs > 99 ? str2 : lastMs > 9 ? ".0" : ".00");
                            sb2.append(lastMs);
                            sb2.append(":");
                            sb2.append(str5);
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(request.getRemoteAddr());
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(httpServletRequest.getMethod());
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(request.getHeader(HttpHeaders.COOKIE));
                            sb2.append("; ");
                            sb2.append(request.getHeader("User-Agent"));
                            printStream2.println(sb2.toString());
                        } catch (Throwable th3) {
                            th = th3;
                            str3 = null;
                            currentThread.setName(name);
                            String now22 = this._date.now();
                            int lastMs22 = this._date.lastMs();
                            if (!request.getAsyncContinuation().isSuspended()) {
                                httpServletRequest.setAttribute("org.eclipse.jetty.thread.name", str5);
                                PrintStream printStream3 = this._print;
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(now22);
                                sb3.append(lastMs22 <= 99 ? lastMs22 > 9 ? ".0" : ".00" : str2);
                                sb3.append(lastMs22);
                                sb3.append(":");
                                sb3.append(str5);
                                sb3.append(" SUSPEND");
                                printStream3.println(sb3.toString());
                            } else {
                                PrintStream printStream4 = this._print;
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(now22);
                                sb4.append(lastMs22 > 99 ? str2 : lastMs22 > 9 ? ".0" : ".00");
                                sb4.append(lastMs22);
                                sb4.append(":");
                                sb4.append(str5);
                                sb4.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                                sb4.append(response.getStatus());
                                if (str3 != null) {
                                    str4 = "/" + str3;
                                }
                                sb4.append(str4);
                                sb4.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                                sb4.append(response.getContentType());
                                sb4.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                                sb4.append(response.getContentCount());
                                printStream4.println(sb4.toString());
                            }
                            throw th;
                        }
                    }
                    currentThread.setName(str5);
                    getHandler().handle(str, request, httpServletRequest, httpServletResponse);
                    currentThread.setName(name);
                    String now3 = this._date.now();
                    int lastMs3 = this._date.lastMs();
                    if (request.getAsyncContinuation().isSuspended()) {
                        httpServletRequest.setAttribute("org.eclipse.jetty.thread.name", str5);
                        PrintStream printStream5 = this._print;
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(now3);
                        sb5.append(lastMs3 > 99 ? str2 : lastMs3 > 9 ? ".0" : ".00");
                        sb5.append(lastMs3);
                        sb5.append(":");
                        sb5.append(str5);
                        sb5.append(" SUSPEND");
                        printStream5.println(sb5.toString());
                        return;
                    }
                    PrintStream printStream6 = this._print;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(now3);
                    sb6.append(lastMs3 > 99 ? str2 : lastMs3 > 9 ? ".0" : ".00");
                    sb6.append(lastMs3);
                    sb6.append(":");
                    sb6.append(str5);
                    sb6.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb6.append(response.getStatus());
                    sb6.append(str4);
                    sb6.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb6.append(response.getContentType());
                    sb6.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb6.append(response.getContentCount());
                    printStream6.println(sb6.toString());
                } catch (IOException e9) {
                    e = e9;
                } catch (Error e10) {
                    e4 = e10;
                } catch (RuntimeException e11) {
                    e3 = e11;
                } catch (ServletException e12) {
                    e2 = e12;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e13) {
            e = e13;
        } catch (Error e14) {
            e4 = e14;
        } catch (RuntimeException e15) {
            e3 = e15;
        } catch (ServletException e16) {
            e2 = e16;
        } catch (Throwable th5) {
            th = th5;
            str2 = ".";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.HandlerWrapper, org.eclipse.jetty.server.handler.AbstractHandler, org.eclipse.jetty.util.component.AggregateLifeCycle, org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStart() throws Exception {
        if (this._out == null) {
            this._out = new RolloverFileOutputStream("./logs/yyyy_mm_dd.debug.log", true);
        }
        this._print = new PrintStream(this._out);
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.HandlerWrapper, org.eclipse.jetty.server.handler.AbstractHandler, org.eclipse.jetty.util.component.AggregateLifeCycle, org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStop() throws Exception {
        super.doStop();
        this._print.close();
    }

    public OutputStream getOutputStream() {
        return this._out;
    }

    public void setOutputStream(OutputStream outputStream) {
        this._out = outputStream;
    }
}
