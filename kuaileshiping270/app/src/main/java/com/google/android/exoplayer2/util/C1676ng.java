package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1996wb;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.ng */
/* loaded from: classes6.dex */
public final class C1676ng extends C2106zb implements AbstractC1640mg {
    public FileObserverC1713og OooOO0o = null;
    public AbstractC1534jg OooOOO0;

    /* renamed from: com.google.android.exoplayer2.util.ng$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1640mg OooO0o;

        public OooO00o(AbstractC1640mg mgVar) {
            this.OooO0o = mgVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1676ng.this.OooOO0o = new FileObserverC1713og(C1354ec.OooO0OO(), this.OooO0o);
            C1676ng.this.OooOO0o.startWatching();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.ng$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ List OooO0o;

        public OooO0O0(List list) {
            this.OooO0o = list;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1779qa.OooO0OO(2, "VNodeFileProcessor", "Number of files already pending: in VNodeListener " + this.OooO0o.size());
            ArrayList arrayList = new ArrayList();
            for (File file : this.OooO0o) {
                if (file.exists()) {
                    arrayList.add(file.getAbsolutePath());
                }
            }
            if (C1676ng.this.OooOOO0 != null) {
                C1676ng.this.OooOOO0.OooO0Oo(arrayList);
            }
        }
    }

    public C1676ng(AbstractC1534jg jgVar) {
        super("VNodeFileProcessor", C1996wb.OooO00o(C1996wb.OooO0O0.DATA_PROCESSOR));
        this.OooOOO0 = jgVar;
    }

    public final void OooO0Oo(List<File> list) {
        if (list != null && list.size() != 0) {
            OooOO0O(new OooO0O0(list));
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1640mg
    /* renamed from: a */
    public final void mo958a(String str) {
        String OooO0OO = C1354ec.OooO0OO();
        File file = new File(OooO0OO + File.separator + str);
        if (file.exists()) {
            OooO0Oo(Arrays.asList(file));
        }
    }
}
