package com.android.p331dx.rop.code;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.util.ToHuman;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.android.dx.rop.code.RegisterSpec */
/* loaded from: classes.dex */
public final class RegisterSpec implements TypeBearer, ToHuman, Comparable<RegisterSpec> {

    /* renamed from: a */
    public static final ConcurrentHashMap<Object, RegisterSpec> f10527a = new ConcurrentHashMap<>(XCallback.PRIORITY_HIGHEST, 0.75f);

    /* renamed from: b */
    public static final ThreadLocal<ForComparison> f10528b = new ThreadLocal<ForComparison>() { // from class: com.android.dx.rop.code.RegisterSpec.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public ForComparison initialValue() {
            return new ForComparison();
        }
    };

    /* renamed from: c */
    public final int f10529c;

    /* renamed from: d */
    public final TypeBearer f10530d;

    /* renamed from: e */
    public final LocalItem f10531e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.rop.code.RegisterSpec$ForComparison */
    /* loaded from: classes.dex */
    public static class ForComparison {

        /* renamed from: a */
        public int f10532a;

        /* renamed from: b */
        public TypeBearer f10533b;

        /* renamed from: c */
        public LocalItem f10534c;

        public ForComparison() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof RegisterSpec)) {
                return false;
            }
            return ((RegisterSpec) obj).m33969b(this.f10532a, this.f10533b, this.f10534c);
        }

        public int hashCode() {
            return RegisterSpec.m33966c(this.f10532a, this.f10533b, this.f10534c);
        }

        /* renamed from: a */
        public void m33952a(int i, TypeBearer typeBearer, LocalItem localItem) {
            this.f10532a = i;
            this.f10533b = typeBearer;
            this.f10534c = localItem;
        }

        /* renamed from: a */
        public RegisterSpec m33953a() {
            return new RegisterSpec(this.f10532a, this.f10533b, this.f10534c);
        }
    }

    /* renamed from: d */
    public static RegisterSpec m33964d(int i, TypeBearer typeBearer, LocalItem localItem) {
        RegisterSpec putIfAbsent;
        ForComparison forComparison = f10528b.get();
        forComparison.m33952a(i, typeBearer, localItem);
        RegisterSpec registerSpec = f10527a.get(forComparison);
        return (registerSpec != null || (putIfAbsent = f10527a.putIfAbsent((registerSpec = forComparison.m33953a()), registerSpec)) == null) ? registerSpec : putIfAbsent;
    }

    /* renamed from: e */
    public static RegisterSpec m33963e(int i, TypeBearer typeBearer, LocalItem localItem) {
        if (localItem != null) {
            return m33964d(i, typeBearer, localItem);
        }
        throw new NullPointerException("local  == null");
    }

    /* renamed from: f */
    public static RegisterSpec m33962f(int i, TypeBearer typeBearer, LocalItem localItem) {
        return m33964d(i, typeBearer, localItem);
    }

    /* renamed from: b */
    public boolean m33968b(RegisterSpec registerSpec) {
        return m33965c(registerSpec) && this.f10529c == registerSpec.f10529c;
    }

    /* renamed from: c */
    public boolean m33965c(RegisterSpec registerSpec) {
        if (registerSpec == null || !this.f10530d.getType().equals(registerSpec.f10530d.getType())) {
            return false;
        }
        LocalItem localItem = this.f10531e;
        LocalItem localItem2 = registerSpec.f10531e;
        return localItem == localItem2 || (localItem != null && localItem.equals(localItem2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RegisterSpec) {
            RegisterSpec registerSpec = (RegisterSpec) obj;
            return m33969b(registerSpec.f10529c, registerSpec.f10530d, registerSpec.f10531e);
        } else if (!(obj instanceof ForComparison)) {
            return false;
        } else {
            ForComparison forComparison = (ForComparison) obj;
            return m33969b(forComparison.f10532a, forComparison.f10533b, forComparison.f10534c);
        }
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: g */
    public final boolean mo33706g() {
        return false;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return this.f10530d.getType();
    }

    /* renamed from: h */
    public LocalItem m33961h() {
        return this.f10531e;
    }

    public int hashCode() {
        return m33966c(this.f10529c, this.f10530d, this.f10531e);
    }

    /* renamed from: i */
    public int m33960i() {
        return this.f10529c + m33980a();
    }

    /* renamed from: j */
    public int m33959j() {
        return this.f10529c;
    }

    /* renamed from: k */
    public TypeBearer m33958k() {
        return this.f10530d;
    }

    /* renamed from: p */
    public boolean m33957p() {
        return this.f10530d.getType().m33714u();
    }

    /* renamed from: q */
    public boolean m33956q() {
        return (m33959j() & 1) == 0;
    }

    /* renamed from: r */
    public String m33955r() {
        return m33979a(this.f10529c);
    }

    /* renamed from: s */
    public RegisterSpec m33954s() {
        Type type;
        TypeBearer typeBearer = this.f10530d;
        if (typeBearer instanceof Type) {
            type = (Type) typeBearer;
        } else {
            type = typeBearer.getType();
        }
        if (type.m33710y()) {
            type = type.m33719p();
        }
        return type == typeBearer ? this : m33962f(this.f10529c, type, this.f10531e);
    }

    public String toString() {
        return m33971a(false);
    }

    public RegisterSpec(int i, TypeBearer typeBearer, LocalItem localItem) {
        if (i < 0) {
            throw new IllegalArgumentException("reg < 0");
        } else if (typeBearer != null) {
            this.f10529c = i;
            this.f10530d = typeBearer;
            this.f10531e = localItem;
        } else {
            throw new NullPointerException("type == null");
        }
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: f */
    public TypeBearer mo33707f() {
        return this.f10530d.mo33707f();
    }

    /* renamed from: a */
    public static RegisterSpec m33978a(int i, TypeBearer typeBearer) {
        return m33964d(i, typeBearer, null);
    }

    /* renamed from: c */
    public static int m33966c(int i, TypeBearer typeBearer, LocalItem localItem) {
        return ((((localItem != null ? localItem.hashCode() : 0) * 31) + typeBearer.hashCode()) * 31) + i;
    }

    /* renamed from: b */
    public final boolean m33969b(int i, TypeBearer typeBearer, LocalItem localItem) {
        LocalItem localItem2;
        return this.f10529c == i && this.f10530d.equals(typeBearer) && ((localItem2 = this.f10531e) == localItem || (localItem2 != null && localItem2.equals(localItem)));
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: e */
    public final int mo33708e() {
        return this.f10530d.mo33708e();
    }

    /* renamed from: a */
    public static String m33979a(int i) {
        return "v" + i;
    }

    /* renamed from: a */
    public int compareTo(RegisterSpec registerSpec) {
        int i = this.f10529c;
        int i2 = registerSpec.f10529c;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        if (this == registerSpec) {
            return 0;
        }
        int a = this.f10530d.getType().compareTo(registerSpec.f10530d.getType());
        if (a != 0) {
            return a;
        }
        LocalItem localItem = this.f10531e;
        if (localItem == null) {
            return registerSpec.f10531e == null ? 0 : -1;
        }
        LocalItem localItem2 = registerSpec.f10531e;
        if (localItem2 == null) {
            return 1;
        }
        return localItem.compareTo(localItem2);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m33971a(true);
    }

    /* renamed from: b */
    public RegisterSpec m33970b(int i) {
        return i == 0 ? this : m33967c(this.f10529c + i);
    }

    /* renamed from: c */
    public RegisterSpec m33967c(int i) {
        return this.f10529c == i ? this : m33962f(i, this.f10530d, this.f10531e);
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: d */
    public final int mo33709d() {
        return this.f10530d.mo33709d();
    }

    /* renamed from: a */
    public int m33980a() {
        return this.f10530d.getType().m33723h();
    }

    /* renamed from: a */
    public RegisterSpec m33973a(RegisterSpec registerSpec, boolean z) {
        TypeBearer type;
        if (this == registerSpec) {
            return this;
        }
        if (registerSpec == null || this.f10529c != registerSpec.m33959j()) {
            return null;
        }
        LocalItem localItem = this.f10531e;
        LocalItem localItem2 = (localItem == null || !localItem.equals(registerSpec.m33961h())) ? null : this.f10531e;
        boolean z2 = localItem2 == this.f10531e;
        if ((z && !z2) || (type = getType()) != registerSpec.getType()) {
            return null;
        }
        if (this.f10530d.equals(registerSpec.m33958k())) {
            type = this.f10530d;
        }
        if (type == this.f10530d && z2) {
            return this;
        }
        if (localItem2 == null) {
            return m33978a(this.f10529c, type);
        }
        return m33963e(this.f10529c, type, localItem2);
    }

    /* renamed from: a */
    public RegisterSpec m33972a(TypeBearer typeBearer) {
        return m33962f(this.f10529c, typeBearer, this.f10531e);
    }

    /* renamed from: a */
    public RegisterSpec m33976a(LocalItem localItem) {
        LocalItem localItem2 = this.f10531e;
        return (localItem2 == localItem || (localItem2 != null && localItem2.equals(localItem))) ? this : m33962f(this.f10529c, this.f10530d, localItem);
    }

    /* renamed from: a */
    public final String m33971a(boolean z) {
        StringBuilder sb = new StringBuilder(40);
        sb.append(m33955r());
        sb.append(":");
        LocalItem localItem = this.f10531e;
        if (localItem != null) {
            sb.append(localItem.toString());
        }
        Type type = this.f10530d.getType();
        sb.append(type);
        if (type != this.f10530d) {
            sb.append("=");
            if (z) {
                TypeBearer typeBearer = this.f10530d;
                if (typeBearer instanceof CstString) {
                    sb.append(((CstString) typeBearer).m33769q());
                }
            }
            if (z) {
                TypeBearer typeBearer2 = this.f10530d;
                if (typeBearer2 instanceof Constant) {
                    sb.append(typeBearer2.mo33264c());
                }
            }
            sb.append(this.f10530d);
        }
        return sb.toString();
    }
}
