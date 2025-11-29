package com.taobao.gcanvas.bridges.p349a.p350a;

import com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a;
import com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.taobao.gcanvas.bridges.a.a.a */
/* loaded from: classes5.dex */
public class C12119a implements AbstractC12124a {

    /* renamed from: a */
    private List f41138a;

    public C12119a(List list) {
        this.f41138a = list;
    }

    public C12119a() {
        this.f41138a = new ArrayList();
    }

    /* renamed from: a */
    public List m31259a() {
        return this.f41138a;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: b */
    public int mo31250b() {
        return this.f41138a.size();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: a */
    public boolean mo31255a(int i) {
        return this.f41138a.size() <= i || this.f41138a.get(i) == null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: b */
    public boolean mo31249b(int i) {
        if (this.f41138a.size() <= i) {
            return false;
        }
        Object obj = this.f41138a.get(i);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: c */
    public double mo31247c(int i) {
        if (this.f41138a.size() <= i) {
            return 0.0d;
        }
        Object obj = this.f41138a.get(i);
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        return 0.0d;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: d */
    public int mo31246d(int i) {
        if (this.f41138a.size() <= i) {
            return 0;
        }
        Object obj = this.f41138a.get(i);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return 0;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: e */
    public String mo31245e(int i) {
        if (this.f41138a.size() <= i) {
            return null;
        }
        Object obj = this.f41138a.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: f */
    public AbstractC12124a mo31244f(int i) {
        if (this.f41138a.size() <= i) {
            return null;
        }
        Object obj = this.f41138a.get(i);
        if (obj instanceof List) {
            return new C12119a((List) obj);
        }
        return null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: g */
    public AbstractC12126c mo31243g(int i) {
        if (this.f41138a.size() <= i) {
            return null;
        }
        Object obj = this.f41138a.get(i);
        if (obj instanceof Map) {
            return new C12121c((Map) obj);
        }
        return null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: h */
    public IJSCallbackType mo31242h(int i) {
        if (this.f41138a.size() > i) {
            Object obj = this.f41138a.get(i);
            if (obj == null) {
                return IJSCallbackType.Null;
            }
            if (obj instanceof Map) {
                return IJSCallbackType.Map;
            }
            if (obj instanceof Boolean) {
                return IJSCallbackType.Boolean;
            }
            if (obj instanceof String) {
                return IJSCallbackType.String;
            }
            if (obj instanceof List) {
                return IJSCallbackType.Array;
            }
            if (obj instanceof Number) {
                return IJSCallbackType.Number;
            }
        }
        throw new RuntimeException("unknown type");
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: c */
    public void mo31248c() {
        this.f41138a.add(null);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: a */
    public void mo31251a(boolean z) {
        this.f41138a.add(Boolean.valueOf(z));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: a */
    public void mo31256a(double d) {
        this.f41138a.add(Double.valueOf(d));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: i */
    public void mo31241i(int i) {
        this.f41138a.add(Integer.valueOf(i));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: a */
    public void mo31252a(String str) {
        this.f41138a.add(str);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: a */
    public void mo31254a(AbstractC12124a aVar) {
        if (aVar instanceof C12119a) {
            this.f41138a.add(((C12119a) aVar).m31259a());
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a
    /* renamed from: a */
    public void mo31253a(AbstractC12126c cVar) {
        if (cVar instanceof C12121c) {
            this.f41138a.add(((C12121c) cVar).m31258a());
        }
    }
}
