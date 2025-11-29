package tencent.p251ha;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import tencent.p375la.SystemClock;

/* compiled from: Utils.java */
/* renamed from: tencent.ha.k */
/* loaded from: classes.dex */
public final class C2248k {

    /* renamed from: b */
    public static final long f10198b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c */
    public static final Pattern f10199c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d */
    public static C2248k f10200d;

    /* renamed from: a */
    public final SystemClock f10201a;

    public C2248k(SystemClock aVar) {
        this.f10201a = aVar;
    }

    /* renamed from: c */
    public static C2248k m8301c() {
        if (SystemClock.f13259a == null) {
            SystemClock.f13259a = new SystemClock();
        }
        SystemClock aVar = SystemClock.f13259a;
        if (f10200d == null) {
            f10200d = new C2248k(aVar);
        }
        return f10200d;
    }

    /* renamed from: a */
    public long m8303a() {
        Objects.requireNonNull(this.f10201a);
        return System.currentTimeMillis();
    }

    /* renamed from: b */
    public long m8302b() {
        return TimeUnit.MILLISECONDS.toSeconds(m8303a());
    }
}
