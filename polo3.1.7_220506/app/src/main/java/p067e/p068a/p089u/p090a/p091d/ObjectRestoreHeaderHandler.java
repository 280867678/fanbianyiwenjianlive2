package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.logging.LogFactory;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p075o.Log;
import p067e.p068a.p089u.p090a.p091d.ObjectRestoreResult;

/* renamed from: e.a.u.a.d.j */
/* loaded from: classes.dex */
public class ObjectRestoreHeaderHandler<T extends ObjectRestoreResult> implements HeaderHandler<T> {

    /* renamed from: a */
    public static final Pattern f12025a = Pattern.compile("expiry-date=\"(.*?)\"");

    /* renamed from: b */
    public static final Pattern f12026b = Pattern.compile("ongoing-request=\"(.*?)\"");

    /* renamed from: c */
    public static final Log f12027c = LogFactory.m21444a(ObjectRestoreHeaderHandler.class);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p067e.p068a.p089u.p090a.p091d.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo10576a(Object obj, HttpResponse fVar) {
        m10592a((ObjectRestoreHeaderHandler<T>) ((ObjectRestoreResult) obj), fVar);
    }

    /* renamed from: b */
    public final Date m10590b(String str) {
        Matcher matcher = f12025a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        try {
            return ServiceUtils.m10605b(matcher.group(1));
        } catch (Exception e) {
            f12027c.mo10788b("Error parsing expiry-date from x-amz-restore header.", e);
            return null;
        }
    }

    /* renamed from: a */
    public void m10592a(T t, HttpResponse fVar) {
        String str = fVar.m10836b().get("x-amz-restore");
        if (str != null) {
            t.setRestoreExpirationTime(m10590b(str));
            Boolean a = m10591a(str);
            if (a != null) {
                t.setOngoingRestore(a.booleanValue());
            }
        }
    }

    /* renamed from: a */
    public final Boolean m10591a(String str) {
        Matcher matcher = f12026b.matcher(str);
        if (matcher.find()) {
            return Boolean.valueOf(Boolean.parseBoolean(matcher.group(1)));
        }
        return null;
    }
}
