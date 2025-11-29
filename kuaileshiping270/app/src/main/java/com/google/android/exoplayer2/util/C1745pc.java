package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.pc */
/* loaded from: classes6.dex */
public final class C1745pc extends AbstractC1781qc {
    public static EnumC1430gg[] OooOOo = {EnumC1430gg.SESSION_INFO, EnumC1430gg.APP_INFO, EnumC1430gg.REPORTED_ID, EnumC1430gg.DEVICE_PROPERTIES, EnumC1430gg.NOTIFICATION, EnumC1430gg.REFERRER, EnumC1430gg.LAUNCH_OPTIONS, EnumC1430gg.CONSENT, EnumC1430gg.APP_STATE, EnumC1430gg.NETWORK, EnumC1430gg.LOCALE, EnumC1430gg.TIMEZONE, EnumC1430gg.APP_ORIENTATION, EnumC1430gg.DYNAMIC_SESSION_INFO, EnumC1430gg.LOCATION, EnumC1430gg.USER_ID, EnumC1430gg.BIRTHDATE, EnumC1430gg.GENDER};
    public static EnumC1430gg[] OooOOoo = {EnumC1430gg.ORIGIN_ATTRIBUTE};
    public EnumMap<EnumC1430gg, AbstractC1499ig> OooOOOo = new EnumMap<>(EnumC1430gg.class);
    public EnumMap<EnumC1430gg, List<AbstractC1499ig>> OooOOo0 = new EnumMap<>(EnumC1430gg.class);

    /* renamed from: com.google.android.exoplayer2.util.pc$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1499ig OooO0o;

        public OooO00o(AbstractC1499ig igVar) {
            this.OooO0o = igVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1745pc.this.OooOo0(this.OooO0o);
            C1745pc.OooOo0o(C1745pc.this, this.OooO0o);
            if (EnumC1430gg.FLUSH_FRAME.equals(this.OooO0o.mo938a())) {
                for (Map.Entry entry : C1745pc.this.OooOOOo.entrySet()) {
                    AbstractC1499ig igVar = (AbstractC1499ig) entry.getValue();
                    if (igVar != null) {
                        C1745pc.this.OooOo0(igVar);
                    }
                }
                for (Map.Entry entry2 : C1745pc.this.OooOOo0.entrySet()) {
                    List list = (List) entry2.getValue();
                    if (!(list == null || list.size() == 0)) {
                        for (int i = 0; i < list.size(); i++) {
                            C1745pc.this.OooOo0((AbstractC1499ig) list.get(i));
                        }
                    }
                }
            }
        }
    }

    public C1745pc(AbstractC1601lc lcVar) {
        super("StickyModule", lcVar);
        for (EnumC1430gg ggVar : OooOOo) {
            this.OooOOOo.put((EnumMap<EnumC1430gg, AbstractC1499ig>) ggVar, (EnumC1430gg) null);
        }
        for (EnumC1430gg ggVar2 : OooOOoo) {
            this.OooOOo0.put((EnumMap<EnumC1430gg, List<AbstractC1499ig>>) ggVar2, (EnumC1430gg) null);
        }
    }

    public static /* synthetic */ void OooOo0o(C1745pc pcVar, AbstractC1499ig igVar) {
        EnumC1430gg a = igVar.mo938a();
        List<AbstractC1499ig> arrayList = new ArrayList<>();
        if (pcVar.OooOOOo.containsKey(a)) {
            pcVar.OooOOOo.put((EnumMap<EnumC1430gg, AbstractC1499ig>) a, (EnumC1430gg) igVar);
        }
        if (pcVar.OooOOo0.containsKey(a)) {
            if (pcVar.OooOOo0.get(a) != null) {
                arrayList = pcVar.OooOOo0.get(a);
            }
            arrayList.add(igVar);
            pcVar.OooOOo0.put((EnumMap<EnumC1430gg, List<AbstractC1499ig>>) a, (EnumC1430gg) arrayList);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1781qc
    public final void OooO00o(AbstractC1499ig igVar) {
        OooOO0O(new OooO00o(igVar));
    }
}
