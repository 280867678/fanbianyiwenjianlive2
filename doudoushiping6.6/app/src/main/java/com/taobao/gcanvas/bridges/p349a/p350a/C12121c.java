package com.taobao.gcanvas.bridges.p349a.p350a;

import com.taobao.gcanvas.bridges.spec.bridge.AbstractC12124a;
import com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.taobao.gcanvas.bridges.a.a.c */
/* loaded from: classes5.dex */
public class C12121c implements AbstractC12126c {

    /* renamed from: a */
    private Map f41139a;

    public C12121c(Map map) {
        this.f41139a = map;
    }

    public C12121c() {
        this.f41139a = new HashMap();
    }

    /* renamed from: a */
    public Map m31258a() {
        return this.f41139a;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public boolean mo31237a(String str) {
        return this.f41139a.containsKey(str);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: b */
    public boolean mo31229b(String str) {
        return !this.f41139a.containsKey(str) || this.f41139a.get(str) == null;
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: c */
    public boolean mo31228c(String str) {
        if (!this.f41139a.containsKey(str) || !(this.f41139a.get(str) instanceof Boolean)) {
            return false;
        }
        return ((Boolean) this.f41139a.get(str)).booleanValue();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: d */
    public double mo31227d(String str) {
        if (!this.f41139a.containsKey(str) || !(this.f41139a.get(str) instanceof Number)) {
            return 0.0d;
        }
        return ((Number) this.f41139a.get(str)).doubleValue();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: e */
    public int mo31226e(String str) {
        if (!this.f41139a.containsKey(str) || !(this.f41139a.get(str) instanceof Number)) {
            return 0;
        }
        return ((Number) this.f41139a.get(str)).intValue();
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: f */
    public String mo31225f(String str) {
        if (!this.f41139a.containsKey(str) || !(this.f41139a.get(str) instanceof String)) {
            return null;
        }
        return (String) this.f41139a.get(str);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: g */
    public AbstractC12124a mo31224g(String str) {
        if (!this.f41139a.containsKey(str) || !(this.f41139a.get(str) instanceof List)) {
            return null;
        }
        return new C12119a((List) this.f41139a.get(str));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: h */
    public AbstractC12126c mo31223h(String str) {
        if (!this.f41139a.containsKey(str) || !(this.f41139a.get(str) instanceof List)) {
            return null;
        }
        return new C12121c((Map) this.f41139a.get(str));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: i */
    public IJSCallbackType mo31222i(String str) {
        if (this.f41139a.containsKey(str)) {
            Object obj = this.f41139a.get(str);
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

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: b */
    public AbstractC12126c.AbstractC12127a mo31230b() {
        return new C12122a(this);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: j */
    public void mo31221j(String str) {
        this.f41139a.put(str, null);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public void mo31231a(String str, boolean z) {
        this.f41139a.put(str, Boolean.valueOf(z));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public void mo31236a(String str, double d) {
        this.f41139a.put(str, Double.valueOf(d));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public void mo31235a(String str, int i) {
        this.f41139a.put(str, Integer.valueOf(i));
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public void mo31232a(String str, String str2) {
        this.f41139a.put(str, str2);
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public void mo31234a(String str, AbstractC12124a aVar) {
        if (aVar instanceof C12119a) {
            this.f41139a.put(str, ((C12119a) aVar).m31259a());
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public void mo31233a(String str, AbstractC12126c cVar) {
        if (cVar instanceof C12121c) {
            this.f41139a.put(str, ((C12121c) cVar).m31258a());
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c
    /* renamed from: a */
    public void mo31238a(AbstractC12126c cVar) {
        if (cVar instanceof C12121c) {
            Map a = ((C12121c) cVar).m31258a();
            for (Object obj : a.keySet()) {
                this.f41139a.put(obj, a.get(obj));
            }
        }
    }

    /* renamed from: com.taobao.gcanvas.bridges.a.a.c$a */
    /* loaded from: classes5.dex */
    private static class C12122a implements AbstractC12126c.AbstractC12127a {

        /* renamed from: a */
        int f41140a = 0;

        /* renamed from: b */
        private Object[] f41141b;

        public C12122a(C12121c cVar) {
            this.f41141b = cVar.f41139a.keySet().toArray();
        }

        @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c.AbstractC12127a
        /* renamed from: a */
        public boolean mo31220a() {
            return this.f41140a < this.f41141b.length - 1;
        }

        @Override // com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c.AbstractC12127a
        /* renamed from: b */
        public String mo31219b() {
            Object[] objArr = this.f41141b;
            int i = this.f41140a;
            this.f41140a = i + 1;
            return (String) objArr[i];
        }
    }
}
