package rxc.observers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rxc.Notification;
import rxc.Observer;
import rxc.exceptions.CompositeException;
import rxc.internal.operators.CryptoBox;

@Deprecated
/* loaded from: classes6.dex */
public class TestObserver<T> implements Observer<T> {
    private static final Observer<Object> INERT = new Observer<Object>() { // from class: rxc.observers.TestObserver.1
        @Override // rxc.Observer
        public void onCompleted() {
        }

        @Override // rxc.Observer
        public void onError(Throwable th) {
        }

        @Override // rxc.Observer
        public void onNext(Object obj) {
        }
    };
    private final Observer<T> delegate;
    private final List<Notification<T>> onCompletedEvents;
    private final List<Throwable> onErrorEvents;
    private final List<T> onNextEvents;

    public TestObserver(Observer<T> observer) {
        this.onNextEvents = new ArrayList();
        this.onErrorEvents = new ArrayList();
        this.onCompletedEvents = new ArrayList();
        this.delegate = observer;
    }

    public TestObserver() {
        this.onNextEvents = new ArrayList();
        this.onErrorEvents = new ArrayList();
        this.onCompletedEvents = new ArrayList();
        this.delegate = (Observer<T>) INERT;
    }

    @Override // rxc.Observer
    public void onCompleted() {
        this.onCompletedEvents.add(Notification.createOnCompleted());
        this.delegate.onCompleted();
    }

    public List<Notification<T>> getOnCompletedEvents() {
        return Collections.unmodifiableList(this.onCompletedEvents);
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        this.onErrorEvents.add(th);
        this.delegate.onError(th);
    }

    public List<Throwable> getOnErrorEvents() {
        return Collections.unmodifiableList(this.onErrorEvents);
    }

    @Override // rxc.Observer
    public void onNext(T t) {
        this.onNextEvents.add(t);
        this.delegate.onNext(t);
    }

    public List<T> getOnNextEvents() {
        return Collections.unmodifiableList(this.onNextEvents);
    }

    public List<Object> getEvents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.onNextEvents);
        arrayList.add(this.onErrorEvents);
        arrayList.add(this.onCompletedEvents);
        return Collections.unmodifiableList(arrayList);
    }

    public void assertReceivedOnNext(List<T> list) {
        if (this.onNextEvents.size() != list.size()) {
            assertionError(CryptoBox.decrypt("EB84AD79BA416284F7992B7815A24657CE39A248C30DD97843F69ECE98C9E89902607C7122923CE5CD718F06E9F135A6") + list.size() + CryptoBox.decrypt("ECDF2FA3AC2DF306F2A957C92FFC5A46") + this.onNextEvents.size() + ".\nProvided values: " + list + "\nActual values: " + this.onNextEvents + "\n");
        }
        for (int i = 0; i < list.size(); i++) {
            T t = list.get(i);
            T t2 = this.onNextEvents.get(i);
            if (t == null) {
                if (t2 != null) {
                    assertionError(CryptoBox.decrypt("3D5487473AD2FD3790E29025E5883DFAC9D13429254018BB") + i + CryptoBox.decrypt("71488CF98E100697D3AE313A6A683CDF427BCCC1FADE9DB2AA5DD83B915B90623BF4A46E8A9BC57A") + t2 + "]\n");
                }
            } else if (!t.equals(t2)) {
                StringBuilder sb = new StringBuilder();
                sb.append(CryptoBox.decrypt("3D5487473AD2FD3790E29025E5883DFAC9D13429254018BB"));
                sb.append(i);
                sb.append(CryptoBox.decrypt("71488CF98E100697D3AE313A6A683CDF128A97626A50214B"));
                sb.append(t);
                sb.append(CryptoBox.decrypt("25D08FB69C9CBF86"));
                sb.append(t.getClass().getSimpleName());
                sb.append(CryptoBox.decrypt("88319DB623371E1E3E52A5919A903F31"));
                sb.append(t2);
                sb.append(CryptoBox.decrypt("25D08FB69C9CBF86"));
                sb.append(t2 != null ? t2.getClass().getSimpleName() : CryptoBox.decrypt("0F31533B38A6C55D"));
                sb.append(")\n");
                assertionError(sb.toString());
            }
        }
    }

    public void assertTerminalEvent() {
        if (this.onErrorEvents.size() > 1) {
            assertionError(CryptoBox.decrypt("64D2F2E5A0B400109D2B5AD854180DCC376AB85994A37FDC94D1C18C5D354ADF") + this.onErrorEvents.size());
        }
        if (this.onCompletedEvents.size() > 1) {
            assertionError(CryptoBox.decrypt("64D2F2E5A0B40010F2D0FDBA23CD12E06581255965F9139A6FD33635308271E5") + this.onCompletedEvents.size());
        }
        if (this.onCompletedEvents.size() == 1 && this.onErrorEvents.size() == 1) {
            assertionError(CryptoBox.decrypt("2DA93E3A1FB2D56F574B948433F4E86D36DE0D467F14AF2063D9A155488DB2E4142E5BB591EFD05A14DBABA059A0D8B0E3E62328ACE42F021561C3EC1E1CCEE6073F78EADE2654D9"));
        }
        if (this.onCompletedEvents.isEmpty() && this.onErrorEvents.isEmpty()) {
            assertionError(CryptoBox.decrypt("AF2A289CCA85EB61D4A651B9220C17ACBBACCD22E91FF69D458EE8678A0FE4E2"));
        }
    }

    final void assertionError(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 32);
        sb.append(str);
        sb.append(CryptoBox.decrypt("D328DDDF60061D3F"));
        int size = this.onCompletedEvents.size();
        sb.append(size);
        sb.append(CryptoBox.decrypt("D134208B3AC007DB93C96E7427184F8D"));
        if (size != 1) {
            sb.append('s');
        }
        sb.append(')');
        if (!this.onErrorEvents.isEmpty()) {
            int size2 = this.onErrorEvents.size();
            sb.append(CryptoBox.decrypt("F1DCF5DEA9D6A7B2"));
            sb.append(size2);
            sb.append(CryptoBox.decrypt("7D6B2D5D3DBFAE29"));
            if (size2 != 1) {
                sb.append('s');
            }
            sb.append(')');
        }
        AssertionError assertionError = new AssertionError(sb.toString());
        if (!this.onErrorEvents.isEmpty()) {
            if (this.onErrorEvents.size() == 1) {
                assertionError.initCause(this.onErrorEvents.get(0));
            } else {
                assertionError.initCause(new CompositeException(this.onErrorEvents));
            }
        }
        throw assertionError;
    }
}
