package com.tencent.beacon.event.p037c;

import com.tencent.beacon.base.net.p032b.Converter;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.p035a.EventStoreBean;
import com.tencent.beacon.p023a.p028e.CoreUtils;

/* renamed from: com.tencent.beacon.event.c.b */
/* loaded from: classes2.dex */
public final class EventConverterFactory extends Converter.AbstractC3290a<EventBean, EventStoreBean> {

    /* renamed from: a */
    public final C3300b f10077a = new C3300b();

    /* renamed from: b */
    public final C3299a f10078b = new C3299a();

    /* compiled from: EventConverterFactory.java */
    /* renamed from: com.tencent.beacon.event.c.b$a */
    /* loaded from: classes2.dex */
    public static final class C3299a implements Converter<EventBean, EventStoreBean> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public EventStoreBean mo12671a(EventBean eventBean) {
            EventStoreBean bVar = new EventStoreBean();
            bVar.f10062b = eventBean.getEventTime();
            bVar.f10064d = eventBean.getAppKey();
            byte[] a = CoreUtils.m12934a(eventBean);
            bVar.f10065e = a;
            if (a != null) {
                bVar.f10063c = a.length;
            }
            return bVar;
        }
    }

    /* compiled from: EventConverterFactory.java */
    /* renamed from: com.tencent.beacon.event.c.b$b */
    /* loaded from: classes2.dex */
    public static final class C3300b implements Converter<EventStoreBean, EventBean> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public EventBean mo12671a(EventStoreBean bVar) {
            Object a = CoreUtils.m12927a(bVar.f10065e);
            if (a == null || !(a instanceof EventBean)) {
                return null;
            }
            EventBean eventBean = (EventBean) a;
            eventBean.setCid(bVar.f10061a);
            return eventBean;
        }
    }

    /* renamed from: a */
    public static EventConverterFactory m12676a() {
        return new EventConverterFactory();
    }

    /* renamed from: b */
    public Converter<EventBean, EventStoreBean> m12675b() {
        return this.f10078b;
    }

    /* renamed from: c */
    public Converter<EventStoreBean, EventBean> m12674c() {
        return this.f10077a;
    }
}
