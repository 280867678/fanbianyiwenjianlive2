package e.a.u.a.d;

import com.amazonaws.logging.LogFactory;
import e.a.m.f;
import e.a.o.c;
import e.a.u.a.d.i;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: ObjectExpirationHeaderHandler.java */
/* loaded from: classes.dex */
public class h<T extends i> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f7780a = Pattern.compile("expiry-date=\"(.*?)\"");

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f7781b = Pattern.compile("rule-id=\"(.*?)\"");

    /* renamed from: c  reason: collision with root package name */
    public static final c f7782c = LogFactory.a(h.class);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.a.u.a.d.e
    public /* bridge */ /* synthetic */ void a(Object obj, f fVar) {
        a((h<T>) ((i) obj), fVar);
    }

    public final String b(String str) {
        Matcher matcher = f7781b.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public void a(T t, f fVar) {
        String str = fVar.b().get("x-amz-expiration");
        if (str != null) {
            t.setExpirationTime(a(str));
            t.setExpirationTimeRuleId(b(str));
        }
    }

    public final Date a(String str) {
        Matcher matcher = f7780a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        try {
            return d0.b(matcher.group(1));
        } catch (Exception e2) {
            f7782c.b("Error parsing expiry-date from x-amz-expiration header.", e2);
            return null;
        }
    }
}
