package kotlin.p495b;

import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aJ\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001aL\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a\u001a\u0010\u0010\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001aJ\u0010\u0010\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001aL\u0010\u0010\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a$\u0010\u0011\u001a\u00020\f2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a0\u0010\u0012\u001a\u00020\f*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00072\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a8\u0010\u0012\u001a\u00020\f*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a0\u0010\u0012\u001a\u00020\f*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a8\u0010\u0012\u001a\u00020\f*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a8\u0010\u0015\u001a\u00020\f*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b\u001a8\u0010\u0015\u001a\u00020\f*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0019\b\u0004\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0087\b¨\u0006\u0016"}, m10020e = {"fixedRateTimer", "Ljava/util/Timer;", "name", "", "daemon", "", "startAt", "Ljava/util/Date;", "period", "", "action", "Lkotlin/Function1;", "Ljava/util/TimerTask;", "", "Lkotlin/ExtensionFunctionType;", "initialDelay", "timer", "timerTask", "schedule", AopConstants.TIME_KEY, "delay", "scheduleAtFixedRate", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "TimersKt")
/* renamed from: kotlin.b.c */
/* loaded from: classes.dex */
public final class C19181c {
    @AbstractC19477f
    /* renamed from: a */
    private static final TimerTask m14208a(@AbstractC21186d Timer timer, long j, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        C19182a aVar = new C19182a(bVar);
        timer.schedule(aVar, j);
        return aVar;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final TimerTask m14206a(@AbstractC21186d Timer timer, Date date, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        C19182a aVar = new C19182a(bVar);
        timer.schedule(aVar, date);
        return aVar;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final TimerTask m14209a(@AbstractC21186d Timer timer, long j, long j2, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        C19182a aVar = new C19182a(bVar);
        timer.schedule(aVar, j, j2);
        return aVar;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final TimerTask m14207a(@AbstractC21186d Timer timer, Date date, long j, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        C19182a aVar = new C19182a(bVar);
        timer.schedule(aVar, date, j);
        return aVar;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final TimerTask m14200b(@AbstractC21186d Timer timer, long j, long j2, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        C19182a aVar = new C19182a(bVar);
        timer.scheduleAtFixedRate(aVar, j, j2);
        return aVar;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final TimerTask m14199b(@AbstractC21186d Timer timer, Date date, long j, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        C19182a aVar = new C19182a(bVar);
        timer.scheduleAtFixedRate(aVar, date, j);
        return aVar;
    }

    @AbstractC21186d
    @AbstractC19145ae
    /* renamed from: a */
    public static final Timer m14214a(@AbstractC21187e String str, boolean z) {
        return str == null ? new Timer(z) : new Timer(str, z);
    }

    /* renamed from: a */
    static /* synthetic */ Timer m14212a(String str, boolean z, long j, long j2, AbstractC19518b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        Timer a = m14214a(str, z);
        a.schedule(new C19182a(bVar), j, j2);
        return a;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final Timer m14213a(String str, boolean z, long j, long j2, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        Timer a = m14214a(str, z);
        a.schedule(new C19182a(bVar), j, j2);
        return a;
    }

    /* renamed from: a */
    static /* synthetic */ Timer m14210a(String str, boolean z, Date date, long j, AbstractC19518b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Timer a = m14214a(str, z);
        a.schedule(new C19182a(bVar), date, j);
        return a;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final Timer m14211a(String str, boolean z, Date date, long j, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        Timer a = m14214a(str, z);
        a.schedule(new C19182a(bVar), date, j);
        return a;
    }

    /* renamed from: b */
    static /* synthetic */ Timer m14203b(String str, boolean z, long j, long j2, AbstractC19518b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        Timer a = m14214a(str, z);
        a.scheduleAtFixedRate(new C19182a(bVar), j, j2);
        return a;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final Timer m14204b(String str, boolean z, long j, long j2, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        Timer a = m14214a(str, z);
        a.scheduleAtFixedRate(new C19182a(bVar), j, j2);
        return a;
    }

    /* renamed from: b */
    static /* synthetic */ Timer m14201b(String str, boolean z, Date date, long j, AbstractC19518b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Timer a = m14214a(str, z);
        a.scheduleAtFixedRate(new C19182a(bVar), date, j);
        return a;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final Timer m14202b(String str, boolean z, Date date, long j, AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        Timer a = m14214a(str, z);
        a.scheduleAtFixedRate(new C19182a(bVar), date, j);
        return a;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m10020e = {"kotlin/concurrent/TimersKt$timerTask$1", "Ljava/util/TimerTask;", "run", "", "kotlin-stdlib"})
    /* renamed from: kotlin.b.c$a */
    /* loaded from: classes.dex */
    public static final class C19182a extends TimerTask {

        /* renamed from: a */
        final /* synthetic */ AbstractC19518b f59799a;

        public C19182a(AbstractC19518b bVar) {
            this.f59799a = bVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f59799a.invoke(this);
        }
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final TimerTask m14205a(AbstractC19518b<? super TimerTask, C19193bi> bVar) {
        return new C19182a(bVar);
    }
}
