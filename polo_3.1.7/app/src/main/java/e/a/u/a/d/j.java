package e.a.u.a.d;

import com.amazonaws.logging.LogFactory;
import e.a.m.f;
import e.a.o.c;
import e.a.u.a.d.k;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: ObjectRestoreHeaderHandler.java */
/* loaded from: classes.dex */
public class j<T extends k> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f7783a = Pattern.compile("expiry-date=\"(.*?)\"");

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f7784b = Pattern.compile("ongoing-request=\"(.*?)\"");

    /* renamed from: c  reason: collision with root package name */
    public static final c f7785c = LogFactory.a(j.class);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.a.u.a.d.e
    public /* bridge */ /* synthetic */ void a(Object obj, f fVar) {
        a((j<T>) ((k) obj), fVar);
    }

    public final Date b(String str) {
        Matcher matcher = f7783a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        try {
            return d0.b(matcher.group(1));
        } catch (Exception e2) {
            f7785c.b("Error parsing expiry-date from x-amz-restore header.", e2);
            return null;
        }
    }

    public void a(T t, f fVar) {
        String str = fVar.b().get("x-amz-restore");
        if (str != null) {
            t.setRestoreExpirationTime(b(str));
            Boolean a2 = a(str);
            if (a2 != null) {
                t.setOngoingRestore(a2.booleanValue());
            }
        }
    }

    public final Boolean a(String str) {
        Matcher matcher = f7784b.matcher(str);
        if (matcher.find()) {
            return Boolean.valueOf(Boolean.parseBoolean(matcher.group(1)));
        }
        return null;
    }
}
