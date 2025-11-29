package cd;

import com.cloudinject.feature.ann.Dex2C;
import java.io.InputStream;
import java.net.URL;
import java.util.Hashtable;
import java.util.Map;
import rxc.Observable;
import rxc.Subscriber;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̙̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22401 {
    /* renamed from: ̗ */
    public static void m69559(final String str, final Map<String, String> map, AbstractC22380<String> r4) {
        if (C22415.m69530(map)) {
            map = new Hashtable<>();
        }
        if (!C22415.m69520(str)) {
            new C22381(new Observable.OnSubscribe() { // from class: cd.-$$Lambda$̖̖̙̖̙̗$BRPRZvXpkGjQunc2mwm4NPwPotA
                @Override // rxc.functions.Action1
                public final void call(Object obj) {
                    C22401.m69560(str, map, (Subscriber) obj);
                }
            }).m69591(r4);
            return;
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("B95C2A929A9FD5A7CFD2C19662D4D8E2"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̖ */
    public static /* synthetic */ void m69560(String str, Map map, Subscriber subscriber) {
        String str2 = C22402.m69555(str, 0, map);
        if (C22415.m69520(str2)) {
            subscriber.onError(new IllegalArgumentException());
        } else {
            subscriber.onNext(str2);
        }
    }

    /* renamed from: ̖ */
    public static void m69561(final String str, final Map<String, String> map, AbstractC22380<String> r4) {
        if (C22415.m69530(map)) {
            map = new Hashtable<>();
        }
        if (!C22415.m69520(str)) {
            new C22381(new Observable.OnSubscribe() { // from class: cd.-$$Lambda$̖̖̙̖̙̗$jAFtYz6XiZUUo-QebsHkuUkYMng
                @Override // rxc.functions.Action1
                public final void call(Object obj) {
                    C22401.m69558(str, map, (Subscriber) obj);
                }
            }).m69591(r4);
            return;
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("B95C2A929A9FD5A7CFD2C19662D4D8E2"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public static /* synthetic */ void m69558(String str, Map map, Subscriber subscriber) {
        String str2 = C22402.m69553(str, 0, map);
        if (C22415.m69520(str2)) {
            subscriber.onError(new IllegalArgumentException());
        } else {
            subscriber.onNext(str2);
        }
    }

    /* renamed from: ̗̙̗̗  reason: not valid java name and contains not printable characters */
    public static InputStream m72723(String str) {
        try {
            return new URL(str).openStream();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
