package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.a.a.d.az */
/* loaded from: classes.dex */
public abstract class SerializeFilterable {

    /* renamed from: g */
    protected List<BeforeFilter> f7677g = null;

    /* renamed from: h */
    protected List<AfterFilter> f7678h = null;

    /* renamed from: i */
    protected List<PropertyFilter> f7679i = null;

    /* renamed from: j */
    protected List<ValueFilter> f7680j = null;

    /* renamed from: k */
    protected List<NameFilter> f7681k = null;

    /* renamed from: l */
    protected List<PropertyPreFilter> f7682l = null;

    /* renamed from: m */
    protected List<LabelFilter> f7683m = null;

    /* renamed from: n */
    protected List<ContextValueFilter> f7684n = null;

    /* renamed from: o */
    protected boolean f7685o = true;

    /* renamed from: h */
    public List<BeforeFilter> m17037h() {
        if (this.f7677g == null) {
            this.f7677g = new ArrayList();
            this.f7685o = false;
        }
        return this.f7677g;
    }

    /* renamed from: i */
    public List<AfterFilter> m17036i() {
        if (this.f7678h == null) {
            this.f7678h = new ArrayList();
            this.f7685o = false;
        }
        return this.f7678h;
    }

    /* renamed from: j */
    public List<NameFilter> m17035j() {
        if (this.f7681k == null) {
            this.f7681k = new ArrayList();
            this.f7685o = false;
        }
        return this.f7681k;
    }

    /* renamed from: k */
    public List<PropertyPreFilter> m17034k() {
        if (this.f7682l == null) {
            this.f7682l = new ArrayList();
            this.f7685o = false;
        }
        return this.f7682l;
    }

    /* renamed from: l */
    public List<LabelFilter> m17033l() {
        if (this.f7683m == null) {
            this.f7683m = new ArrayList();
            this.f7685o = false;
        }
        return this.f7683m;
    }

    /* renamed from: m */
    public List<PropertyFilter> m17032m() {
        if (this.f7679i == null) {
            this.f7679i = new ArrayList();
            this.f7685o = false;
        }
        return this.f7679i;
    }

    /* renamed from: n */
    public List<ContextValueFilter> m17031n() {
        if (this.f7684n == null) {
            this.f7684n = new ArrayList();
            this.f7685o = false;
        }
        return this.f7684n;
    }

    /* renamed from: o */
    public List<ValueFilter> m17030o() {
        if (this.f7680j == null) {
            this.f7680j = new ArrayList();
            this.f7685o = false;
        }
        return this.f7680j;
    }

    /* renamed from: a */
    public void m17039a(SerializeFilter ayVar) {
        if (ayVar != null) {
            if (ayVar instanceof PropertyPreFilter) {
                m17034k().add((PropertyPreFilter) ayVar);
            }
            if (ayVar instanceof NameFilter) {
                m17035j().add((NameFilter) ayVar);
            }
            if (ayVar instanceof ValueFilter) {
                m17030o().add((ValueFilter) ayVar);
            }
            if (ayVar instanceof ContextValueFilter) {
                m17031n().add((ContextValueFilter) ayVar);
            }
            if (ayVar instanceof PropertyFilter) {
                m17032m().add((PropertyFilter) ayVar);
            }
            if (ayVar instanceof BeforeFilter) {
                m17037h().add((BeforeFilter) ayVar);
            }
            if (ayVar instanceof AfterFilter) {
                m17036i().add((AfterFilter) ayVar);
            }
            if (ayVar instanceof LabelFilter) {
                m17033l().add((LabelFilter) ayVar);
            }
        }
    }

    /* renamed from: a */
    public boolean m17041a(JSONSerializer agVar, Object obj, String str) {
        if (agVar.f7682l != null) {
            for (PropertyPreFilter atVar : agVar.f7682l) {
                if (!atVar.m17050a(agVar, obj, str)) {
                    return false;
                }
            }
        }
        List<PropertyPreFilter> list = this.f7682l;
        if (list == null) {
            return true;
        }
        for (PropertyPreFilter atVar2 : list) {
            if (!atVar2.m17050a(agVar, obj, str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean m17040a(JSONSerializer agVar, Object obj, String str, Object obj2) {
        if (agVar.f7679i != null) {
            for (PropertyFilter asVar : agVar.f7679i) {
                if (!asVar.m17051a(obj, str, obj2)) {
                    return false;
                }
            }
        }
        List<PropertyFilter> list = this.f7679i;
        if (list == null) {
            return true;
        }
        for (PropertyFilter asVar2 : list) {
            if (!asVar2.m17051a(obj, str, obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public String m17038b(JSONSerializer agVar, Object obj, String str, Object obj2) {
        if (agVar.f7681k != null) {
            for (NameFilter aoVar : agVar.f7681k) {
                str = aoVar.m17053a(obj, str, obj2);
            }
        }
        List<NameFilter> list = this.f7681k;
        if (list != null) {
            for (NameFilter aoVar2 : list) {
                str = aoVar2.m17053a(obj, str, obj2);
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Object m17042a(JSONSerializer agVar, BeanContext jVar, Object obj, String str, Object obj2) {
        boolean z;
        if (obj2 != null) {
            if ((agVar.f7633b.f7699i || !(jVar == null || (jVar.m16983a() & SerializerFeature.WriteNonStringValueAsString.f7740E) == 0)) && (((z = obj2 instanceof Number)) || (obj2 instanceof Boolean))) {
                String str2 = null;
                if (z && jVar != null) {
                    str2 = jVar.m16981c();
                }
                if (str2 != null) {
                    obj2 = new DecimalFormat(str2).format(obj2);
                } else {
                    obj2 = obj2.toString();
                }
            } else if (jVar != null && jVar.m16982b()) {
                obj2 = JSON.m17443a((String) obj2);
            }
        }
        if (agVar.f7680j != null) {
            for (ValueFilter beVar : agVar.f7680j) {
                obj2 = beVar.m16994a(obj, str, obj2);
            }
        }
        List<ValueFilter> list = this.f7680j;
        if (list != null) {
            for (ValueFilter beVar2 : list) {
                obj2 = beVar2.m16994a(obj, str, obj2);
            }
        }
        if (agVar.f7684n != null) {
            for (ContextValueFilter uVar : agVar.f7684n) {
                obj2 = uVar.m16972a(jVar, obj, str, obj2);
            }
        }
        List<ContextValueFilter> list2 = this.f7684n;
        if (list2 != null) {
            for (ContextValueFilter uVar2 : list2) {
                obj2 = uVar2.m16972a(jVar, obj, str, obj2);
            }
        }
        return obj2;
    }
}
