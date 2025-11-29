package p054c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.p */
/* loaded from: classes.dex */
public abstract class EventListener {

    /* renamed from: a */
    public static final EventListener f5054a = new EventListener() { // from class: c.p.1
    };

    /* compiled from: EventListener.java */
    /* renamed from: c.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC0890a {
        /* renamed from: a */
        EventListener mo21055a(Call eVar);
    }

    EventListener() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC0890a m21056a(EventListener pVar) {
        return new AbstractC0890a() { // from class: c.p.2
            @Override // p054c.EventListener.AbstractC0890a
            /* renamed from: a */
            public EventListener mo21055a(Call eVar) {
                return EventListener.this;
            }
        };
    }
}
