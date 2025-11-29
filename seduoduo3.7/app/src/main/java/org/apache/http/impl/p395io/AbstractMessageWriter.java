package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.message.BasicLineFormatter;
import org.apache.http.message.LineFormatter;
import org.apache.http.p396io.HttpMessageWriter;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.impl.io.AbstractMessageWriter */
/* loaded from: classes3.dex */
public abstract class AbstractMessageWriter<T extends HttpMessage> implements HttpMessageWriter<T> {

    /* renamed from: a */
    public final SessionOutputBuffer f43961a;

    /* renamed from: b */
    public final CharArrayBuffer f43962b;

    /* renamed from: c */
    public final LineFormatter f43963c;

    @Deprecated
    public AbstractMessageWriter(SessionOutputBuffer sessionOutputBuffer, LineFormatter lineFormatter, HttpParams httpParams) {
        Args.m475a(sessionOutputBuffer, "Session input buffer");
        this.f43961a = sessionOutputBuffer;
        this.f43962b = new CharArrayBuffer(128);
        this.f43963c = lineFormatter == null ? BasicLineFormatter.f44097b : lineFormatter;
    }

    @Override // org.apache.http.p396io.HttpMessageWriter
    /* renamed from: a */
    public void mo748a(T t) throws IOException, HttpException {
        Args.m475a(t, "HTTP message");
        mo776b(t);
        HeaderIterator d = t.mo730d();
        while (d.hasNext()) {
            this.f43961a.mo741a(this.f43963c.mo652a(this.f43962b, d.mo682e()));
        }
        this.f43962b.clear();
        this.f43961a.mo741a(this.f43962b);
    }

    /* renamed from: b */
    public abstract void mo776b(T t) throws IOException;

    public AbstractMessageWriter(SessionOutputBuffer sessionOutputBuffer, LineFormatter lineFormatter) {
        Args.m475a(sessionOutputBuffer, "Session input buffer");
        this.f43961a = sessionOutputBuffer;
        this.f43963c = lineFormatter == null ? BasicLineFormatter.f44097b : lineFormatter;
        this.f43962b = new CharArrayBuffer(128);
    }
}
