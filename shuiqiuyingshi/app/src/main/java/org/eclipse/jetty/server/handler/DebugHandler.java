package org.eclipse.jetty.server.handler;

import com.alibaba.android.arouter.utils.Consts;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Locale;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.util.DateCache;
import org.eclipse.jetty.util.RolloverFileOutputStream;

/* loaded from: classes5.dex */
public class DebugHandler extends HandlerWrapper {
    private DateCache _date = new DateCache("HH:mm:ss", Locale.US);
    private OutputStream _out;
    private PrintStream _print;

    /* JADX WARN: Removed duplicated region for block: B:79:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025c  */
    @Override // org.eclipse.jetty.server.handler.HandlerWrapper, org.eclipse.jetty.server.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        String str2;
        boolean z;
        String str3;
        String now;
        String str4;
        String str5 = "";
        Response response = request.getResponse();
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        String str6 = (String) httpServletRequest.getAttribute("org.eclipse.jetty.thread.name");
        if (str6 == null) {
            str2 = name + ":" + request.getScheme() + "://" + request.getLocalAddr() + ":" + request.getLocalPort() + request.getUri();
            z = false;
        } else {
            str2 = str6;
            z = true;
        }
        try {
            try {
                now = this._date.now();
                str3 = ".00";
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                currentThread.setName(name);
                String now2 = this._date.now();
                int lastMs = this._date.lastMs();
                if (!request.getAsyncContinuation().isSuspended()) {
                    httpServletRequest.setAttribute("org.eclipse.jetty.thread.name", str2);
                    PrintStream printStream = this._print;
                    StringBuilder sb = new StringBuilder();
                    sb.append(now2);
                    sb.append(lastMs <= 99 ? lastMs > 9 ? ".0" : str3 : Consts.DOT);
                    sb.append(lastMs);
                    sb.append(":");
                    sb.append(str2);
                    sb.append(" SUSPEND");
                    printStream.println(sb.toString());
                } else {
                    PrintStream printStream2 = this._print;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(now2);
                    sb2.append(lastMs > 99 ? Consts.DOT : lastMs > 9 ? ".0" : str3);
                    sb2.append(lastMs);
                    sb2.append(":");
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(response.getStatus());
                    if (0 != 0) {
                        str5 = "/" + ((String) null);
                    }
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(response.getContentType());
                    sb2.append(" ");
                    sb2.append(response.getContentCount());
                    printStream2.println(sb2.toString());
                }
                throw th2;
            }
        } catch (IOException e) {
            e = e;
        } catch (Error e2) {
            e = e2;
        } catch (RuntimeException e3) {
            e = e3;
        } catch (ServletException e4) {
            e = e4;
        } catch (Throwable th3) {
            th = th3;
            str3 = ".00";
        }
        try {
            int lastMs2 = this._date.lastMs();
            try {
                if (z) {
                    PrintStream printStream3 = this._print;
                    str4 = Consts.DOT;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(now);
                    sb3.append(lastMs2 > 99 ? str4 : lastMs2 > 9 ? ".0" : str3);
                    sb3.append(lastMs2);
                    sb3.append(":");
                    sb3.append(str2);
                    sb3.append(" RETRY");
                    printStream3.println(sb3.toString());
                } else {
                    str4 = Consts.DOT;
                    PrintStream printStream4 = this._print;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(now);
                    sb4.append(lastMs2 > 99 ? str4 : lastMs2 > 9 ? ".0" : str3);
                    sb4.append(lastMs2);
                    sb4.append(":");
                    sb4.append(str2);
                    sb4.append(" ");
                    sb4.append(request.getRemoteAddr());
                    sb4.append(" ");
                    sb4.append(httpServletRequest.getMethod());
                    sb4.append(" ");
                    sb4.append(request.getHeader("Cookie"));
                    sb4.append("; ");
                    sb4.append(request.getHeader("User-Agent"));
                    printStream4.println(sb4.toString());
                }
                currentThread.setName(str2);
                getHandler().handle(str, request, httpServletRequest, httpServletResponse);
                currentThread.setName(name);
                String now3 = this._date.now();
                int lastMs3 = this._date.lastMs();
                if (request.getAsyncContinuation().isSuspended()) {
                    httpServletRequest.setAttribute("org.eclipse.jetty.thread.name", str2);
                    PrintStream printStream5 = this._print;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(now3);
                    sb5.append(lastMs3 > 99 ? str4 : lastMs3 > 9 ? ".0" : str3);
                    sb5.append(lastMs3);
                    sb5.append(":");
                    sb5.append(str2);
                    sb5.append(" SUSPEND");
                    printStream5.println(sb5.toString());
                    return;
                }
                PrintStream printStream6 = this._print;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(now3);
                sb6.append(lastMs3 > 99 ? str4 : lastMs3 > 9 ? ".0" : str3);
                sb6.append(lastMs3);
                sb6.append(":");
                sb6.append(str2);
                sb6.append(" ");
                sb6.append(response.getStatus());
                sb6.append(str5);
                sb6.append(" ");
                sb6.append(response.getContentType());
                sb6.append(" ");
                sb6.append(response.getContentCount());
                printStream6.println(sb6.toString());
            } catch (IOException e5) {
                e = e5;
                e.toString();
                throw e;
            } catch (Error e6) {
                e = e6;
                e.toString();
                throw e;
            } catch (RuntimeException e7) {
                e = e7;
                e.toString();
                throw e;
            } catch (ServletException e8) {
                e = e8;
                String str7 = e.toString() + ":" + e.getCause();
                throw e;
            }
        } catch (IOException e9) {
            e = e9;
            e.toString();
            throw e;
        } catch (Error e10) {
            e = e10;
            e.toString();
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            e.toString();
            throw e;
        } catch (ServletException e12) {
            e = e12;
            String str72 = e.toString() + ":" + e.getCause();
            throw e;
        } catch (Throwable th4) {
            th = th4;
            Throwable th22 = th;
            currentThread.setName(name);
            String now22 = this._date.now();
            int lastMs4 = this._date.lastMs();
            if (!request.getAsyncContinuation().isSuspended()) {
            }
            throw th22;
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
