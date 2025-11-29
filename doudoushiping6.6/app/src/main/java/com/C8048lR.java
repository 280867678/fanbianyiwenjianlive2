package com;

import arm.di;
import arm.eh;
import arm.og;
import com.amazonaws.services.p092s3.internal.Constants;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ۖۢۖۖۖۖۖۢۢۖۖۢۖۢۖۖۢۖۖۖۖۢۢۖۢۖۖۢۖۢ */
/* renamed from: com.lR */
/* loaded from: classes6.dex */
public final class C8048lR<K, V> extends eh<Map<K, V>> {

    /* renamed from: a */
    public final eh<K> f26187a;

    /* renamed from: b */
    public final eh<V> f26188b;

    /* renamed from: c */
    public final di<? extends Map<K, V>> f26189c;

    /* renamed from: d */
    public final /* synthetic */ C8049lS f26190d;

    public C8048lR(C8049lS lSVar, og ogVar, Type type, eh<K> ehVar, Type type2, eh<V> ehVar2, di<? extends Map<K, V>> diVar) {
        this.f26190d = lSVar;
        this.f26187a = new C11466rt(ogVar, ehVar, type);
        this.f26188b = new C11466rt(ogVar, ehVar2, type2);
        this.f26189c = diVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Object m43547a(C4682fX fXVar) {
        int i;
        EnumC5175gF A = fXVar.mo43601A();
        if (A == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        Map map = (Map) this.f26189c.m57201a();
        if (A == EnumC5175gF.BEGIN_ARRAY) {
            fXVar.mo43595j();
            while (fXVar.mo43590q()) {
                fXVar.mo43595j();
                Object a = this.f26187a.m67779a(fXVar);
                if (map.put(a, this.f26188b.m67779a(fXVar)) == null) {
                    fXVar.mo43593n();
                } else {
                    throw new C2403aW("duplicate key: " + a);
                }
            }
            fXVar.mo43593n();
        } else {
            fXVar.mo43594k();
            while (fXVar.mo43590q()) {
                if (((C4681fW) AbstractC2408ab.f4533a) != null) {
                    if (fXVar instanceof C8025kv) {
                        C8025kv kvVar = (C8025kv) fXVar;
                        kvVar.m43597a(EnumC5175gF.NAME);
                        Map.Entry entry = (Map.Entry) ((Iterator) kvVar.m43599E()).next();
                        kvVar.m43596a(entry.getValue());
                        kvVar.m43596a(new C11496sW((String) entry.getKey()));
                    } else {
                        int i2 = fXVar.f13634h;
                        if (i2 == 0) {
                            i2 = fXVar.m55119m();
                        }
                        if (i2 == 13) {
                            i = 9;
                        } else if (i2 == 12) {
                            i = 8;
                        } else if (i2 == 14) {
                            i = 10;
                        } else {
                            StringBuilder a2 = C7565hQ.m44562a("Expected a name but was ");
                            a2.append(fXVar.mo43601A());
                            a2.append(fXVar.m55118r());
                            throw new IllegalStateException(a2.toString());
                        }
                        fXVar.f13634h = i;
                    }
                    Object a3 = this.f26187a.m67779a(fXVar);
                    if (map.put(a3, this.f26188b.m67779a(fXVar)) != null) {
                        throw new C2403aW("duplicate key: " + a3);
                    }
                } else {
                    throw null;
                }
            }
            fXVar.mo43592o();
        }
        return map;
    }

    /* renamed from: a */
    public void m43546a(C7606hq hqVar, Object obj) {
        String str;
        Map map = (Map) obj;
        if (map == null) {
            hqVar.mo43521o();
            return;
        }
        if (!this.f26190d.f26192b) {
            hqVar.mo43524l();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                hqVar.mo43528b(String.valueOf(entry.getKey()));
                this.f26188b.m67778a(hqVar, entry.getValue());
            }
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                eh<K> ehVar = this.f26187a;
                K key = entry2.getKey();
                if (ehVar != null) {
                    try {
                        C8059lc lcVar = new C8059lc();
                        ehVar.m67778a(lcVar, key);
                        if (lcVar.f26206j.isEmpty()) {
                            AbstractC8512mz mzVar = lcVar.f26208l;
                            arrayList.add(mzVar);
                            arrayList2.add(entry2.getValue());
                            if (mzVar != null) {
                                z |= (mzVar instanceof C8084mA) || (mzVar instanceof C11464rr);
                            } else {
                                throw null;
                            }
                        } else {
                            throw new IllegalStateException("Expected one JSON element but was " + lcVar.f26206j);
                        }
                    } catch (IOException e) {
                        throw new C11217pN(e);
                    }
                } else {
                    throw null;
                }
            }
            if (z) {
                hqVar.mo43525k();
                int size = arrayList.size();
                while (i < size) {
                    hqVar.mo43525k();
                    C11478sE.f39255X.m67778a(hqVar, (AbstractC8512mz) arrayList.get(i));
                    this.f26188b.m67778a(hqVar, arrayList2.get(i));
                    hqVar.mo43523m();
                    i++;
                }
                hqVar.mo43523m();
                return;
            }
            hqVar.mo43524l();
            int size2 = arrayList.size();
            while (i < size2) {
                AbstractC8512mz mzVar2 = (AbstractC8512mz) arrayList.get(i);
                if (mzVar2 != null) {
                    if (mzVar2 instanceof C11496sW) {
                        C11496sW a = mzVar2.m42205a();
                        Object obj2 = a.f39329a;
                        if (obj2 instanceof Number) {
                            str = String.valueOf(a.m33434c());
                        } else if (obj2 instanceof Boolean) {
                            str = Boolean.toString(a.m33435b());
                        } else if (obj2 instanceof String) {
                            str = a.m33433d();
                        } else {
                            throw new AssertionError();
                        }
                    } else if (mzVar2 instanceof C11372qE) {
                        str = Constants.f8361n;
                    } else {
                        throw new AssertionError();
                    }
                    hqVar.mo43528b(str);
                    this.f26188b.m67778a(hqVar, arrayList2.get(i));
                    i++;
                } else {
                    throw null;
                }
            }
        }
        hqVar.mo43522n();
    }
}
