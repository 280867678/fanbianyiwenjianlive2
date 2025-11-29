package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.ProtoIdsSection */
/* loaded from: classes.dex */
public final class ProtoIdsSection extends UniformItemSection {

    /* renamed from: f */
    public final TreeMap<Prototype, ProtoIdItem> f10137f = new TreeMap<>();

    public ProtoIdsSection(DexFile dexFile) {
        super("proto_ids", dexFile, 4);
    }

    /* renamed from: a */
    public IndexedItem m34155a(Constant constant) {
        if (constant == null) {
            throw new NullPointerException("cst == null");
        } else if (constant instanceof CstProtoRef) {
            m34142g();
            ProtoIdItem protoIdItem = this.f10137f.get(((CstProtoRef) constant).m33780i());
            if (protoIdItem != null) {
                return protoIdItem;
            }
            throw new IllegalArgumentException("not found");
        } else {
            throw new IllegalArgumentException("cst not instance of CstProtoRef");
        }
    }

    /* renamed from: b */
    public synchronized ProtoIdItem m34153b(Prototype prototype) {
        ProtoIdItem protoIdItem;
        if (prototype != null) {
            m34141h();
            protoIdItem = this.f10137f.get(prototype);
            if (protoIdItem == null) {
                protoIdItem = new ProtoIdItem(prototype);
                this.f10137f.put(prototype, protoIdItem);
            }
        } else {
            throw new NullPointerException("prototype == null");
        }
        return protoIdItem;
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10137f.values();
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
        Iterator<? extends Item> it = mo34118d().iterator();
        int i = 0;
        while (it.hasNext()) {
            ((ProtoIdItem) it.next()).m34200a(i);
            i++;
        }
    }

    /* renamed from: d */
    public void m34152d(AnnotatedOutput annotatedOutput) {
        m34142g();
        int size = this.f10137f.size();
        int c = size == 0 ? 0 : m34145c();
        if (size <= 65536) {
            if (annotatedOutput.mo33334e()) {
                annotatedOutput.mo33342a(4, "proto_ids_size:  " + Hex.m33305h(size));
                annotatedOutput.mo33342a(4, "proto_ids_off:   " + Hex.m33305h(c));
            }
            annotatedOutput.writeInt(size);
            annotatedOutput.writeInt(c);
            return;
        }
        throw new UnsupportedOperationException("too many proto ids");
    }

    /* renamed from: a */
    public int m34154a(Prototype prototype) {
        if (prototype != null) {
            m34142g();
            ProtoIdItem protoIdItem = this.f10137f.get(prototype);
            if (protoIdItem != null) {
                return protoIdItem.m34199e();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("prototype == null");
    }
}
