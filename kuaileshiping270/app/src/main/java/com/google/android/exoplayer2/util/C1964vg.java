package com.google.android.exoplayer2.util;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.C1315d9;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.util.vg */
/* loaded from: classes6.dex */
public final class C1964vg extends C1820rg<C2001wg> {
    public C2001wg OooOOO;
    public ComponentCallbacks2C1351e9 OooOOO0;
    public AbstractC1893tg<C1315d9> OooOOOO = new OooO0O0();

    /* renamed from: com.google.android.exoplayer2.util.vg$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1893tg OooO0o;
        public final /* synthetic */ C2001wg OooO0oO;

        public OooO00o(C1964vg vgVar, AbstractC1893tg tgVar, C2001wg wgVar) {
            this.OooO0o = tgVar;
            this.OooO0oO = wgVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            this.OooO0o.OooO00o(this.OooO0oO);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.vg$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC1893tg<C1315d9> {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C1315d9 d9Var) {
            Bundle bundle;
            C1315d9 d9Var2 = d9Var;
            int i = OooO0OO.OooO00o[d9Var2.OooO00o.ordinal()];
            if (i == 1) {
                C1964vg.OooOo0O(C1964vg.this, true);
            } else if (i == 2) {
                C1964vg.OooOo0O(C1964vg.this, false);
            } else if (i == 3 && (bundle = d9Var2.OooO0O0) != null && bundle.containsKey("trim_memory_level") && bundle.getInt("trim_memory_level") == 20) {
                C1964vg.OooOo0O(C1964vg.this, false);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.vg$OooO0OO */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class OooO0OO {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C1315d9.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[C1315d9.OooO00o.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C1315d9.OooO00o.APP_BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C1315d9.OooO00o.TRIM_MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1964vg(@NonNull ComponentCallbacks2C1351e9 e9Var) {
        super("AppStateChangeProvider");
        this.OooOOO = null;
        this.OooOOO0 = e9Var;
        EnumC1928ug ugVar = EnumC1928ug.UNKNOWN;
        this.OooOOO = new C2001wg(ugVar, ugVar);
        this.OooOOO0.OooOo00(this.OooOOOO);
    }

    public static /* synthetic */ void OooOo0O(C1964vg vgVar, boolean z) {
        EnumC1928ug ugVar = z ? EnumC1928ug.FOREGROUND : EnumC1928ug.BACKGROUND;
        EnumC1928ug ugVar2 = vgVar.OooOOO.OooO0O0;
        if (ugVar2 != ugVar) {
            vgVar.OooOOO = new C2001wg(ugVar2, ugVar);
            vgVar.m946a();
        }
    }

    public final void OooOo() {
        HashMap hashMap = new HashMap();
        hashMap.put("previous_state", this.OooOOO.OooO00o.name());
        hashMap.put("current_state", this.OooOOO.OooO0O0.name());
        C1921u9.OooO00o();
        C1921u9.OooO0o("AppStateChangeProvider: app state change", hashMap);
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public final void OooOo00(AbstractC1893tg<C2001wg> tgVar) {
        super.OooOo00(tgVar);
        OooOO0O(new OooO00o(this, tgVar, this.OooOOO));
    }

    public final EnumC1928ug OooOo0o() {
        C2001wg wgVar = this.OooOOO;
        if (wgVar == null) {
            return EnumC1928ug.UNKNOWN;
        }
        return wgVar.OooO0O0;
    }

    /* renamed from: a */
    public final void m946a() {
        C1779qa.OooO0OO(2, "AppStateChangeProvider", "AppStateChangeRule: prev " + this.OooOOO.OooO00o + " stateData.currentState:" + this.OooOOO.OooO0O0);
        OooOo();
        C2001wg wgVar = this.OooOOO;
        OooOOo(new C2001wg(wgVar.OooO00o, wgVar.OooO0O0));
    }
}
