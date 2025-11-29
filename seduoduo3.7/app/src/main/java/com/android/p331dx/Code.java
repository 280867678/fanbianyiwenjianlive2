package com.android.p331dx;

import com.android.p331dx.DexMaker;
import com.android.p331dx.rop.code.BasicBlockList;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.PlainCstInsn;
import com.android.p331dx.rop.code.PlainInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.code.ThrowingCstInsn;
import com.android.p331dx.rop.code.ThrowingInsn;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.android.dx.Code */
/* loaded from: classes.dex */
public final class Code {

    /* renamed from: a */
    public final MethodId<?, ?> f9191a;

    /* renamed from: c */
    public Label f9193c;

    /* renamed from: d */
    public boolean f9194d;
    public final Local<?> thisLocal;

    /* renamed from: b */
    public final List<Label> f9192b = new ArrayList();

    /* renamed from: e */
    public final List<Local<?>> f9195e = new ArrayList();

    /* renamed from: f */
    public final List<Local<?>> f9196f = new ArrayList();

    /* renamed from: g */
    public SourcePosition f9197g = SourcePosition.f10762a;

    /* renamed from: h */
    public final List<TypeId<?>> f9198h = new ArrayList();

    /* renamed from: i */
    public final List<Label> f9199i = new ArrayList();

    /* renamed from: j */
    public StdTypeList f9200j = StdTypeList.f10859c;

    public Code(DexMaker.MethodDeclaration methodDeclaration) {
        this.f9191a = methodDeclaration.f9217a;
        if (methodDeclaration.m35070b()) {
            this.thisLocal = null;
        } else {
            this.thisLocal = Local.m35055a(this, this.f9191a.f9245a);
            this.f9195e.add(this.thisLocal);
        }
        for (TypeId<?> typeId : this.f9191a.f9248d.f9266a) {
            this.f9195e.add(Local.m35055a(this, typeId));
        }
        this.f9193c = new Label();
        m35123a(this.f9193c);
        this.f9193c.f9236c = true;
    }

    /* renamed from: a */
    public <T> Local<T> m35111a(TypeId<T> typeId) {
        if (!this.f9194d) {
            Local<T> a = Local.m35055a(this, typeId);
            this.f9196f.add(a);
            return a;
        }
        throw new IllegalStateException("Cannot allocate locals after adding instructions");
    }

