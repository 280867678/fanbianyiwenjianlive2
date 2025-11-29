package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4920e;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.fasterxml.jackson.databind.node.n */
/* loaded from: classes4.dex */
public abstract class AbstractC5034n extends AbstractC4795e {

    /* renamed from: f */
    protected final AbstractC5034n f14900f;

    /* renamed from: g */
    protected String f14901g;

    /* renamed from: h */
    protected Object f14902h;

    /* renamed from: p */
    public abstract JsonToken mo53116p();

    /* renamed from: q */
    public abstract JsonToken mo53115q();

    /* renamed from: r */
    public abstract JsonToken mo53114r();

    /* renamed from: s */
    public abstract AbstractC4920e mo53113s();

    /* renamed from: t */
    public abstract boolean mo53112t();

    public AbstractC5034n(int i, AbstractC5034n nVar) {
        this.f14254d = i;
        this.f14255e = -1;
        this.f14900f = nVar;
    }

    /* renamed from: o */
    public final AbstractC5034n mo52526a() {
        return this.f14900f;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: k */
    public final String mo52522k() {
        return this.f14901g;
    }

    /* renamed from: a */
    public void mo53117a(String str) {
        this.f14901g = str;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: m */
    public Object mo52520m() {
        return this.f14902h;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: a */
    public void mo52524a(Object obj) {
        this.f14902h = obj;
    }

    /* renamed from: u */
    public final AbstractC5034n m53118u() {
        AbstractC4920e s = mo53113s();
        if (s == null) {
            throw new IllegalStateException("No current node");
        } else if (s.mo53163g()) {
            return new C5035a(s, this);
        } else {
            if (s.mo53067h()) {
                return new C5036b(s, this);
            }
            throw new IllegalStateException("Current node of type " + s.getClass().getName());
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.node.n$c */
    /* loaded from: classes4.dex */
    protected static final class C5037c extends AbstractC5034n {

        /* renamed from: i */
        protected AbstractC4920e f14908i;

        /* renamed from: j */
        protected boolean f14909j = false;

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: a */
        public void mo53117a(String str) {
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: r */
        public JsonToken mo53114r() {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: t */
        public boolean mo53112t() {
            return false;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n, com.fasterxml.jackson.core.AbstractC4795e
        /* renamed from: a */
        public /* synthetic */ AbstractC4795e mo52526a() {
            return AbstractC5034n.super.mo52526a();
        }

        public C5037c(AbstractC4920e eVar, AbstractC5034n nVar) {
            super(0, nVar);
            this.f14908i = eVar;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: p */
        public JsonToken mo53116p() {
            if (!this.f14909j) {
                this.f14909j = true;
                return this.f14908i.mo53024a();
            }
            this.f14908i = null;
            return null;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: q */
        public JsonToken mo53115q() {
            return mo53116p();
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: s */
        public AbstractC4920e mo53113s() {
            return this.f14908i;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.node.n$a */
    /* loaded from: classes4.dex */
    protected static final class C5035a extends AbstractC5034n {

        /* renamed from: i */
        protected Iterator<AbstractC4920e> f14903i;

        /* renamed from: j */
        protected AbstractC4920e f14904j;

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n, com.fasterxml.jackson.core.AbstractC4795e
        /* renamed from: a */
        public /* synthetic */ AbstractC4795e mo52526a() {
            return AbstractC5034n.super.mo52526a();
        }

        public C5035a(AbstractC4920e eVar, AbstractC5034n nVar) {
            super(1, nVar);
            this.f14903i = eVar.mo53106T();
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: p */
        public JsonToken mo53116p() {
            if (!this.f14903i.hasNext()) {
                this.f14904j = null;
                return null;
            }
            this.f14904j = this.f14903i.next();
            return this.f14904j.mo53024a();
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: q */
        public JsonToken mo53115q() {
            return mo53116p();
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: r */
        public JsonToken mo53114r() {
            return JsonToken.END_ARRAY;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: s */
        public AbstractC4920e mo53113s() {
            return this.f14904j;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: t */
        public boolean mo53112t() {
            return ((AbstractC5026f) mo53113s()).mo53072c() > 0;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.node.n$b */
    /* loaded from: classes4.dex */
    protected static final class C5036b extends AbstractC5034n {

        /* renamed from: i */
        protected Iterator<Map.Entry<String, AbstractC4920e>> f14905i;

        /* renamed from: j */
        protected Map.Entry<String, AbstractC4920e> f14906j;

        /* renamed from: k */
        protected boolean f14907k = true;

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n, com.fasterxml.jackson.core.AbstractC4795e
        /* renamed from: a */
        public /* synthetic */ AbstractC4795e mo52526a() {
            return AbstractC5034n.super.mo52526a();
        }

        public C5036b(AbstractC4920e eVar, AbstractC5034n nVar) {
            super(2, nVar);
            this.f14905i = ((C5040q) eVar).mo53105U();
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: p */
        public JsonToken mo53116p() {
            if (this.f14907k) {
                String str = null;
                if (!this.f14905i.hasNext()) {
                    this.f14901g = null;
                    this.f14906j = null;
                    return null;
                }
                this.f14907k = false;
                this.f14906j = this.f14905i.next();
                Map.Entry<String, AbstractC4920e> entry = this.f14906j;
                if (entry != null) {
                    str = entry.getKey();
                }
                this.f14901g = str;
                return JsonToken.FIELD_NAME;
            }
            this.f14907k = true;
            return this.f14906j.getValue().mo53024a();
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: q */
        public JsonToken mo53115q() {
            JsonToken p = mo53116p();
            return p == JsonToken.FIELD_NAME ? mo53116p() : p;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: r */
        public JsonToken mo53114r() {
            return JsonToken.END_OBJECT;
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: s */
        public AbstractC4920e mo53113s() {
            Map.Entry<String, AbstractC4920e> entry = this.f14906j;
            if (entry == null) {
                return null;
            }
            return entry.getValue();
        }

        @Override // com.fasterxml.jackson.databind.node.AbstractC5034n
        /* renamed from: t */
        public boolean mo53112t() {
            return ((AbstractC5026f) mo53113s()).mo53072c() > 0;
        }
    }
}
