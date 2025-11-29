package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstCallSite;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.CallSiteIdsSection */
/* loaded from: classes.dex */
public final class CallSiteIdsSection extends UniformItemSection {

    /* renamed from: f */
    public final TreeMap<CstCallSiteRef, CallSiteIdItem> f9988f = new TreeMap<>();

    /* renamed from: g */
    public final TreeMap<CstCallSite, CallSiteItem> f9989g = new TreeMap<>();

    public CallSiteIdsSection(DexFile dexFile) {
        super("call_site_ids", dexFile, 4);
    }

    /* renamed from: a */
    public IndexedItem m34326a(Constant constant) {
        if (constant != null) {
            m34142g();
            CallSiteIdItem callSiteIdItem = this.f9988f.get((CstCallSiteRef) constant);
            if (callSiteIdItem != null) {
                return callSiteIdItem;
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("cst == null");
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f9988f.values();
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
        int i = 0;
        for (CallSiteIdItem callSiteIdItem : this.f9988f.values()) {
            i++;
            callSiteIdItem.m34200a(i);
        }
    }

    /* renamed from: a */
    public synchronized void m34323a(CstCallSiteRef cstCallSiteRef) {
        if (cstCallSiteRef != null) {
            m34141h();
            if (this.f9988f.get(cstCallSiteRef) == null) {
                this.f9988f.put(cstCallSiteRef, new CallSiteIdItem(cstCallSiteRef));
            }
        } else {
            throw new NullPointerException("cstRef");
        }
    }

    /* renamed from: a */
    public void m34324a(CstCallSite cstCallSite, CallSiteItem callSiteItem) {
        if (cstCallSite == null) {
            throw new NullPointerException("callSite == null");
        } else if (callSiteItem != null) {
            this.f9989g.put(cstCallSite, callSiteItem);
        } else {
            throw new NullPointerException("callSiteItem == null");
        }
    }

    /* renamed from: a */
    public CallSiteItem m34325a(CstCallSite cstCallSite) {
        if (cstCallSite != null) {
            return this.f9989g.get(cstCallSite);
        }
        throw new NullPointerException("callSite == null");
    }
}
