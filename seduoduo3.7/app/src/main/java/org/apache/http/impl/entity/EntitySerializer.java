package org.apache.http.impl.entity;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.p395io.ChunkedOutputStream;
import org.apache.http.impl.p395io.ContentLengthOutputStream;
import org.apache.http.impl.p395io.IdentityOutputStream;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class EntitySerializer {

    /* renamed from: a */
    public final ContentLengthStrategy f43903a;

    public EntitySerializer(ContentLengthStrategy contentLengthStrategy) {
        Args.m475a(contentLengthStrategy, "Content length strategy");
        this.f43903a = contentLengthStrategy;
    }

    /* renamed from: a */
    public OutputStream m837a(SessionOutputBuffer sessionOutputBuffer, HttpMessage httpMessage) throws HttpException, IOException {
        long a = this.f43903a.mo835a(httpMessage);
        if (a == -2) {
            return new ChunkedOutputStream(sessionOutputBuffer);
        }
        if (a == -1) {
            return new IdentityOutputStream(sessionOutputBuffer);
        }
        return new ContentLengthOutputStream(sessionOutputBuffer, a);
    }

    /* renamed from: a */
    public void m836a(SessionOutputBuffer sessionOutputBuffer, HttpMessage httpMessage, HttpEntity httpEntity) throws HttpException, IOException {
        Args.m475a(sessionOutputBuffer, "Session output buffer");
        Args.m475a(httpMessage, "HTTP message");
        Args.m475a(httpEntity, "HTTP entity");
        OutputStream a = m837a(sessionOutputBuffer, httpMessage);
        httpEntity.writeTo(a);
        a.close();
    }
}
