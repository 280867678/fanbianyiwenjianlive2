package com.tencent.beacon.event.c;

import com.tencent.beacon.base.net.b.c;
import com.tencent.beacon.event.EventBean;

/* compiled from: EventConverterFactory.java */
/* loaded from: classes2.dex */
public final class b extends c.a<EventBean, com.tencent.beacon.event.a.b> {

    /* renamed from: a  reason: collision with root package name */
    public final C0042b f6146a = new C0042b();

    /* renamed from: b  reason: collision with root package name */
    public final a f6147b = new a();

    /* compiled from: EventConverterFactory.java */
    /* loaded from: classes2.dex */
    public static final class a implements c<EventBean, com.tencent.beacon.event.a.b> {
        public com.tencent.beacon.event.a.b a(EventBean eventBean) {
            com.tencent.beacon.event.a.b bVar = new com.tencent.beacon.event.a.b();
            bVar.f6131b = eventBean.getEventTime();
            bVar.f6133d = eventBean.getAppKey();
            byte[] a2 = com.tencent.beacon.a.e.b.a(eventBean);
            bVar.f6134e = a2;
            if (a2 != null) {
                bVar.f6132c = a2.length;
            }
            return bVar;
        }
    }

    /* compiled from: EventConverterFactory.java */
    /* renamed from: com.tencent.beacon.event.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0042b implements c<com.tencent.beacon.event.a.b, EventBean> {
        public EventBean a(com.tencent.beacon.event.a.b bVar) {
            Object a2 = com.tencent.beacon.a.e.b.a(bVar.f6134e);
            if (a2 == null || !(a2 instanceof EventBean)) {
                return null;
            }
            EventBean eventBean = (EventBean) a2;
            eventBean.setCid(bVar.f6130a);
            return eventBean;
        }
    }

    public static b a() {
        return new b();
    }

    public c<EventBean, com.tencent.beacon.event.a.b> b() {
        return this.f6147b;
    }

    public c<com.tencent.beacon.event.a.b, EventBean> c() {
        return this.f6146a;
    }
}
