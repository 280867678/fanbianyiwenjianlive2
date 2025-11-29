package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.ObjectRestoreResult;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.amazonaws.services.s3.internal.ObjectRestoreHeaderHandler */
/* loaded from: classes2.dex */
public class ObjectRestoreHeaderHandler<T extends ObjectRestoreResult> implements HeaderHandler<T> {

    /* renamed from: a */
    private static final Pattern f8403a = Pattern.compile("expiry-date=\"(.*?)\"");

    /* renamed from: b */
    private static final Pattern f8404b = Pattern.compile("ongoing-request=\"(.*?)\"");

    /* renamed from: c */
    private static final Log f8405c = LogFactory.m65837a(ObjectRestoreHeaderHandler.class);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.p092s3.internal.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo63236a(Object obj, HttpResponse httpResponse) {
        m63299a((ObjectRestoreHeaderHandler<T>) ((ObjectRestoreResult) obj), httpResponse);
    }

    /* renamed from: a */
    public void m63299a(T t, HttpResponse httpResponse) {
        String str = httpResponse.m65963a().get(Headers.f8263ab);
        if (str != null) {
            t.setRestoreExpirationTime(m63298a(str));
            Boolean b = m63297b(str);
            if (b != null) {
                t.setOngoingRestore(b.booleanValue());
            }
        }
    }

    /* renamed from: a */
    private Date m63298a(String str) {
        Matcher matcher = f8403a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        try {
            return ServiceUtils.m63244b(matcher.group(1));
        } catch (Exception e) {
            f8405c.mo65843d("Error parsing expiry-date from x-amz-restore header.", e);
            return null;
        }
    }

    /* renamed from: b */
    private Boolean m63297b(String str) {
        Matcher matcher = f8404b.matcher(str);
        if (matcher.find()) {
            return Boolean.valueOf(Boolean.parseBoolean(matcher.group(1)));
        }
        return null;
    }
}
