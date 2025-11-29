package org.apache.http.client.fluent;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.entity.ContentType;
import org.apache.http.impl.client.AbstractResponseHandler;
import org.apache.http.util.EntityUtils;

/* loaded from: classes3.dex */
public class ContentResponseHandler extends AbstractResponseHandler<Content> {
    @Override // org.apache.http.impl.client.AbstractResponseHandler
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Content mo1503a(HttpEntity httpEntity) throws IOException {
        return httpEntity != null ? new Content(EntityUtils.m436b(httpEntity), ContentType.m1732b(httpEntity)) : Content.f42677a;
    }
}
