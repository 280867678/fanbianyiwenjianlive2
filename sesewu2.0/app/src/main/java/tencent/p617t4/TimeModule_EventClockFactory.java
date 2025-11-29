package tencent.p617t4;

/* renamed from: tencent.t4.b */
/* loaded from: classes.dex */
public final class TimeModule_EventClockFactory implements Object<Clock> {

    /* compiled from: TimeModule_EventClockFactory.java */
    /* renamed from: tencent.t4.b$a */
    /* loaded from: classes.dex */
    public static final class C5392a {

        /* renamed from: a */
        public static final TimeModule_EventClockFactory f20452a = new TimeModule_EventClockFactory();
    }

    public Object get() {
        return new WallTimeClock();
    }
}
