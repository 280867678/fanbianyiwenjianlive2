package com.android.p331dx;

import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.InsnList;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.android.dx.Label */
/* loaded from: classes.dex */
public final class Label {

    /* renamed from: b */
    public Code f9235b;

    /* renamed from: e */
    public Label f9238e;

    /* renamed from: f */
    public Label f9239f;

    /* renamed from: a */
    public final List<Insn> f9234a = new ArrayList();

    /* renamed from: c */
    public boolean f9236c = false;

    /* renamed from: d */
    public List<Label> f9237d = Collections.emptyList();

    /* renamed from: g */
    public int f9240g = -1;

    /* renamed from: a */
    public void m35060a() {
        for (int i = 0; i < this.f9237d.size(); i++) {
            while (this.f9237d.get(i).m35059b()) {
                List<Label> list = this.f9237d;
                list.set(i, list.get(i).f9238e);
            }
        }
        while (true) {
            Label label = this.f9238e;
            if (label == null || !label.m35059b()) {
                break;
            }
            this.f9238e = this.f9238e.f9238e;
        }
        while (true) {
            Label label2 = this.f9239f;
            if (label2 != null && label2.m35059b()) {
                this.f9239f = this.f9239f.f9238e;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public boolean m35059b() {
        return this.f9234a.isEmpty();
    }

    /* renamed from: c */
    public BasicBlock m35058c() {
        InsnList insnList = new InsnList(this.f9234a.size());
        for (int i = 0; i < this.f9234a.size(); i++) {
            insnList.m34009a(i, this.f9234a.get(i));
        }
        insnList.mo33273j();
        int i2 = -1;
        IntList intList = new IntList();
        for (Label label : this.f9237d) {
            intList.m33300c(label.f9240g);
        }
        Label label2 = this.f9238e;
        if (label2 != null) {
            i2 = label2.f9240g;
            intList.m33300c(i2);
        }
        Label label3 = this.f9239f;
        if (label3 != null) {
            intList.m33300c(label3.f9240g);
        }
        intList.mo33273j();
        return new BasicBlock(this.f9240g, insnList, intList, i2);
    }
}
