package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.ObjectExpirationResult;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.amazonaws.services.s3.internal.ObjectExpirationHeaderHandler */
/* loaded from: classes2.dex */
public class ObjectExpirationHeaderHandler<T extends ObjectExpirationResult> implements HeaderHandler<T> {

    /* renamed from: a */
    private static final Pattern f8400a = Pattern.compile("expiry-date=\"(.*?)\"");

    /* renamed from: b */
    private static final Pattern f8401b = Pattern.compile("rule-id=\"(.*?)\"");

    /* renamed from: c */
    private static final Log f8402c = LogFactory.m65837a(ObjectExpirationHeaderHandler.class);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.p092s3.internal.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo63236a(Object obj, HttpResponse httpResponse) {
        m63302a((ObjectExpirationHeaderHandler<T>) ((ObjectExpirationResult) obj), httpResponse);
    }

    /* renamed from: a */
    public void m63302a(T t, HttpResponse httpResponse) {
        String str = httpResponse.m65963a().get(Headers.f8242H);
        if (str != null) {
            t.setExpirationTime(m63300b(str));
            t.setExpirationTimeRuleId(m63301a(str));
        }
    }

    /* renamed from: a */
    private String m63301a(String str) {
        Matcher matcher = f8401b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: b */
    private Date m63300b(String str) {
        Matcher matcher = f8400a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        try {
            return ServiceUtils.m63244b(matcher.group(1));
        } catch (Exception e) {
            f8402c.mo65843d("Error parsing expiry-date from x-amz-expiration header.", e);
            return null;
        }
    }
}
