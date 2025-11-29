package cd;

import android.arch.lifecycle.Lifecycle;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C23044 {

    /* renamed from: ̖̖̖  reason: not valid java name and contains not printable characters */
    public static C23044 f69763 = new C23044();

    /* renamed from: ̖̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69764 = 1;

    /* renamed from: ̖̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69765 = 2;

    /* renamed from: ̖̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69766 = 0;

    /* renamed from: ̙̙̖  reason: not valid java name and contains not printable characters */
    private final Map<Class, C23043> f69768 = new HashMap();

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    private final Map<Class, Boolean> f69767 = new HashMap();

    C23044() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public boolean m68667(Class cls) {
        if (this.f69767.containsKey(cls)) {
            return this.f69767.get(cls).booleanValue();
        }
        Method[] methodArr = m68668(cls);
        for (Method method : methodArr) {
            if (((AbstractC22797) method.getAnnotation(AbstractC22797.class)) != null) {
                m68666(cls, methodArr);
                return true;
            }
        }
        this.f69767.put(cls, false);
        return false;
    }

    /* renamed from: ̖ */
    private Method[] m68668(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException(CryptoBox.decrypt("B82C9993361F01B2CD818088C37607004DE3F0410C4CC2B3FD3468685485BF7D42A1E420900606D099C60CDAEBBE11FFE164B3E5E2B90898BB3BC978F8EF47974A4DDA9A738200C667BAE849D96780AA5CA382F4B02748489BB035A9AAAC087A027BC88E56F2A8D2608049F808DDA2134C123ECE4065DE5B0C2AC7FF8A95E33E8EC201DE8508544F555C5F91AB1206D9E6A40E5BCF5169CB279489BE2DA68BA16A343163C3B64202835626850BBE294DC05753119F50AAFE6E558669D35AA8B4C0966423E589FDFC1CDA931CDBEBD30704A0F738637E517BC298E53826C0CF136A73BE95E7FF64232DB8576A4F8A0A0AD96474FEAD27A26C6E21DC3AE01CC36F3B2EC72DC7BF2D092353C789BACB97CF30B06AF5C6C7AC1784411FD7D46A992FA52C15B95D5CF642247566FE759553A1CFBE1B95673F4E591AAEE9FEAE5C2A5EA3FD0CE658CF32FB"), e);
        }
    }

    /* renamed from: ̗̙ */
    public C23043 m68664(Class cls) {
        C23043 r0 = this.f69768.get(cls);
        return r0 != null ? r0 : m68666(cls, null);
    }

    /* renamed from: ̗ */
    private void m68665(Map<C23048, Lifecycle.Event> map, C23048 r5, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = map.get(r5);
        if (event2 != null && event != event2) {
            Method method = r5.f69770;
            throw new IllegalArgumentException(CryptoBox.decrypt("F4CC03FFB90338DD") + method.getName() + CryptoBox.decrypt("44D2D6EFC45D423A") + cls.getName() + CryptoBox.decrypt("16939471BB0341DB25B6438E8A116A2A241FC13D0B18000C6284AF2F49FC268021B353859A7F52EC0B4983F4F4DD5FA24AC13E4843A56BDF2CA928976CCA4E1B395521A7F5C9A3C5") + CryptoBox.decrypt("AAB0FE45ACAC62EF") + event2 + CryptoBox.decrypt("DA18B7E0616B66C2A825F6BC959CE8AF") + event);
        } else if (event2 == null) {
            map.put(r5, event);
        }
    }

    /* renamed from: ̗ */
    private C23043 m68666(Class cls, @AbstractC22926 Method[] methodArr) {
        int i;
        C23043 r0;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (r0 = m68664(superclass)) == null)) {
            hashMap.putAll(r0.f69761);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C23048, Lifecycle.Event> entry : m68664(cls2).f69761.entrySet()) {
                m68665(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m68668(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            AbstractC22797 r6 = (AbstractC22797) method.getAnnotation(AbstractC22797.class);
            if (r6 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else if (parameterTypes[0].isAssignableFrom(AbstractC23050.class)) {
                    i = 1;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("1C6FBC67A68450A54615109969F82436E70096C1CDF002AD05137521726FDDBF549616A2C1282ED306FCC309443839BDD8F2D9AD80D35BE641CB074C20AB67C41291941CFD311A45"));
                }
                Lifecycle.Event event = r6.m73196();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.Event.class)) {
                        throw new IllegalArgumentException(CryptoBox.decrypt("1C6FBC67A68450A54615109969F82436E70096C1CDF002ADD5A01FACCD502D035B24FE92D71E0385F9AB5E58ECBC2102EB9AEBE05C02215F"));
                    } else if (event == Lifecycle.Event.ON_ANY) {
                        i = 2;
                    } else {
                        throw new IllegalArgumentException(CryptoBox.decrypt("807AE2362C9AA713B635E6BD1CC3E2B66802C76A446143EF87245ACA7E60389FFBA1810F21E01B88B037CED33001247D"));
                    }
                }
                if (parameterTypes.length <= 2) {
                    m68665(hashMap, new C23048(i, method), event, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("E8383BC7E127B63A08180103A9A761D6C754C30495322063ABE7C29D256D5DD8"));
                }
            }
        }
        C23043 r13 = new C23043(hashMap);
        this.f69768.put(cls, r13);
        this.f69767.put(cls, Boolean.valueOf(z));
        return r13;
    }
}