    /* renamed from: b */
    public void m35104b() {
        if (!this.f9194d) {
            this.f9194d = true;
            int i = 0;
            for (Local<?> local : this.f9196f) {
                i += local.m35056a(i);
            }
            ArrayList arrayList = new ArrayList();
            int i2 = i;
            for (Local<?> local2 : this.f9195e) {
                CstInteger a = CstInteger.m33817a(i2 - i);
                i2 += local2.m35056a(i2);
                arrayList.add(new PlainCstInsn(Rops.m33875k(local2.f9242b.f9264n), this.f9197g, local2.m35053c(), RegisterSpecList.f10535c, a));
            }
            this.f9192b.get(0).f9234a.addAll(0, arrayList);
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    public int m35095c() {
        int i = 0;
        for (Local<?> local : this.f9195e) {
            i += local.m35054b();
        }
        return i;
    }

    /* renamed from: d */
    public <T> void m35090d(Local<T> local, Local<Integer> local2) {
        m35109a(new ThrowingCstInsn(Rops.m33867o(local.f9242b.f9264n), this.f9197g, RegisterSpecList.m33946a(local2.m35053c()), this.f9200j, local.f9242b.f9265o));
        m35115a((Local<?>) local, true);
    }

    /* renamed from: e */
    public BasicBlockList m35089e() {
        if (!this.f9194d) {
            m35104b();
        }
        m35130a();
        BasicBlockList basicBlockList = new BasicBlockList(this.f9192b.size());
        for (int i = 0; i < this.f9192b.size(); i++) {
            basicBlockList.m34040a(i, this.f9192b.get(i).m35058c());
        }
        return basicBlockList;
    }

    /* renamed from: c */
    public void m35094c(Label label) {
        m35123a(label);
        if (!label.f9236c) {
            label.f9236c = true;
            if (this.f9193c != null) {
                m35101b(label);
            }
            this.f9193c = label;
            return;
        }
        throw new IllegalStateException("already marked");
    }

    /* renamed from: a */
    public <T> Local<T> m35129a(int i, TypeId<T> typeId) {
        if (this.thisLocal != null) {
            i++;
        }
        Local<T> local = (Local<T>) this.f9195e.get(i);
        m35117a((Local<?>) local, (TypeId) typeId);
        return local;
    }

    /* renamed from: d */
    public void m35091d() {
        if (this.f9191a.f9246b.equals(TypeId.f9259i)) {
            m35109a(new PlainInsn(Rops.f10744vb, this.f9197g, (RegisterSpec) null, RegisterSpecList.f10535c));
            return;
        }
        throw new IllegalArgumentException("declared " + this.f9191a.f9246b + " but returned void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <T> Local<T> m35117a(Local<?> local, TypeId<T> typeId) {
        if (local.f9242b.equals(typeId)) {
            return local;
        }
        throw new IllegalArgumentException("requested " + typeId + " but was " + local.f9242b);
    }

    /* renamed from: a */
    public final void m35123a(Label label) {
        Code code = label.f9235b;
        if (code != this) {
            if (code == null) {
                label.f9235b = this;
                this.f9192b.add(label);
                return;
            }
            throw new IllegalArgumentException("Cannot adopt label; it belongs to another Code");
        }
    }

    /* renamed from: c */
    public void m35093c(Local<? extends Throwable> local) {
        m35109a(new ThrowingInsn(Rops.f10565Cb, this.f9197g, RegisterSpecList.m33946a(local.m35053c()), this.f9200j));
    }

    /* renamed from: a */
    public void m35110a(TypeId<? extends Throwable> typeId, Label label) {
        if (!this.f9198h.contains(typeId)) {
            m35123a(label);
            this.f9198h.add(typeId);
            this.f9200j = m35105a(this.f9198h);
            this.f9199i.add(label);
            return;
        }
        throw new IllegalArgumentException("Already caught: " + typeId);
    }

    /* renamed from: c */
    public <T> void m35092c(Local<T> local, Local<T> local2) {
        m35109a(new PlainInsn(Rops.m33879i(local2.f9242b.f9264n), this.f9197g, local.m35053c(), local2.m35053c()));
    }

    /* renamed from: b */
    public void m35101b(Label label) {
        m35123a(label);
        m35108a(new PlainInsn(Rops.f10730s, this.f9197g, (RegisterSpec) null, RegisterSpecList.f10535c), label);
    }

    /* renamed from: b */
    public Label m35096b(TypeId<? extends Throwable> typeId) {
        int indexOf = this.f9198h.indexOf(typeId);
        if (indexOf != -1) {
            this.f9198h.remove(indexOf);
            this.f9200j = m35105a(this.f9198h);
            return this.f9199i.remove(indexOf);
        }
        throw new IllegalArgumentException("No catch clause: " + typeId);
    }

    /* renamed from: a */
    public void m35121a(Local<?> local) {
        m35109a(new PlainInsn(Rops.m33877j(Type.f10918v), SourcePosition.f10762a, local.m35053c(), RegisterSpecList.f10535c));
    }

    /* renamed from: b */
    public <D, V> void m35102b(FieldId<D, V> fieldId, Local<? extends D> local, Local<? extends V> local2) {
        m35109a(new ThrowingCstInsn(Rops.m33863q(local2.f9242b.f9264n), this.f9197g, RegisterSpecList.m33945a(local2.m35053c(), local.m35053c()), this.f9200j, fieldId.f9233e));
    }

    /* renamed from: a */
    public final StdTypeList m35105a(List<TypeId<?>> list) {
        StdTypeList stdTypeList = new StdTypeList(list.size());
        for (int i = 0; i < list.size(); i++) {
            stdTypeList.m33741a(i, list.get(i).f9264n);
        }
        return stdTypeList;
    }

    /* renamed from: b */
    public <V> void m35103b(FieldId<?, V> fieldId, Local<? extends V> local) {
        m35109a(new ThrowingCstInsn(Rops.m33861r(local.f9242b.f9264n), this.f9197g, RegisterSpecList.m33946a(local.m35053c()), this.f9200j, fieldId.f9233e));
    }

    /* renamed from: a */
    public final void m35109a(Insn insn) {
        m35108a(insn, (Label) null);
    }

    /* renamed from: a */
    public final void m35108a(Insn insn, Label label) {
        Label label2 = this.f9193c;
        if (label2 == null || !label2.f9236c) {
            throw new IllegalStateException("no current label");
        }
        label2.f9234a.add(insn);
        int b = insn.m34020j().m33918b();
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        if (b != 6) {
                            throw new IllegalArgumentException();
                        } else if (label == null) {
                            m35122a((Label) null, new ArrayList(this.f9199i));
                        } else {
                            throw new IllegalArgumentException("unexpected branch: " + label);
                        }
                    } else if (label != null) {
                        m35122a(label, Collections.emptyList());
                    } else {
                        throw new IllegalArgumentException("branch == null");
                    }
                } else if (label != null) {
                    this.f9193c.f9238e = label;
                    this.f9193c = null;
                } else {
                    throw new IllegalArgumentException("branch == null");
                }
            } else if (label == null) {
                this.f9193c = null;
            } else {
                throw new IllegalArgumentException("unexpected branch: " + label);
            }
        } else if (label != null) {
            throw new IllegalArgumentException("unexpected branch: " + label);
        }
    }

    /* renamed from: b */
    public <D, R> void m35097b(MethodId<D, R> methodId, Local<? super R> local, Local<? extends D> local2, Local<?>... localArr) {
        m35107a(Rops.m33884g(methodId.m35049b(true)), methodId, local, local2, localArr);
    }

    /* renamed from: b */
    public void m35099b(Local<?> local, Local<?> local2) {
        if (local2.m35057a().f9264n.m33711x()) {
            m35109a(new ThrowingCstInsn(Rops.f10681fc, this.f9197g, RegisterSpecList.m33946a(local2.m35053c()), this.f9200j, local.f9242b.f9265o));
            m35115a(local, true);
            return;
        }
        m35109a(new PlainInsn(m35106a(local2.f9242b.f9264n, local.f9242b.f9264n), this.f9197g, local.m35053c(), local2.m35053c()));
    }

    /* renamed from: b */
    public void m35098b(Local<?> local, Local<Integer> local2, Local<?> local3) {
        m35109a(new ThrowingInsn(Rops.m33898b(local3.f9242b.f9264n), this.f9197g, RegisterSpecList.m33944a(local3.m35053c(), local.m35053c(), local2.m35053c()), this.f9200j));
    }

    /* renamed from: b */
    public void m35100b(Local<?> local) {
        if (local.f9242b.equals(this.f9191a.f9246b)) {
            m35109a(new PlainInsn(Rops.m33859s(local.f9242b.f9264n), this.f9197g, (RegisterSpec) null, RegisterSpecList.m33946a(local.m35053c())));
            return;
        }
        throw new IllegalArgumentException("declared " + this.f9191a.f9246b + " but returned " + local.f9242b);
    }

    /* renamed from: a */
    public final void m35122a(Label label, List<Label> list) {
        Label label2 = new Label();
        m35123a(label2);
        Label label3 = this.f9193c;
        label3.f9238e = label2;
        label3.f9239f = label;
        label3.f9237d = list;
        this.f9193c = label2;
        this.f9193c.f9236c = true;
    }

    /* renamed from: a */
    public <T> void m35116a(Local<T> local, T t) {
        Rop rop;
        if (t == null) {
            rop = Rops.f10726r;
        } else {
            rop = Rops.m33889e(local.f9242b.f9264n);
        }
        Rop rop2 = rop;
        if (rop2.m33918b() == 1) {
            m35109a(new PlainCstInsn(rop2, this.f9197g, local.m35053c(), RegisterSpecList.f10535c, Constants.m35087a(t)));
            return;
        }
        m35109a(new ThrowingCstInsn(rop2, this.f9197g, RegisterSpecList.f10535c, this.f9200j, Constants.m35087a(t)));
        m35115a((Local<?>) local, true);
    }

    /* renamed from: a */
    public <T1, T2> void m35128a(BinaryOp binaryOp, Local<T1> local, Local<T1> local2, Local<T2> local3) {
        Rop a = binaryOp.mo35131a(StdTypeList.m33740a(local2.f9242b.f9264n, local3.f9242b.f9264n));
        RegisterSpecList a2 = RegisterSpecList.m33945a(local2.m35053c(), local3.m35053c());
        if (a.m33918b() == 1) {
            m35109a(new PlainInsn(a, this.f9197g, local.m35053c(), a2));
            return;
        }
        m35109a(new ThrowingInsn(a, this.f9197g, a2, this.f9200j));
        m35115a((Local<?>) local, true);
    }

    /* renamed from: a */
    public <T> void m35126a(Comparison comparison, Label label, Local<T> local, Local<T> local2) {
        m35123a(label);
        m35108a(new PlainInsn(comparison.mo35088a(StdTypeList.m33740a(local.f9242b.f9264n, local2.f9242b.f9264n)), this.f9197g, (RegisterSpec) null, RegisterSpecList.m33945a(local.m35053c(), local2.m35053c())), label);
    }

    /* renamed from: a */
    public <T> void m35127a(Comparison comparison, Label label, Local<?> local) {
        m35123a(label);
        m35108a(new PlainInsn(comparison.mo35088a(StdTypeList.m33735b(local.f9242b.f9264n)), this.f9197g, (RegisterSpec) null, RegisterSpecList.m33946a(local.m35053c())), label);
    }

    /* renamed from: a */
    public <D, V> void m35124a(FieldId<D, ? extends V> fieldId, Local<V> local, Local<D> local2) {
        m35109a(new ThrowingCstInsn(Rops.m33886f(local.f9242b.f9264n), this.f9197g, RegisterSpecList.m33946a(local2.m35053c()), this.f9200j, fieldId.f9233e));
        m35115a((Local<?>) local, true);
    }

    /* renamed from: a */
    public <V> void m35125a(FieldId<?, ? extends V> fieldId, Local<V> local) {
        m35109a(new ThrowingCstInsn(Rops.m33883g(local.f9242b.f9264n), this.f9197g, RegisterSpecList.f10535c, this.f9200j, fieldId.f9233e));
        m35115a((Local<?>) local, true);
    }

    /* renamed from: a */
    public <T> void m35118a(Local<T> local, MethodId<T, Void> methodId, Local<?>... localArr) {
        if (local != null) {
            m35109a(new ThrowingCstInsn(Rops.f10649Xb, this.f9197g, RegisterSpecList.f10535c, this.f9200j, methodId.f9245a.f9265o));
            m35115a((Local<?>) local, true);
            m35113a(methodId, (Local) null, local, localArr);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public <R> void m35112a(MethodId<?, R> methodId, Local<? super R> local, Local<?>... localArr) {
        m35107a(Rops.m33890e(methodId.m35049b(true)), methodId, local, null, localArr);
    }

    /* renamed from: a */
    public <D, R> void m35113a(MethodId<D, R> methodId, Local<? super R> local, Local<? extends D> local2, Local<?>... localArr) {
        m35107a(Rops.m33899b(methodId.m35049b(true)), methodId, local, local2, localArr);
    }

    /* renamed from: a */
    public final <D, R> void m35107a(Rop rop, MethodId<D, R> methodId, Local<? super R> local, Local<? extends D> local2, Local<?>... localArr) {
        m35109a(new ThrowingCstInsn(rop, this.f9197g, m35114a((Local<?>) local2, localArr), this.f9200j, methodId.f9250f));
        if (local != null) {
            m35115a((Local<?>) local, false);
        }
    }

    /* renamed from: a */
    public final Rop m35106a(Type type, Type type2) {
        if (type.mo33709d() == 6) {
            int d = type2.mo33709d();
            if (d == 2) {
                return Rops.f10732sb;
            }
            if (d == 3) {
                return Rops.f10736tb;
            }
            if (d == 8) {
                return Rops.f10740ub;
            }
        }
        return Rops.m33903a(type2, type);
    }

    /* renamed from: a */
    public <T> void m35120a(Local<Integer> local, Local<T> local2) {
        m35109a(new ThrowingInsn(Rops.f10561Bb, this.f9197g, RegisterSpecList.m33946a(local2.m35053c()), this.f9200j));
        m35115a((Local<?>) local, true);
    }

    /* renamed from: a */
    public void m35119a(Local<?> local, Local<?> local2, Local<Integer> local3) {
        m35109a(new ThrowingInsn(Rops.m33905a(local.f9242b.f9264n), this.f9197g, RegisterSpecList.m33945a(local2.m35053c(), local3.m35053c()), this.f9200j));
        m35115a(local, true);
    }

    /* renamed from: a */
    public final void m35115a(Local<?> local, boolean z) {
        Rop rop;
        if (z) {
            rop = Rops.m33871m(local.f9242b.f9264n);
        } else {
            rop = Rops.m33873l(local.f9242b.f9264n);
        }
        m35109a(new PlainInsn(rop, this.f9197g, local.m35053c(), RegisterSpecList.f10535c));
    }

    /* renamed from: a */
    public final void m35130a() {
        Iterator<Label> it = this.f9192b.iterator();
        int i = 0;
        while (it.hasNext()) {
            Label next = it.next();
            if (next.m35059b()) {
                it.remove();
            } else {
                next.m35060a();
                i++;
                next.f9240g = i;
            }
        }
    }

    /* renamed from: a */
    public static RegisterSpecList m35114a(Local<?> local, Local<?>[] localArr) {
        int i = local != null ? 1 : 0;
        RegisterSpecList registerSpecList = new RegisterSpecList(localArr.length + i);
        if (local != null) {
            registerSpecList.m33948a(0, local.m35053c());
        }
        for (int i2 = 0; i2 < localArr.length; i2++) {
            registerSpecList.m33948a(i2 + i, localArr[i2].m35053c());
        }
        return registerSpecList;
    }
}
