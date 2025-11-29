package org.apache.http.impl.entity;

import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.ProtocolException;
import org.apache.http.entity.ContentLengthStrategy;

/* loaded from: classes3.dex */
public class DisallowIdentityContentLengthStrategy implements ContentLengthStrategy {

    /* renamed from: a */
    public static final DisallowIdentityContentLengthStrategy f43900a = new DisallowIdentityContentLengthStrategy(new LaxContentLengthStrategy(0));

    /* renamed from: b */
    public final ContentLengthStrategy f43901b;

    public DisallowIdentityContentLengthStrategy(ContentLengthStrategy contentLengthStrategy) {
        this.f43901b = contentLengthStrategy;
    }

    @Override // org.apache.http.entity.ContentLengthStrategy
    /* renamed from: a */
    public long mo835a(HttpMessage httpMessage) throws HttpException {
        long a = this.f43901b.mo835a(httpMessage);
        if (a != -1) {
            return a;
        }
        throw new ProtocolException("Identity transfer encoding cannot be used");
    }
}
