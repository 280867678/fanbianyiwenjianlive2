package com.android.p331dx.p332cf.code;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.android.dx.cf.code.LocalsArraySet */
/* loaded from: classes.dex */
public class LocalsArraySet extends LocalsArray {

    /* renamed from: b */
    public final OneLocalsArray f9366b;

    /* renamed from: c */
    public final ArrayList<LocalsArray> f9367c;

    public LocalsArraySet(int i) {
        super(i != 0);
        this.f9366b = new OneLocalsArray(i);
        this.f9367c = new ArrayList<>();
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: b */
    public void mo34870b(Type type) {
        if (this.f9366b.m34866s() != 0) {
            m33272k();
            this.f9366b.mo34870b(type);
            Iterator<LocalsArray> it = this.f9367c.iterator();
            while (it.hasNext()) {
                LocalsArray next = it.next();
                if (next != null) {
                    next.mo34870b(type);
                }
            }
        }
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        StringBuilder sb = new StringBuilder();
        sb.append("(locals array set; primary)\n");
        sb.append(mo34867r().mo33264c());
        sb.append('\n');
        int size = this.f9367c.size();
        for (int i = 0; i < size; i++) {
            LocalsArray localsArray = this.f9367c.get(i);
            if (localsArray != null) {
                sb.append("(locals array set: primary for caller " + Hex.m33308e(i) + ")\n");
                sb.append(localsArray.mo34867r().mo33264c());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    /* renamed from: d */
    public LocalsArray m34900d(int i) {
        return m34901c(i);
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    public TypeBearer get(int i) {
        return this.f9366b.get(i);
    }

    @Override // com.android.p331dx.util.MutabilityControl
    /* renamed from: j */
    public void mo33273j() {
        this.f9366b.mo33273j();
        Iterator<LocalsArray> it = this.f9367c.iterator();
        while (it.hasNext()) {
            LocalsArray next = it.next();
            if (next != null) {
                next.mo33273j();
            }
        }
        super.mo33273j();
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: q */
    public LocalsArray mo34868q() {
        return new LocalsArraySet(this);
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: r */
    public OneLocalsArray mo34867r() {
        return this.f9366b;
    }

    /* renamed from: s */
    public int m34899s() {
        return this.f9366b.m34866s();
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public void mo34875a(ExceptionWithContext exceptionWithContext) {
        exceptionWithContext.m35148a("(locals array set; primary)");
        this.f9366b.mo34875a(exceptionWithContext);
        int size = this.f9367c.size();
        for (int i = 0; i < size; i++) {
            LocalsArray localsArray = this.f9367c.get(i);
            if (localsArray != null) {
                exceptionWithContext.m35148a("(locals array set: primary for caller " + Hex.m33308e(i) + ')');
                localsArray.mo34867r().mo34875a(exceptionWithContext);
            }
        }
    }

    public LocalsArraySet(OneLocalsArray oneLocalsArray, ArrayList<LocalsArray> arrayList) {
        super(oneLocalsArray.m34866s() > 0);
        this.f9366b = oneLocalsArray;
        this.f9367c = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalsArraySet(LocalsArraySet localsArraySet) {
        super(localsArraySet.m34899s() > 0);
        this.f9366b = localsArraySet.f9366b.mo34868q();
        this.f9367c = new ArrayList<>(localsArraySet.f9367c.size());
        int size = localsArraySet.f9367c.size();
        for (int i = 0; i < size; i++) {
            LocalsArray localsArray = localsArraySet.f9367c.get(i);
            if (localsArray == null) {
                this.f9367c.add(null);
            } else {
                this.f9367c.add(localsArray.mo34868q());
            }
        }
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public void mo34877a(int i, TypeBearer typeBearer) {
        m33272k();
        this.f9366b.mo34877a(i, typeBearer);
        Iterator<LocalsArray> it = this.f9367c.iterator();
        while (it.hasNext()) {
            LocalsArray next = it.next();
            if (next != null) {
                next.mo34877a(i, typeBearer);
            }
        }
    }

    /* renamed from: c */
    public final LocalsArray m34901c(int i) {
        if (i >= this.f9367c.size()) {
            return null;
        }
        return this.f9367c.get(i);
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public void mo34871a(RegisterSpec registerSpec) {
        mo34877a(registerSpec.m33959j(), registerSpec);
    }

    /* renamed from: a */
    public final LocalsArraySet m34903a(LocalsArraySet localsArraySet) {
        OneLocalsArray a = this.f9366b.m34872a(localsArraySet.mo34867r());
        int size = this.f9367c.size();
        int size2 = localsArraySet.f9367c.size();
        int max = Math.max(size, size2);
        ArrayList arrayList = new ArrayList(max);
        int i = 0;
        boolean z = false;
        while (i < max) {
            LocalsArray localsArray = null;
            LocalsArray localsArray2 = i < size ? this.f9367c.get(i) : null;
            LocalsArray localsArray3 = i < size2 ? localsArraySet.f9367c.get(i) : null;
            if (localsArray2 != localsArray3) {
                if (localsArray2 == null) {
                    localsArray = localsArray3;
                } else if (localsArray3 != null) {
                    try {
                        localsArray = localsArray2.mo34874a(localsArray3);
                    } catch (SimException e) {
                        e.m35148a("Merging locals set for caller block " + Hex.m33308e(i));
                    }
                }
                z = !z || localsArray2 != localsArray;
                arrayList.add(localsArray);
                i++;
            }
            localsArray = localsArray2;
            if (!z) {
            }
            arrayList.add(localsArray);
            i++;
        }
        return (this.f9366b != a || z) ? new LocalsArraySet(a, arrayList) : this;
    }

    /* renamed from: a */
    public final LocalsArraySet m34902a(OneLocalsArray oneLocalsArray) {
        OneLocalsArray a = this.f9366b.m34872a(oneLocalsArray.mo34867r());
        ArrayList arrayList = new ArrayList(this.f9367c.size());
        int size = this.f9367c.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            LocalsArray localsArray = this.f9367c.get(i);
            LocalsArray localsArray2 = null;
            if (localsArray != null) {
                try {
                    localsArray2 = localsArray.mo34874a(oneLocalsArray);
                } catch (SimException e) {
                    e.m35148a("Merging one locals against caller block " + Hex.m33308e(i));
                }
            }
            z = z || localsArray != localsArray2;
            arrayList.add(localsArray2);
        }
        return (this.f9366b != a || z) ? new LocalsArraySet(a, arrayList) : this;
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public LocalsArraySet mo34874a(LocalsArray localsArray) {
        LocalsArraySet localsArraySet;
        try {
            if (localsArray instanceof LocalsArraySet) {
                localsArraySet = m34903a((LocalsArraySet) localsArray);
            } else {
                localsArraySet = m34902a((OneLocalsArray) localsArray);
            }
            localsArraySet.mo33273j();
            return localsArraySet;
        } catch (SimException e) {
            e.m35148a("underlay locals:");
            mo34875a(e);
            e.m35148a("overlay locals:");
            localsArray.mo34875a(e);
            throw e;
        }
    }

    @Override // com.android.p331dx.p332cf.code.LocalsArray
    /* renamed from: a */
    public LocalsArraySet mo34873a(LocalsArray localsArray, int i) {
        LocalsArray localsArray2;
        LocalsArray c = m34901c(i);
        OneLocalsArray a = this.f9366b.m34872a(localsArray.mo34867r());
        if (c == localsArray) {
            localsArray = c;
        } else if (c != null) {
            localsArray = c.mo34874a(localsArray);
        }
        if (localsArray == c && a == this.f9366b) {
            return this;
        }
        int size = this.f9367c.size();
        int max = Math.max(i + 1, size);
        ArrayList arrayList = new ArrayList(max);
        int i2 = 0;
        OneLocalsArray oneLocalsArray = null;
        while (i2 < max) {
            if (i2 == i) {
                localsArray2 = localsArray;
            } else {
                localsArray2 = i2 < size ? this.f9367c.get(i2) : null;
            }
            if (localsArray2 != null) {
                if (oneLocalsArray == null) {
                    oneLocalsArray = localsArray2.mo34867r();
                } else {
                    oneLocalsArray = oneLocalsArray.m34872a(localsArray2.mo34867r());
                }
            }
            arrayList.add(localsArray2);
            i2++;
        }
        LocalsArraySet localsArraySet = new LocalsArraySet(oneLocalsArray, arrayList);
        localsArraySet.mo33273j();
        return localsArraySet;
    }
}
