package cd;

import android.arch.lifecycle.Lifecycle;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C23049 extends Lifecycle {
    private static final String LOG_TAG = "LifecycleRegistry";

    /* renamed from: ̗̙̖̙  reason: not valid java name and contains not printable characters */
    private final WeakReference<AbstractC23050> f69778;

    /* renamed from: ̗̖̙̙  reason: not valid java name and contains not printable characters */
    private C1112<AbstractC23051, C22677> f69775 = new C1112<>();

    /* renamed from: ̗̙̙̙  reason: not valid java name and contains not printable characters */
    private int f69779 = 0;

    /* renamed from: ̗̖̖̙  reason: not valid java name and contains not printable characters */
    private boolean f69773 = false;

    /* renamed from: ̗̙̖̗  reason: not valid java name and contains not printable characters */
    private boolean f69777 = false;

    /* renamed from: ̗̙̖̖  reason: not valid java name and contains not printable characters */
    private ArrayList<Lifecycle.State> f69776 = new ArrayList<>();

    /* renamed from: ̗̖̙̗  reason: not valid java name and contains not printable characters */
    private Lifecycle.State f69774 = Lifecycle.State.INITIALIZED;

    public C23049(@AbstractC22905 AbstractC23050 r2) {
        this.f69778 = new WeakReference<>(r2);
    }

    @AbstractC22624
    /* renamed from: ̗ */
    public void m68650(@AbstractC22905 Lifecycle.State state) {
        m68656(state);
    }

    /* renamed from: ̗ */
    public void m68651(@AbstractC22905 Lifecycle.Event event) {
        m68656(m68657(event));
    }

    /* renamed from: ̖ */
    private void m68656(Lifecycle.State state) {
        if (this.f69774 != state) {
            this.f69774 = state;
            if (this.f69773 || this.f69779 != 0) {
                this.f69777 = true;
                return;
            }
            this.f69773 = true;
            sync();
            this.f69773 = false;
        }
    }

    /* renamed from: ̖̗ */
    private boolean m68653() {
        if (this.f69775.size() == 0) {
            return true;
        }
        Lifecycle.State state = this.f69775.m69125().getValue().f68620;
        Lifecycle.State state2 = this.f69775.m69126().getValue().f68620;
        return state == state2 && this.f69774 == state2;
    }

    /* renamed from: ̗̙ */
    private Lifecycle.State m68644(AbstractC23051 r3) {
        Map.Entry<AbstractC23051, C22677> entry = this.f69775.m68672(r3);
        Lifecycle.State state = null;
        Lifecycle.State state2 = entry != null ? entry.getValue().f68620 : null;
        if (!this.f69776.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.f69776;
            state = arrayList.get(arrayList.size() - 1);
        }
        return m68649(m68649(this.f69774, state2), state);
    }

    /* renamed from: ̗ */
    public void m68648(@AbstractC22905 AbstractC23051 r7) {
        AbstractC23050 r0;
        C22677 r1 = new C22677(r7, this.f69774 == Lifecycle.State.DESTROYED ? Lifecycle.State.DESTROYED : Lifecycle.State.INITIALIZED);
        if (this.f69775.putIfAbsent(r7, r1) == null && (r0 = this.f69778.get()) != null) {
            boolean z = this.f69779 != 0 || this.f69773;
            Lifecycle.State state = m68644(r7);
            this.f69779++;
            while (r1.f68620.compareTo(state) < 0 && this.f69775.contains(r7)) {
                m68645(r1.f68620);
                r1.m69221(r0, m68647(r1.f68620));
                m68654();
                state = m68644(r7);
            }
            if (!z) {
                sync();
            }
            this.f69779--;
        }
    }

    /* renamed from: ̖̖ */
    private void m68654() {
        ArrayList<Lifecycle.State> arrayList = this.f69776;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: ̗̙ */
    private void m68645(Lifecycle.State state) {
        this.f69776.add(state);
    }

    /* renamed from: ̖ */
    public void m68655(@AbstractC22905 AbstractC23051 r2) {
        this.f69775.remove(r2);
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public int m73463() {
        return this.f69775.size();
    }

    @AbstractC22905
    /* renamed from: ̙̖ */
    public Lifecycle.State m68643() {
        return this.f69774;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public static Lifecycle.State m68657(Lifecycle.Event event) {
        switch (event) {
            case ON_CREATE:
            case ON_STOP:
                return Lifecycle.State.CREATED;
            case ON_START:
            case ON_PAUSE:
                return Lifecycle.State.STARTED;
            case ON_RESUME:
                return Lifecycle.State.RESUMED;
            case ON_DESTROY:
                return Lifecycle.State.DESTROYED;
            default:
                throw new IllegalArgumentException(CryptoBox.decrypt("34BD8335CA1FA9FF8941E8E011555C5379FA7C8C65323F86") + event);
        }
    }

    /* renamed from: ̗̗ */
    private static Lifecycle.Event m68646(Lifecycle.State state) {
        switch (state) {
            case INITIALIZED:
                throw new IllegalArgumentException();
            case CREATED:
                return Lifecycle.Event.ON_DESTROY;
            case STARTED:
                return Lifecycle.Event.ON_STOP;
            case RESUMED:
                return Lifecycle.Event.ON_PAUSE;
            case DESTROYED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException(CryptoBox.decrypt("34BD8335CA1FA9FFA51E06502AAFA01DF1042592507380B5") + state);
        }
    }

    /* renamed from: ̗̖ */
    private static Lifecycle.Event m68647(Lifecycle.State state) {
        switch (state) {
            case INITIALIZED:
            case DESTROYED:
                return Lifecycle.Event.ON_CREATE;
            case CREATED:
                return Lifecycle.Event.ON_START;
            case STARTED:
                return Lifecycle.Event.ON_RESUME;
            case RESUMED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException(CryptoBox.decrypt("34BD8335CA1FA9FFA51E06502AAFA01DF1042592507380B5") + state);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ̙̗ */
    private void m68642(AbstractC23050 r6) {
        C22743<AbstractC23051, C22677>.C22783 r0 = this.f69775.m69127();
        while (r0.hasNext() && !this.f69777) {
            Map.Entry entry = (Map.Entry) r0.next();
            C22677 r2 = (C22677) entry.getValue();
            while (r2.f68620.compareTo(this.f69774) < 0 && !this.f69777 && this.f69775.contains(entry.getKey())) {
                m68645(r2.f68620);
                r2.m69221(r6, m68647(r2.f68620));
                m68654();
            }
        }
    }

    /* renamed from: ̖̙ */
    private void m68652(AbstractC23050 r6) {
        Iterator<Map.Entry<AbstractC23051, C22677>> descendingIterator = this.f69775.descendingIterator();
        while (descendingIterator.hasNext() && !this.f69777) {
            Map.Entry<AbstractC23051, C22677> next = descendingIterator.next();
            C22677 value = next.getValue();
            while (value.f68620.compareTo(this.f69774) > 0 && !this.f69777 && this.f69775.contains(next.getKey())) {
                Lifecycle.Event event = m68646(value.f68620);
                m68645(m68657(event));
                value.m69221(r6, event);
                m68654();
            }
        }
    }

    private void sync() {
        AbstractC23050 r0 = this.f69778.get();
        if (r0 == null) {
            Log.w(CryptoBox.decrypt("C143F7D6FB88D6EC80A9036DEC2E5678A4D1B4A08A68E622"), "LifecycleOwner is garbage collected, you shouldn't try dispatch new events from it.");
            return;
        }
        while (!m68653()) {
            this.f69777 = false;
            if (this.f69774.compareTo(this.f69775.m69125().getValue().f68620) < 0) {
                m68652(r0);
            }
            Map.Entry<AbstractC23051, C22677> entry = this.f69775.m69126();
            if (!this.f69777 && entry != null && this.f69774.compareTo(entry.getValue().f68620) > 0) {
                m68642(r0);
            }
        }
        this.f69777 = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public static Lifecycle.State m68649(@AbstractC22905 Lifecycle.State state, @AbstractC22926 Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }
}
