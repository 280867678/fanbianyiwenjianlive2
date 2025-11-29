package tencent.p740x3;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* renamed from: tencent.x3.c3 */
/* loaded from: classes.dex */
public final class C6366c3 extends AbstractC6381d3 {

    /* renamed from: o */
    public static EnumC6626v6[] f24151o = {EnumC6626v6.SESSION_INFO, EnumC6626v6.APP_INFO, EnumC6626v6.REPORTED_ID, EnumC6626v6.DEVICE_PROPERTIES, EnumC6626v6.NOTIFICATION, EnumC6626v6.REFERRER, EnumC6626v6.LAUNCH_OPTIONS, EnumC6626v6.CONSENT, EnumC6626v6.APP_STATE, EnumC6626v6.NETWORK, EnumC6626v6.LOCALE, EnumC6626v6.TIMEZONE, EnumC6626v6.APP_ORIENTATION, EnumC6626v6.DYNAMIC_SESSION_INFO, EnumC6626v6.LOCATION, EnumC6626v6.USER_ID, EnumC6626v6.BIRTHDATE, EnumC6626v6.GENDER};

    /* renamed from: p */
    public static EnumC6626v6[] f24152p = {EnumC6626v6.ORIGIN_ATTRIBUTE};

    /* renamed from: m */
    public EnumMap<EnumC6626v6, AbstractC6642w6> f24153m = new EnumMap<>(EnumC6626v6.class);

    /* renamed from: n */
    public EnumMap<EnumC6626v6, List<AbstractC6642w6>> f24154n = new EnumMap<>(EnumC6626v6.class);

    /* renamed from: tencent.x3.c3$a */
    /* loaded from: classes.dex */
    public class C6367a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24155a;

        public C6367a(AbstractC6642w6 w6Var) {
            this.f24155a = w6Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6366c3.this.m1608o(this.f24155a);
            C6366c3 c3Var = C6366c3.this;
            AbstractC6642w6 w6Var = this.f24155a;
            EnumC6626v6 a = w6Var.mo1464a();
            List<AbstractC6642w6> arrayList = new ArrayList<>();
            if (c3Var.f24153m.containsKey(a)) {
                c3Var.f24153m.put((EnumMap<EnumC6626v6, AbstractC6642w6>) a, (EnumC6626v6) w6Var);
            }
            if (c3Var.f24154n.containsKey(a)) {
                if (c3Var.f24154n.get(a) != null) {
                    arrayList = c3Var.f24154n.get(a);
                }
                arrayList.add(w6Var);
                c3Var.f24154n.put((EnumMap<EnumC6626v6, List<AbstractC6642w6>>) a, (EnumC6626v6) arrayList);
            }
            if (EnumC6626v6.FLUSH_FRAME.equals(this.f24155a.mo1464a())) {
                for (Map.Entry<EnumC6626v6, AbstractC6642w6> entry : C6366c3.this.f24153m.entrySet()) {
                    AbstractC6642w6 value = entry.getValue();
                    if (value != null) {
                        C6366c3.this.m1608o(value);
                    }
                }
                for (Map.Entry<EnumC6626v6, List<AbstractC6642w6>> entry2 : C6366c3.this.f24154n.entrySet()) {
                    List<AbstractC6642w6> value2 = entry2.getValue();
                    if (!(value2 == null || value2.size() == 0)) {
                        for (int i = 0; i < value2.size(); i++) {
                            C6366c3.this.m1608o(value2.get(i));
                        }
                    }
                }
            }
        }
    }

    public C6366c3(AbstractC6664y2 y2Var) {
        super("StickyModule", y2Var);
        for (EnumC6626v6 v6Var : f24151o) {
            this.f24153m.put((EnumMap<EnumC6626v6, AbstractC6642w6>) v6Var, (EnumC6626v6) null);
        }
        for (EnumC6626v6 v6Var2 : f24152p) {
            this.f24154n.put((EnumMap<EnumC6626v6, List<AbstractC6642w6>>) v6Var2, (EnumC6626v6) null);
        }
    }

    @Override // tencent.p740x3.AbstractC6381d3
    /* renamed from: k */
    public final void mo1486k(AbstractC6642w6 w6Var) {
        mo1542e(new C6367a(w6Var));
    }
}
