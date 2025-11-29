package org.apache.http.impl.p395io;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.MessageConstraintException;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;
import org.apache.http.config.MessageConstraints;
import org.apache.http.message.BasicLineParser;
import org.apache.http.message.LineParser;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.params.HttpParamConfig;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.impl.io.AbstractMessageParser */
/* loaded from: classes3.dex */
public abstract class AbstractMessageParser<T extends HttpMessage> implements HttpMessageParser<T> {

    /* renamed from: a */
    public final SessionInputBuffer f43955a;

    /* renamed from: b */
    public final MessageConstraints f43956b;

    /* renamed from: c */
    public final List<CharArrayBuffer> f43957c;

    /* renamed from: d */
    public final LineParser f43958d;

    /* renamed from: e */
    public int f43959e;

    /* renamed from: f */
    public T f43960f;

    @Deprecated
    public AbstractMessageParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpParams httpParams) {
        Args.m475a(sessionInputBuffer, "Session input buffer");
        Args.m475a(httpParams, "HTTP parameters");
        this.f43955a = sessionInputBuffer;
        this.f43956b = HttpParamConfig.m620a(httpParams);
        this.f43958d = lineParser == null ? BasicLineParser.f44099b : lineParser;
        this.f43957c = new ArrayList();
        this.f43959e = 0;
    }

    /* renamed from: a */
    public static Header[] m804a(SessionInputBuffer sessionInputBuffer, int i, int i2, LineParser lineParser) throws HttpException, IOException {
        ArrayList arrayList = new ArrayList();
        if (lineParser == null) {
            lineParser = BasicLineParser.f44099b;
        }
        return m803a(sessionInputBuffer, i, i2, lineParser, arrayList);
    }

    /* renamed from: a */
    public abstract T mo778a(SessionInputBuffer sessionInputBuffer) throws IOException, HttpException, ParseException;

    /* renamed from: a */
    public static Header[] m803a(SessionInputBuffer sessionInputBuffer, int i, int i2, LineParser lineParser, List<CharArrayBuffer> list) throws HttpException, IOException {
        int i3;
        char charAt;
        Args.m475a(sessionInputBuffer, "Session input buffer");
        Args.m475a(lineParser, "Line parser");
        Args.m475a(list, "Header line list");
        CharArrayBuffer charArrayBuffer = null;
        CharArrayBuffer charArrayBuffer2 = null;
        while (true) {
            if (charArrayBuffer == null) {
                charArrayBuffer = new CharArrayBuffer(64);
            } else {
                charArrayBuffer.clear();
            }
            i3 = 0;
            if (sessionInputBuffer.mo744a(charArrayBuffer) == -1 || charArrayBuffer.length() < 1) {
                break;
            }
            if ((charArrayBuffer.charAt(0) == ' ' || charArrayBuffer.charAt(0) == '\t') && charArrayBuffer2 != null) {
                while (i3 < charArrayBuffer.length() && ((charAt = charArrayBuffer.charAt(i3)) == ' ' || charAt == '\t')) {
                    i3++;
                }
                if (i2 <= 0 || ((charArrayBuffer2.length() + 1) + charArrayBuffer.length()) - i3 <= i2) {
                    charArrayBuffer2.append(' ');
                    charArrayBuffer2.m448a(charArrayBuffer, i3, charArrayBuffer.length() - i3);
                } else {
                    throw new MessageConstraintException("Maximum line length limit exceeded");
                }
            } else {
                list.add(charArrayBuffer);
                charArrayBuffer2 = charArrayBuffer;
                charArrayBuffer = null;
            }
            if (i > 0 && list.size() >= i) {
                throw new MessageConstraintException("Maximum header count exceeded");
            }
        }
        Header[] headerArr = new Header[list.size()];
        while (i3 < list.size()) {
            try {
                headerArr[i3] = lineParser.mo649a(list.get(i3));
                i3++;
            } catch (ParseException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        return headerArr;
    }

    public AbstractMessageParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, MessageConstraints messageConstraints) {
        Args.m475a(sessionInputBuffer, "Session input buffer");
        this.f43955a = sessionInputBuffer;
        this.f43958d = lineParser == null ? BasicLineParser.f44099b : lineParser;
        this.f43956b = messageConstraints == null ? MessageConstraints.f42800a : messageConstraints;
        this.f43957c = new ArrayList();
        this.f43959e = 0;
    }

    @Override // org.apache.http.p396io.HttpMessageParser
    /* renamed from: a */
    public T mo750a() throws IOException, HttpException {
        int i = this.f43959e;
        if (i == 0) {
            try {
                this.f43960f = mo778a(this.f43955a);
                this.f43959e = 1;
            } catch (ParseException e) {
                throw new ProtocolException(e.getMessage(), e);
            }
        } else if (i != 1) {
            throw new IllegalStateException("Inconsistent parser state");
        }
        this.f43960f.mo736a(m803a(this.f43955a, this.f43956b.m1880c(), this.f43956b.m1879d(), this.f43958d, this.f43957c));
        T t = this.f43960f;
        this.f43960f = null;
        this.f43957c.clear();
        this.f43959e = 0;
        return t;
    }
}
