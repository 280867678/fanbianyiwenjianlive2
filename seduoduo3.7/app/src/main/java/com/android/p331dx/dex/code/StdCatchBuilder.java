package com.android.p331dx.dex.code;

import com.android.p331dx.dex.code.CatchTable;
import com.android.p331dx.rop.code.BasicBlock;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.RopMethod;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: com.android.dx.dex.code.StdCatchBuilder */
/* loaded from: classes.dex */
public final class StdCatchBuilder implements CatchBuilder {

    /* renamed from: a */
    public final RopMethod f9928a;

    /* renamed from: b */
    public final int[] f9929b;

    /* renamed from: c */
    public final BlockAddresses f9930c;

    public StdCatchBuilder(RopMethod ropMethod, int[] iArr, BlockAddresses blockAddresses) {
        if (ropMethod == null) {
            throw new NullPointerException("method == null");
        } else if (iArr == null) {
            throw new NullPointerException("order == null");
        } else if (blockAddresses != null) {
            this.f9928a = ropMethod;
            this.f9929b = iArr;
            this.f9930c = blockAddresses;
        } else {
            throw new NullPointerException("addresses == null");
        }
    }

    @Override // com.android.p331dx.dex.code.CatchBuilder
    /* renamed from: a */
    public HashSet<Type> mo34383a() {
        HashSet<Type> hashSet = new HashSet<>(20);
        BasicBlockList b = this.f9928a.m33909b();
        int size = b.size();
        for (int i = 0; i < size; i++) {
            TypeList b2 = b.get(i).m34046e().mo33848b();
            int size2 = b2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                hashSet.add(b2.getType(i2));
            }
        }
        return hashSet;
    }

    @Override // com.android.p331dx.dex.code.CatchBuilder
    /* renamed from: b */
    public boolean mo34378b() {
        BasicBlockList b = this.f9928a.m33909b();
        int size = b.size();
        for (int i = 0; i < size; i++) {
            if (b.get(i).m34046e().mo33848b().size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.p331dx.dex.code.CatchBuilder
    public CatchTable build() {
        return m34379a(this.f9928a, this.f9929b, this.f9930c);
    }

    /* renamed from: a */
    public static CatchTable m34379a(RopMethod ropMethod, int[] iArr, BlockAddresses blockAddresses) {
        int length = iArr.length;
        BasicBlockList b = ropMethod.m33909b();
        ArrayList arrayList = new ArrayList(length);
        BasicBlock basicBlock = null;
        BasicBlock basicBlock2 = null;
        CatchHandlerList catchHandlerList = CatchHandlerList.f9619c;
        for (int i : iArr) {
            BasicBlock h = b.m34037h(i);
            if (h.m34049b()) {
                CatchHandlerList a = m34382a(h, blockAddresses);
                if (catchHandlerList.size() != 0) {
                    if (catchHandlerList.equals(a) && m34381a(basicBlock, h, blockAddresses)) {
                        basicBlock2 = h;
                    } else if (catchHandlerList.size() != 0) {
                        arrayList.add(m34380a(basicBlock, basicBlock2, catchHandlerList, blockAddresses));
                    }
                }
                basicBlock = h;
                basicBlock2 = basicBlock;
                catchHandlerList = a;
            }
        }
        if (catchHandlerList.size() != 0) {
            arrayList.add(m34380a(basicBlock, basicBlock2, catchHandlerList, blockAddresses));
        }
        int size = arrayList.size();
        if (size == 0) {
            return CatchTable.f9622c;
        }
        CatchTable catchTable = new CatchTable(size);
        for (int i2 = 0; i2 < size; i2++) {
            catchTable.m34562a(i2, (CatchTable.Entry) arrayList.get(i2));
        }
        catchTable.mo33273j();
        return catchTable;
    }

    /* renamed from: a */
    public static CatchHandlerList m34382a(BasicBlock basicBlock, BlockAddresses blockAddresses) {
        IntList h = basicBlock.m34043h();
        int size = h.size();
        int f = basicBlock.m34045f();
        TypeList b = basicBlock.m34046e().mo33848b();
        int size2 = b.size();
        if (size2 == 0) {
            return CatchHandlerList.f9619c;
        }
        if ((f != -1 || size == size2) && (f == -1 || (size == size2 + 1 && f == h.get(size2)))) {
            int i = 0;
            while (true) {
                if (i >= size2) {
                    break;
                } else if (b.getType(i).equals(Type.f10915s)) {
                    size2 = i + 1;
                    break;
                } else {
                    i++;
                }
            }
            CatchHandlerList catchHandlerList = new CatchHandlerList(size2);
            for (int i2 = 0; i2 < size2; i2++) {
                catchHandlerList.m34569a(i2, new CstType(b.getType(i2)), blockAddresses.m34574a(h.get(i2)).m34532e());
            }
            catchHandlerList.mo33273j();
            return catchHandlerList;
        }
        throw new RuntimeException("shouldn't happen: weird successors list");
    }

    /* renamed from: a */
    public static CatchTable.Entry m34380a(BasicBlock basicBlock, BasicBlock basicBlock2, CatchHandlerList catchHandlerList, BlockAddresses blockAddresses) {
        return new CatchTable.Entry(blockAddresses.m34571b(basicBlock).m34532e(), blockAddresses.m34573a(basicBlock2).m34532e(), catchHandlerList);
    }

    /* renamed from: a */
    public static boolean m34381a(BasicBlock basicBlock, BasicBlock basicBlock2, BlockAddresses blockAddresses) {
        if (basicBlock == null) {
            throw new NullPointerException("start == null");
        } else if (basicBlock2 != null) {
            return blockAddresses.m34573a(basicBlock2).m34532e() - blockAddresses.m34571b(basicBlock).m34532e() <= 65535;
        } else {
            throw new NullPointerException("end == null");
        }
    }
}
