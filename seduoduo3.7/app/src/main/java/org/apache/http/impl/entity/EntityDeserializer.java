package org.apache.http.impl.entity;

import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.p395io.ChunkedInputStream;
import org.apache.http.impl.p395io.ContentLengthInputStream;
import org.apache.http.impl.p395io.IdentityInputStream;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class EntityDeserializer {

    /* renamed from: a */
    public final ContentLengthStrategy f43902a;

    public EntityDeserializer(ContentLengthStrategy contentLengthStrategy) {
        Args.m475a(contentLengthStrategy, "Content length strategy");
        this.f43902a = contentLengthStrategy;
    }

    /* renamed from: a */
    public HttpEntity m839a(SessionInputBuffer sessionInputBuffer, HttpMessage httpMessage) throws HttpException, IOException {
        Args.m475a(sessionInputBuffer, "Session input buffer");
        Args.m475a(httpMessage, "HTTP message");
        return m838b(sessionInputBuffer, httpMessage);
    }

    /* renamed from: b */
    public BasicHttpEntity m838b(SessionInputBuffer sessionInputBuffer, HttpMessage httpMessage) throws HttpException, IOException {
        BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
        long a = this.f43902a.mo835a(httpMessage);
        if (a == -2) {
            basicHttpEntity.m1746a(true);
            basicHttpEntity.m1743a(-1L);
            basicHttpEntity.m1742a(new ChunkedInputStream(sessionInputBuffer));
        } else if (a == -1) {
            basicHttpEntity.m1746a(false);
            basicHttpEntity.m1743a(-1L);
            basicHttpEntity.m1742a(new IdentityInputStream(sessionInputBuffer));
        } else {
            basicHttpEntity.m1746a(false);
            basicHttpEntity.m1743a(a);
            basicHttpEntity.m1742a(new ContentLengthInputStream(sessionInputBuffer, a));
        }
        Header e = httpMessage.mo727e("Content-Type");
        if (e != null) {
            basicHttpEntity.m1744b(e);
        }
        Header e2 = httpMessage.mo727e("Content-Encoding");
        if (e2 != null) {
            basicHttpEntity.m1747a(e2);
        }
        return basicHttpEntity;
    }
}
