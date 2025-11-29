package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.logging.LogFactory;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p075o.Log;
import p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult;

/* renamed from: e.a.u.a.d.h */
/* loaded from: classes.dex */
public class ObjectExpirationHeaderHandler<T extends ObjectExpirationResult> implements HeaderHandler<T> {

    /* renamed from: a */
    public static final Pattern f12022a = Pattern.compile("expiry-date=\"(.*?)\"");

    /* renamed from: b */
    public static final Pattern f12023b = Pattern.compile("rule-id=\"(.*?)\"");

    /* renamed from: c */
    public static final Log f12024c = LogFactory.m21444a(ObjectExpirationHeaderHandler.class);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p067e.p068a.p089u.p090a.p091d.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo10576a(Object obj, HttpResponse fVar) {
        m10595a((ObjectExpirationHeaderHandler<T>) ((ObjectExpirationResult) obj), fVar);
    }

    /* renamed from: b */
    public final String m10593b(String str) {
        Matcher matcher = f12023b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: a */
    public void m10595a(T t, HttpResponse fVar) {
        String str = fVar.m10836b().get("x-amz-expiration");
        if (str != null) {
            t.setExpirationTime(m10594a(str));
            t.setExpirationTimeRuleId(m10593b(str));
        }
    }

    /* renamed from: a */
    public final Date m10594a(String str) {
        Matcher matcher = f12022a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        try {
            return ServiceUtils.m10605b(matcher.group(1));
        } catch (Exception e) {
            f12024c.mo10788b("Error parsing expiry-date from x-amz-expiration header.", e);
            return null;
        }
    }
}
