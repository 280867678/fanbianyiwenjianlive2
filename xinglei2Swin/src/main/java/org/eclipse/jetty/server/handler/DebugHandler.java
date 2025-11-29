package org.eclipse.jetty.server.handler;

import com.slzhibo.library.utils.DateUtils;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Locale;
import org.eclipse.jetty.util.DateCache;
import org.eclipse.jetty.util.RolloverFileOutputStream;

public class DebugHandler extends HandlerWrapper {
    private DateCache _date = new DateCache(DateUtils.C_DATE_PATTON_DATE_CHINA_12, Locale.US);
    private OutputStream _out;
    private PrintStream _print;

    public void handle(java.lang.String r22, org.eclipse.jetty.server.Request r23, javax.servlet.http.HttpServletRequest r24, javax.servlet.http.HttpServletResponse r25) throws java.io.IOException, javax.servlet.ServletException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Exception block dominator not found, method:org.eclipse.jetty.server.handler.DebugHandler.handle(java.lang.String, org.eclipse.jetty.server.Request, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void. bs: [B:19:0x0093, B:33:0x00c4]
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:86)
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
        r21 = this;
        r1 = r21;
        r2 = r23;
        r3 = r24;
        r4 = "";
        r5 = " SUSPEND";
        r6 = ".0";
        r7 = ".00";
        r8 = ".";
        r9 = " ";
        r10 = r23.getResponse();
        r11 = java.lang.Thread.currentThread();
        r12 = r11.getName();
        r13 = "org.eclipse.jetty.thread.name";
        r0 = r3.getAttribute(r13);
        r0 = (java.lang.String) r0;
        r14 = ":";
        if (r0 != 0) goto L_0x005f;
    L_0x002a:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r12);
        r0.append(r14);
        r15 = r23.getScheme();
        r0.append(r15);
        r15 = "://";
        r0.append(r15);
        r15 = r23.getLocalAddr();
        r0.append(r15);
        r0.append(r14);
        r15 = r23.getLocalPort();
        r0.append(r15);
        r15 = r23.getUri();
        r0.append(r15);
        r0 = r0.toString();
        r15 = 0;
        goto L_0x0060;
    L_0x005f:
        r15 = 1;
    L_0x0060:
        r16 = r6;
        r6 = r0;
        r17 = 0;
        r18 = r7;
        r0 = r1._date;	 Catch:{ IOException -> 0x0213, ServletException -> 0x01f5, RuntimeException -> 0x01ed, Error -> 0x01e5, all -> 0x01df }
        r0 = r0.now();	 Catch:{ IOException -> 0x0213, ServletException -> 0x01f5, RuntimeException -> 0x01ed, Error -> 0x01e5, all -> 0x01df }
        r7 = r1._date;	 Catch:{ IOException -> 0x0213, ServletException -> 0x01f5, RuntimeException -> 0x01ed, Error -> 0x01e5, all -> 0x01df }
        r7 = r7.lastMs();	 Catch:{ IOException -> 0x0213, ServletException -> 0x01f5, RuntimeException -> 0x01ed, Error -> 0x01e5, all -> 0x01df }
        if (r15 == 0) goto L_0x00c0;	 Catch:{ IOException -> 0x0213, ServletException -> 0x01f5, RuntimeException -> 0x01ed, Error -> 0x01e5, all -> 0x01df }
    L_0x0075:
        r15 = r1._print;	 Catch:{ IOException -> 0x0213, ServletException -> 0x01f5, RuntimeException -> 0x01ed, Error -> 0x01e5, all -> 0x01df }
        r19 = r8;
        r8 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x00bd, ServletException -> 0x00ba, RuntimeException -> 0x00b7, Error -> 0x00b4 }
        r8.<init>();	 Catch:{ IOException -> 0x00bd, ServletException -> 0x00ba, RuntimeException -> 0x00b7, Error -> 0x00b4 }
        r8.append(r0);	 Catch:{ IOException -> 0x00bd, ServletException -> 0x00ba, RuntimeException -> 0x00b7, Error -> 0x00b4 }
        r20 = r4;
        r4 = 99;
        if (r7 <= r4) goto L_0x008a;
    L_0x0087:
        r0 = r19;
        goto L_0x0093;
    L_0x008a:
        r4 = 9;
        if (r7 <= r4) goto L_0x0091;
    L_0x008e:
        r0 = r16;
        goto L_0x0093;
    L_0x0091:
        r0 = r18;
    L_0x0093:
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        r8.append(r7);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        r8.append(r14);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        r8.append(r6);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        r0 = " RETRY";	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        r0 = r8.toString();	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        r15.println(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x00ad }
        goto L_0x011f;
    L_0x00ad:
        r0 = move-exception;
        r7 = r17;
        r4 = r20;
        goto L_0x021d;
    L_0x00b4:
        r0 = move-exception;
        goto L_0x01e8;
    L_0x00b7:
        r0 = move-exception;
        goto L_0x01f0;
    L_0x00ba:
        r0 = move-exception;
        goto L_0x01f8;
    L_0x00bd:
        r0 = move-exception;
        goto L_0x0216;
    L_0x00c0:
        r20 = r4;
        r19 = r8;
        r4 = r1._print;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.<init>();	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r15 = 99;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        if (r7 <= r15) goto L_0x00d5;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
    L_0x00d2:
        r0 = r19;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        goto L_0x00de;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
    L_0x00d5:
        r15 = 9;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        if (r7 <= r15) goto L_0x00dc;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
    L_0x00d9:
        r0 = r16;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        goto L_0x00de;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
    L_0x00dc:
        r0 = r18;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
    L_0x00de:
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r7);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r14);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r6);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r9);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = r23.getRemoteAddr();	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r9);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = r24.getMethod();	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r9);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = "Cookie";	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = r2.getHeader(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = "; ";	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = "User-Agent";	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = r2.getHeader(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r8.append(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = r8.toString();	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r4.println(r0);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
    L_0x011f:
        r11.setName(r6);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0 = r21.getHandler();	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r4 = r22;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r7 = r25;	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r0.handle(r4, r2, r3, r7);	 Catch:{ IOException -> 0x01db, ServletException -> 0x01d7, RuntimeException -> 0x01d3, Error -> 0x01cf, all -> 0x01cb }
        r11.setName(r12);
        r0 = r1._date;
        r0 = r0.now();
        r4 = r1._date;
        r4 = r4.lastMs();
        r2 = r23.getAsyncContinuation();
        r2 = r2.isSuspended();
        if (r2 == 0) goto L_0x017a;
    L_0x0146:
        r3.setAttribute(r13, r6);
        r2 = r1._print;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r0);
        r7 = 99;
        if (r4 <= r7) goto L_0x015a;
    L_0x0157:
        r0 = r19;
        goto L_0x0163;
    L_0x015a:
        r7 = 9;
        if (r4 <= r7) goto L_0x0161;
    L_0x015e:
        r0 = r16;
        goto L_0x0163;
    L_0x0161:
        r0 = r18;
    L_0x0163:
        r3.append(r0);
        r3.append(r4);
        r3.append(r14);
        r3.append(r6);
        r3.append(r5);
        r0 = r3.toString();
        r2.println(r0);
        goto L_0x01ca;
    L_0x017a:
        r2 = r1._print;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r0);
        r5 = 99;
        if (r4 <= r5) goto L_0x018b;
    L_0x0188:
        r0 = r19;
        goto L_0x0194;
    L_0x018b:
        r5 = 9;
        if (r4 <= r5) goto L_0x0192;
    L_0x018f:
        r0 = r16;
        goto L_0x0194;
    L_0x0192:
        r0 = r18;
    L_0x0194:
        r3.append(r0);
        r3.append(r4);
        r3.append(r14);
        r3.append(r6);
        r3.append(r9);
        r0 = r10.getStatus();
        r3.append(r0);
        r4 = r20;
        r3.append(r4);
        r3.append(r9);
        r0 = r10.getContentType();
        r3.append(r0);
        r3.append(r9);
        r4 = r10.getContentCount();
        r3.append(r4);
        r0 = r3.toString();
        r2.println(r0);
    L_0x01ca:
        return;
    L_0x01cb:
        r0 = move-exception;
        r4 = r20;
        goto L_0x01e2;
    L_0x01cf:
        r0 = move-exception;
        r4 = r20;
        goto L_0x01e8;
    L_0x01d3:
        r0 = move-exception;
        r4 = r20;
        goto L_0x01f0;
    L_0x01d7:
        r0 = move-exception;
        r4 = r20;
        goto L_0x01f8;
    L_0x01db:
        r0 = move-exception;
        r4 = r20;
        goto L_0x0216;
    L_0x01df:
        r0 = move-exception;
        r19 = r8;
    L_0x01e2:
        r7 = r17;
        goto L_0x021d;
    L_0x01e5:
        r0 = move-exception;
        r19 = r8;
    L_0x01e8:
        r17 = r0.toString();	 Catch:{ all -> 0x021b }
        throw r0;	 Catch:{ all -> 0x021b }
    L_0x01ed:
        r0 = move-exception;	 Catch:{ all -> 0x021b }
        r19 = r8;	 Catch:{ all -> 0x021b }
    L_0x01f0:
        r17 = r0.toString();	 Catch:{ all -> 0x021b }
        throw r0;	 Catch:{ all -> 0x021b }
    L_0x01f5:
        r0 = move-exception;	 Catch:{ all -> 0x021b }
        r19 = r8;	 Catch:{ all -> 0x021b }
    L_0x01f8:
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x021b }
        r7.<init>();	 Catch:{ all -> 0x021b }
        r8 = r0.toString();	 Catch:{ all -> 0x021b }
        r7.append(r8);	 Catch:{ all -> 0x021b }
        r7.append(r14);	 Catch:{ all -> 0x021b }
        r8 = r0.getCause();	 Catch:{ all -> 0x021b }
        r7.append(r8);	 Catch:{ all -> 0x021b }
        r17 = r7.toString();	 Catch:{ all -> 0x021b }
        throw r0;	 Catch:{ all -> 0x021b }
    L_0x0213:
        r0 = move-exception;	 Catch:{ all -> 0x021b }
        r19 = r8;	 Catch:{ all -> 0x021b }
    L_0x0216:
        r17 = r0.toString();	 Catch:{ all -> 0x021b }
        throw r0;	 Catch:{ all -> 0x021b }
    L_0x021b:
        r0 = move-exception;
        goto L_0x01e2;
    L_0x021d:
        r11.setName(r12);
        r8 = r1._date;
        r8 = r8.now();
        r11 = r1._date;
        r11 = r11.lastMs();
        r2 = r23.getAsyncContinuation();
        r2 = r2.isSuspended();
        if (r2 == 0) goto L_0x026a;
    L_0x0236:
        r3.setAttribute(r13, r6);
        r2 = r1._print;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r8);
        r4 = 99;
        if (r11 > r4) goto L_0x0251;
    L_0x0247:
        r4 = 9;
        if (r11 <= r4) goto L_0x024e;
    L_0x024b:
        r4 = r16;
        goto L_0x0253;
    L_0x024e:
        r4 = r18;
        goto L_0x0253;
    L_0x0251:
        r4 = r19;
    L_0x0253:
        r3.append(r4);
        r3.append(r11);
        r3.append(r14);
        r3.append(r6);
        r3.append(r5);
        r3 = r3.toString();
        r2.println(r3);
        goto L_0x02cc;
    L_0x026a:
        r2 = r1._print;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r8);
        r5 = 99;
        if (r11 <= r5) goto L_0x027b;
    L_0x0278:
        r5 = r19;
        goto L_0x0284;
    L_0x027b:
        r5 = 9;
        if (r11 <= r5) goto L_0x0282;
    L_0x027f:
        r5 = r16;
        goto L_0x0284;
    L_0x0282:
        r5 = r18;
    L_0x0284:
        r3.append(r5);
        r3.append(r11);
        r3.append(r14);
        r3.append(r6);
        r3.append(r9);
        r5 = r10.getStatus();
        r3.append(r5);
        if (r7 != 0) goto L_0x029d;
    L_0x029c:
        goto L_0x02ae;
    L_0x029d:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "/";
        r4.append(r5);
        r4.append(r7);
        r4 = r4.toString();
    L_0x02ae:
        r3.append(r4);
        r3.append(r9);
        r4 = r10.getContentType();
        r3.append(r4);
        r3.append(r9);
        r4 = r10.getContentCount();
        r3.append(r4);
        r3 = r3.toString();
        r2.println(r3);
    L_0x02cc:
        goto L_0x02ce;
    L_0x02cd:
        throw r0;
    L_0x02ce:
        goto L_0x02cd;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.DebugHandler.handle(java.lang.String, org.eclipse.jetty.server.Request, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    protected void doStart() throws Exception {
        if (this._out == null) {
            this._out = new RolloverFileOutputStream("./logs/yyyy_mm_dd.debug.log", true);
        }
        this._print = new PrintStream(this._out);
        super.doStart();
    }

    protected void doStop() throws Exception {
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
